package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1102Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft191Platform;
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

public final class Minecraft1110PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1110Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Minecraft1102Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft191Platform.Attributes attributes;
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
    private @Nullable Minecraft190Platform.BlockMobilities blockMobilities;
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
    private @Nullable Minecraft190Platform.Colors colors;

    public Minecraft1110PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.11";
    }

    @Override
    public int dataVersion() {
        return 819;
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
    public @NotNull Minecraft190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft190PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1102Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1102PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Structures structures() {
        if (this.structures == null) {
            this.structures = new StructuresImpl(this.nexo);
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
    public @NotNull Minecraft191Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft191PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft190PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft190PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(473, Minecraft1110PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(654, Minecraft1110PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(93, Minecraft1110PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(608, Minecraft1110PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(75, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(469, Minecraft1110PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(97, Minecraft1102PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(55, Minecraft1110PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(11, Minecraft191PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "black_shulker_box", "blue_shulker_box", "bone_block", "brown_shulker_box", "cyan_shulker_box", "gray_shulker_box", "green_shulker_box", "light_blue_shulker_box",
                "lime_shulker_box", "magenta_shulker_box", "magma_block", "nether_wart_block", "observer", "orange_shulker_box", "pink_shulker_box", "red_nether_bricks",
                "red_shulker_box", "shulker_box", "structure_void", "white_shulker_box", "yellow_shulker_box"
        );
        map.put("magma", "magma_block");
        map.put("purple_shulker_box", "shulker_box");
        map.put("red_nether_brick", "red_nether_bricks");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applyItemsMap(map);
        putSame(map,
                "black_shulker_box", "blue_shulker_box", "brown_shulker_box", "cyan_shulker_box", "gray_shulker_box", "green_shulker_box", "light_blue_shulker_box", "light_gray_shulker_box",
                "lime_shulker_box", "magenta_shulker_box", "observer", "orange_shulker_box", "pink_shulker_box", "red_shulker_box", "shulker_box", "shulker_shell",
                "totem_of_undying", "white_shulker_box", "yellow_shulker_box"
        );
        map.put("purple_shulker_box", "shulker_box");
        map.put("silver_shulker_box", "light_gray_shulker_box");
        map.put("totem", "totem_of_undying");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "area_effect_cloud", "armor_stand", "arrow", "bat", "blaze", "boat", "cave_spider", "chest_minecart",
                "chicken", "command_block_minecart", "cow", "creeper", "donkey", "dragon_fireball", "egg", "elder_guardian",
                "end_crystal", "ender_dragon", "ender_pearl", "enderman", "endermite", "evoker", "evoker_fangs", "experience_bottle",
                "experience_orb", "eye_of_ender", "falling_block", "fireball", "firework_rocket", "furnace_minecart", "ghast", "giant",
                "guardian", "hopper_minecart", "horse", "husk", "iron_golem", "item", "item_frame", "leash_knot",
                "llama", "llama_spit", "magma_cube", "minecart", "mooshroom", "mule", "ocelot", "painting",
                "pig", "polar_bear", "potion", "rabbit", "sheep", "shulker", "shulker_bullet", "silverfish",
                "skeleton", "skeleton_horse", "slime", "small_fireball", "snow_golem", "snowball", "spawner_minecart", "spectral_arrow",
                "spider", "squid", "stray", "tnt", "tnt_minecart", "vex", "villager", "vindicator",
                "witch", "wither", "wither_skeleton", "wither_skull", "wolf", "zombie", "zombie_horse", "zombie_villager",
                "zombified_piglin"
        );
        map.put("commandblock_minecart", "command_block_minecart");
        map.put("ender_crystal", "end_crystal");
        map.put("evocation_fangs", "evoker_fangs");
        map.put("evocation_illager", "evoker");
        map.put("eye_of_ender_signal", "eye_of_ender");
        map.put("fireworks_rocket", "firework_rocket");
        map.put("snowman", "snow_golem");
        map.put("villager_golem", "iron_golem");
        map.put("vindication_illager", "vindicator");
        map.put("xp_bottle", "experience_bottle");
        map.put("xp_orb", "experience_orb");
        map.put("zombie_pigman", "zombified_piglin");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.experience_orb.touch");
        putSame(map,
                "block.shulker_box.close", "block.shulker_box.open", "entity.elder_guardian.flop", "entity.evoker.ambient", "entity.evoker.cast_spell", "entity.evoker.death", "entity.evoker.hurt", "entity.evoker.prepare_attack",
                "entity.evoker.prepare_summon", "entity.evoker.prepare_wololo", "entity.evoker_fangs.attack", "entity.llama.ambient", "entity.llama.angry", "entity.llama.chest", "entity.llama.death", "entity.llama.eat",
                "entity.llama.hurt", "entity.llama.spit", "entity.llama.step", "entity.llama.swag", "entity.mule.chest", "entity.vex.ambient", "entity.vex.charge", "entity.vex.death",
                "entity.vex.hurt", "entity.vindicator.ambient", "entity.vindicator.death", "entity.vindicator.hurt", "item.armor.equip_elytra", "item.bottle.empty", "item.totem.use"
        );
        map.put("entity.evocation_fangs.attack", "entity.evoker_fangs.attack");
        map.put("entity.evocation_illager.ambient", "entity.evoker.ambient");
        map.put("entity.evocation_illager.cast_spell", "entity.evoker.cast_spell");
        map.put("entity.evocation_illager.death", "entity.evoker.death");
        map.put("entity.evocation_illager.hurt", "entity.evoker.hurt");
        map.put("entity.evocation_illager.prepare_attack", "entity.evoker.prepare_attack");
        map.put("entity.evocation_illager.prepare_summon", "entity.evoker.prepare_summon");
        map.put("entity.evocation_illager.prepare_wololo", "entity.evoker.prepare_wololo");
        map.put("entity.vindication_illager.ambient", "entity.vindicator.ambient");
        map.put("entity.vindication_illager.death", "entity.vindicator.death");
        map.put("entity.vindication_illager.hurt", "entity.vindicator.hurt");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applyParticlesMap(map);
        putSame(map, "spit", "totem_of_undying");
        map.put("totem", "totem_of_undying");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/black_shulker_box", "blocks/blue_shulker_box", "blocks/bone_block", "blocks/brown_shulker_box", "blocks/cyan_shulker_box", "blocks/gray_shulker_box", "blocks/green_shulker_box", "blocks/light_blue_shulker_box",
                "blocks/lime_shulker_box", "blocks/magenta_shulker_box", "blocks/magma_block", "blocks/nether_wart_block", "blocks/observer", "blocks/orange_shulker_box", "blocks/pink_shulker_box", "blocks/red_nether_bricks",
                "blocks/red_shulker_box", "blocks/shulker_box", "blocks/white_shulker_box", "blocks/yellow_shulker_box", "chests/woodland_mansion", "entities/donkey", "entities/ender_dragon", "entities/evoker",
                "entities/husk", "entities/llama", "entities/mule", "entities/vex", "entities/villager", "entities/vindicator", "entities/zombie_villager"
        );
        map.put("entities/evocation_illager", "entities/evoker");
        map.put("entities/vindication_illager", "entities/vindicator");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applyStructuresMap(map);
        putSame(map, "mansion");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1100PlatformImpl.applyCommandsMap(map);
        putSame(map, "locate");
    }

    static class BlocksImpl extends Minecraft190PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackShulkerBox() {
            return get("black_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueShulkerBox() {
            return get("blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> boneBlock() {
            return get("bone_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownShulkerBox() {
            return get("brown_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanShulkerBox() {
            return get("cyan_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayShulkerBox() {
            return get("gray_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenShulkerBox() {
            return get("green_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueShulkerBox() {
            return get("light_blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeShulkerBox() {
            return get("lime_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaShulkerBox() {
            return get("magenta_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magmaBlock() {
            return get("magma_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherWartBlock() {
            return get("nether_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> observer() {
            return get("observer");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeShulkerBox() {
            return get("orange_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkShulkerBox() {
            return get("pink_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBricks() {
            return get("red_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redShulkerBox() {
            return get("red_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shulkerBox() {
            return get("shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> structureVoid() {
            return get("structure_void");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteShulkerBox() {
            return get("white_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowShulkerBox() {
            return get("yellow_shulker_box");
        }

    }

    static class ItemsImpl extends Minecraft1100PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackShulkerBox() {
            return get("black_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueShulkerBox() {
            return get("blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownShulkerBox() {
            return get("brown_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanShulkerBox() {
            return get("cyan_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayShulkerBox() {
            return get("gray_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenShulkerBox() {
            return get("green_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox() {
            return get("light_blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayShulkerBox() {
            return get("light_gray_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeShulkerBox() {
            return get("lime_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaShulkerBox() {
            return get("magenta_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> observer() {
            return get("observer");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeShulkerBox() {
            return get("orange_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkShulkerBox() {
            return get("pink_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redShulkerBox() {
            return get("red_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shulkerBox() {
            return get("shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shulkerShell() {
            return get("shulker_shell");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> totemOfUndying() {
            return get("totem_of_undying");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteShulkerBox() {
            return get("white_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowShulkerBox() {
            return get("yellow_shulker_box");
        }

    }

    static class EntitiesImpl extends Minecraft1102PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> areaEffectCloud() {
            return get("area_effect_cloud");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> chestMinecart() {
            return get("chest_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> commandBlockMinecart() {
            return get("command_block_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> donkey() {
            return get("donkey");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> elderGuardian() {
            return get("elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> evoker() {
            return get("evoker");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> evokerFangs() {
            return get("evoker_fangs");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> furnaceMinecart() {
            return get("furnace_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> hopperMinecart() {
            return get("hopper_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> husk() {
            return get("husk");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> llama() {
            return get("llama");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> llamaSpit() {
            return get("llama_spit");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mule() {
            return get("mule");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> painting() {
            return get("painting");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> polarBear() {
            return get("polar_bear");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> shulkerBullet() {
            return get("shulker_bullet");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> skeletonHorse() {
            return get("skeleton_horse");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spawnerMinecart() {
            return get("spawner_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spectralArrow() {
            return get("spectral_arrow");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> stray() {
            return get("stray");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tntMinecart() {
            return get("tnt_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> vex() {
            return get("vex");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> vindicator() {
            return get("vindicator");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> witherSkeleton() {
            return get("wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombieHorse() {
            return get("zombie_horse");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombieVillager() {
            return get("zombie_villager");
        }

    }

    static class SoundsImpl extends Minecraft1100PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose() {
            return get("block.shulker_box.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen() {
            return get("block.shulker_box.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianFlop() {
            return get("entity.elder_guardian.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerAmbient() {
            return get("entity.evoker.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerCastSpell() {
            return get("entity.evoker.cast_spell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerDeath() {
            return get("entity.evoker.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerHurt() {
            return get("entity.evoker.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareAttack() {
            return get("entity.evoker.prepare_attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareSummon() {
            return get("entity.evoker.prepare_summon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareWololo() {
            return get("entity.evoker.prepare_wololo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerFangsAttack() {
            return get("entity.evoker_fangs.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaAmbient() {
            return get("entity.llama.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaAngry() {
            return get("entity.llama.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaChest() {
            return get("entity.llama.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaDeath() {
            return get("entity.llama.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaEat() {
            return get("entity.llama.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaHurt() {
            return get("entity.llama.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaSpit() {
            return get("entity.llama.spit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaStep() {
            return get("entity.llama.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLlamaSwag() {
            return get("entity.llama.swag");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleChest() {
            return get("entity.mule.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVexAmbient() {
            return get("entity.vex.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVexCharge() {
            return get("entity.vex.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVexDeath() {
            return get("entity.vex.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVexHurt() {
            return get("entity.vex.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVindicatorAmbient() {
            return get("entity.vindicator.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVindicatorDeath() {
            return get("entity.vindicator.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVindicatorHurt() {
            return get("entity.vindicator.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra() {
            return get("item.armor.equip_elytra");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBottleEmpty() {
            return get("item.bottle.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTotemUse() {
            return get("item.totem.use");
        }

    }

    static class ParticlesImpl extends Minecraft1100PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> spit() {
            return get("spit");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> totemOfUndying() {
            return get("totem_of_undying");
        }

    }

    static class LootsImpl extends Minecraft1100PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackShulkerBox() {
            return get("blocks/black_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueShulkerBox() {
            return get("blocks/blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBoneBlock() {
            return get("blocks/bone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownShulkerBox() {
            return get("blocks/brown_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanShulkerBox() {
            return get("blocks/cyan_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayShulkerBox() {
            return get("blocks/gray_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenShulkerBox() {
            return get("blocks/green_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueShulkerBox() {
            return get("blocks/light_blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeShulkerBox() {
            return get("blocks/lime_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaShulkerBox() {
            return get("blocks/magenta_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagmaBlock() {
            return get("blocks/magma_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetherWartBlock() {
            return get("blocks/nether_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksObserver() {
            return get("blocks/observer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeShulkerBox() {
            return get("blocks/orange_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox() {
            return get("blocks/pink_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedNetherBricks() {
            return get("blocks/red_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedShulkerBox() {
            return get("blocks/red_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksShulkerBox() {
            return get("blocks/shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteShulkerBox() {
            return get("blocks/white_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowShulkerBox() {
            return get("blocks/yellow_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsWoodlandMansion() {
            return get("chests/woodland_mansion");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesDonkey() {
            return get("entities/donkey");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesEvoker() {
            return get("entities/evoker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesHusk() {
            return get("entities/husk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesLlama() {
            return get("entities/llama");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesMule() {
            return get("entities/mule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesVex() {
            return get("entities/vex");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesVindicator() {
            return get("entities/vindicator");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesZombieVillager() {
            return get("entities/zombie_villager");
        }

    }

    static class StructuresImpl extends Minecraft1100PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> mansion() {
            return get("mansion");
        }

    }

    static class CommandsImpl extends Minecraft1100PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> locate() {
            return get("locate");
        }

    }

    static class ImagesImpl extends Minecraft1100PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockObserverBack() {
            return get("textures/block/observer_back.png");
        }

        @Override
        public @Nullable Resource<Image> blockObserverBackLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockObserverFront() {
            return get("textures/block/observer_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockObserverSide() {
            return get("textures/block/observer_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockObserverTop() {
            return get("textures/block/observer_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShulkerTopYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityIllagerEvoker() {
            return get("textures/entity/illager/evoker.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerFangs() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityIllagerVex() {
            return get("textures/entity/illager/vex.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerVexCharging() {
            return get("textures/entity/illager/vex_charging.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerVindicator() {
            return get("textures/entity/illager/vindicator.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorDecorYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlama() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaCreamy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaSpit() {
            return get("textures/entity/llama/spit.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerBlack() {
            return get("textures/entity/shulker/shulker_black.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerBlue() {
            return get("textures/entity/shulker/shulker_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerBrown() {
            return get("textures/entity/shulker/shulker_brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerCyan() {
            return get("textures/entity/shulker/shulker_cyan.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerGray() {
            return get("textures/entity/shulker/shulker_gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerGreen() {
            return get("textures/entity/shulker/shulker_green.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerLightBlue() {
            return get("textures/entity/shulker/shulker_light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerLime() {
            return get("textures/entity/shulker/shulker_lime.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerMagenta() {
            return get("textures/entity/shulker/shulker_magenta.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerOrange() {
            return get("textures/entity/shulker/shulker_orange.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerPink() {
            return get("textures/entity/shulker/shulker_pink.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerPurple() {
            return get("textures/entity/shulker/shulker_purple.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerRed() {
            return get("textures/entity/shulker/shulker_red.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerWhite() {
            return get("textures/entity/shulker/shulker_white.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerYellow() {
            return get("textures/entity/shulker/shulker_yellow.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerShulkerBox() {
            return get("textures/gui/container/shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> itemMapFilledMarkings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemShulkerShell() {
            return get("textures/item/shulker_shell.png");
        }

        @Override
        public @Nullable Resource<Image> itemTotem() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1100PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockMagma() {
            return get("models/block/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockObserver() {
            return get("models/block/observer.json");
        }

        @Override
        public @Nullable Resource<Model> blockObserverPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrick() {
            return get("models/block/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackShulkerBox() {
            return get("models/item/black_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueShulkerBox() {
            return get("models/item/blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownShulkerBox() {
            return get("models/item/brown_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanShulkerBox() {
            return get("models/item/cyan_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayShulkerBox() {
            return get("models/item/gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenShulkerBox() {
            return get("models/item/green_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueShulkerBox() {
            return get("models/item/light_blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeShulkerBox() {
            return get("models/item/lime_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaShulkerBox() {
            return get("models/item/magenta_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemObserver() {
            return get("models/item/observer.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeShulkerBox() {
            return get("models/item/orange_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkShulkerBox() {
            return get("models/item/pink_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleShulkerBox() {
            return get("models/item/purple_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedShulkerBox() {
            return get("models/item/red_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemShulkerBox() {
            return get("models/item/shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemShulkerShell() {
            return get("models/item/shulker_shell.json");
        }

        @Override
        public @Nullable Resource<Model> itemSilverShulkerBox() {
            return get("models/item/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemTotem() {
            return get("models/item/totem_of_undying.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteShulkerBox() {
            return get("models/item/white_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowShulkerBox() {
            return get("models/item/yellow_shulker_box.json");
        }

    }

    static class LanguagesImpl extends Minecraft1100PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> ioIdo() {
            return null;
        }

    }

}
