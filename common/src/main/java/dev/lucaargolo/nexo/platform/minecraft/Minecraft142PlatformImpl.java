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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft142PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft142Platform {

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
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft131Platform.Languages languages;
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft100Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft100Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft100Platform.Signals signals;
    private @Nullable Minecraft100Platform.Colors colors;

    public Minecraft142PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.4.2";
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
    public @NotNull Minecraft131Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft131PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new BlockSoundsImpl(this.nexo);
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
    public @NotNull SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new SpawnCategoriesImpl(this.nexo);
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
    public @NotNull ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new ModelTransformsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(271, Minecraft142PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(543, Minecraft142PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(61, Minecraft142PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(280, Minecraft142PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(49, Minecraft142PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(208, Minecraft142PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(35, Minecraft142PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "anvil", "beacon", "carrots", "cobblestone_wall", "command_block", "flower_pot", "mossy_cobblestone_wall", "oak_button",
                "potatoes"
        );
        map.put("cobble_wall", "cobblestone_wall");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyItemsMap(map);
        putSame(map,
                "anvil", "baked_potato", "bat_spawn_egg", "beacon", "carrot", "carrot_on_a_stick", "cobblestone_wall", "command_block",
                "creeper_head", "flower_pot", "golden_carrot", "item_frame", "map", "mossy_cobblestone_wall", "nether_star", "oak_button",
                "player_head", "poisonous_potato", "potato", "pumpkin_pie", "skeleton_skull", "witch_spawn_egg", "wither_skeleton_skull", "zombie_head"
        );
        map.put("carrot_golden", "golden_carrot");
        map.put("carrot_on_astick", "carrot_on_a_stick");
        map.put("carrots", "carrot");
        map.put("cobble_wall", "cobblestone_wall");
        map.put("empty_map", "map");
        map.put("frame", "item_frame");
        map.put("potato_baked", "baked_potato");
        map.put("potato_poisonous", "poisonous_potato");
        map.put("skull", "skeleton_skull");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyEntitiesMap(map);
        putSame(map, "bat", "item_frame", "witch", "wither", "wither_skull");
        map.put("wither_boss", "wither");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applySoundsMap(map);
        removeAll(map,
                "damage.hurtflesh", "entity.slime.attack", "entity.slime.squish", "mob.chicken", "mob.chickenhurt", "mob.chickenplop", "mob.cow", "mob.cowhurt",
                "mob.creeper", "mob.creeperdeath", "mob.pig", "mob.pigdeath", "mob.sheep", "mob.skeleton", "mob.skeletonhurt", "mob.slime",
                "mob.slimeattack", "mob.spider", "mob.spiderdeath", "mob.zombie", "mob.zombiedeath", "mob.zombiehurt"
        );
        putSame(map,
                "block.anvil.destroy", "block.anvil.land", "block.anvil.use", "block.grass.break", "block.gravel.break", "block.sand.break", "block.sand.step", "block.snow.break",
                "block.snow.step", "block.stone.break", "block.wood.break", "block.wool.break", "entity.bat.ambient", "entity.bat.death", "entity.bat.hurt", "entity.bat.takeoff",
                "entity.chicken.step", "entity.cow.step", "entity.ender_dragon.death", "entity.ender_dragon.flap", "entity.ender_dragon.growl", "entity.ender_dragon.hurt", "entity.enderman.scream", "entity.enderman.stare",
                "entity.generic.splash", "entity.generic.swim", "entity.minecart.inside", "entity.minecart.riding", "entity.pig.step", "entity.player.levelup", "entity.sheep.shear", "entity.sheep.step",
                "entity.skeleton.death", "entity.skeleton.step", "entity.spider.step", "entity.wither.ambient", "entity.wither.death", "entity.wither.hurt", "entity.wither.shoot", "entity.wither.spawn",
                "entity.wolf.step", "entity.zombie.infect", "entity.zombie.step", "entity.zombie_villager.converted", "entity.zombie_villager.cure"
        );
        map.put("damage.hit", "entity.generic.hurt");
        map.put("dig.cloth", "block.wool.break");
        map.put("dig.grass", "block.grass.break");
        map.put("dig.gravel", "block.gravel.break");
        map.put("dig.sand", "block.sand.break");
        map.put("dig.snow", "block.snow.break");
        map.put("dig.stone", "block.stone.break");
        map.put("dig.wood", "block.wood.break");
        map.put("liquid.splash", "entity.generic.splash");
        map.put("liquid.swim", "entity.generic.swim");
        map.put("minecart.base", "entity.minecart.riding");
        map.put("minecart.inside", "entity.minecart.inside");
        map.put("mob.bat.death", "entity.bat.death");
        map.put("mob.bat.hurt", "entity.bat.hurt");
        map.put("mob.bat.idle", "entity.bat.ambient");
        map.put("mob.bat.takeoff", "entity.bat.takeoff");
        map.put("mob.chicken.hurt", "entity.chicken.hurt");
        map.put("mob.chicken.plop", "entity.chicken.egg");
        map.put("mob.chicken.say", "entity.chicken.ambient");
        map.put("mob.chicken.step", "entity.chicken.step");
        map.put("mob.cow.hurt", "entity.cow.hurt");
        map.put("mob.cow.say", "entity.cow.ambient");
        map.put("mob.cow.step", "entity.cow.step");
        map.put("mob.creeper.death", "entity.creeper.death");
        map.put("mob.creeper.say", "entity.creeper.hurt");
        map.put("mob.enderdragon.end", "entity.ender_dragon.death");
        map.put("mob.enderdragon.growl", "entity.ender_dragon.growl");
        map.put("mob.enderdragon.hit", "entity.ender_dragon.hurt");
        map.put("mob.enderdragon.wings", "entity.ender_dragon.flap");
        map.put("mob.endermen.scream", "entity.enderman.scream");
        map.put("mob.endermen.stare", "entity.enderman.stare");
        map.put("mob.pig.death", "entity.pig.death");
        map.put("mob.pig.say", "entity.pig.ambient");
        map.put("mob.pig.step", "entity.pig.step");
        map.put("mob.sheep.say", "entity.sheep.ambient");
        map.put("mob.sheep.shear", "entity.sheep.shear");
        map.put("mob.sheep.step", "entity.sheep.step");
        map.put("mob.skeleton.death", "entity.skeleton.death");
        map.put("mob.skeleton.hurt", "entity.skeleton.hurt");
        map.put("mob.skeleton.say", "entity.skeleton.ambient");
        map.put("mob.skeleton.step", "entity.skeleton.step");
        map.put("mob.spider.death", "entity.spider.death");
        map.put("mob.spider.say", "entity.spider.ambient");
        map.put("mob.spider.step", "entity.spider.step");
        map.put("mob.wither.death", "entity.wither.death");
        map.put("mob.wither.hurt", "entity.wither.hurt");
        map.put("mob.wither.idle", "entity.wither.ambient");
        map.put("mob.wither.shoot", "entity.wither.shoot");
        map.put("mob.wither.spawn", "entity.wither.spawn");
        map.put("mob.wolf.step", "entity.wolf.step");
        map.put("mob.zombie.death", "entity.zombie.death");
        map.put("mob.zombie.hurt", "entity.zombie.hurt");
        map.put("mob.zombie.infect", "entity.zombie.infect");
        map.put("mob.zombie.remedy", "entity.zombie_villager.cure");
        map.put("mob.zombie.say", "entity.zombie.ambient");
        map.put("mob.zombie.step", "entity.zombie.step");
        map.put("mob.zombie.unfect", "entity.zombie_villager.converted");
        map.put("random.anvil_break", "block.anvil.destroy");
        map.put("random.anvil_land", "block.anvil.land");
        map.put("random.anvil_use", "block.anvil.use");
        map.put("random.levelup", "entity.player.levelup");
        map.put("step.sand", "block.sand.step");
        map.put("step.snow", "block.snow.step");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyParticlesMap(map);
        putSame(map, "angry_villager", "happy_villager", "witch");
        map.put("angryVillager", "angry_villager");
        map.put("happyVillager", "happy_villager");
        map.put("witchMagic", "witch");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/anvil", "blocks/beacon", "blocks/carrots", "blocks/cobblestone_wall", "blocks/flower_pot", "blocks/mossy_cobblestone_wall", "blocks/oak_button", "blocks/potatoes",
                "entities/bat", "entities/witch", "entities/wither"
        );
        map.put("entities/wither_boss", "entities/wither");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyStructuresMap(map);
        putSame(map, "swamp_hut");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft132PlatformImpl.applyCommandsMap(map);
        putSame(map, "clear", "difficulty", "gamerule", "spawnpoint", "weather");
    }

    static class BlocksImpl extends Minecraft131PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> anvil() {
            return get("anvil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beacon() {
            return get("beacon");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> carrots() {
            return get("carrots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobblestoneWall() {
            return get("cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> commandBlock() {
            return get("command_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> flowerPot() {
            return get("flower_pot");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall() {
            return get("mossy_cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakButton() {
            return get("oak_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> potatoes() {
            return get("potatoes");
        }

    }

    static class ItemsImpl extends Minecraft131PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> anvil() {
            return get("anvil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bakedPotato() {
            return get("baked_potato");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> batSpawnEgg() {
            return get("bat_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beacon() {
            return get("beacon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> carrot() {
            return get("carrot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> carrotOnAStick() {
            return get("carrot_on_a_stick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobblestoneWall() {
            return get("cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> commandBlock() {
            return get("command_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creeperHead() {
            return get("creeper_head");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowerPot() {
            return get("flower_pot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenCarrot() {
            return get("golden_carrot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> itemFrame() {
            return get("item_frame");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> map() {
            return get("map");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall() {
            return get("mossy_cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherStar() {
            return get("nether_star");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakButton() {
            return get("oak_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> playerHead() {
            return get("player_head");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poisonousPotato() {
            return get("poisonous_potato");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potato() {
            return get("potato");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pumpkinPie() {
            return get("pumpkin_pie");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skeletonSkull() {
            return get("skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witchSpawnEgg() {
            return get("witch_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherSkeletonSkull() {
            return get("wither_skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieHead() {
            return get("zombie_head");
        }

    }

    static class EntitiesImpl extends Minecraft121PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bat() {
            return get("bat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> itemFrame() {
            return get("item_frame");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> witch() {
            return get("witch");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> wither() {
            return get("wither");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> witherSkull() {
            return get("wither_skull");
        }

    }

    static class SoundsImpl extends Minecraft131PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilDestroy() {
            return get("block.anvil.destroy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilLand() {
            return get("block.anvil.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilUse() {
            return get("block.anvil.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrassBreak() {
            return get("block.grass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGravelBreak() {
            return get("block.gravel.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandBreak() {
            return get("block.sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandStep() {
            return get("block.sand.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnowBreak() {
            return get("block.snow.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnowStep() {
            return get("block.snow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStoneBreak() {
            return get("block.stone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodBreak() {
            return get("block.wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoolBreak() {
            return get("block.wool.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBatAmbient() {
            return get("entity.bat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBatDeath() {
            return get("entity.bat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBatHurt() {
            return get("entity.bat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBatTakeoff() {
            return get("entity.bat.takeoff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenStep() {
            return get("entity.chicken.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowStep() {
            return get("entity.cow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonDeath() {
            return get("entity.ender_dragon.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonFlap() {
            return get("entity.ender_dragon.flap");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonGrowl() {
            return get("entity.ender_dragon.growl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonHurt() {
            return get("entity.ender_dragon.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermanScream() {
            return get("entity.enderman.scream");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermanStare() {
            return get("entity.enderman.stare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericSplash() {
            return get("entity.generic.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericSwim() {
            return get("entity.generic.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMinecartInside() {
            return get("entity.minecart.inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMinecartRiding() {
            return get("entity.minecart.riding");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigStep() {
            return get("entity.pig.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerLevelup() {
            return get("entity.player.levelup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySheepShear() {
            return get("entity.sheep.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySheepStep() {
            return get("entity.sheep.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonDeath() {
            return get("entity.skeleton.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonStep() {
            return get("entity.skeleton.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySpiderStep() {
            return get("entity.spider.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherAmbient() {
            return get("entity.wither.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherDeath() {
            return get("entity.wither.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherHurt() {
            return get("entity.wither.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherShoot() {
            return get("entity.wither.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherSpawn() {
            return get("entity.wither.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfStep() {
            return get("entity.wolf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieInfect() {
            return get("entity.zombie.infect");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieStep() {
            return get("entity.zombie.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerConverted() {
            return get("entity.zombie_villager.converted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerCure() {
            return get("entity.zombie_villager.cure");
        }

    }

    static class ParticlesImpl extends Minecraft100PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> angryVillager() {
            return get("angry_villager");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> happyVillager() {
            return get("happy_villager");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> witch() {
            return get("witch");
        }

    }

    static class LootsImpl extends Minecraft131PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAnvil() {
            return get("blocks/anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBeacon() {
            return get("blocks/beacon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCarrots() {
            return get("blocks/carrots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCobblestoneWall() {
            return get("blocks/cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFlowerPot() {
            return get("blocks/flower_pot");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall() {
            return get("blocks/mossy_cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOakButton() {
            return get("blocks/oak_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPotatoes() {
            return get("blocks/potatoes");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesBat() {
            return get("entities/bat");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesWitch() {
            return get("entities/witch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesWither() {
            return get("entities/wither");
        }

    }

    static class StructuresImpl extends Minecraft131PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> swampHut() {
            return get("swamp_hut");
        }

    }

    static class CommandsImpl extends Minecraft132PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> clear() {
            return get("clear");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> difficulty() {
            return get("difficulty");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> gamerule() {
            return get("gamerule");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> spawnpoint() {
            return get("spawnpoint");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> weather() {
            return get("weather");
        }

    }

    static class ImagesImpl extends Minecraft131PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armorCloth1B() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armorCloth2B() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armorWitherarmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiBeacon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiRepair() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscBeacon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobBat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobSkeletonWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobVillagerWitch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobWitherInvul() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobWolfCollar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobZombieVillager() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft131PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAnvil() {
            return get("models/block/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeacon() {
            return get("models/block/beacon.json");
        }

        @Override
        public @Nullable Resource<Model> blockCarrots() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCommandBlock() {
            return get("models/block/command_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPot() {
            return get("models/block/flower_pot.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakButton() {
            return get("models/block/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockPotatoes() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAnvil() {
            return get("models/item/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> itemBakedPotato() {
            return get("models/item/baked_potato.json");
        }

        @Override
        public @Nullable Resource<Model> itemBatSpawnEgg() {
            return get("models/item/bat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeacon() {
            return get("models/item/beacon.json");
        }

        @Override
        public @Nullable Resource<Model> itemCarrot() {
            return get("models/item/carrot.json");
        }

        @Override
        public @Nullable Resource<Model> itemCarrotOnAStick() {
            return get("models/item/carrot_on_a_stick.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobblestoneWall() {
            return get("models/item/cobblestone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemCommandBlock() {
            return get("models/item/command_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemCreeperHead() {
            return get("models/item/creeper_head.json");
        }

        @Override
        public @Nullable Resource<Model> itemFlowerPot() {
            return get("models/item/flower_pot.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenCarrot() {
            return get("models/item/golden_carrot.json");
        }

        @Override
        public @Nullable Resource<Model> itemItemFrame() {
            return get("models/item/item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> itemMap() {
            return get("models/item/map.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyCobblestoneWall() {
            return get("models/item/mossy_cobblestone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherStar() {
            return get("models/item/nether_star.json");
        }

        @Override
        public @Nullable Resource<Model> itemOakButton() {
            return get("models/item/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemPlayerHead() {
            return get("models/item/player_head.json");
        }

        @Override
        public @Nullable Resource<Model> itemPoisonousPotato() {
            return get("models/item/poisonous_potato.json");
        }

        @Override
        public @Nullable Resource<Model> itemPotato() {
            return get("models/item/potato.json");
        }

        @Override
        public @Nullable Resource<Model> itemPumpkinPie() {
            return get("models/item/pumpkin_pie.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkeletonSkull() {
            return get("models/item/skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> itemWitchSpawnEgg() {
            return get("models/item/witch_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemWitherSkeletonSkull() {
            return get("models/item/wither_skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombieHead() {
            return get("models/item/zombie_head.json");
        }

    }

    static class BlockSoundsImpl extends Minecraft100PlatformImpl.BlockSoundsImpl implements BlockSounds {

        public BlockSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockSound> place() {
            return this.nexo.createKey("minecraft", "place");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft100PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> ambient() {
            return this.nexo.createKey("minecraft", "ambient");
        }

    }

    static class ModelTransformsImpl extends Minecraft100PlatformImpl.ModelTransformsImpl implements ModelTransforms {

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.nexo.createKey("minecraft", "fixed");
        }

    }

}
