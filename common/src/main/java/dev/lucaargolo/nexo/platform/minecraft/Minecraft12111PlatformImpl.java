package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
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

public final class Minecraft12111PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft12111Platform {

    private @Nullable Minecraft1219Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1219Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft1216Platform.Attributes attributes;
    private @Nullable Minecraft1219Platform.Properties properties;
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
    private @Nullable BiomeTags biomeTags;
    private @Nullable Minecraft1215Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft1216Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1215Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable RenderLayers renderLayers;
    private @Nullable Minecraft1219Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft12111PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.11";
    }

    @Override
    public int dataVersion() {
        return 4671;
    }

    @Override
    public int assetVersion() {
        return 75;
    }

    @Override
    public @NotNull Minecraft1219Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1219PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1219Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1219PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1214Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1214PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1215Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1215PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1216Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1216PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1219Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1219PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1215Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1215PlatformImpl.StructureTagsImpl();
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
    public @NotNull Minecraft1216Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft1216PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1215Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1215PlatformImpl.BiomeColorsImpl(this.nexo);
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
    public @NotNull RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft1219Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft1219PlatformImpl.ModelTransformsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1219PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static class ItemsImpl extends Minecraft1219PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> camelHuskSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "camel_husk_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> nautilusSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nautilus_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteHorseArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_horse_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> parchedSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "parched_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieNautilusSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_nautilus_spawn_egg"));
        }

    }

    static class EntitiesImpl extends Minecraft1219PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> camelHusk() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> nautilus() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> parched() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "parched"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie_nautilus"));
        }

    }

    static class SoundsImpl extends Minecraft1219PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyNautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.swim"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskSaddle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.saddle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskSit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.sit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskStand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.stand"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHuskStepSand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.step_sand"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDashLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDashReadyLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_ready_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.riding"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityNautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.swim"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParchedAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParchedDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParchedHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParchedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateCamelHusk() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateParched() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.parched"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieHorse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.zombie_horse"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.zombie_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieHorseAngry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_horse.angry"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieHorseEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_horse.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReadyLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_ready_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.swim"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.equip_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorUnequipNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.unequip_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemNautilusSaddleEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.nautilus_saddle_equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemNautilusSaddleUnderwaterEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.nautilus_saddle_underwater_equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearLunge1() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_1"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearLunge2() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_2"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearLunge3() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_3"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.use"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearWoodAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearWoodHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpearWoodUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.use"));
        }

    }

    static class LootsImpl extends Minecraft1219PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCamelHusk() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesNautilus() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesParched() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/parched"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesZombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/zombie_nautilus"));
        }

    }

    static class CommandsImpl extends Minecraft1219PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> stopwatch() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "stopwatch"));
        }

    }

    static class DataImpl extends Minecraft1215PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> attackRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> damageType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damage_type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> kineticWeapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "kinetic_weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> minimumAttackCharge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "minimum_attack_charge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> piercingWeapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piercing_weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> swingAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "swing_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useEffects() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_effects"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> zombieNautilusVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_nautilus/variant"));
        }

    }

    static class ShadersImpl extends Minecraft1219PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> animateSprite() {
            return get("shaders/core/animate_sprite");
        }

        @Override
        public @Nullable Resource<Shader> animateSpriteBlit() {
            return get("shaders/core/animate_sprite_blit");
        }

        @Override
        public @Nullable Resource<Shader> animateSpriteInterpolate() {
            return get("shaders/core/animate_sprite_interpolate");
        }

        @Override
        public @Nullable Resource<Shader> debugPoint() {
            return get("shaders/core/debug_point");
        }

    }

    static class ImagesImpl extends Minecraft1219PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> entityCamelCamelHusk() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentCamelHuskSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusBodyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusBodyDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusBodyGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusBodyIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusBodyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentNautilusSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityNautilusNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityNautilusNautilusBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityNautilusZombieNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityNautilusZombieNautilusCoral() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonParched() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialEndFlash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonFirstQuarter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonFullMoon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonNewMoon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonThirdQuarter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonWaningCrescent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonWaningGibbous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonWaxingCrescent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialMoonWaxingGibbous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentCelestialSun() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiContainerNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundAmbient() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotNautilusArmorInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCamelHuskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDiamondNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDiamondSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDiamondSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldenNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoldenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIronNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIronSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIronSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLeatherHorseArmorOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemNautilusSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemParchedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemStoneSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemStoneSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZombieNautilusSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobEffectBreathOfTheNautilus() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1219PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> itemCamelHuskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNautilusSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemParchedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStoneSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStoneSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWoodenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWoodenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemZombieNautilusSpawnEgg() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1219PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag canGlideThrough() {
            return Feature.Tag.of("minecraft", "can_glide_through");
        }

    }

    static class ItemTagsImpl extends Minecraft1219PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag camelHuskFood() {
            return Feature.Tag.of("minecraft", "camel_husk_food");
        }

        @Override
        public @NotNull Feature.Tag enchantableLunge() {
            return Feature.Tag.of("minecraft", "enchantable/lunge");
        }

        @Override
        public @NotNull Feature.Tag enchantableMeleeWeapon() {
            return Feature.Tag.of("minecraft", "enchantable/melee_weapon");
        }

        @Override
        public @NotNull Feature.Tag enchantableSweeping() {
            return Feature.Tag.of("minecraft", "enchantable/sweeping");
        }

        @Override
        public @NotNull Feature.Tag nautilusBucketFood() {
            return Feature.Tag.of("minecraft", "nautilus_bucket_food");
        }

        @Override
        public @NotNull Feature.Tag nautilusFood() {
            return Feature.Tag.of("minecraft", "nautilus_food");
        }

        @Override
        public @NotNull Feature.Tag nautilusTamingItems() {
            return Feature.Tag.of("minecraft", "nautilus_taming_items");
        }

        @Override
        public @NotNull Feature.Tag spears() {
            return Feature.Tag.of("minecraft", "spears");
        }

        @Override
        public @NotNull Feature.Tag zombieHorseFood() {
            return Feature.Tag.of("minecraft", "zombie_horse_food");
        }

    }

    static class EntityTagsImpl extends Minecraft1219PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag burnInDaylight() {
            return Feature.Tag.of("minecraft", "burn_in_daylight");
        }

        @Override
        public @NotNull Feature.Tag canFloatWhileRidden() {
            return Feature.Tag.of("minecraft", "can_float_while_ridden");
        }

        @Override
        public @NotNull Feature.Tag canWearNautilusArmor() {
            return Feature.Tag.of("minecraft", "can_wear_nautilus_armor");
        }

        @Override
        public @NotNull Feature.Tag nautilusHostiles() {
            return Feature.Tag.of("minecraft", "nautilus_hostiles");
        }

    }

    static class BiomeTagsImpl extends Minecraft1215PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag spawnsCoralVariantZombieNautilus() {
            return Feature.Tag.of("minecraft", "spawns_coral_variant_zombie_nautilus");
        }

    }

    static class RenderLayersImpl implements RenderLayers {

        protected final @NotNull NexoMinecraft nexo;

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutout() {
            return this.nexo.createKey("minecraft", "cutout");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.nexo.createKey("minecraft", "solid");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> translucent() {
            return this.nexo.createKey("minecraft", "translucent");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> tripwire() {
            return this.nexo.createKey("minecraft", "tripwire");
        }

    }

}
