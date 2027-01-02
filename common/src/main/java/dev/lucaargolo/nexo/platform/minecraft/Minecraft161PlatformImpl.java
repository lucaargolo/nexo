package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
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

public final class Minecraft161PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft161Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft146Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft121Platform.Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Minecraft142Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft142Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft100Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft100Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable Minecraft142Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft146Platform.Colors colors;

    public Minecraft161PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.6.1";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 1;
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
    public @NotNull Minecraft146Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft146PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft142PlatformImpl.ModelTransformsImpl(this.nexo);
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
    public @NotNull Minecraft150Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
    }

    @Override
    public @NotNull Minecraft146Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft146PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(337, Minecraft161PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(637, Minecraft161PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(77, Minecraft161PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(340, Minecraft161PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(51, Minecraft146PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(258, Minecraft161PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(40, Minecraft161PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "black_carpet", "black_terracotta", "blue_carpet", "blue_terracotta", "brown_carpet", "brown_terracotta", "coal_block", "cyan_carpet",
                "cyan_terracotta", "gray_carpet", "gray_terracotta", "green_carpet", "green_terracotta", "hay_block", "light_blue_carpet", "light_blue_terracotta",
                "light_gray_carpet", "light_gray_terracotta", "lime_carpet", "lime_terracotta", "magenta_carpet", "magenta_terracotta", "orange_carpet", "orange_terracotta",
                "pink_carpet", "pink_terracotta", "purple_carpet", "purple_terracotta", "red_carpet", "red_terracotta", "terracotta", "white_carpet",
                "white_terracotta", "yellow_carpet", "yellow_terracotta"
        );
        map.put("block_coal", "coal_block");
        map.put("block_of_coal", "coal_block");
        map.put("carpet", "white_carpet");
        map.put("clay_hardened", "terracotta");
        map.put("hardened_clay", "terracotta");
        map.put("hay_bale", "hay_block");
        map.put("jack_olantern", "jack_o_lantern");
        map.put("stained_hardened_clay", "white_terracotta");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyItemsMap(map);
        putSame(map,
                "black_carpet", "black_terracotta", "blue_carpet", "blue_terracotta", "brown_carpet", "brown_terracotta", "coal_block", "cyan_carpet",
                "cyan_terracotta", "diamond_horse_armor", "golden_horse_armor", "gray_carpet", "gray_terracotta", "green_carpet", "green_terracotta", "hay_block",
                "horse_spawn_egg", "iron_horse_armor", "lead", "light_blue_carpet", "light_blue_terracotta", "light_gray_carpet", "light_gray_terracotta", "lime_carpet",
                "lime_terracotta", "magenta_carpet", "magenta_terracotta", "name_tag", "orange_carpet", "orange_terracotta", "pink_carpet", "pink_terracotta",
                "purple_carpet", "purple_terracotta", "red_carpet", "red_terracotta", "terracotta", "white_carpet", "white_terracotta", "yellow_carpet",
                "yellow_terracotta"
        );
        map.put("block_coal", "coal_block");
        map.put("block_of_coal", "coal_block");
        map.put("carpet", "white_carpet");
        map.put("clay_hardened", "terracotta");
        map.put("gold_horse_armor", "golden_horse_armor");
        map.put("hardened_clay", "terracotta");
        map.put("hay_bale", "hay_block");
        map.put("horsearmordiamond", "diamond_horse_armor");
        map.put("horsearmorgold", "golden_horse_armor");
        map.put("horsearmormetal", "iron_horse_armor");
        map.put("jack_olantern", "jack_o_lantern");
        map.put("leash", "lead");
        map.put("stained_hardened_clay", "white_terracotta");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyEntitiesMap(map);
        putSame(map, "horse", "leash_knot");
        map.put("entity_horse", "horse");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applySoundsMap(map);
        putSame(map,
                "entity.donkey.ambient", "entity.donkey.angry", "entity.donkey.death", "entity.donkey.hurt", "entity.horse.ambient", "entity.horse.angry", "entity.horse.armor", "entity.horse.breathe",
                "entity.horse.death", "entity.horse.gallop", "entity.horse.hurt", "entity.horse.jump", "entity.horse.land", "entity.horse.saddle", "entity.horse.step", "entity.horse.step_wood",
                "entity.skeleton_horse.ambient", "entity.skeleton_horse.death", "entity.skeleton_horse.hurt", "entity.villager.ambient", "entity.villager.death", "entity.villager.hurt", "entity.villager.no", "entity.villager.trade",
                "entity.villager.yes", "entity.zombie_horse.ambient", "entity.zombie_horse.death", "entity.zombie_horse.hurt"
        );
        map.put("mob.horse.angry", "entity.horse.angry");
        map.put("mob.horse.armor", "entity.horse.armor");
        map.put("mob.horse.breathe", "entity.horse.breathe");
        map.put("mob.horse.death", "entity.horse.death");
        map.put("mob.horse.donkey.angry", "entity.donkey.angry");
        map.put("mob.horse.donkey.death", "entity.donkey.death");
        map.put("mob.horse.donkey.hit", "entity.donkey.hurt");
        map.put("mob.horse.donkey.idle", "entity.donkey.ambient");
        map.put("mob.horse.gallop", "entity.horse.gallop");
        map.put("mob.horse.hit", "entity.horse.hurt");
        map.put("mob.horse.idle", "entity.horse.ambient");
        map.put("mob.horse.jump", "entity.horse.jump");
        map.put("mob.horse.land", "entity.horse.land");
        map.put("mob.horse.leather", "entity.horse.saddle");
        map.put("mob.horse.skeleton.death", "entity.skeleton_horse.death");
        map.put("mob.horse.skeleton.hit", "entity.skeleton_horse.hurt");
        map.put("mob.horse.skeleton.idle", "entity.skeleton_horse.ambient");
        map.put("mob.horse.soft", "entity.horse.step");
        map.put("mob.horse.wood", "entity.horse.step_wood");
        map.put("mob.horse.zombie.death", "entity.zombie_horse.death");
        map.put("mob.horse.zombie.hit", "entity.zombie_horse.hurt");
        map.put("mob.horse.zombie.idle", "entity.zombie_horse.ambient");
        map.put("mob.villager.death", "entity.villager.death");
        map.put("mob.villager.haggle", "entity.villager.trade");
        map.put("mob.villager.hit", "entity.villager.hurt");
        map.put("mob.villager.idle", "entity.villager.ambient");
        map.put("mob.villager.no", "entity.villager.no");
        map.put("mob.villager.yes", "entity.villager.yes");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/black_carpet", "blocks/black_terracotta", "blocks/blue_carpet", "blocks/blue_terracotta", "blocks/brown_carpet", "blocks/brown_terracotta", "blocks/coal_block", "blocks/cyan_carpet",
                "blocks/cyan_terracotta", "blocks/gray_carpet", "blocks/gray_terracotta", "blocks/green_carpet", "blocks/green_terracotta", "blocks/hay_block", "blocks/light_blue_carpet", "blocks/light_blue_terracotta",
                "blocks/light_gray_carpet", "blocks/light_gray_terracotta", "blocks/lime_carpet", "blocks/lime_terracotta", "blocks/magenta_carpet", "blocks/magenta_terracotta", "blocks/orange_carpet", "blocks/orange_terracotta",
                "blocks/pink_carpet", "blocks/pink_terracotta", "blocks/purple_carpet", "blocks/purple_terracotta", "blocks/red_carpet", "blocks/red_terracotta", "blocks/terracotta", "blocks/white_carpet",
                "blocks/white_terracotta", "blocks/yellow_carpet", "blocks/yellow_terracotta", "chests/nether_bridge", "entities/horse"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyCommandsMap(map);
        putSame(map, "playsound", "spreadplayers");
    }

    static class BlocksImpl extends Minecraft150PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackCarpet() {
            return get("black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackTerracotta() {
            return get("black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueCarpet() {
            return get("blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueTerracotta() {
            return get("blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownCarpet() {
            return get("brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownTerracotta() {
            return get("brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> coalBlock() {
            return get("coal_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanCarpet() {
            return get("cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanTerracotta() {
            return get("cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayCarpet() {
            return get("gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayTerracotta() {
            return get("gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenCarpet() {
            return get("green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenTerracotta() {
            return get("green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hayBlock() {
            return get("hay_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueCarpet() {
            return get("light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueTerracotta() {
            return get("light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayCarpet() {
            return get("light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayTerracotta() {
            return get("light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeCarpet() {
            return get("lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeTerracotta() {
            return get("lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaCarpet() {
            return get("magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaTerracotta() {
            return get("magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeCarpet() {
            return get("orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeTerracotta() {
            return get("orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkCarpet() {
            return get("pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkTerracotta() {
            return get("pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleCarpet() {
            return get("purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleTerracotta() {
            return get("purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redCarpet() {
            return get("red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redTerracotta() {
            return get("red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> terracotta() {
            return get("terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteCarpet() {
            return get("white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteTerracotta() {
            return get("white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowCarpet() {
            return get("yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowTerracotta() {
            return get("yellow_terracotta");
        }

    }

    static class ItemsImpl extends Minecraft150PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackCarpet() {
            return get("black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackTerracotta() {
            return get("black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueCarpet() {
            return get("blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueTerracotta() {
            return get("blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownCarpet() {
            return get("brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownTerracotta() {
            return get("brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coalBlock() {
            return get("coal_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanCarpet() {
            return get("cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanTerracotta() {
            return get("cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondHorseArmor() {
            return get("diamond_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenHorseArmor() {
            return get("golden_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayCarpet() {
            return get("gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayTerracotta() {
            return get("gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenCarpet() {
            return get("green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenTerracotta() {
            return get("green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hayBlock() {
            return get("hay_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> horseSpawnEgg() {
            return get("horse_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironHorseArmor() {
            return get("iron_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lead() {
            return get("lead");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueCarpet() {
            return get("light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueTerracotta() {
            return get("light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayCarpet() {
            return get("light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayTerracotta() {
            return get("light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeCarpet() {
            return get("lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeTerracotta() {
            return get("lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaCarpet() {
            return get("magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaTerracotta() {
            return get("magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> nameTag() {
            return get("name_tag");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeCarpet() {
            return get("orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeTerracotta() {
            return get("orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkCarpet() {
            return get("pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkTerracotta() {
            return get("pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleCarpet() {
            return get("purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleTerracotta() {
            return get("purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redCarpet() {
            return get("red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redTerracotta() {
            return get("red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> terracotta() {
            return get("terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteCarpet() {
            return get("white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteTerracotta() {
            return get("white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowCarpet() {
            return get("yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowTerracotta() {
            return get("yellow_terracotta");
        }

    }

    static class EntitiesImpl extends Minecraft150PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> horse() {
            return get("horse");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> leashKnot() {
            return get("leash_knot");
        }

    }

    static class SoundsImpl extends Minecraft146PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyAmbient() {
            return get("entity.donkey.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyAngry() {
            return get("entity.donkey.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyDeath() {
            return get("entity.donkey.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyHurt() {
            return get("entity.donkey.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseAmbient() {
            return get("entity.horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseAngry() {
            return get("entity.horse.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseArmor() {
            return get("entity.horse.armor");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseBreathe() {
            return get("entity.horse.breathe");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseDeath() {
            return get("entity.horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseGallop() {
            return get("entity.horse.gallop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseHurt() {
            return get("entity.horse.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseJump() {
            return get("entity.horse.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseLand() {
            return get("entity.horse.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseSaddle() {
            return get("entity.horse.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseStep() {
            return get("entity.horse.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseStepWood() {
            return get("entity.horse.step_wood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbient() {
            return get("entity.skeleton_horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseDeath() {
            return get("entity.skeleton_horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseHurt() {
            return get("entity.skeleton_horse.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerAmbient() {
            return get("entity.villager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerDeath() {
            return get("entity.villager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerHurt() {
            return get("entity.villager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerNo() {
            return get("entity.villager.no");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerTrade() {
            return get("entity.villager.trade");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerYes() {
            return get("entity.villager.yes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient() {
            return get("entity.zombie_horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath() {
            return get("entity.zombie_horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt() {
            return get("entity.zombie_horse.hurt");
        }

    }

    static class LootsImpl extends Minecraft150PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackCarpet() {
            return get("blocks/black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackTerracotta() {
            return get("blocks/black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueCarpet() {
            return get("blocks/blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueTerracotta() {
            return get("blocks/blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownCarpet() {
            return get("blocks/brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownTerracotta() {
            return get("blocks/brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCoalBlock() {
            return get("blocks/coal_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanCarpet() {
            return get("blocks/cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanTerracotta() {
            return get("blocks/cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayCarpet() {
            return get("blocks/gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayTerracotta() {
            return get("blocks/gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenCarpet() {
            return get("blocks/green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenTerracotta() {
            return get("blocks/green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHayBlock() {
            return get("blocks/hay_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet() {
            return get("blocks/light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta() {
            return get("blocks/light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet() {
            return get("blocks/light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta() {
            return get("blocks/light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeCarpet() {
            return get("blocks/lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeTerracotta() {
            return get("blocks/lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaCarpet() {
            return get("blocks/magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta() {
            return get("blocks/magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeCarpet() {
            return get("blocks/orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta() {
            return get("blocks/orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkCarpet() {
            return get("blocks/pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkTerracotta() {
            return get("blocks/pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleCarpet() {
            return get("blocks/purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta() {
            return get("blocks/purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedCarpet() {
            return get("blocks/red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedTerracotta() {
            return get("blocks/red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTerracotta() {
            return get("blocks/terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteCarpet() {
            return get("blocks/white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta() {
            return get("blocks/white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowCarpet() {
            return get("blocks/yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowTerracotta() {
            return get("blocks/yellow_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsNetherBridge() {
            return get("chests/nether_bridge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesHorse() {
            return get("entities/horse");
        }

    }

    static class CommandsImpl extends Minecraft150PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> playsound() {
            return get("playsound");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> spreadplayers() {
            return get("spreadplayers");
        }

    }

    static class ImagesImpl extends Minecraft150PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAnvilBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockAnvilTopDamaged0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockAnvilTopDamaged1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockAnvilTopDamaged2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBeacon() {
            return get("textures/block/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> blockBedFeetEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedFeetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedFeetTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedHeadEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedHeadSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedHeadTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedrock() {
            return get("textures/block/bedrock.png");
        }

        @Override
        public @Nullable Resource<Image> blockBookshelf() {
            return get("textures/block/bookshelf.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrewingStand() {
            return get("textures/block/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrewingStandBase() {
            return get("textures/block/brewing_stand_base.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCactusBottom() {
            return get("textures/block/cactus_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCactusSide() {
            return get("textures/block/cactus_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCactusTop() {
            return get("textures/block/cactus_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCakeBottom() {
            return get("textures/block/cake_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCakeInner() {
            return get("textures/block/cake_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blockCakeSide() {
            return get("textures/block/cake_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCakeTop() {
            return get("textures/block/cake_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCauldronBottom() {
            return get("textures/block/cauldron_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCauldronInner() {
            return get("textures/block/cauldron_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blockCauldronSide() {
            return get("textures/block/cauldron_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCauldronTop() {
            return get("textures/block/cauldron_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockClay() {
            return get("textures/block/clay.png");
        }

        @Override
        public @Nullable Resource<Image> blockCoalBlock() {
            return get("textures/block/coal_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockCoalOre() {
            return get("textures/block/coal_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockCobblestone() {
            return get("textures/block/cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> blockCobblestoneMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCommandBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockComparatorOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockComparatorOn() {
            return get("textures/block/comparator_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockCraftingTableFront() {
            return get("textures/block/crafting_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockCraftingTableSide() {
            return get("textures/block/crafting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCraftingTableTop() {
            return get("textures/block/crafting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDaylightDetectorSide() {
            return get("textures/block/daylight_detector_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockDaylightDetectorTop() {
            return get("textures/block/daylight_detector_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadbush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage0() {
            return get("textures/block/destroy_stage_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage1() {
            return get("textures/block/destroy_stage_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage2() {
            return get("textures/block/destroy_stage_2.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage3() {
            return get("textures/block/destroy_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage4() {
            return get("textures/block/destroy_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage5() {
            return get("textures/block/destroy_stage_5.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage6() {
            return get("textures/block/destroy_stage_6.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage7() {
            return get("textures/block/destroy_stage_7.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage8() {
            return get("textures/block/destroy_stage_8.png");
        }

        @Override
        public @Nullable Resource<Image> blockDestroyStage9() {
            return get("textures/block/destroy_stage_9.png");
        }

        @Override
        public @Nullable Resource<Image> blockDiamondBlock() {
            return get("textures/block/diamond_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDiamondOre() {
            return get("textures/block/diamond_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDirt() {
            return get("textures/block/dirt.png");
        }

        @Override
        public @Nullable Resource<Image> blockDispenserFrontHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDispenserFrontVertical() {
            return get("textures/block/dispenser_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> blockDoorIronLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorIronUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorWoodLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorWoodUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDragonEgg() {
            return get("textures/block/dragon_egg.png");
        }

        @Override
        public @Nullable Resource<Image> blockDropperFrontHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDropperFrontVertical() {
            return get("textures/block/dropper_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> blockEmeraldBlock() {
            return get("textures/block/emerald_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockEmeraldOre() {
            return get("textures/block/emerald_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockEnchantingTableBottom() {
            return get("textures/block/enchanting_table_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockEnchantingTableSide() {
            return get("textures/block/enchanting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockEnchantingTableTop() {
            return get("textures/block/enchanting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndStone() {
            return get("textures/block/end_stone.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndframeEye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockEndframeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockEndframeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFarmlandDry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFarmlandWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFern() {
            return get("textures/block/fern.png");
        }

        @Override
        public @Nullable Resource<Image> blockFireLayer0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFireLayer1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerPot() {
            return get("textures/block/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> blockFlowerRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFurnaceFrontOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFurnaceFrontOn() {
            return get("textures/block/furnace_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockFurnaceSide() {
            return get("textures/block/furnace_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockFurnaceTop() {
            return get("textures/block/furnace_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGlass() {
            return get("textures/block/glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTop() {
            return get("textures/block/glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGlowstone() {
            return get("textures/block/glowstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockGoldBlock() {
            return get("textures/block/gold_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockGoldOre() {
            return get("textures/block/gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrassSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrassSideOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrassSideSnowed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGravel() {
            return get("textures/block/gravel.png");
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHardenedClayStainedYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockHayBlockSide() {
            return get("textures/block/hay_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockHayBlockTop() {
            return get("textures/block/hay_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockHopperInside() {
            return get("textures/block/hopper_inside.png");
        }

        @Override
        public @Nullable Resource<Image> blockHopperOutside() {
            return get("textures/block/hopper_outside.png");
        }

        @Override
        public @Nullable Resource<Image> blockHopperTop() {
            return get("textures/block/hopper_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockIce() {
            return get("textures/block/ice.png");
        }

        @Override
        public @Nullable Resource<Image> blockIronBars() {
            return get("textures/block/iron_bars.png");
        }

        @Override
        public @Nullable Resource<Image> blockIronBlock() {
            return get("textures/block/iron_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockIronOre() {
            return get("textures/block/iron_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockItemframeBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockJukeboxSide() {
            return get("textures/block/jukebox_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockJukeboxTop() {
            return get("textures/block/jukebox_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLadder() {
            return get("textures/block/ladder.png");
        }

        @Override
        public @Nullable Resource<Image> blockLapisBlock() {
            return get("textures/block/lapis_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockLapisOre() {
            return get("textures/block/lapis_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockLavaFlow() {
            return get("textures/block/lava_flow.png");
        }

        @Override
        public @Nullable Resource<Image> blockLavaStill() {
            return get("textures/block/lava_still.png");
        }

        @Override
        public @Nullable Resource<Image> blockLeavesBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesBirchOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesJungleOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesOakOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesSpruceOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLever() {
            return get("textures/block/lever.png");
        }

        @Override
        public @Nullable Resource<Image> blockLogBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogBirchTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogJungleTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogOakTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogSpruceTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMelonSide() {
            return get("textures/block/melon_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockMelonStemConnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMelonStemDisconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMelonTop() {
            return get("textures/block/melon_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMobSpawner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMushroomBlockInside() {
            return get("textures/block/mushroom_block_inside.png");
        }

        @Override
        public @Nullable Resource<Image> blockMushroomBlockSkinBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMushroomBlockSkinRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMushroomBlockSkinStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMushroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMushroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMyceliumSide() {
            return get("textures/block/mycelium_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockMyceliumTop() {
            return get("textures/block/mycelium_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockNetherrack() {
            return get("textures/block/netherrack.png");
        }

        @Override
        public @Nullable Resource<Image> blockNoteblock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockObsidian() {
            return get("textures/block/obsidian.png");
        }

        @Override
        public @Nullable Resource<Image> blockPistonBottom() {
            return get("textures/block/piston_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockPistonInner() {
            return get("textures/block/piston_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blockPistonSide() {
            return get("textures/block/piston_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPistonTopNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPistonTopSticky() {
            return get("textures/block/piston_top_sticky.png");
        }

        @Override
        public @Nullable Resource<Image> blockPlanksBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPlanksJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPlanksOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPlanksSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPortal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinFaceOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinFaceOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinSide() {
            return get("textures/block/pumpkin_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinStemConnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinStemDisconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinTop() {
            return get("textures/block/pumpkin_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockBottom() {
            return get("textures/block/quartz_block_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockChiseledTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockLines() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockLinesTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockSide() {
            return get("textures/block/quartz_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBlockTop() {
            return get("textures/block/quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzOre() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailActivator() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailActivatorPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailDetector() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailDetectorPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailGolden() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailGoldenPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRailNormalTurned() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneBlock() {
            return get("textures/block/redstone_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustCross() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustCrossOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustLine() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustLineOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneLampOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneLampOn() {
            return get("textures/block/redstone_lamp_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneOre() {
            return get("textures/block/redstone_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneTorchOff() {
            return get("textures/block/redstone_torch_off.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneTorchOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRepeaterOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRepeaterOn() {
            return get("textures/block/repeater_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockSand() {
            return get("textures/block/sand.png");
        }

        @Override
        public @Nullable Resource<Image> blockSandstoneBottom() {
            return get("textures/block/sandstone_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSandstoneCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSandstoneTop() {
            return get("textures/block/sandstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSaplingBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSaplingJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSaplingOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSaplingSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSnow() {
            return get("textures/block/snow.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulSand() {
            return get("textures/block/soul_sand.png");
        }

        @Override
        public @Nullable Resource<Image> blockSponge() {
            return get("textures/block/sponge.png");
        }

        @Override
        public @Nullable Resource<Image> blockStone() {
            return get("textures/block/stone.png");
        }

        @Override
        public @Nullable Resource<Image> blockStoneSlabSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStonebrickCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStonebrickCracked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStonebrickMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTallgrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTntBottom() {
            return get("textures/block/tnt_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockTntSide() {
            return get("textures/block/tnt_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockTntTop() {
            return get("textures/block/tnt_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorchOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTripWire() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTripWireSource() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockVine() {
            return get("textures/block/vine.png");
        }

        @Override
        public @Nullable Resource<Image> blockWaterFlow() {
            return get("textures/block/water_flow.png");
        }

        @Override
        public @Nullable Resource<Image> blockWaterStill() {
            return get("textures/block/water_still.png");
        }

        @Override
        public @Nullable Resource<Image> blockWaterlily() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWeb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWoolColoredYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> colormapFoliage() {
            return get("textures/colormap/foliage.png");
        }

        @Override
        public @Nullable Resource<Image> colormapGrass() {
            return get("textures/colormap/grass.png");
        }

        @Override
        public @Nullable Resource<Image> entityArrow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBat() {
            return get("textures/entity/bat.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeaconBeam() {
            return get("textures/entity/beacon_beam.png");
        }

        @Override
        public @Nullable Resource<Image> entityBlaze() {
            return get("textures/entity/blaze.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatBlack() {
            return get("textures/entity/cat/black.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatOcelot() {
            return get("textures/entity/cat/ocelot.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatRed() {
            return get("textures/entity/cat/red.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatSiamese() {
            return get("textures/entity/cat/siamese.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestChristmas() {
            return get("textures/entity/chest/christmas.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestChristmasDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestEnder() {
            return get("textures/entity/chest/ender.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestNormal() {
            return get("textures/entity/chest/normal.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestNormalDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestTrapped() {
            return get("textures/entity/chest/trapped.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestTrappedDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChicken() {
            return get("textures/entity/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> entityCowCow() {
            return get("textures/entity/cow/cow.png");
        }

        @Override
        public @Nullable Resource<Image> entityCowMooshroom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCreeperCreeper() {
            return get("textures/entity/creeper/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> entityCreeperCreeperArmor() {
            return get("textures/entity/creeper/creeper_armor.png");
        }

        @Override
        public @Nullable Resource<Image> entityEnchantingTableBook() {
            return get("textures/entity/enchanting_table_book.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndPortal() {
            return get("textures/entity/end_portal.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndercrystalEndercrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEndercrystalEndercrystalBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEnderdragonDragon() {
            return get("textures/entity/enderdragon/dragon.png");
        }

        @Override
        public @Nullable Resource<Image> entityEnderdragonDragonExploding() {
            return get("textures/entity/enderdragon/dragon_exploding.png");
        }

        @Override
        public @Nullable Resource<Image> entityEnderdragonDragonEyes() {
            return get("textures/entity/enderdragon/dragon_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndermanEnderman() {
            return get("textures/entity/enderman/enderman.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndermanEndermanEyes() {
            return get("textures/entity/enderman/enderman_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> entityExperienceOrb() {
            return get("textures/entity/experience_orb.png");
        }

        @Override
        public @Nullable Resource<Image> entityExplosion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGhastGhast() {
            return get("textures/entity/ghast/ghast.png");
        }

        @Override
        public @Nullable Resource<Image> entityGhastGhastShooting() {
            return get("textures/entity/ghast/ghast_shooting.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseArmorHorseArmorDiamond() {
            return get("textures/entity/horse/armor/horse_armor_diamond.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseArmorHorseArmorGold() {
            return get("textures/entity/horse/armor/horse_armor_gold.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseArmorHorseArmorIron() {
            return get("textures/entity/horse/armor/horse_armor_iron.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseDonkey() {
            return get("textures/entity/horse/donkey.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseBlack() {
            return get("textures/entity/horse/horse_black.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseBrown() {
            return get("textures/entity/horse/horse_brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseChestnut() {
            return get("textures/entity/horse/horse_chestnut.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseCreamy() {
            return get("textures/entity/horse/horse_creamy.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseDarkbrown() {
            return get("textures/entity/horse/horse_darkbrown.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseGray() {
            return get("textures/entity/horse/horse_gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsBlackdots() {
            return get("textures/entity/horse/horse_markings_blackdots.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhite() {
            return get("textures/entity/horse/horse_markings_white.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhitedots() {
            return get("textures/entity/horse/horse_markings_whitedots.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhitefield() {
            return get("textures/entity/horse/horse_markings_whitefield.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseSkeleton() {
            return get("textures/entity/horse/horse_skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseWhite() {
            return get("textures/entity/horse/horse_white.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseZombie() {
            return get("textures/entity/horse/horse_zombie.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseMule() {
            return get("textures/entity/horse/mule.png");
        }

        @Override
        public @Nullable Resource<Image> entityIronGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLeadKnot() {
            return get("textures/entity/lead_knot.png");
        }

        @Override
        public @Nullable Resource<Image> entityMinecart() {
            return get("textures/entity/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> entityPigPig() {
            return get("textures/entity/pig/pig.png");
        }

        @Override
        public @Nullable Resource<Image> entityPigPigSaddle() {
            return get("textures/entity/pig/pig_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheep() {
            return get("textures/entity/sheep/sheep.png");
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheepFur() {
            return get("textures/entity/sheep/sheep_fur.png");
        }

        @Override
        public @Nullable Resource<Image> entitySign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySilverfish() {
            return get("textures/entity/silverfish.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonSkeleton() {
            return get("textures/entity/skeleton/skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonWitherSkeleton() {
            return get("textures/entity/skeleton/wither_skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> entitySlimeMagmacube() {
            return get("textures/entity/slime/magmacube.png");
        }

        @Override
        public @Nullable Resource<Image> entitySlimeSlime() {
            return get("textures/entity/slime/slime.png");
        }

        @Override
        public @Nullable Resource<Image> entitySnowman() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySpiderCaveSpider() {
            return get("textures/entity/spider/cave_spider.png");
        }

        @Override
        public @Nullable Resource<Image> entitySpiderSpider() {
            return get("textures/entity/spider/spider.png");
        }

        @Override
        public @Nullable Resource<Image> entitySpiderEyes() {
            return get("textures/entity/spider_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> entitySquid() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySteve() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerButcher() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerFarmer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerLibrarian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerPriest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerSmith() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerVillager() {
            return get("textures/entity/villager/villager.png");
        }

        @Override
        public @Nullable Resource<Image> entityWitch() {
            return get("textures/entity/witch.png");
        }

        @Override
        public @Nullable Resource<Image> entityWitherWither() {
            return get("textures/entity/wither/wither.png");
        }

        @Override
        public @Nullable Resource<Image> entityWitherWitherArmor() {
            return get("textures/entity/wither/wither_armor.png");
        }

        @Override
        public @Nullable Resource<Image> entityWitherWitherInvulnerable() {
            return get("textures/entity/wither/wither_invulnerable.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolf() {
            return get("textures/entity/wolf/wolf.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAngry() {
            return get("textures/entity/wolf/wolf_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfCollar() {
            return get("textures/entity/wolf/wolf_collar.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfTame() {
            return get("textures/entity/wolf/wolf_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieZombie() {
            return get("textures/entity/zombie/zombie.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieZombieVillager() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombiePigman() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentEndSky() {
            return get("textures/environment/end_sky.png");
        }

        @Override
        public @Nullable Resource<Image> fontAscii() {
            return get("textures/font/ascii.png");
        }

        @Override
        public @Nullable Resource<Image> fontAsciiSga() {
            return get("textures/font/ascii_sga.png");
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage09() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage0f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage16() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage17() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage18() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage19() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage1f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage20() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage21() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage22() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage23() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage24() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage25() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage26() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage27() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage28() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage29() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage2f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage30() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage31() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage32() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage33() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage34() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage35() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage36() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage37() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage38() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage39() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage3f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage40() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage41() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage42() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage43() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage44() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage45() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage46() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage47() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage48() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage49() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage4f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage50() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage51() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage52() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage53() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage54() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage55() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage56() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage57() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage58() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage59() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage5f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage60() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage61() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage62() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage63() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage64() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage65() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage66() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage67() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage68() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage69() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage6f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage70() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage71() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage72() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage73() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage74() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage75() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage76() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage77() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage78() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage79() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage7f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage80() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage81() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage82() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage83() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage84() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage85() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage86() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage87() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage88() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage89() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage8f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage90() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage91() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage92() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage93() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage94() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage95() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage96() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage97() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage98() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage99() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePage9f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageA9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageAf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageB9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageBf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageC9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageCf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageD7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageF9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontUnicodePageFf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiAchievementAchievementBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiAchievementAchievementIcons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiContainerAnvil() {
            return get("textures/gui/container/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerBeacon() {
            return get("textures/gui/container/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerBrewingStand() {
            return get("textures/gui/container/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCraftingTable() {
            return get("textures/gui/container/crafting_table.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory() {
            return get("textures/gui/container/creative_inventory/tab_inventory.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch() {
            return get("textures/gui/container/creative_inventory/tab_item_search.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCreativeInventoryTabItems() {
            return get("textures/gui/container/creative_inventory/tab_items.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCreativeInventoryTabs() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiContainerDispenser() {
            return get("textures/gui/container/dispenser.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerEnchantingTable() {
            return get("textures/gui/container/enchanting_table.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerFurnace() {
            return get("textures/gui/container/furnace.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerGeneric54() {
            return get("textures/gui/container/generic_54.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerHopper() {
            return get("textures/gui/container/hopper.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerHorse() {
            return get("textures/gui/container/horse.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerInventory() {
            return get("textures/gui/container/inventory.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerStatsIcons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiContainerVillager() {
            return get("textures/gui/container/villager.png");
        }

        @Override
        public @Nullable Resource<Image> guiDemoBackground() {
            return get("textures/gui/demo_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiOptionsBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama0() {
            return get("textures/gui/title/background/panorama_0.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama1() {
            return get("textures/gui/title/background/panorama_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama2() {
            return get("textures/gui/title/background/panorama_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama3() {
            return get("textures/gui/title/background/panorama_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama4() {
            return get("textures/gui/title/background/panorama_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanorama5() {
            return get("textures/gui/title/background/panorama_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleMinecraft() {
            return get("textures/gui/title/minecraft.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleMojang() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiWidgets() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemApple() {
            return get("textures/item/apple.png");
        }

        @Override
        public @Nullable Resource<Image> itemAppleGolden() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemArrow() {
            return get("textures/item/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> itemBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBeefCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBeefRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlazePowder() {
            return get("textures/item/blaze_powder.png");
        }

        @Override
        public @Nullable Resource<Image> itemBlazeRod() {
            return get("textures/item/blaze_rod.png");
        }

        @Override
        public @Nullable Resource<Image> itemBone() {
            return get("textures/item/bone.png");
        }

        @Override
        public @Nullable Resource<Image> itemBookEnchanted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBookNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBookWritable() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBookWritten() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBowPulling0() {
            return get("textures/item/bow_pulling_0.png");
        }

        @Override
        public @Nullable Resource<Image> itemBowPulling1() {
            return get("textures/item/bow_pulling_1.png");
        }

        @Override
        public @Nullable Resource<Image> itemBowPulling2() {
            return get("textures/item/bow_pulling_2.png");
        }

        @Override
        public @Nullable Resource<Image> itemBowStandby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBowl() {
            return get("textures/item/bowl.png");
        }

        @Override
        public @Nullable Resource<Image> itemBread() {
            return get("textures/item/bread.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrewingStand() {
            return get("textures/item/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrick() {
            return get("textures/item/brick.png");
        }

        @Override
        public @Nullable Resource<Image> itemBucketEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBucketLava() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBucketMilk() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBucketWater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCake() {
            return get("textures/item/cake.png");
        }

        @Override
        public @Nullable Resource<Image> itemCarrot() {
            return get("textures/item/carrot.png");
        }

        @Override
        public @Nullable Resource<Image> itemCarrotGolden() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCarrotOnAStick() {
            return get("textures/item/carrot_on_a_stick.png");
        }

        @Override
        public @Nullable Resource<Image> itemCauldron() {
            return get("textures/item/cauldron.png");
        }

        @Override
        public @Nullable Resource<Image> itemChainmailBoots() {
            return get("textures/item/chainmail_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemChainmailChestplate() {
            return get("textures/item/chainmail_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemChainmailHelmet() {
            return get("textures/item/chainmail_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemChainmailLeggings() {
            return get("textures/item/chainmail_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemCharcoal() {
            return get("textures/item/charcoal.png");
        }

        @Override
        public @Nullable Resource<Image> itemChickenCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemChickenRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemClayBall() {
            return get("textures/item/clay_ball.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCoal() {
            return get("textures/item/coal.png");
        }

        @Override
        public @Nullable Resource<Image> itemComparator() {
            return get("textures/item/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCookie() {
            return get("textures/item/cookie.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamond() {
            return get("textures/item/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondAxe() {
            return get("textures/item/diamond_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondBoots() {
            return get("textures/item/diamond_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondChestplate() {
            return get("textures/item/diamond_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondHelmet() {
            return get("textures/item/diamond_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondHoe() {
            return get("textures/item/diamond_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondHorseArmor() {
            return get("textures/item/diamond_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondLeggings() {
            return get("textures/item/diamond_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondPickaxe() {
            return get("textures/item/diamond_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondShovel() {
            return get("textures/item/diamond_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiamondSword() {
            return get("textures/item/diamond_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemDoorIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDoorWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDyePowderYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEgg() {
            return get("textures/item/egg.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmerald() {
            return get("textures/item/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptyArmorSlotBoots() {
            return get("textures/item/empty_armor_slot_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptyArmorSlotChestplate() {
            return get("textures/item/empty_armor_slot_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptyArmorSlotHelmet() {
            return get("textures/item/empty_armor_slot_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptyArmorSlotLeggings() {
            return get("textures/item/empty_armor_slot_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemEnderEye() {
            return get("textures/item/ender_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemEnderPearl() {
            return get("textures/item/ender_pearl.png");
        }

        @Override
        public @Nullable Resource<Image> itemExperienceBottle() {
            return get("textures/item/experience_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemFeather() {
            return get("textures/item/feather.png");
        }

        @Override
        public @Nullable Resource<Image> itemFireball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFireworks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFireworksCharge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFireworksChargeOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishingRodCast() {
            return get("textures/item/fishing_rod_cast.png");
        }

        @Override
        public @Nullable Resource<Image> itemFishingRodUncast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFlint() {
            return get("textures/item/flint.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlintAndSteel() {
            return get("textures/item/flint_and_steel.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlowerPot() {
            return get("textures/item/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> itemGhastTear() {
            return get("textures/item/ghast_tear.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlowstoneDust() {
            return get("textures/item/glowstone_dust.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldIngot() {
            return get("textures/item/gold_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldNugget() {
            return get("textures/item/gold_nugget.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGunpowder() {
            return get("textures/item/gunpowder.png");
        }

        @Override
        public @Nullable Resource<Image> itemHopper() {
            return get("textures/item/hopper.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronAxe() {
            return get("textures/item/iron_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronBoots() {
            return get("textures/item/iron_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronChestplate() {
            return get("textures/item/iron_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronHelmet() {
            return get("textures/item/iron_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronHoe() {
            return get("textures/item/iron_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronHorseArmor() {
            return get("textures/item/iron_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronIngot() {
            return get("textures/item/iron_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronLeggings() {
            return get("textures/item/iron_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronPickaxe() {
            return get("textures/item/iron_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronShovel() {
            return get("textures/item/iron_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronSword() {
            return get("textures/item/iron_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemItemFrame() {
            return get("textures/item/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> itemLead() {
            return get("textures/item/lead.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeather() {
            return get("textures/item/leather.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherBoots() {
            return get("textures/item/leather_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherBootsOverlay() {
            return get("textures/item/leather_boots_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherChestplate() {
            return get("textures/item/leather_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherChestplateOverlay() {
            return get("textures/item/leather_chestplate_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherHelmet() {
            return get("textures/item/leather_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherHelmetOverlay() {
            return get("textures/item/leather_helmet_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherLeggings() {
            return get("textures/item/leather_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherLeggingsOverlay() {
            return get("textures/item/leather_leggings_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemMagmaCream() {
            return get("textures/item/magma_cream.png");
        }

        @Override
        public @Nullable Resource<Image> itemMapEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMapFilled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMelonSpeckled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartFurnace() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartTnt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMushroomStew() {
            return get("textures/item/mushroom_stew.png");
        }

        @Override
        public @Nullable Resource<Image> itemNameTag() {
            return get("textures/item/name_tag.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetherStar() {
            return get("textures/item/nether_star.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetherWart() {
            return get("textures/item/nether_wart.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetherbrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPainting() {
            return get("textures/item/painting.png");
        }

        @Override
        public @Nullable Resource<Image> itemPaper() {
            return get("textures/item/paper.png");
        }

        @Override
        public @Nullable Resource<Image> itemPorkchopCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPorkchopRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotato() {
            return get("textures/item/potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemPotatoBaked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotatoPoisonous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotionBottleDrinkable() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotionBottleEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotionBottleSplash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotionOverlay() {
            return get("textures/item/potion_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemPumpkinPie() {
            return get("textures/item/pumpkin_pie.png");
        }

        @Override
        public @Nullable Resource<Image> itemQuartz() {
            return get("textures/item/quartz.png");
        }

        @Override
        public @Nullable Resource<Image> itemQuiver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecord11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecord13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordBlocks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordCat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordChirp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordFar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordMall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordMellohi() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordStal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordStrad() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordWait() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRecordWard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedstoneDust() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRepeater() {
            return get("textures/item/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> itemRottenFlesh() {
            return get("textures/item/rotten_flesh.png");
        }

        @Override
        public @Nullable Resource<Image> itemRuby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSaddle() {
            return get("textures/item/saddle.png");
        }

        @Override
        public @Nullable Resource<Image> itemSeedsMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSeedsPumpkin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSeedsWheat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemShears() {
            return get("textures/item/shears.png");
        }

        @Override
        public @Nullable Resource<Image> itemSkullCreeper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkullSkeleton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkullSteve() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkullWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkullZombie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSlimeball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSnowball() {
            return get("textures/item/snowball.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpawnEgg() {
            return get("textures/item/spawn_egg.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpawnEggOverlay() {
            return get("textures/item/spawn_egg_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpiderEye() {
            return get("textures/item/spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpiderEyeFermented() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemStick() {
            return get("textures/item/stick.png");
        }

        @Override
        public @Nullable Resource<Image> itemStoneAxe() {
            return get("textures/item/stone_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemStoneHoe() {
            return get("textures/item/stone_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemStonePickaxe() {
            return get("textures/item/stone_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemStoneShovel() {
            return get("textures/item/stone_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemStoneSword() {
            return get("textures/item/stone_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemString() {
            return get("textures/item/string.png");
        }

        @Override
        public @Nullable Resource<Image> itemSugar() {
            return get("textures/item/sugar.png");
        }

        @Override
        public @Nullable Resource<Image> itemWheat() {
            return get("textures/item/wheat.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapMapBackground() {
            return get("textures/map/map_background.png");
        }

        @Override
        public @Nullable Resource<Image> mapMapIcons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscEnchantedItemGlint() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscUnderwater() {
            return get("textures/misc/underwater.png");
        }

        @Override
        public @Nullable Resource<Image> miscUnknownPack() {
            return get("textures/misc/unknown_pack.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorChainmailLayer1() {
            return get("textures/models/armor/chainmail_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorChainmailLayer2() {
            return get("textures/models/armor/chainmail_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorDiamondLayer1() {
            return get("textures/models/armor/diamond_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorDiamondLayer2() {
            return get("textures/models/armor/diamond_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorGoldLayer1() {
            return get("textures/models/armor/gold_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorGoldLayer2() {
            return get("textures/models/armor/gold_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorIronLayer1() {
            return get("textures/models/armor/iron_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorIronLayer2() {
            return get("textures/models/armor/iron_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorLeatherLayer1() {
            return get("textures/models/armor/leather_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorLeatherLayer1Overlay() {
            return get("textures/models/armor/leather_layer_1_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorLeatherLayer2() {
            return get("textures/models/armor/leather_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorLeatherLayer2Overlay() {
            return get("textures/models/armor/leather_layer_2_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPaintingsKristofferZetterstrand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFootprint() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleParticles() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft150PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBlackCarpet() {
            return get("models/block/black_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackTerracotta() {
            return get("models/block/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCarpet() {
            return get("models/block/blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueTerracotta() {
            return get("models/block/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCarpet() {
            return get("models/block/brown_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownTerracotta() {
            return get("models/block/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockCoalBlock() {
            return get("models/block/coal_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCarpet() {
            return get("models/block/cyan_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanTerracotta() {
            return get("models/block/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCarpet() {
            return get("models/block/gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayTerracotta() {
            return get("models/block/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCarpet() {
            return get("models/block/green_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenTerracotta() {
            return get("models/block/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockHayBlock() {
            return get("models/block/hay_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCarpet() {
            return get("models/block/light_blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueTerracotta() {
            return get("models/block/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCarpet() {
            return get("models/block/light_gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayTerracotta() {
            return get("models/block/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCarpet() {
            return get("models/block/lime_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeTerracotta() {
            return get("models/block/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCarpet() {
            return get("models/block/magenta_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaTerracotta() {
            return get("models/block/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCarpet() {
            return get("models/block/orange_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeTerracotta() {
            return get("models/block/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCarpet() {
            return get("models/block/pink_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkTerracotta() {
            return get("models/block/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCarpet() {
            return get("models/block/purple_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleTerracotta() {
            return get("models/block/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCarpet() {
            return get("models/block/red_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedTerracotta() {
            return get("models/block/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockTerracotta() {
            return get("models/block/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCarpet() {
            return get("models/block/white_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteTerracotta() {
            return get("models/block/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCarpet() {
            return get("models/block/yellow_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowTerracotta() {
            return get("models/block/yellow_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackCarpet() {
            return get("models/item/black_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackTerracotta() {
            return get("models/item/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueCarpet() {
            return get("models/item/blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueTerracotta() {
            return get("models/item/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownCarpet() {
            return get("models/item/brown_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownTerracotta() {
            return get("models/item/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemCoalBlock() {
            return get("models/item/coal_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanCarpet() {
            return get("models/item/cyan_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanTerracotta() {
            return get("models/item/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHorseArmor() {
            return get("models/item/diamond_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHorseArmor() {
            return get("models/item/golden_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayCarpet() {
            return get("models/item/gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayTerracotta() {
            return get("models/item/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenCarpet() {
            return get("models/item/green_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenTerracotta() {
            return get("models/item/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemHayBlock() {
            return get("models/item/hay_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemHorseSpawnEgg() {
            return get("models/item/horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHorseArmor() {
            return get("models/item/iron_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> itemLead() {
            return get("models/item/lead.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueCarpet() {
            return get("models/item/light_blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueTerracotta() {
            return get("models/item/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayCarpet() {
            return get("models/item/light_gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayTerracotta() {
            return get("models/item/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeCarpet() {
            return get("models/item/lime_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeTerracotta() {
            return get("models/item/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaCarpet() {
            return get("models/item/magenta_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaTerracotta() {
            return get("models/item/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemNameTag() {
            return get("models/item/name_tag.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeCarpet() {
            return get("models/item/orange_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeTerracotta() {
            return get("models/item/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkCarpet() {
            return get("models/item/pink_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkTerracotta() {
            return get("models/item/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleCarpet() {
            return get("models/item/purple_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleTerracotta() {
            return get("models/item/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedCarpet() {
            return get("models/item/red_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedTerracotta() {
            return get("models/item/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemTerracotta() {
            return get("models/item/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteCarpet() {
            return get("models/item/white_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteTerracotta() {
            return get("models/item/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowCarpet() {
            return get("models/item/yellow_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowTerracotta() {
            return get("models/item/yellow_terracotta.json");
        }

    }

    static class LanguagesImpl extends Minecraft150PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> faIr() {
            return get("lang/fa_ir.json");
        }

        @Override
        public @Nullable Resource<Language> filPh() {
            return get("lang/fil_ph.json");
        }

        @Override
        public @Nullable Resource<Language> hyAm() {
            return get("lang/hy_am.json");
        }

        @Override
        public @Nullable Resource<Language> laLa() {
            return get("lang/la_la.json");
        }

        @Override
        public @Nullable Resource<Language> lbLu() {
            return get("lang/lb_lu.json");
        }

        @Override
        public @Nullable Resource<Language> ocFr() {
            return get("lang/oc_fr.json");
        }

    }

}
