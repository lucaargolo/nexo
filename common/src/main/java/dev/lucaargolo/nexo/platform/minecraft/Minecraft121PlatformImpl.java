package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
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

public final class Minecraft121PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft121Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft100Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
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

    public Minecraft121PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.2.1";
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
        result.put(Feature.Type.BLOCK, buildMap(210, Minecraft121PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(461, Minecraft121PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ENTITY, buildMap(55, Minecraft121PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(196, Minecraft121PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(43, Minecraft100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(158, Minecraft121PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(4, Minecraft100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(22, Minecraft100PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyBlocksMap(map);
        putSame(map, "redstone_lamp");
        map.put("redstone_light", "redstone_lamp");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft110PlatformImpl.applyItemsMap(map);
        putSame(map, "experience_bottle", "fire_charge", "ocelot_spawn_egg", "redstone_lamp");
        map.put("bottle_o_enchanting", "experience_bottle");
        map.put("exp_bottle", "experience_bottle");
        map.put("fireball", "fire_charge");
        map.put("redstone_light", "redstone_lamp");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyEntitiesMap(map);
        putSame(map, "experience_bottle", "iron_golem", "ocelot", "potion");
        map.put("ozelot", "ocelot");
        map.put("thrown_exp_bottle", "experience_bottle");
        map.put("thrown_potion", "potion");
        map.put("villager_golem", "iron_golem");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.lava.ambient", "block.lava.pop", "entity.cat.ambient", "entity.cat.hurt", "entity.cat.purr", "entity.cat.purreow", "entity.iron_golem.attack", "entity.iron_golem.death",
                "entity.iron_golem.hurt", "entity.iron_golem.step", "entity.zombie.attack_iron_door", "entity.zombie.attack_wooden_door", "entity.zombie.break_wooden_door"
        );
        map.put("liquid.lava", "block.lava.ambient");
        map.put("liquid.lavapop", "block.lava.pop");
        map.put("mob.cat.hitt", "entity.cat.hurt");
        map.put("mob.cat.meow", "entity.cat.ambient");
        map.put("mob.cat.purr", "entity.cat.purr");
        map.put("mob.cat.purreow", "entity.cat.purreow");
        map.put("mob.irongolem.death", "entity.iron_golem.death");
        map.put("mob.irongolem.hit", "entity.iron_golem.hurt");
        map.put("mob.irongolem.throw", "entity.iron_golem.attack");
        map.put("mob.irongolem.walk", "entity.iron_golem.step");
        map.put("mob.zombie.metal", "entity.zombie.attack_iron_door");
        map.put("mob.zombie.wood", "entity.zombie.attack_wooden_door");
        map.put("mob.zombie.woodbreak", "entity.zombie.break_wooden_door");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft110PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/redstone_lamp", "entities/iron_golem", "entities/ocelot");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft110PlatformImpl.applyBiomesMap(map);
        putSame(map, "jungle");
        map.put("jungle_hills", "jungle");
    }

    static class BlocksImpl extends Minecraft100PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneLamp() {
            return get("redstone_lamp");
        }

    }

    static class ItemsImpl extends Minecraft110PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> experienceBottle() {
            return get("experience_bottle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireCharge() {
            return get("fire_charge");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg() {
            return get("ocelot_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redstoneLamp() {
            return get("redstone_lamp");
        }

    }

    static class EntitiesImpl extends Minecraft100PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> experienceBottle() {
            return get("experience_bottle");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ironGolem() {
            return get("iron_golem");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ocelot() {
            return get("ocelot");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> potion() {
            return get("potion");
        }

    }

    static class SoundsImpl extends Minecraft100PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLavaAmbient() {
            return get("block.lava.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLavaPop() {
            return get("block.lava.pop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatAmbient() {
            return get("entity.cat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatHurt() {
            return get("entity.cat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatPurr() {
            return get("entity.cat.purr");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatPurreow() {
            return get("entity.cat.purreow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemAttack() {
            return get("entity.iron_golem.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemDeath() {
            return get("entity.iron_golem.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemHurt() {
            return get("entity.iron_golem.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemStep() {
            return get("entity.iron_golem.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieAttackIronDoor() {
            return get("entity.zombie.attack_iron_door");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieAttackWoodenDoor() {
            return get("entity.zombie.attack_wooden_door");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieBreakWoodenDoor() {
            return get("entity.zombie.break_wooden_door");
        }

    }

    static class LootsImpl extends Minecraft110PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedstoneLamp() {
            return get("blocks/redstone_lamp");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesIronGolem() {
            return get("entities/iron_golem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesOcelot() {
            return get("entities/ocelot");
        }

    }

    static class BiomesImpl extends Minecraft110PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> jungle() {
            return get("jungle");
        }

    }

    static class ImagesImpl extends Minecraft110PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> mobCatBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobCatRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobCatSiamese() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobOzelot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobVillagerGolem() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft110PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneLamp() {
            return get("models/block/redstone_lamp.json");
        }

        @Override
        public @Nullable Resource<Model> itemExperienceBottle() {
            return get("models/item/experience_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireCharge() {
            return get("models/item/fire_charge.json");
        }

        @Override
        public @Nullable Resource<Model> itemOcelotSpawnEgg() {
            return get("models/item/ocelot_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedstoneLamp() {
            return get("models/item/redstone_lamp.json");
        }

    }

    static class LanguagesImpl extends Minecraft110PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> eoUy() {
            return get("lang/eo_uy.json");
        }

        @Override
        public @Nullable Resource<Language> mtMt() {
            return get("lang/mt_mt.json");
        }

    }

}
