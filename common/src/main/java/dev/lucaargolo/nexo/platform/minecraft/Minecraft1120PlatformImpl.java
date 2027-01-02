package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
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

public final class Minecraft1120PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1120Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1110Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1110Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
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
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft1120PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.12";
    }

    @Override
    public int dataVersion() {
        return 1139;
    }

    @Override
    public int assetVersion() {
        return 3;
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
    public @NotNull ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1110Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1110PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new DecorationsImpl(this.nexo);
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
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft190Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft190Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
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
        result.put(Feature.Type.SOUND, buildMap(683, Minecraft1120PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(75, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(517, Minecraft1120PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(59, Minecraft1120PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(12, Minecraft1120PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "black_concrete", "black_concrete_powder", "black_glazed_terracotta", "blue_concrete", "blue_concrete_powder", "blue_glazed_terracotta", "brown_concrete", "brown_concrete_powder",
                "brown_glazed_terracotta", "cyan_concrete", "cyan_concrete_powder", "cyan_glazed_terracotta", "gray_concrete", "gray_concrete_powder", "gray_glazed_terracotta", "green_concrete",
                "green_concrete_powder", "green_glazed_terracotta", "light_blue_concrete", "light_blue_concrete_powder", "light_blue_glazed_terracotta", "light_gray_concrete", "light_gray_concrete_powder", "lime_concrete",
                "lime_concrete_powder", "lime_glazed_terracotta", "magenta_concrete", "magenta_concrete_powder", "magenta_glazed_terracotta", "orange_concrete", "orange_concrete_powder", "orange_glazed_terracotta",
                "pink_concrete", "pink_concrete_powder", "pink_glazed_terracotta", "purple_concrete", "purple_concrete_powder", "purple_glazed_terracotta", "red_concrete", "red_concrete_powder",
                "red_glazed_terracotta", "white_concrete", "white_concrete_powder", "white_glazed_terracotta", "yellow_concrete", "yellow_concrete_powder", "yellow_glazed_terracotta"
        );
        map.put("concrete", "white_concrete");
        map.put("concrete_powder", "white_concrete_powder");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyItemsMap(map);
        removeAll(map, "totem");
        putSame(map,
                "black_bed", "black_concrete", "black_concrete_powder", "black_glazed_terracotta", "blue_bed", "blue_concrete", "blue_concrete_powder", "blue_glazed_terracotta",
                "brown_bed", "brown_concrete", "brown_concrete_powder", "brown_glazed_terracotta", "cyan_bed", "cyan_concrete", "cyan_concrete_powder", "cyan_glazed_terracotta",
                "gray_bed", "gray_concrete", "gray_concrete_powder", "gray_glazed_terracotta", "green_bed", "green_concrete", "green_concrete_powder", "green_glazed_terracotta",
                "iron_nugget", "knowledge_book", "light_blue_bed", "light_blue_concrete", "light_blue_concrete_powder", "light_blue_glazed_terracotta", "light_gray_bed", "light_gray_concrete",
                "light_gray_concrete_powder", "light_gray_glazed_terracotta", "lime_bed", "lime_concrete", "lime_concrete_powder", "lime_glazed_terracotta", "magenta_bed", "magenta_concrete",
                "magenta_concrete_powder", "magenta_glazed_terracotta", "orange_bed", "orange_concrete", "orange_concrete_powder", "orange_glazed_terracotta", "pink_bed", "pink_concrete",
                "pink_concrete_powder", "pink_glazed_terracotta", "purple_bed", "purple_concrete", "purple_concrete_powder", "purple_glazed_terracotta", "red_concrete", "red_concrete_powder",
                "red_glazed_terracotta", "white_bed", "white_concrete", "white_concrete_powder", "white_glazed_terracotta", "yellow_bed", "yellow_concrete", "yellow_concrete_powder",
                "yellow_glazed_terracotta"
        );
        map.put("bed", "white_bed");
        map.put("concrete", "white_concrete");
        map.put("concrete_powder", "white_concrete_powder");
        map.put("silver_glazed_terracotta", "light_gray_glazed_terracotta");
    }

    static void applyItemCategoriesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyItemCategoriesMap(map);
        removeAll(map, "materials");
        putSame(map, "hotbar");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyEntitiesMap(map);
        putSame(map, "illusioner", "parrot");
        map.put("illusion_illager", "illusioner");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.end_portal.spawn", "block.end_portal_frame.fill", "block.note_block.bell", "block.note_block.chime", "block.note_block.flute", "block.note_block.guitar", "block.note_block.xylophone", "entity.boat.paddle_land",
                "entity.boat.paddle_water", "entity.ender_eye.death", "entity.fishing_bobber.retrieve", "entity.illusioner.ambient", "entity.illusioner.cast_spell", "entity.illusioner.death", "entity.illusioner.hurt", "entity.illusioner.mirror_move",
                "entity.illusioner.prepare_blindness", "entity.illusioner.prepare_mirror", "entity.parrot.ambient", "entity.parrot.death", "entity.parrot.eat", "entity.parrot.fly", "entity.parrot.hurt", "entity.parrot.imitate.blaze",
                "entity.parrot.imitate.creeper", "entity.parrot.imitate.elder_guardian", "entity.parrot.imitate.ender_dragon", "entity.parrot.imitate.endermite", "entity.parrot.imitate.evoker", "entity.parrot.imitate.ghast", "entity.parrot.imitate.husk", "entity.parrot.imitate.illusioner",
                "entity.parrot.imitate.magma_cube", "entity.parrot.imitate.shulker", "entity.parrot.imitate.silverfish", "entity.parrot.imitate.skeleton", "entity.parrot.imitate.slime", "entity.parrot.imitate.spider", "entity.parrot.imitate.stray", "entity.parrot.imitate.vex",
                "entity.parrot.imitate.vindicator", "entity.parrot.imitate.witch", "entity.parrot.imitate.wither", "entity.parrot.imitate.wither_skeleton", "entity.parrot.imitate.zombie", "entity.parrot.imitate.zombie_villager", "entity.parrot.step", "entity.player.hurt_drown",
                "entity.player.hurt_on_fire", "ui.toast.challenge_complete", "ui.toast.in", "ui.toast.out"
        );
        map.put("block.note.bell", "block.note_block.bell");
        map.put("block.note.chime", "block.note_block.chime");
        map.put("block.note.flute", "block.note_block.flute");
        map.put("block.note.guitar", "block.note_block.guitar");
        map.put("block.note.xylophone", "block.note_block.xylophone");
        map.put("entity.bobber.retrieve", "entity.fishing_bobber.retrieve");
        map.put("entity.endereye.death", "entity.ender_eye.death");
        map.put("entity.illusion_illager.ambient", "entity.illusioner.ambient");
        map.put("entity.illusion_illager.cast_spell", "entity.illusioner.cast_spell");
        map.put("entity.illusion_illager.death", "entity.illusioner.death");
        map.put("entity.illusion_illager.hurt", "entity.illusioner.hurt");
        map.put("entity.illusion_illager.mirror_move", "entity.illusioner.mirror_move");
        map.put("entity.illusion_illager.prepare_blindness", "entity.illusioner.prepare_blindness");
        map.put("entity.illusion_illager.prepare_mirror", "entity.illusioner.prepare_mirror");
        map.put("entity.parrot.imitate.enderdragon", "entity.parrot.imitate.ender_dragon");
        map.put("entity.parrot.imitate.enderman", "entity.enderman.ambient");
        map.put("entity.parrot.imitate.evocation_illager", "entity.parrot.imitate.evoker");
        map.put("entity.parrot.imitate.illusion_illager", "entity.parrot.imitate.illusioner");
        map.put("entity.parrot.imitate.magmacube", "entity.parrot.imitate.magma_cube");
        map.put("entity.parrot.imitate.polar_bear", "entity.polar_bear.ambient");
        map.put("entity.parrot.imitate.vindication_illager", "entity.parrot.imitate.vindicator");
        map.put("entity.parrot.imitate.wolf", "entity.wolf.ambient");
        map.put("entity.parrot.imitate.zombie_pigman", "entity.zombified_piglin.ambient");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/black_concrete", "blocks/black_concrete_powder", "blocks/black_glazed_terracotta", "blocks/blue_concrete", "blocks/blue_concrete_powder", "blocks/blue_glazed_terracotta", "blocks/brown_concrete", "blocks/brown_concrete_powder",
                "blocks/brown_glazed_terracotta", "blocks/cyan_concrete", "blocks/cyan_concrete_powder", "blocks/cyan_glazed_terracotta", "blocks/gray_concrete", "blocks/gray_concrete_powder", "blocks/gray_glazed_terracotta", "blocks/green_concrete",
                "blocks/green_concrete_powder", "blocks/green_glazed_terracotta", "blocks/light_blue_concrete", "blocks/light_blue_concrete_powder", "blocks/light_blue_glazed_terracotta", "blocks/light_gray_concrete", "blocks/light_gray_concrete_powder", "blocks/lime_concrete",
                "blocks/lime_concrete_powder", "blocks/lime_glazed_terracotta", "blocks/magenta_concrete", "blocks/magenta_concrete_powder", "blocks/magenta_glazed_terracotta", "blocks/orange_concrete", "blocks/orange_concrete_powder", "blocks/orange_glazed_terracotta",
                "blocks/pink_concrete", "blocks/pink_concrete_powder", "blocks/pink_glazed_terracotta", "blocks/purple_concrete", "blocks/purple_concrete_powder", "blocks/purple_glazed_terracotta", "blocks/red_concrete", "blocks/red_concrete_powder",
                "blocks/red_glazed_terracotta", "blocks/white_concrete", "blocks/white_concrete_powder", "blocks/white_glazed_terracotta", "blocks/yellow_concrete", "blocks/yellow_concrete_powder", "blocks/yellow_glazed_terracotta", "entities/parrot"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1102PlatformImpl.applyDecorationsMap(map);
        putSame(map, "end_gateway_return");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyCommandsMap(map);
        putSame(map, "advancement", "function", "recipe", "reload");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft191PlatformImpl.applyDataMap(map);
        map.put("generic.flying_speed", "generic/flying_speed");
    }

    static class BlocksImpl extends Minecraft1110PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcrete() {
            return get("black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcretePowder() {
            return get("black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta() {
            return get("black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcrete() {
            return get("blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcretePowder() {
            return get("blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta() {
            return get("blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcrete() {
            return get("brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcretePowder() {
            return get("brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta() {
            return get("brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcrete() {
            return get("cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcretePowder() {
            return get("cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta() {
            return get("cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcrete() {
            return get("gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcretePowder() {
            return get("gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta() {
            return get("gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcrete() {
            return get("green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcretePowder() {
            return get("green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta() {
            return get("green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcrete() {
            return get("light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder() {
            return get("light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta() {
            return get("light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcrete() {
            return get("light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder() {
            return get("light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcrete() {
            return get("lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcretePowder() {
            return get("lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta() {
            return get("lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcrete() {
            return get("magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcretePowder() {
            return get("magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta() {
            return get("magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcrete() {
            return get("orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcretePowder() {
            return get("orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta() {
            return get("orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcrete() {
            return get("pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcretePowder() {
            return get("pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta() {
            return get("pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcrete() {
            return get("purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcretePowder() {
            return get("purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta() {
            return get("purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcrete() {
            return get("red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcretePowder() {
            return get("red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redGlazedTerracotta() {
            return get("red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcrete() {
            return get("white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcretePowder() {
            return get("white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta() {
            return get("white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcrete() {
            return get("yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcretePowder() {
            return get("yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta() {
            return get("yellow_glazed_terracotta");
        }

    }

    static class ItemsImpl extends Minecraft1110PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBed() {
            return get("black_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcrete() {
            return get("black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcretePowder() {
            return get("black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta() {
            return get("black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBed() {
            return get("blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcrete() {
            return get("blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcretePowder() {
            return get("blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta() {
            return get("blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBed() {
            return get("brown_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcrete() {
            return get("brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcretePowder() {
            return get("brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta() {
            return get("brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBed() {
            return get("cyan_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcrete() {
            return get("cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcretePowder() {
            return get("cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta() {
            return get("cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBed() {
            return get("gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcrete() {
            return get("gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcretePowder() {
            return get("gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta() {
            return get("gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBed() {
            return get("green_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcrete() {
            return get("green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcretePowder() {
            return get("green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta() {
            return get("green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironNugget() {
            return get("iron_nugget");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> knowledgeBook() {
            return get("knowledge_book");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBed() {
            return get("light_blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcrete() {
            return get("light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder() {
            return get("light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta() {
            return get("light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBed() {
            return get("light_gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcrete() {
            return get("light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder() {
            return get("light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta() {
            return get("light_gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBed() {
            return get("lime_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcrete() {
            return get("lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcretePowder() {
            return get("lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta() {
            return get("lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBed() {
            return get("magenta_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcrete() {
            return get("magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcretePowder() {
            return get("magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta() {
            return get("magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBed() {
            return get("orange_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcrete() {
            return get("orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcretePowder() {
            return get("orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta() {
            return get("orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBed() {
            return get("pink_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcrete() {
            return get("pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcretePowder() {
            return get("pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta() {
            return get("pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBed() {
            return get("purple_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcrete() {
            return get("purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcretePowder() {
            return get("purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta() {
            return get("purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcrete() {
            return get("red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcretePowder() {
            return get("red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redGlazedTerracotta() {
            return get("red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBed() {
            return get("white_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcrete() {
            return get("white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcretePowder() {
            return get("white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta() {
            return get("white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBed() {
            return get("yellow_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcrete() {
            return get("yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcretePowder() {
            return get("yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta() {
            return get("yellow_glazed_terracotta");
        }

    }

    static class ItemCategoriesImpl extends Minecraft131PlatformImpl.ItemCategoriesImpl implements ItemCategories {

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> hotbar() {
            return get("hotbar");
        }

    }

    static class EntitiesImpl extends Minecraft1110PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> illusioner() {
            return get("illusioner");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> parrot() {
            return get("parrot");
        }

    }

    static class SoundsImpl extends Minecraft1110PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn() {
            return get("block.end_portal.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill() {
            return get("block.end_portal_frame.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockBell() {
            return get("block.note_block.bell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockChime() {
            return get("block.note_block.chime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute() {
            return get("block.note_block.flute");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar() {
            return get("block.note_block.guitar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone() {
            return get("block.note_block.xylophone");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand() {
            return get("entity.boat.paddle_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater() {
            return get("entity.boat.paddle_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderEyeDeath() {
            return get("entity.ender_eye.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFishingBobberRetrieve() {
            return get("entity.fishing_bobber.retrieve");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerAmbient() {
            return get("entity.illusioner.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerCastSpell() {
            return get("entity.illusioner.cast_spell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerDeath() {
            return get("entity.illusioner.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerHurt() {
            return get("entity.illusioner.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerMirrorMove() {
            return get("entity.illusioner.mirror_move");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareBlindness() {
            return get("entity.illusioner.prepare_blindness");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareMirror() {
            return get("entity.illusioner.prepare_mirror");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotAmbient() {
            return get("entity.parrot.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotDeath() {
            return get("entity.parrot.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotEat() {
            return get("entity.parrot.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotFly() {
            return get("entity.parrot.fly");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotHurt() {
            return get("entity.parrot.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze() {
            return get("entity.parrot.imitate.blaze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper() {
            return get("entity.parrot.imitate.creeper");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian() {
            return get("entity.parrot.imitate.elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon() {
            return get("entity.parrot.imitate.ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite() {
            return get("entity.parrot.imitate.endermite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker() {
            return get("entity.parrot.imitate.evoker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast() {
            return get("entity.parrot.imitate.ghast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk() {
            return get("entity.parrot.imitate.husk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner() {
            return get("entity.parrot.imitate.illusioner");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube() {
            return get("entity.parrot.imitate.magma_cube");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateShulker() {
            return get("entity.parrot.imitate.shulker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateSilverfish() {
            return get("entity.parrot.imitate.silverfish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateSkeleton() {
            return get("entity.parrot.imitate.skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateSlime() {
            return get("entity.parrot.imitate.slime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateSpider() {
            return get("entity.parrot.imitate.spider");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateStray() {
            return get("entity.parrot.imitate.stray");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateVex() {
            return get("entity.parrot.imitate.vex");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateVindicator() {
            return get("entity.parrot.imitate.vindicator");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateWitch() {
            return get("entity.parrot.imitate.witch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateWither() {
            return get("entity.parrot.imitate.wither");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateWitherSkeleton() {
            return get("entity.parrot.imitate.wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombie() {
            return get("entity.parrot.imitate.zombie");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieVillager() {
            return get("entity.parrot.imitate.zombie_villager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotStep() {
            return get("entity.parrot.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerHurtDrown() {
            return get("entity.player.hurt_drown");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire() {
            return get("entity.player.hurt_on_fire");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete() {
            return get("ui.toast.challenge_complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiToastIn() {
            return get("ui.toast.in");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiToastOut() {
            return get("ui.toast.out");
        }

    }

    static class LootsImpl extends Minecraft1110PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackConcrete() {
            return get("blocks/black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder() {
            return get("blocks/black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta() {
            return get("blocks/black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueConcrete() {
            return get("blocks/blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueConcretePowder() {
            return get("blocks/blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueGlazedTerracotta() {
            return get("blocks/blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownConcrete() {
            return get("blocks/brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownConcretePowder() {
            return get("blocks/brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownGlazedTerracotta() {
            return get("blocks/brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanConcrete() {
            return get("blocks/cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder() {
            return get("blocks/cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta() {
            return get("blocks/cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayConcrete() {
            return get("blocks/gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder() {
            return get("blocks/gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta() {
            return get("blocks/gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenConcrete() {
            return get("blocks/green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder() {
            return get("blocks/green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta() {
            return get("blocks/green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete() {
            return get("blocks/light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder() {
            return get("blocks/light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta() {
            return get("blocks/light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete() {
            return get("blocks/light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder() {
            return get("blocks/light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeConcrete() {
            return get("blocks/lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder() {
            return get("blocks/lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta() {
            return get("blocks/lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaConcrete() {
            return get("blocks/magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder() {
            return get("blocks/magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta() {
            return get("blocks/magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeConcrete() {
            return get("blocks/orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder() {
            return get("blocks/orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta() {
            return get("blocks/orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkConcrete() {
            return get("blocks/pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder() {
            return get("blocks/pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta() {
            return get("blocks/pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleConcrete() {
            return get("blocks/purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder() {
            return get("blocks/purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta() {
            return get("blocks/purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedConcrete() {
            return get("blocks/red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedConcretePowder() {
            return get("blocks/red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta() {
            return get("blocks/red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteConcrete() {
            return get("blocks/white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder() {
            return get("blocks/white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta() {
            return get("blocks/white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowConcrete() {
            return get("blocks/yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder() {
            return get("blocks/yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta() {
            return get("blocks/yellow_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesParrot() {
            return get("entities/parrot");
        }

    }

    static class DecorationsImpl extends Minecraft1102PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endGatewayReturn() {
            return get("end_gateway_return");
        }

    }

    static class CommandsImpl extends Minecraft1110PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> advancement() {
            return get("advancement");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> function() {
            return get("function");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> recipe() {
            return get("recipe");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> reload() {
            return get("reload");
        }

    }

    static class AttributesImpl extends Minecraft191PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericFlyingSpeed() {
            return getDouble("generic/flying_speed");
        }

    }

    static class ImagesImpl extends Minecraft1111PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockConcreteBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePowderYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcretePurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockConcreteYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlazedTerracottaYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBedBlack() {
            return get("textures/entity/bed/black.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedBlue() {
            return get("textures/entity/bed/blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedBrown() {
            return get("textures/entity/bed/brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedCyan() {
            return get("textures/entity/bed/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedGray() {
            return get("textures/entity/bed/gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedGreen() {
            return get("textures/entity/bed/green.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedLightBlue() {
            return get("textures/entity/bed/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedLime() {
            return get("textures/entity/bed/lime.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedMagenta() {
            return get("textures/entity/bed/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedOrange() {
            return get("textures/entity/bed/orange.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedPink() {
            return get("textures/entity/bed/pink.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedPurple() {
            return get("textures/entity/bed/purple.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedRed() {
            return get("textures/entity/bed/red.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBedWhite() {
            return get("textures/entity/bed/white.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedYellow() {
            return get("textures/entity/bed/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerIllusionist() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityParrotParrotBlue() {
            return get("textures/entity/parrot/parrot_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityParrotParrotGreen() {
            return get("textures/entity/parrot/parrot_green.png");
        }

        @Override
        public @Nullable Resource<Image> entityParrotParrotGrey() {
            return get("textures/entity/parrot/parrot_grey.png");
        }

        @Override
        public @Nullable Resource<Image> entityParrotParrotRedBlue() {
            return get("textures/entity/parrot/parrot_red_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityParrotParrotYellowBlue() {
            return get("textures/entity/parrot/parrot_yellow_blue.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsBackgroundsAdventure() {
            return get("textures/gui/advancements/backgrounds/adventure.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsBackgroundsEnd() {
            return get("textures/gui/advancements/backgrounds/end.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsBackgroundsHusbandry() {
            return get("textures/gui/advancements/backgrounds/husbandry.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsBackgroundsNether() {
            return get("textures/gui/advancements/backgrounds/nether.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsBackgroundsStone() {
            return get("textures/gui/advancements/backgrounds/stone.png");
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsTabs() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsWidgets() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiAdvancementsWindow() {
            return get("textures/gui/advancements/window.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerRecipeBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiRecipeBook() {
            return get("textures/gui/recipe_book.png");
        }

        @Override
        public @Nullable Resource<Image> guiToasts() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemKnowledgeBook() {
            return get("textures/item/knowledge_book.png");
        }

    }

    static class ModelsImpl extends Minecraft1111PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcrete() {
            return get("models/block/black_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcretePowder() {
            return get("models/block/black_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackGlazedTerracotta() {
            return get("models/block/black_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcrete() {
            return get("models/block/blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcretePowder() {
            return get("models/block/blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueGlazedTerracotta() {
            return get("models/block/blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcrete() {
            return get("models/block/brown_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcretePowder() {
            return get("models/block/brown_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownGlazedTerracotta() {
            return get("models/block/brown_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcrete() {
            return get("models/block/cyan_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcretePowder() {
            return get("models/block/cyan_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanGlazedTerracotta() {
            return get("models/block/cyan_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlazedTerracotta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcrete() {
            return get("models/block/gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcretePowder() {
            return get("models/block/gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayGlazedTerracotta() {
            return get("models/block/gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcrete() {
            return get("models/block/green_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcretePowder() {
            return get("models/block/green_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenGlazedTerracotta() {
            return get("models/block/green_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcrete() {
            return get("models/block/light_blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcretePowder() {
            return get("models/block/light_blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueGlazedTerracotta() {
            return get("models/block/light_blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcrete() {
            return get("models/block/lime_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcretePowder() {
            return get("models/block/lime_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeGlazedTerracotta() {
            return get("models/block/lime_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcrete() {
            return get("models/block/magenta_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcretePowder() {
            return get("models/block/magenta_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaGlazedTerracotta() {
            return get("models/block/magenta_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcrete() {
            return get("models/block/orange_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcretePowder() {
            return get("models/block/orange_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeGlazedTerracotta() {
            return get("models/block/orange_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcrete() {
            return get("models/block/pink_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcretePowder() {
            return get("models/block/pink_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkGlazedTerracotta() {
            return get("models/block/pink_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcrete() {
            return get("models/block/purple_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcretePowder() {
            return get("models/block/purple_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleGlazedTerracotta() {
            return get("models/block/purple_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedConcrete() {
            return get("models/block/red_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedConcretePowder() {
            return get("models/block/red_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedGlazedTerracotta() {
            return get("models/block/red_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockSilverConcrete() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverConcretePowder() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverGlazedTerracotta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcrete() {
            return get("models/block/white_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcretePowder() {
            return get("models/block/white_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteGlazedTerracotta() {
            return get("models/block/white_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcrete() {
            return get("models/block/yellow_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcretePowder() {
            return get("models/block/yellow_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowGlazedTerracotta() {
            return get("models/block/yellow_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBed() {
            return get("models/item/white_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackConcrete() {
            return get("models/item/black_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackConcretePowder() {
            return get("models/item/black_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackGlazedTerracotta() {
            return get("models/item/black_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueConcrete() {
            return get("models/item/blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueConcretePowder() {
            return get("models/item/blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueGlazedTerracotta() {
            return get("models/item/blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownConcrete() {
            return get("models/item/brown_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownConcretePowder() {
            return get("models/item/brown_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownGlazedTerracotta() {
            return get("models/item/brown_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanConcrete() {
            return get("models/item/cyan_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanConcretePowder() {
            return get("models/item/cyan_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanGlazedTerracotta() {
            return get("models/item/cyan_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayConcrete() {
            return get("models/item/gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayConcretePowder() {
            return get("models/item/gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayGlazedTerracotta() {
            return get("models/item/gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenConcrete() {
            return get("models/item/green_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenConcretePowder() {
            return get("models/item/green_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenGlazedTerracotta() {
            return get("models/item/green_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemKnowledgeBook() {
            return get("models/item/knowledge_book.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueConcrete() {
            return get("models/item/light_blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueConcretePowder() {
            return get("models/item/light_blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueGlazedTerracotta() {
            return get("models/item/light_blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeConcrete() {
            return get("models/item/lime_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeConcretePowder() {
            return get("models/item/lime_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeGlazedTerracotta() {
            return get("models/item/lime_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaConcrete() {
            return get("models/item/magenta_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaConcretePowder() {
            return get("models/item/magenta_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaGlazedTerracotta() {
            return get("models/item/magenta_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeConcrete() {
            return get("models/item/orange_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeConcretePowder() {
            return get("models/item/orange_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeGlazedTerracotta() {
            return get("models/item/orange_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkConcrete() {
            return get("models/item/pink_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkConcretePowder() {
            return get("models/item/pink_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkGlazedTerracotta() {
            return get("models/item/pink_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleConcrete() {
            return get("models/item/purple_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleConcretePowder() {
            return get("models/item/purple_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleGlazedTerracotta() {
            return get("models/item/purple_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedConcrete() {
            return get("models/item/red_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedConcretePowder() {
            return get("models/item/red_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedGlazedTerracotta() {
            return get("models/item/red_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemSilverConcrete() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverConcretePowder() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverGlazedTerracotta() {
            return get("models/item/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemTotem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteConcrete() {
            return get("models/item/white_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteConcretePowder() {
            return get("models/item/white_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteGlazedTerracotta() {
            return get("models/item/white_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowConcrete() {
            return get("models/item/yellow_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowConcretePowder() {
            return get("models/item/yellow_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowGlazedTerracotta() {
            return get("models/item/yellow_glazed_terracotta.json");
        }

    }

    static class LanguagesImpl extends Minecraft1110PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> bsBa() {
            return get("lang/bs_ba.json");
        }

        @Override
        public @Nullable Resource<Language> deAlg() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> deCh() {
            return get("lang/de_ch.json");
        }

        @Override
        public @Nullable Resource<Language> enWs() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> esCl() {
            return get("lang/es_cl.json");
        }

        @Override
        public @Nullable Resource<Language> igNg() {
            return get("lang/ig_ng.json");
        }

        @Override
        public @Nullable Resource<Language> ioEn() {
            return get("lang/io_en.json");
        }

        @Override
        public @Nullable Resource<Language> kabKab() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> knIn() {
            return get("lang/kn_in.json");
        }

        @Override
        public @Nullable Resource<Language> nlBe() {
            return get("lang/nl_be.json");
        }

        @Override
        public @Nullable Resource<Language> ojCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> taIn() {
            return get("lang/ta_in.json");
        }

        @Override
        public @Nullable Resource<Language> vecIt() {
            return get("lang/vec_it.json");
        }

        @Override
        public @Nullable Resource<Language> yoNg() {
            return get("lang/yo_ng.json");
        }

    }

    static class BlockMobilitiesImpl extends Minecraft190PlatformImpl.BlockMobilitiesImpl implements BlockMobilities {

        public BlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockMobility> pushOnly() {
            return this.nexo.createKey("minecraft", "push_only");
        }

    }

    static class ColorsImpl extends Minecraft190PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color blackStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_black_map");
        }

        @Override
        public @Nullable Color blueStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_blue_map");
        }

        @Override
        public @Nullable Color brownStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_brown_map");
        }

        @Override
        public @Nullable Color cyanStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_cyan_map");
        }

        @Override
        public @Nullable Color grayStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_gray_map");
        }

        @Override
        public @Nullable Color greenStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_green_map");
        }

        @Override
        public @Nullable Color lightBlueStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_light_blue_map");
        }

        @Override
        public @Nullable Color limeStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_light_green_map");
        }

        @Override
        public @Nullable Color magentaStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_magenta_map");
        }

        @Override
        public @Nullable Color orangeStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_orange_map");
        }

        @Override
        public @Nullable Color pinkStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_pink_map");
        }

        @Override
        public @Nullable Color purpleStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_purple_map");
        }

        @Override
        public @Nullable Color redStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_red_map");
        }

        @Override
        public @Nullable Color silverStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_light_gray_map");
        }

        @Override
        public @Nullable Color whiteStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_white_map");
        }

        @Override
        public @Nullable Color yellowStainedHardenedClayMap() {
            return MinecraftColors.resolve("terracotta_yellow_map");
        }

    }

}
