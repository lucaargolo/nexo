package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1212PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1212Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1210Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1210Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1212PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.2";
    }

    @Override
    public int dataVersion() {
        return 4080;
    }

    @Override
    public int assetVersion() {
        return 42;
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
    public @NotNull Minecraft1193Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1193PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1200PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1210Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1210PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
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
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft1180PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft1193Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1193PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft1130Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft1130PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1160PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft1210Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1210PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1210Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1210PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1160PlatformImpl.BlockShapesImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft1160Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft1160PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1180PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft1160Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1170PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1205PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1210PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(128, Minecraft1212PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1609, Minecraft1212PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1212PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1212PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "boat", "chest_boat");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.goat.screaming.horn_break", "item.goat_horn.play");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "seagrass_simple");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyDataMap(map);
        removeAll(map,
                "fire_resistant", "generic.armor", "generic.armor_toughness", "generic.attack_damage", "generic.attack_knockback", "generic.attack_speed", "generic.burning_time", "generic.explosion_knockback_resistance",
                "generic.fall_damage_multiplier", "generic.flying_speed", "generic.follow_range", "generic.gravity", "generic.jump_strength", "generic.knockback_resistance", "generic.luck", "generic.max_absorption",
                "generic.max_health", "generic.movement_efficiency", "generic.movement_speed", "generic.oxygen_bonus", "generic.safe_fall_distance", "generic.scale", "generic.step_height", "generic.water_movement_efficiency",
                "player.block_break_speed", "player.block_interaction_range", "player.entity_interaction_range", "player.mining_efficiency", "player.sneaking_speed", "player.submerged_mining_speed", "player.sweeping_damage_ratio", "zombie.spawn_reinforcements"
        );
        map.put("armor", "generic/armor");
        map.put("armor_toughness", "generic/armor_toughness");
        map.put("attack_damage", "generic/attack_damage");
        map.put("attack_knockback", "generic/attack_knockback");
        map.put("attack_speed", "generic/attack_speed");
        map.put("block_break_speed", "player/block_break_speed");
        map.put("block_interaction_range", "player/block_interaction_range");
        map.put("burning_time", "generic/burning_time");
        map.put("damage_resistant", "fire_resistant");
        map.put("entity_interaction_range", "player/entity_interaction_range");
        map.put("explosion_knockback_resistance", "generic/explosion_knockback_resistance");
        map.put("fall_damage_multiplier", "generic/fall_damage_multiplier");
        map.put("flying_speed", "generic/flying_speed");
        map.put("follow_range", "generic/follow_range");
        map.put("gravity", "generic/gravity");
        map.put("jump_strength", "generic/jump_strength");
        map.put("knockback_resistance", "generic/knockback_resistance");
        map.put("luck", "generic/luck");
        map.put("max_absorption", "generic/max_absorption");
        map.put("max_health", "generic/max_health");
        map.put("mining_efficiency", "player/mining_efficiency");
        map.put("movement_efficiency", "generic/movement_efficiency");
        map.put("movement_speed", "generic/movement_speed");
        map.put("oxygen_bonus", "generic/oxygen_bonus");
        map.put("safe_fall_distance", "generic/safe_fall_distance");
        map.put("scale", "generic/scale");
        map.put("sneaking_speed", "player/sneaking_speed");
        map.put("spawn_reinforcements", "zombie/spawn_reinforcements");
        map.put("step_height", "generic/step_height");
        map.put("submerged_mining_speed", "player/submerged_mining_speed");
        map.put("sweeping_damage_ratio", "player/sweeping_damage_ratio");
        map.put("water_movement_efficiency", "generic/water_movement_efficiency");
    }

    static class BlocksImpl extends Minecraft1205PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> creakingHeart() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakButton() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakFence() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWallHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWallSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPaleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_wood"));
        }

    }

    static class ItemsImpl extends Minecraft1210PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bordureIndentedBannerPattern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bordure_indented_banner_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creakingHeart() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creakingSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fieldMasonedBannerPattern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "field_masoned_banner_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakButton() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakFence() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_bundle"));
        }

    }

    static class EntitiesImpl extends Minecraft1205PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> acaciaBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> acaciaChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bambooChestRaft() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_chest_raft"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bambooRaft() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_raft"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> birchBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> birchChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cherryBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cherryChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> creaking() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creaking"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> creakingTransient() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creaking_transient"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> darkOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> darkOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> jungleBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> jungleChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mangroveBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mangroveChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> oakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> oakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> paleOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> paleOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spruceBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spruceChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_chest_boat"));
        }

    }

    static class SoundsImpl extends Minecraft1210PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCreakingHeartStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPaleHangingMossIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.pale_hanging_moss.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpawnerBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpawnerFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpawnerHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpawnerPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpawnerStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingActivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.activate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingDeactivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.deactivate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingFreeze() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.freeze"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingSway() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.sway"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingUnfreeze() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.unfreeze"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateCreaking() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.creaking"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBundleInsertFail() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bundle.insert_fail"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiHudBubblePop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui.hud.bubble_pop"));
        }

    }

    static class ParticlesImpl extends Minecraft1205PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> blockCrumble() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "block_crumble"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trail() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trail"));
        }

    }

    static class LootsImpl extends Minecraft1205PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCreakingHeart() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakButton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakFence() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedPaleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCreaking() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/creaking"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCreakingTransient() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/creaking_transient"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayArmadilloShed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/armadillo_shed"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayChickenLay() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/chicken_lay"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageBabyGift() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/hero_of_the_village/baby_gift"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageUnemployedGift() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/hero_of_the_village/unemployed_gift"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingMooshroom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingMooshroomBrown() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom/brown"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingMooshroomRed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom/red"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheep() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepBlack() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/black"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepBlue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/blue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepBrown() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/brown"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepCyan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/cyan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepGray() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/gray"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepGreen() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/green"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepLightBlue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/light_blue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepLightGray() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/light_gray"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepLime() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/lime"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepMagenta() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/magenta"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepOrange() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/orange"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepPink() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/pink"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepPurple() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/purple"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepRed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/red"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepWhite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/white"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSheepYellow() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/yellow"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingSnowGolem() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/snow_golem"));
        }

    }

    static class DecorationsImpl extends Minecraft1210PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleGardenVegetation() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_vegetation"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleOakChecked() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_checked"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleOakCreakingChecked() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_creaking_checked"));
        }

    }

    static class CommandsImpl extends Minecraft1205PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> rotate() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "rotate"));
        }

    }

    static class DataImpl extends Minecraft1210PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> consumable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "consumable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> damageResistant() {
            return get("fire_resistant");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> deathProtection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "death_protection"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> enchantable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "enchantable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> equippable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "equippable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> glider() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glider"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> itemModel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "item_model"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> repairable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repairable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tooltipStyle() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tooltip_style"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useCooldown() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_cooldown"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useRemainder() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_remainder"));
        }

    }

    static class AttributesImpl extends Minecraft1210PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> armor() {
            return getDouble("generic/armor");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> armorToughness() {
            return getDouble("generic/armor_toughness");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackDamage() {
            return getDouble("generic/attack_damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackKnockback() {
            return getDouble("generic/attack_knockback");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackSpeed() {
            return getDouble("generic/attack_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> blockBreakSpeed() {
            return getDouble("player/block_break_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> blockInteractionRange() {
            return getDouble("player/block_interaction_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> burningTime() {
            return getDouble("generic/burning_time");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> entityInteractionRange() {
            return getDouble("player/entity_interaction_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> explosionKnockbackResistance() {
            return getDouble("generic/explosion_knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> fallDamageMultiplier() {
            return getDouble("generic/fall_damage_multiplier");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> flyingSpeed() {
            return getDouble("generic/flying_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> followRange() {
            return getDouble("generic/follow_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> gravity() {
            return getDouble("generic/gravity");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> jumpStrength() {
            return getDouble("generic/jump_strength");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> knockbackResistance() {
            return getDouble("generic/knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> luck() {
            return getDouble("generic/luck");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> maxAbsorption() {
            return getDouble("generic/max_absorption");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> maxHealth() {
            return getDouble("generic/max_health");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> miningEfficiency() {
            return getDouble("player/mining_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> movementEfficiency() {
            return getDouble("generic/movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> movementSpeed() {
            return getDouble("generic/movement_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> oxygenBonus() {
            return getDouble("generic/oxygen_bonus");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> safeFallDistance() {
            return getDouble("generic/safe_fall_distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> scale() {
            return getDouble("generic/scale");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> sneakingSpeed() {
            return getDouble("player/sneaking_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> spawnReinforcements() {
            return getDouble("zombie/spawn_reinforcements");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> stepHeight() {
            return getDouble("generic/step_height");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> submergedMiningSpeed() {
            return getDouble("player/submerged_mining_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> sweepingDamageRatio() {
            return getDouble("player/sweeping_damage_ratio");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> temptRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tempt_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waterMovementEfficiency() {
            return getDouble("generic/water_movement_efficiency");
        }

    }

    static class PropertiesImpl extends Minecraft1205PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreaking() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/creaking"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleHangingMossTip() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_hanging_moss/tip"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetBottom() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/bottom"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFace() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/face"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHinge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/hinge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateInWall() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/in_wall"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakPressurePlatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_pressure_plate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSaplingStage() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sapling/stage"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_wood/axis"));
        }

    }

    static class ShadersImpl extends Minecraft1210PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> entity() {
            return get("shaders/core/entity");
        }

        @Override
        public @Nullable Resource<Shader> glint() {
            return get("shaders/core/glint");
        }

        @Override
        public @Nullable Resource<Shader> gui() {
            return get("shaders/core/gui");
        }

        @Override
        public @Nullable Resource<Shader> lightmap() {
            return get("shaders/core/lightmap");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeArmorTranslucent() {
            return get("shaders/core/rendertype_armor_translucent");
        }

        @Override
        public @Nullable Resource<Shader> terrain() {
            return get("shaders/core/terrain");
        }

    }

    static class ImagesImpl extends Minecraft1210PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartTopActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleHangingMossTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleMossCarpetSideSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleMossCarpetSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrippedPaleOakLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCreakingCreaking() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCreakingCreakingEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidChainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidTurtleScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsChainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyLightGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyTraderLlama() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentWingsElytra() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScuteOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySignsPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarBorder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarFill() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarFull() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleSlotBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudAirEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTooltipBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTooltipFrame() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlackBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlackBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlackBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBordureIndentedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCyanBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCyanBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCyanBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFieldMasonedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGreenBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGreenBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGreenBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLimeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLimeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLimeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagentaBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagentaBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagentaBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOrangeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOrangeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOrangeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPaleOakBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPaleOakChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPaleOakDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPaleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPaleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPinkBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPinkBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPinkBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPurpleBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPurpleBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPurpleBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWhiteBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWhiteBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWhiteBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemYellowBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemYellowBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemYellowBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidBolt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidCoast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidDune() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidEye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidHost() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidRaiser() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidRib() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidSentry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidShaper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidSilence() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidSnout() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidSpire() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidTide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidVex() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidWard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidWayfinder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidWild() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsBolt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsCoast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsDune() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsEye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsHost() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsRaiser() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsRib() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsSentry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsShaper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsSilence() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsSnout() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsSpire() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsTide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsVex() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsWard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsWayfinder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsEntityHumanoidLeggingsWild() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1210PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBeeNestEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBeehiveEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartActiveHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyCarpetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleHangingMossTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleMossCarpetSideSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleMossCarpetSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorBottomLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorBottomLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorBottomRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorBottomRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorTopLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorTopLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorTopRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakDoorTopRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceGateWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceGateWallOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFencePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakFenceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPottedPaleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPaleOakLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateRedstoneTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTorchUnlit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTorchWallUnlit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentArmadilloScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentBlackCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentBlueCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentBrownCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentChainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentCyanCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentElytra() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentGrayCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentGreenCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentLightBlueCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentLightGrayCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentLimeCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentMagentaCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentOrangeCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentPinkCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentPurpleCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentRedCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentTraderLlama() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentTurtleScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentWhiteCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> equipmentYellowCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBeeNestEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBeeNestHoney() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBeehiveEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBeehiveHoney() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlackBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlackBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlackBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBordureIndentedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCreakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCreakingSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemFieldMasonedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMagentaBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMagentaBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMagentaBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakFence() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPurpleBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPurpleBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPurpleBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStrippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStrippedPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemYellowBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemYellowBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemYellowBundleOpenFront() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1210PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag batsSpawnableOn() {
            return Feature.Tag.of("minecraft", "bats_spawnable_on");
        }

    }

    static class ItemTagsImpl extends Minecraft1210PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag brewingFuel() {
            return Feature.Tag.of("minecraft", "brewing_fuel");
        }

        @Override
        public @NotNull Feature.Tag bundles() {
            return Feature.Tag.of("minecraft", "bundles");
        }

        @Override
        public @NotNull Feature.Tag diamondToolMaterials() {
            return Feature.Tag.of("minecraft", "diamond_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag duplicatesAllays() {
            return Feature.Tag.of("minecraft", "duplicates_allays");
        }

        @Override
        public @NotNull Feature.Tag furnaceMinecartFuel() {
            return Feature.Tag.of("minecraft", "furnace_minecart_fuel");
        }

        @Override
        public @NotNull Feature.Tag gazeDisguiseEquipment() {
            return Feature.Tag.of("minecraft", "gaze_disguise_equipment");
        }

        @Override
        public @NotNull Feature.Tag goldToolMaterials() {
            return Feature.Tag.of("minecraft", "gold_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag ironToolMaterials() {
            return Feature.Tag.of("minecraft", "iron_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag mapInvisibilityEquipment() {
            return Feature.Tag.of("minecraft", "map_invisibility_equipment");
        }

        @Override
        public @NotNull Feature.Tag netheriteToolMaterials() {
            return Feature.Tag.of("minecraft", "netherite_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag pandaEatsFromGround() {
            return Feature.Tag.of("minecraft", "panda_eats_from_ground");
        }

        @Override
        public @NotNull Feature.Tag piglinSafeArmor() {
            return Feature.Tag.of("minecraft", "piglin_safe_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsChainArmor() {
            return Feature.Tag.of("minecraft", "repairs_chain_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsDiamondArmor() {
            return Feature.Tag.of("minecraft", "repairs_diamond_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsGoldArmor() {
            return Feature.Tag.of("minecraft", "repairs_gold_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsIronArmor() {
            return Feature.Tag.of("minecraft", "repairs_iron_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsLeatherArmor() {
            return Feature.Tag.of("minecraft", "repairs_leather_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsNetheriteArmor() {
            return Feature.Tag.of("minecraft", "repairs_netherite_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsTurtleHelmet() {
            return Feature.Tag.of("minecraft", "repairs_turtle_helmet");
        }

        @Override
        public @NotNull Feature.Tag repairsWolfArmor() {
            return Feature.Tag.of("minecraft", "repairs_wolf_armor");
        }

        @Override
        public @NotNull Feature.Tag shulkerBoxes() {
            return Feature.Tag.of("minecraft", "shulker_boxes");
        }

        @Override
        public @NotNull Feature.Tag villagerPicksUp() {
            return Feature.Tag.of("minecraft", "villager_picks_up");
        }

        @Override
        public @NotNull Feature.Tag woodenToolMaterials() {
            return Feature.Tag.of("minecraft", "wooden_tool_materials");
        }

    }

    static class EntityTagsImpl extends Minecraft1210PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag boat() {
            return Feature.Tag.of("minecraft", "boat");
        }

    }

}
