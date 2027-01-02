package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft188Platform;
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

public final class Minecraft190PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft190Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft188Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft180Platform.Commands commands;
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
    private @Nullable BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable FluidSounds fluidSounds;
    private @Nullable SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft190PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.9";
    }

    @Override
    public int dataVersion() {
        return 169;
    }

    @Override
    public int assetVersion() {
        return 2;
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
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft188Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft188PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft180PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new SoundChannelsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(449, Minecraft190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(624, Minecraft190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(110, Minecraft190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(547, Minecraft190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(70, Minecraft190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(433, Minecraft190PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(92, Minecraft188PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(10, Minecraft190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(52, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(10, Minecraft190PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "beetroots", "chain_command_block", "chorus_flower", "chorus_plant", "dirt_path", "end_gateway", "end_rod", "end_stone_bricks",
                "frosted_ice", "purpur_block", "purpur_pillar", "purpur_slab", "purpur_stairs", "repeating_command_block", "structure_block"
        );
        map.put("end_bricks", "end_stone_bricks");
        map.put("grass_path", "dirt_path");
        map.put("purpur_double_slab", "purpur_slab");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyItemsMap(map);
        removeAll(map,
                "bat_spawn_egg", "blaze_spawn_egg", "cave_spider_spawn_egg", "chicken_spawn_egg", "cow_spawn_egg", "creeper_spawn_egg", "ender_dragon_spawn_egg", "enderman_spawn_egg",
                "endermite_spawn_egg", "ghast_spawn_egg", "guardian_spawn_egg", "horse_spawn_egg", "iron_golem_spawn_egg", "magma_cube_spawn_egg", "mooshroom_spawn_egg", "ocelot_spawn_egg",
                "pig_spawn_egg", "rabbit_spawn_egg", "sheep_spawn_egg", "silverfish_spawn_egg", "skeleton_spawn_egg", "slime_spawn_egg", "snow_golem_spawn_egg", "spider_spawn_egg",
                "squid_spawn_egg", "villager_spawn_egg", "witch_spawn_egg", "wolf_spawn_egg", "zombie_spawn_egg", "zombified_piglin_spawn_egg"
        );
        putSame(map,
                "acacia_boat", "beetroot", "beetroot_seeds", "beetroot_soup", "birch_boat", "chain_command_block", "chorus_flower", "chorus_fruit",
                "chorus_plant", "dark_oak_boat", "dirt_path", "dragon_breath", "elytra", "end_crystal", "end_rod", "end_stone_bricks",
                "jungle_boat", "lingering_potion", "popped_chorus_fruit", "purpur_block", "purpur_pillar", "purpur_slab", "purpur_stairs", "repeating_command_block",
                "shield", "spectral_arrow", "splash_potion", "spruce_boat", "tipped_arrow"
        );
        map.put("chorus_fruit_popped", "popped_chorus_fruit");
        map.put("end_bricks", "end_stone_bricks");
        map.put("grass_path", "dirt_path");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft182PlatformImpl.applyEntitiesMap(map);
        putSame(map, "dragon_fireball", "experience_orb", "shulker");
        map.put("Dragon Fireball", "dragon_fireball");
        map.put("Shulker", "shulker");
        map.put("XPOrb", "experience_orb");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applySoundsMap(map);
        removeAll(map,
                "ambient.cave.cave", "ambient.weather.rain", "ambient.weather.thunder", "creeper.primed", "dig.cloth", "dig.glass", "dig.grass", "dig.gravel",
                "dig.sand", "dig.snow", "dig.stone", "dig.wood", "fire.fire", "fire.ignite", "fireworks.blast", "fireworks.blast_far",
                "fireworks.largeBlast", "fireworks.largeBlast_far", "fireworks.launch", "fireworks.twinkle", "fireworks.twinkle_far", "game.hostile.die", "game.hostile.hurt", "game.hostile.hurt.fall.big",
                "game.hostile.hurt.fall.small", "game.hostile.swim", "game.hostile.swim.splash", "game.neutral.die", "game.neutral.hurt", "game.neutral.hurt.fall.big", "game.neutral.hurt.fall.small", "game.neutral.swim",
                "game.neutral.swim.splash", "game.player.die", "game.player.hurt", "game.player.hurt.fall.big", "game.player.hurt.fall.small", "game.player.swim", "game.player.swim.splash", "game.potion.smash",
                "game.tnt.primed", "gui.button.press", "item.fireCharge.use", "liquid.lava", "liquid.lavapop", "liquid.water", "minecart.base", "minecart.inside",
                "mob.bat.death", "mob.bat.hurt", "mob.bat.idle", "mob.bat.loop", "mob.bat.takeoff", "mob.blaze.breathe", "mob.blaze.death", "mob.blaze.hit",
                "mob.cat.hiss", "mob.cat.hitt", "mob.cat.meow", "mob.cat.purr", "mob.cat.purreow", "mob.chicken.hurt", "mob.chicken.plop", "mob.chicken.say",
                "mob.chicken.step", "mob.cow.hurt", "mob.cow.say", "mob.cow.step", "mob.creeper.death", "mob.creeper.say", "mob.enderdragon.end", "mob.enderdragon.growl",
                "mob.enderdragon.hit", "mob.enderdragon.wings", "mob.endermen.death", "mob.endermen.hit", "mob.endermen.idle", "mob.endermen.portal", "mob.endermen.scream", "mob.endermen.stare",
                "mob.ghast.affectionate_scream", "mob.ghast.charge", "mob.ghast.death", "mob.ghast.fireball", "mob.ghast.moan", "mob.ghast.scream", "mob.guardian.attack", "mob.guardian.curse",
                "mob.guardian.death", "mob.guardian.elder.death", "mob.guardian.elder.hit", "mob.guardian.elder.idle", "mob.guardian.flop", "mob.guardian.hit", "mob.guardian.idle", "mob.guardian.land.death",
                "mob.guardian.land.hit", "mob.guardian.land.idle", "mob.horse.angry", "mob.horse.armor"
        );
        removeAll(map,
                "mob.horse.breathe", "mob.horse.death", "mob.horse.donkey.angry", "mob.horse.donkey.death", "mob.horse.donkey.hit", "mob.horse.donkey.idle", "mob.horse.gallop", "mob.horse.hit",
                "mob.horse.idle", "mob.horse.jump", "mob.horse.land", "mob.horse.leather", "mob.horse.skeleton.death", "mob.horse.skeleton.hit", "mob.horse.skeleton.idle", "mob.horse.soft",
                "mob.horse.wood", "mob.horse.zombie.death", "mob.horse.zombie.hit", "mob.horse.zombie.idle", "mob.irongolem.death", "mob.irongolem.hit", "mob.irongolem.throw", "mob.irongolem.walk",
                "mob.magmacube.big", "mob.magmacube.jump", "mob.magmacube.small", "mob.pig.death", "mob.pig.say", "mob.pig.step", "mob.rabbit.death", "mob.rabbit.hop",
                "mob.rabbit.hurt", "mob.rabbit.idle", "mob.sheep.say", "mob.sheep.shear", "mob.sheep.step", "mob.silverfish.hit", "mob.silverfish.kill", "mob.silverfish.say",
                "mob.silverfish.step", "mob.skeleton.death", "mob.skeleton.hurt", "mob.skeleton.say", "mob.skeleton.step", "mob.slime.attack", "mob.spider.death", "mob.spider.say",
                "mob.spider.step", "mob.villager.death", "mob.villager.haggle", "mob.villager.hit", "mob.villager.idle", "mob.villager.no", "mob.villager.yes", "mob.wither.death",
                "mob.wither.hurt", "mob.wither.idle", "mob.wither.shoot", "mob.wither.spawn", "mob.wolf.bark", "mob.wolf.death", "mob.wolf.growl", "mob.wolf.howl",
                "mob.wolf.hurt", "mob.wolf.panting", "mob.wolf.shake", "mob.wolf.step", "mob.wolf.whine", "mob.zombie.death", "mob.zombie.hurt", "mob.zombie.infect",
                "mob.zombie.metal", "mob.zombie.remedy", "mob.zombie.say", "mob.zombie.step", "mob.zombie.unfect", "mob.zombie.wood", "mob.zombie.woodbreak", "mob.zombiepig.zpig",
                "mob.zombiepig.zpigangry", "mob.zombiepig.zpigdeath", "mob.zombiepig.zpighurt", "music.game.creative", "music.game.end", "music.game.end.credits", "music.game.end.dragon", "note.bass",
                "note.bassattack", "note.bd", "note.harp", "note.hat", "note.pling", "note.snare", "portal.portal", "portal.travel",
                "portal.trigger", "random.anvil_break", "random.anvil_land", "random.anvil_use"
        );
        removeAll(map,
                "random.bow", "random.bowhit", "random.break", "random.burp", "random.chestclosed", "random.chestopen", "random.click", "random.door_close",
                "random.door_open", "random.drink", "random.eat", "random.explode", "random.fizz", "random.levelup", "random.orb", "random.pop",
                "random.splash", "random.successful_hit", "records.11", "records.13", "records.blocks", "records.cat", "records.chirp", "records.far",
                "records.mall", "records.mellohi", "records.stal", "records.strad", "records.wait", "records.ward", "step.cloth", "step.grass",
                "step.gravel", "step.ladder", "step.sand", "step.snow", "step.stone", "step.wood", "tile.piston.in", "tile.piston.out"
        );
        putSame(map,
                "block.anvil.break", "block.anvil.fall", "block.anvil.hit", "block.anvil.place", "block.anvil.step", "block.brewing_stand.brew", "block.chest.close", "block.chest.locked",
                "block.chest.open", "block.chorus_flower.death", "block.chorus_flower.grow", "block.comparator.click", "block.dispenser.fail", "block.dispenser.launch", "block.end_gateway.spawn", "block.fence_gate.close",
                "block.fence_gate.open", "block.fire.extinguish", "block.furnace.fire_crackle", "block.glass.fall", "block.glass.hit", "block.glass.place", "block.glass.step", "block.grass.fall",
                "block.grass.hit", "block.grass.place", "block.gravel.fall", "block.gravel.hit", "block.gravel.place", "block.iron_door.close", "block.iron_door.open", "block.iron_trapdoor.close",
                "block.iron_trapdoor.open", "block.ladder.break", "block.ladder.fall", "block.ladder.hit", "block.ladder.place", "block.lever.click", "block.lily_pad.place", "block.metal.break",
                "block.metal.fall", "block.metal.hit", "block.metal.place", "block.metal.step", "block.metal_pressure_plate.click_off", "block.metal_pressure_plate.click_on", "block.redstone_torch.burnout", "block.sand.fall",
                "block.sand.hit", "block.sand.place", "block.slime_block.break", "block.slime_block.fall", "block.slime_block.hit", "block.slime_block.place", "block.slime_block.step", "block.snow.fall",
                "block.snow.hit", "block.snow.place", "block.stone.fall", "block.stone.hit", "block.stone.place", "block.stone_button.click_off", "block.stone_button.click_on", "block.stone_pressure_plate.click_off",
                "block.stone_pressure_plate.click_on", "block.tripwire.attach", "block.tripwire.click_off", "block.tripwire.click_on", "block.tripwire.detach", "block.wood.fall", "block.wood.hit", "block.wood.place",
                "block.wooden_button.click_off", "block.wooden_button.click_on", "block.wooden_pressure_plate.click_off", "block.wooden_pressure_plate.click_on", "block.wooden_trapdoor.close", "block.wooden_trapdoor.open", "block.wool.fall", "block.wool.hit",
                "block.wool.place", "enchant.thorns.hit", "entity.armor_stand.break", "entity.armor_stand.fall", "entity.armor_stand.hit", "entity.armor_stand.place", "entity.blaze.burn", "entity.blaze.shoot",
                "entity.cat.death", "entity.chicken.death", "entity.cow.death", "entity.cow.milk", "entity.donkey.chest", "entity.dragon_fireball.explode", "entity.egg.throw", "entity.elder_guardian.ambient_land",
                "entity.elder_guardian.death_land", "entity.elder_guardian.hurt_land", "entity.ender_dragon.ambient", "entity.ender_dragon.shoot"
        );
        putSame(map,
                "entity.ender_eye.launch", "entity.ender_pearl.throw", "entity.endermite.ambient", "entity.endermite.death", "entity.endermite.hurt", "entity.endermite.step", "entity.experience_bottle.throw", "entity.firework_rocket.shoot",
                "entity.fishing_bobber.throw", "entity.generic.burn", "entity.generic.extinguish_fire", "entity.horse.eat", "entity.item_frame.add_item", "entity.item_frame.break", "entity.item_frame.place", "entity.item_frame.remove_item",
                "entity.item_frame.rotate_item", "entity.leash_knot.break", "entity.leash_knot.place", "entity.lightning_bolt.impact", "entity.lingering_potion.throw", "entity.magma_cube.death", "entity.magma_cube.death_small", "entity.magma_cube.hurt",
                "entity.magma_cube.hurt_small", "entity.mooshroom.shear", "entity.mule.ambient", "entity.mule.death", "entity.mule.hurt", "entity.painting.break", "entity.painting.place", "entity.pig.hurt",
                "entity.pig.saddle", "entity.player.attack.crit", "entity.player.attack.knockback", "entity.player.attack.nodamage", "entity.player.attack.strong", "entity.player.attack.sweep", "entity.player.attack.weak", "entity.player.breath",
                "entity.rabbit.attack", "entity.sheep.death", "entity.sheep.hurt", "entity.shulker.ambient", "entity.shulker.close", "entity.shulker.death", "entity.shulker.hurt", "entity.shulker.hurt_closed",
                "entity.shulker.open", "entity.shulker.shoot", "entity.shulker.teleport", "entity.shulker_bullet.hit", "entity.shulker_bullet.hurt", "entity.skeleton.shoot", "entity.slime.death", "entity.slime.death_small",
                "entity.slime.hurt", "entity.slime.hurt_small", "entity.slime.jump", "entity.slime.jump_small", "entity.slime.squish", "entity.slime.squish_small", "entity.snow_golem.ambient", "entity.snow_golem.death",
                "entity.snow_golem.hurt", "entity.snow_golem.shoot", "entity.snowball.throw", "entity.spider.hurt", "entity.splash_potion.throw", "entity.squid.ambient", "entity.squid.death", "entity.squid.hurt",
                "entity.witch.ambient", "entity.witch.death", "entity.witch.drink", "entity.witch.hurt", "entity.witch.throw", "entity.wither.break_block", "entity.zombie_villager.ambient", "entity.zombie_villager.death",
                "entity.zombie_villager.hurt", "entity.zombie_villager.step", "item.armor.equip_chain", "item.armor.equip_diamond", "item.armor.equip_generic", "item.armor.equip_gold", "item.armor.equip_iron", "item.armor.equip_leather",
                "item.bottle.fill", "item.bottle.fill_dragonbreath", "item.bucket.empty", "item.bucket.empty_lava", "item.bucket.fill", "item.bucket.fill_lava", "item.chorus_fruit.teleport", "item.elytra.flying",
                "item.hoe.till", "item.shield.block", "item.shield.break", "item.shovel.flatten"
        );
        putSame(map, "weather.rain");
        map.put("block.cloth.break", "block.wool.break");
        map.put("block.cloth.fall", "block.wool.fall");
        map.put("block.cloth.hit", "block.wool.hit");
        map.put("block.cloth.place", "block.wool.place");
        map.put("block.cloth.step", "block.wool.step");
        map.put("block.enderchest.close", "block.ender_chest.close");
        map.put("block.enderchest.open", "block.ender_chest.open");
        map.put("block.metal_pressureplate.click_off", "block.metal_pressure_plate.click_off");
        map.put("block.metal_pressureplate.click_on", "block.metal_pressure_plate.click_on");
        map.put("block.note.basedrum", "block.note_block.basedrum");
        map.put("block.note.bass", "block.note_block.bass");
        map.put("block.note.harp", "block.note_block.harp");
        map.put("block.note.hat", "block.note_block.hat");
        map.put("block.note.pling", "block.note_block.pling");
        map.put("block.note.snare", "block.note_block.snare");
        map.put("block.slime.break", "block.slime_block.break");
        map.put("block.slime.fall", "block.slime_block.fall");
        map.put("block.slime.hit", "block.slime_block.hit");
        map.put("block.slime.place", "block.slime_block.place");
        map.put("block.slime.step", "block.slime_block.step");
        map.put("block.stone_pressureplate.click_off", "block.stone_pressure_plate.click_off");
        map.put("block.stone_pressureplate.click_on", "block.stone_pressure_plate.click_on");
        map.put("block.waterlily.place", "block.lily_pad.place");
        map.put("block.wood_button.click_off", "block.wooden_button.click_off");
        map.put("block.wood_button.click_on", "block.wooden_button.click_on");
        map.put("block.wood_pressureplate.click_off", "block.wooden_pressure_plate.click_off");
        map.put("block.wood_pressureplate.click_on", "block.wooden_pressure_plate.click_on");
        map.put("entity.armorstand.break", "entity.armor_stand.break");
        map.put("entity.armorstand.fall", "entity.armor_stand.fall");
        map.put("entity.armorstand.hit", "entity.armor_stand.hit");
        map.put("entity.armorstand.place", "entity.armor_stand.place");
        map.put("entity.bobber.splash", "entity.fishing_bobber.splash");
        map.put("entity.bobber.throw", "entity.fishing_bobber.throw");
        map.put("entity.enderdragon.ambient", "entity.ender_dragon.ambient");
        map.put("entity.enderdragon.death", "entity.ender_dragon.death");
        map.put("entity.enderdragon.flap", "entity.ender_dragon.flap");
        map.put("entity.enderdragon.growl", "entity.ender_dragon.growl");
        map.put("entity.enderdragon.hurt", "entity.ender_dragon.hurt");
        map.put("entity.enderdragon.shoot", "entity.ender_dragon.shoot");
        map.put("entity.enderdragon_fireball.explode", "entity.dragon_fireball.explode");
        map.put("entity.endereye.launch", "entity.ender_eye.launch");
        map.put("entity.endermen.ambient", "entity.enderman.ambient");
        map.put("entity.endermen.death", "entity.enderman.death");
        map.put("entity.endermen.hurt", "entity.enderman.hurt");
        map.put("entity.endermen.scream", "entity.enderman.scream");
        map.put("entity.endermen.stare", "entity.enderman.stare");
        map.put("entity.endermen.teleport", "entity.enderman.teleport");
        map.put("entity.enderpearl.throw", "entity.ender_pearl.throw");
        map.put("entity.experience_orb.touch", "entity.experience_orb.pickup");
        map.put("entity.firework.blast", "entity.firework_rocket.blast");
        map.put("entity.firework.blast_far", "entity.firework_rocket.blast_far");
        map.put("entity.firework.large_blast", "entity.firework_rocket.large_blast");
        map.put("entity.firework.large_blast_far", "entity.firework_rocket.large_blast_far");
        map.put("entity.firework.launch", "entity.firework_rocket.launch");
        map.put("entity.firework.shoot", "entity.firework_rocket.shoot");
        map.put("entity.firework.twinkle", "entity.firework_rocket.twinkle");
        map.put("entity.firework.twinkle_far", "entity.firework_rocket.twinkle_far");
        map.put("entity.irongolem.attack", "entity.iron_golem.attack");
        map.put("entity.irongolem.death", "entity.iron_golem.death");
        map.put("entity.irongolem.hurt", "entity.iron_golem.hurt");
        map.put("entity.irongolem.step", "entity.iron_golem.step");
        map.put("entity.itemframe.add_item", "entity.item_frame.add_item");
        map.put("entity.itemframe.break", "entity.item_frame.break");
        map.put("entity.itemframe.place", "entity.item_frame.place");
        map.put("entity.itemframe.remove_item", "entity.item_frame.remove_item");
        map.put("entity.itemframe.rotate_item", "entity.item_frame.rotate_item");
        map.put("entity.leashknot.break", "entity.leash_knot.break");
        map.put("entity.leashknot.place", "entity.leash_knot.place");
        map.put("entity.lightning.impact", "entity.lightning_bolt.impact");
        map.put("entity.lightning.thunder", "entity.lightning_bolt.thunder");
        map.put("entity.lingeringpotion.throw", "entity.lingering_potion.throw");
        map.put("entity.magmacube.death", "entity.magma_cube.death");
        map.put("entity.magmacube.hurt", "entity.magma_cube.hurt");
        map.put("entity.magmacube.jump", "entity.magma_cube.jump");
        map.put("entity.magmacube.squish", "entity.magma_cube.squish");
        map.put("entity.small_magmacube.death", "entity.magma_cube.death_small");
        map.put("entity.small_magmacube.hurt", "entity.magma_cube.hurt_small");
        map.put("entity.small_magmacube.squish", "entity.magma_cube.squish_small");
        map.put("entity.small_slime.death", "entity.slime.death_small");
        map.put("entity.small_slime.hurt", "entity.slime.hurt_small");
        map.put("entity.small_slime.jump", "entity.slime.jump_small");
        map.put("entity.small_slime.squish", "entity.slime.squish_small");
        map.put("entity.snowman.ambient", "entity.snow_golem.ambient");
        map.put("entity.snowman.death", "entity.snow_golem.death");
        map.put("entity.snowman.hurt", "entity.snow_golem.hurt");
        map.put("entity.snowman.shoot", "entity.snow_golem.shoot");
        map.put("entity.villager.trading", "entity.villager.trade");
        map.put("entity.zombie.attack_door_wood", "entity.zombie.attack_wooden_door");
        map.put("entity.zombie.break_door_wood", "entity.zombie.break_wooden_door");
        map.put("entity.zombie_pig.ambient", "entity.zombified_piglin.ambient");
        map.put("entity.zombie_pig.angry", "entity.zombified_piglin.angry");
        map.put("entity.zombie_pig.death", "entity.zombified_piglin.death");
        map.put("entity.zombie_pig.hurt", "entity.zombified_piglin.hurt");
        map.put("record.11", "music_disc.11");
        map.put("record.13", "music_disc.13");
        map.put("record.blocks", "music_disc.blocks");
        map.put("record.cat", "music_disc.cat");
        map.put("record.chirp", "music_disc.chirp");
        map.put("record.far", "music_disc.far");
        map.put("record.mall", "music_disc.mall");
        map.put("record.mellohi", "music_disc.mellohi");
        map.put("record.stal", "music_disc.stal");
        map.put("record.strad", "music_disc.strad");
        map.put("record.wait", "music_disc.wait");
        map.put("record.ward", "music_disc.ward");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyParticlesMap(map);
        removeAll(map, "blockcrack_", "blockdust_", "iconcrack_");
        putSame(map, "damage_indicator", "dragon_breath", "end_rod", "sweep_attack");
        map.put("blockcrack", "block");
        map.put("blockdust", "block");
        map.put("damageIndicator", "damage_indicator");
        map.put("dragonbreath", "dragon_breath");
        map.put("endRod", "end_rod");
        map.put("iconcrack", "item");
        map.put("sweepAttack", "sweep_attack");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyLootsMap(map);
        removeAll(map, "chests/jungle_temple_dispenser", "entities/armor_stand", "entities/ender_dragon", "entities/villager", "entities/wither", "entities/wither_boss");
        putSame(map,
                "blocks/beetroots", "blocks/chorus_flower", "blocks/chorus_plant", "blocks/dirt_path", "blocks/end_rod", "blocks/end_stone_bricks", "blocks/frosted_ice", "blocks/purpur_block",
                "blocks/purpur_pillar", "blocks/purpur_slab", "blocks/purpur_stairs", "chests/end_city_treasure", "chests/igloo_chest", "entities/elder_guardian", "entities/sheep/black", "entities/sheep/blue",
                "entities/sheep/brown", "entities/sheep/cyan", "entities/sheep/gray", "entities/sheep/green", "entities/sheep/light_blue", "entities/sheep/light_gray", "entities/sheep/lime", "entities/sheep/magenta",
                "entities/sheep/orange", "entities/sheep/pink", "entities/sheep/purple", "entities/sheep/red", "entities/sheep/white", "entities/sheep/yellow", "entities/shulker", "entities/skeleton_horse",
                "entities/wither_skeleton", "entities/zombie_horse"
        );
        map.put("entities/sheep/silver", "entities/sheep/light_gray");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "badlands_plateau", "dark_forest_hills", "desert_lakes", "giant_spruce_taiga", "giant_spruce_taiga_hills", "giant_tree_taiga", "giant_tree_taiga_hills", "gravelly_mountains",
                "modified_badlands_plateau", "modified_gravelly_mountains", "modified_jungle", "modified_jungle_edge", "modified_wooded_badlands_plateau", "mountain_edge", "mountains", "mushroom_field_shore",
                "shattered_savanna", "shattered_savanna_plateau", "snowy_mountains", "snowy_taiga_hills", "snowy_taiga_mountains", "snowy_tundra", "stone_shore", "swamp_hills",
                "taiga_mountains", "tall_birch_forest", "tall_birch_hills", "wooded_badlands_plateau", "wooded_hills", "wooded_mountains"
        );
        putSame(map, "the_void");
        map.put("beaches", "beach");
        map.put("cold_beach", "snowy_beach");
        map.put("extreme_hills", "windswept_hills");
        map.put("extreme_hills_with_trees", "windswept_forest");
        map.put("forest_hills", "forest");
        map.put("hell", "nether_wastes");
        map.put("ice_flats", "snowy_plains");
        map.put("ice_mountains", "snowy_plains");
        map.put("mesa", "badlands");
        map.put("mesa_clear_rock", "badlands");
        map.put("mesa_rock", "wooded_badlands");
        map.put("mushroom_island", "mushroom_fields");
        map.put("mushroom_island_shore", "mushroom_fields");
        map.put("mutated_birch_forest", "old_growth_birch_forest");
        map.put("mutated_birch_forest_hills", "old_growth_birch_forest");
        map.put("mutated_desert", "desert");
        map.put("mutated_extreme_hills", "windswept_gravelly_hills");
        map.put("mutated_extreme_hills_with_trees", "windswept_gravelly_hills");
        map.put("mutated_forest", "flower_forest");
        map.put("mutated_ice_flats", "ice_spikes");
        map.put("mutated_jungle", "jungle");
        map.put("mutated_jungle_edge", "sparse_jungle");
        map.put("mutated_mesa", "eroded_badlands");
        map.put("mutated_mesa_clear_rock", "badlands");
        map.put("mutated_mesa_rock", "wooded_badlands");
        map.put("mutated_plains", "sunflower_plains");
        map.put("mutated_redwood_taiga", "old_growth_spruce_taiga");
        map.put("mutated_redwood_taiga_hills", "old_growth_spruce_taiga");
        map.put("mutated_roofed_forest", "dark_forest");
        map.put("mutated_savanna", "windswept_savanna");
        map.put("mutated_savanna_rock", "windswept_savanna");
        map.put("mutated_swampland", "swamp");
        map.put("mutated_taiga", "taiga");
        map.put("mutated_taiga_cold", "snowy_taiga");
        map.put("redwood_taiga", "old_growth_pine_taiga");
        map.put("redwood_taiga_hills", "old_growth_pine_taiga");
        map.put("roofed_forest", "dark_forest");
        map.put("savanna_rock", "savanna_plateau");
        map.put("sky", "the_end");
        map.put("smaller_extreme_hills", "windswept_hills");
        map.put("stone_beach", "stony_shore");
        map.put("swampland", "swamp");
        map.put("taiga_cold", "snowy_taiga");
        map.put("taiga_cold_hills", "snowy_taiga");
        map.put("void", "the_void");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyStructuresMap(map);
        putSame(map, "end_city", "igloo");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyDataMap(map);
        map.put("generic.armor", "generic/armor");
        map.put("generic.attack_speed", "generic/attack_speed");
        map.put("generic.luck", "generic/luck");
    }

    static class BlocksImpl extends Minecraft180PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beetroots() {
            return get("beetroots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chainCommandBlock() {
            return get("chain_command_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chorusFlower() {
            return get("chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chorusPlant() {
            return get("chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dirtPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endGateway() {
            return get("end_gateway");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBricks() {
            return get("end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> frostedIce() {
            return get("frosted_ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurBlock() {
            return get("purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurPillar() {
            return get("purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurSlab() {
            return get("purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurStairs() {
            return get("purpur_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> repeatingCommandBlock() {
            return get("repeating_command_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> structureBlock() {
            return get("structure_block");
        }

    }

    static class ItemsImpl extends Minecraft180PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaBoat() {
            return get("acacia_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetroot() {
            return get("beetroot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetrootSeeds() {
            return get("beetroot_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetrootSoup() {
            return get("beetroot_soup");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchBoat() {
            return get("birch_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainCommandBlock() {
            return get("chain_command_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusFlower() {
            return get("chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusFruit() {
            return get("chorus_fruit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusPlant() {
            return get("chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakBoat() {
            return get("dark_oak_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dirtPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dragonBreath() {
            return get("dragon_breath");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> elytra() {
            return get("elytra");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endCrystal() {
            return get("end_crystal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBricks() {
            return get("end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleBoat() {
            return get("jungle_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lingeringPotion() {
            return get("lingering_potion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poppedChorusFruit() {
            return get("popped_chorus_fruit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurBlock() {
            return get("purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurPillar() {
            return get("purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurSlab() {
            return get("purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurStairs() {
            return get("purpur_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> repeatingCommandBlock() {
            return get("repeating_command_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shield() {
            return get("shield");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spectralArrow() {
            return get("spectral_arrow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> splashPotion() {
            return get("splash_potion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceBoat() {
            return get("spruce_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tippedArrow() {
            return get("tipped_arrow");
        }

    }

    static class EntitiesImpl extends Minecraft182PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> dragonFireball() {
            return get("dragon_fireball");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> experienceOrb() {
            return get("experience_orb");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> shulker() {
            return get("shulker");
        }

    }

    static class SoundsImpl extends Minecraft180PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilBreak() {
            return get("block.anvil.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilFall() {
            return get("block.anvil.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilHit() {
            return get("block.anvil.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilPlace() {
            return get("block.anvil.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAnvilStep() {
            return get("block.anvil.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew() {
            return get("block.brewing_stand.brew");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChestClose() {
            return get("block.chest.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChestLocked() {
            return get("block.chest.locked");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChestOpen() {
            return get("block.chest.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath() {
            return get("block.chorus_flower.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow() {
            return get("block.chorus_flower.grow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockComparatorClick() {
            return get("block.comparator.click");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDispenserFail() {
            return get("block.dispenser.fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDispenserLaunch() {
            return get("block.dispenser.launch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn() {
            return get("block.end_gateway.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFenceGateClose() {
            return get("block.fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFenceGateOpen() {
            return get("block.fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFireExtinguish() {
            return get("block.fire.extinguish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle() {
            return get("block.furnace.fire_crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGlassFall() {
            return get("block.glass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGlassHit() {
            return get("block.glass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGlassPlace() {
            return get("block.glass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGlassStep() {
            return get("block.glass.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrassFall() {
            return get("block.grass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrassHit() {
            return get("block.grass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrassPlace() {
            return get("block.grass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGravelFall() {
            return get("block.gravel.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGravelHit() {
            return get("block.gravel.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGravelPlace() {
            return get("block.gravel.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronDoorClose() {
            return get("block.iron_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronDoorOpen() {
            return get("block.iron_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose() {
            return get("block.iron_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen() {
            return get("block.iron_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLadderBreak() {
            return get("block.ladder.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLadderFall() {
            return get("block.ladder.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLadderHit() {
            return get("block.ladder.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLadderPlace() {
            return get("block.ladder.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeverClick() {
            return get("block.lever.click");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLilyPadPlace() {
            return get("block.lily_pad.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalBreak() {
            return get("block.metal.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalFall() {
            return get("block.metal.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalHit() {
            return get("block.metal.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalPlace() {
            return get("block.metal.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalStep() {
            return get("block.metal.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff() {
            return get("block.metal_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn() {
            return get("block.metal_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout() {
            return get("block.redstone_torch.burnout");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandFall() {
            return get("block.sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandHit() {
            return get("block.sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandPlace() {
            return get("block.sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak() {
            return get("block.slime_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall() {
            return get("block.slime_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit() {
            return get("block.slime_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace() {
            return get("block.slime_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep() {
            return get("block.slime_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnowFall() {
            return get("block.snow.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnowHit() {
            return get("block.snow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnowPlace() {
            return get("block.snow.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStoneFall() {
            return get("block.stone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStoneHit() {
            return get("block.stone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStonePlace() {
            return get("block.stone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff() {
            return get("block.stone_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn() {
            return get("block.stone_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff() {
            return get("block.stone_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn() {
            return get("block.stone_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTripwireAttach() {
            return get("block.tripwire.attach");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTripwireClickOff() {
            return get("block.tripwire.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTripwireClickOn() {
            return get("block.tripwire.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTripwireDetach() {
            return get("block.tripwire.detach");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodFall() {
            return get("block.wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodHit() {
            return get("block.wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodPlace() {
            return get("block.wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOff() {
            return get("block.wooden_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOn() {
            return get("block.wooden_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOff() {
            return get("block.wooden_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOn() {
            return get("block.wooden_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorClose() {
            return get("block.wooden_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorOpen() {
            return get("block.wooden_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoolFall() {
            return get("block.wool.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoolHit() {
            return get("block.wool.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWoolPlace() {
            return get("block.wool.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enchantThornsHit() {
            return get("enchant.thorns.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmorStandBreak() {
            return get("entity.armor_stand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmorStandFall() {
            return get("entity.armor_stand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmorStandHit() {
            return get("entity.armor_stand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmorStandPlace() {
            return get("entity.armor_stand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBlazeBurn() {
            return get("entity.blaze.burn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBlazeShoot() {
            return get("entity.blaze.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatDeath() {
            return get("entity.cat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenDeath() {
            return get("entity.chicken.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowDeath() {
            return get("entity.cow.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowMilk() {
            return get("entity.cow.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyChest() {
            return get("entity.donkey.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDragonFireballExplode() {
            return get("entity.dragon_fireball.explode");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEggThrow() {
            return get("entity.egg.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbientLand() {
            return get("entity.elder_guardian.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianDeathLand() {
            return get("entity.elder_guardian.death_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianHurtLand() {
            return get("entity.elder_guardian.hurt_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonAmbient() {
            return get("entity.ender_dragon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderDragonShoot() {
            return get("entity.ender_dragon.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderEyeLaunch() {
            return get("entity.ender_eye.launch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEnderPearlThrow() {
            return get("entity.ender_pearl.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermiteAmbient() {
            return get("entity.endermite.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermiteDeath() {
            return get("entity.endermite.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermiteHurt() {
            return get("entity.endermite.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEndermiteStep() {
            return get("entity.endermite.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityExperienceBottleThrow() {
            return get("entity.experience_bottle.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketShoot() {
            return get("entity.firework_rocket.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFishingBobberThrow() {
            return get("entity.fishing_bobber.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericBurn() {
            return get("entity.generic.burn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericExtinguishFire() {
            return get("entity.generic.extinguish_fire");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHorseEat() {
            return get("entity.horse.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityItemFrameAddItem() {
            return get("entity.item_frame.add_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityItemFrameBreak() {
            return get("entity.item_frame.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityItemFramePlace() {
            return get("entity.item_frame.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityItemFrameRemoveItem() {
            return get("entity.item_frame.remove_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityItemFrameRotateItem() {
            return get("entity.item_frame.rotate_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLeashKnotBreak() {
            return get("entity.leash_knot.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLeashKnotPlace() {
            return get("entity.leash_knot.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLightningBoltImpact() {
            return get("entity.lightning_bolt.impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityLingeringPotionThrow() {
            return get("entity.lingering_potion.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeath() {
            return get("entity.magma_cube.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeathSmall() {
            return get("entity.magma_cube.death_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurt() {
            return get("entity.magma_cube.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurtSmall() {
            return get("entity.magma_cube.hurt_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMooshroomShear() {
            return get("entity.mooshroom.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleAmbient() {
            return get("entity.mule.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleDeath() {
            return get("entity.mule.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleHurt() {
            return get("entity.mule.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPaintingBreak() {
            return get("entity.painting.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPaintingPlace() {
            return get("entity.painting.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigHurt() {
            return get("entity.pig.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigSaddle() {
            return get("entity.pig.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackCrit() {
            return get("entity.player.attack.crit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackKnockback() {
            return get("entity.player.attack.knockback");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackNodamage() {
            return get("entity.player.attack.nodamage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackStrong() {
            return get("entity.player.attack.strong");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackSweep() {
            return get("entity.player.attack.sweep");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerAttackWeak() {
            return get("entity.player.attack.weak");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerBreath() {
            return get("entity.player.breath");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRabbitAttack() {
            return get("entity.rabbit.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySheepDeath() {
            return get("entity.sheep.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySheepHurt() {
            return get("entity.sheep.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerAmbient() {
            return get("entity.shulker.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerClose() {
            return get("entity.shulker.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerDeath() {
            return get("entity.shulker.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerHurt() {
            return get("entity.shulker.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerHurtClosed() {
            return get("entity.shulker.hurt_closed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerOpen() {
            return get("entity.shulker.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerShoot() {
            return get("entity.shulker.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerTeleport() {
            return get("entity.shulker.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerBulletHit() {
            return get("entity.shulker_bullet.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityShulkerBulletHurt() {
            return get("entity.shulker_bullet.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonShoot() {
            return get("entity.skeleton.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeDeath() {
            return get("entity.slime.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeDeathSmall() {
            return get("entity.slime.death_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeHurt() {
            return get("entity.slime.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeHurtSmall() {
            return get("entity.slime.hurt_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeJump() {
            return get("entity.slime.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeJumpSmall() {
            return get("entity.slime.jump_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySlimeSquishSmall() {
            return get("entity.slime.squish_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient() {
            return get("entity.snow_golem.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath() {
            return get("entity.snow_golem.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt() {
            return get("entity.snow_golem.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowGolemShoot() {
            return get("entity.snow_golem.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowballThrow() {
            return get("entity.snowball.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySpiderHurt() {
            return get("entity.spider.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySplashPotionThrow() {
            return get("entity.splash_potion.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySquidAmbient() {
            return get("entity.squid.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySquidDeath() {
            return get("entity.squid.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySquidHurt() {
            return get("entity.squid.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchAmbient() {
            return get("entity.witch.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchDeath() {
            return get("entity.witch.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchDrink() {
            return get("entity.witch.drink");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchHurt() {
            return get("entity.witch.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchThrow() {
            return get("entity.witch.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherBreakBlock() {
            return get("entity.wither.break_block");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient() {
            return get("entity.zombie_villager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath() {
            return get("entity.zombie_villager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt() {
            return get("entity.zombie_villager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep() {
            return get("entity.zombie_villager.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipChain() {
            return get("item.armor.equip_chain");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond() {
            return get("item.armor.equip_diamond");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric() {
            return get("item.armor.equip_generic");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipGold() {
            return get("item.armor.equip_gold");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipIron() {
            return get("item.armor.equip_iron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather() {
            return get("item.armor.equip_leather");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBottleFill() {
            return get("item.bottle.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath() {
            return get("item.bottle.fill_dragonbreath");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmpty() {
            return get("item.bucket.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava() {
            return get("item.bucket.empty_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFill() {
            return get("item.bucket.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillLava() {
            return get("item.bucket.fill_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemChorusFruitTeleport() {
            return get("item.chorus_fruit.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemElytraFlying() {
            return get("item.elytra.flying");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemHoeTill() {
            return get("item.hoe.till");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemShieldBlock() {
            return get("item.shield.block");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemShieldBreak() {
            return get("item.shield.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemShovelFlatten() {
            return get("item.shovel.flatten");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weatherRain() {
            return get("weather.rain");
        }

    }

    static class ParticlesImpl extends Minecraft180PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> damageIndicator() {
            return get("damage_indicator");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dragonBreath() {
            return get("dragon_breath");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sweepAttack() {
            return get("sweep_attack");
        }

    }

    static class LootsImpl extends Minecraft180PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBeetroots() {
            return get("blocks/beetroots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChorusFlower() {
            return get("blocks/chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChorusPlant() {
            return get("blocks/chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDirtPath() {
            return get("blocks/dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndRod() {
            return get("blocks/end_rod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndStoneBricks() {
            return get("blocks/end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFrostedIce() {
            return get("blocks/frosted_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpurBlock() {
            return get("blocks/purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpurPillar() {
            return get("blocks/purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpurSlab() {
            return get("blocks/purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpurStairs() {
            return get("blocks/purpur_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsEndCityTreasure() {
            return get("chests/end_city_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsIglooChest() {
            return get("chests/igloo_chest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesElderGuardian() {
            return get("entities/elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepBlack() {
            return get("entities/sheep/black");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepBlue() {
            return get("entities/sheep/blue");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepBrown() {
            return get("entities/sheep/brown");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepCyan() {
            return get("entities/sheep/cyan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepGray() {
            return get("entities/sheep/gray");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepGreen() {
            return get("entities/sheep/green");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepLightBlue() {
            return get("entities/sheep/light_blue");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepLightGray() {
            return get("entities/sheep/light_gray");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepLime() {
            return get("entities/sheep/lime");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepMagenta() {
            return get("entities/sheep/magenta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepOrange() {
            return get("entities/sheep/orange");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepPink() {
            return get("entities/sheep/pink");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepPurple() {
            return get("entities/sheep/purple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepRed() {
            return get("entities/sheep/red");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepWhite() {
            return get("entities/sheep/white");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSheepYellow() {
            return get("entities/sheep/yellow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesShulker() {
            return get("entities/shulker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSkeletonHorse() {
            return get("entities/skeleton_horse");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton() {
            return get("entities/wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesZombieHorse() {
            return get("entities/zombie_horse");
        }

    }

    static class BiomesImpl extends Minecraft180PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> theVoid() {
            return get("the_void");
        }

    }

    static class StructuresImpl extends Minecraft180PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> endCity() {
            return get("end_city");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> igloo() {
            return get("igloo");
        }

    }

    static class AttributesImpl extends Minecraft172PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericArmor() {
            return getDouble("generic/armor");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackSpeed() {
            return getDouble("generic/attack_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericLuck() {
            return getDouble("generic/luck");
        }

    }

    static class ImagesImpl extends Minecraft180PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockChainCommandBlockBack() {
            return get("textures/block/chain_command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> blockChainCommandBlockConditional() {
            return get("textures/block/chain_command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> blockChainCommandBlockFront() {
            return get("textures/block/chain_command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockChainCommandBlockSide() {
            return get("textures/block/chain_command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockChorusFlower() {
            return get("textures/block/chorus_flower.png");
        }

        @Override
        public @Nullable Resource<Image> blockChorusFlowerDead() {
            return get("textures/block/chorus_flower_dead.png");
        }

        @Override
        public @Nullable Resource<Image> blockChorusPlant() {
            return get("textures/block/chorus_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockCommandBlockBack() {
            return get("textures/block/command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> blockCommandBlockConditional() {
            return get("textures/block/command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> blockCommandBlockFront() {
            return get("textures/block/command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockCommandBlockSide() {
            return get("textures/block/command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockDebug() {
            return get("textures/block/debug.png");
        }

        @Override
        public @Nullable Resource<Image> blockDebug2() {
            return get("textures/block/debug2.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockEndRod() {
            return get("textures/block/end_rod.png");
        }

        @Override
        public @Nullable Resource<Image> blockFrostedIce0() {
            return get("textures/block/frosted_ice_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockFrostedIce1() {
            return get("textures/block/frosted_ice_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockFrostedIce2() {
            return get("textures/block/frosted_ice_2.png");
        }

        @Override
        public @Nullable Resource<Image> blockFrostedIce3() {
            return get("textures/block/frosted_ice_3.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrassPathSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrassPathTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpurBlock() {
            return get("textures/block/purpur_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpurPillar() {
            return get("textures/block/purpur_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpurPillarTop() {
            return get("textures/block/purpur_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustDot() {
            return get("textures/block/redstone_dust_dot.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustLine0() {
            return get("textures/block/redstone_dust_line0.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustLine1() {
            return get("textures/block/redstone_dust_line1.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneDustOverlay() {
            return get("textures/block/redstone_dust_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> blockRepeatingCommandBlockBack() {
            return get("textures/block/repeating_command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> blockRepeatingCommandBlockConditional() {
            return get("textures/block/repeating_command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> blockRepeatingCommandBlockFront() {
            return get("textures/block/repeating_command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockRepeatingCommandBlockSide() {
            return get("textures/block/repeating_command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockStructureBlock() {
            return get("textures/block/structure_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockStructureBlockCorner() {
            return get("textures/block/structure_block_corner.png");
        }

        @Override
        public @Nullable Resource<Image> blockStructureBlockData() {
            return get("textures/block/structure_block_data.png");
        }

        @Override
        public @Nullable Resource<Image> blockStructureBlockLoad() {
            return get("textures/block/structure_block_load.png");
        }

        @Override
        public @Nullable Resource<Image> blockStructureBlockSave() {
            return get("textures/block/structure_block_save.png");
        }

        @Override
        public @Nullable Resource<Image> blockWaterOverlay() {
            return get("textures/block/water_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatDarkoak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatBoatSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityElytra() {
            return get("textures/entity/elytra.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndGatewayBeam() {
            return get("textures/entity/end_gateway_beam.png");
        }

        @Override
        public @Nullable Resource<Image> entityEnderdragonDragonFireball() {
            return get("textures/entity/enderdragon/dragon_fireball.png");
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesArrow() {
            return get("textures/entity/projectiles/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesSpectralArrow() {
            return get("textures/entity/projectiles/spectral_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesTippedArrow() {
            return get("textures/entity/projectiles/tipped_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldBase() {
            return get("textures/entity/shield/base.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldBorder() {
            return get("textures/entity/shield/border.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldBricks() {
            return get("textures/entity/shield/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldCircle() {
            return get("textures/entity/shield/circle.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldCreeper() {
            return get("textures/entity/shield/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldCross() {
            return get("textures/entity/shield/cross.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldCurlyBorder() {
            return get("textures/entity/shield/curly_border.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldDiagonalLeft() {
            return get("textures/entity/shield/diagonal_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldDiagonalRight() {
            return get("textures/entity/shield/diagonal_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldDiagonalUpLeft() {
            return get("textures/entity/shield/diagonal_up_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldDiagonalUpRight() {
            return get("textures/entity/shield/diagonal_up_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldFlower() {
            return get("textures/entity/shield/flower.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldGradient() {
            return get("textures/entity/shield/gradient.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldGradientUp() {
            return get("textures/entity/shield/gradient_up.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldHalfHorizontal() {
            return get("textures/entity/shield/half_horizontal.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldHalfHorizontalBottom() {
            return get("textures/entity/shield/half_horizontal_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldHalfVertical() {
            return get("textures/entity/shield/half_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldHalfVerticalRight() {
            return get("textures/entity/shield/half_vertical_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldMojang() {
            return get("textures/entity/shield/mojang.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldRhombus() {
            return get("textures/entity/shield/rhombus.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSkull() {
            return get("textures/entity/shield/skull.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSmallStripes() {
            return get("textures/entity/shield/small_stripes.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSquareBottomLeft() {
            return get("textures/entity/shield/square_bottom_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSquareBottomRight() {
            return get("textures/entity/shield/square_bottom_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSquareTopLeft() {
            return get("textures/entity/shield/square_top_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldSquareTopRight() {
            return get("textures/entity/shield/square_top_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStraightCross() {
            return get("textures/entity/shield/straight_cross.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeBottom() {
            return get("textures/entity/shield/stripe_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeCenter() {
            return get("textures/entity/shield/stripe_center.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeDownleft() {
            return get("textures/entity/shield/stripe_downleft.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeDownright() {
            return get("textures/entity/shield/stripe_downright.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeLeft() {
            return get("textures/entity/shield/stripe_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeMiddle() {
            return get("textures/entity/shield/stripe_middle.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeRight() {
            return get("textures/entity/shield/stripe_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldStripeTop() {
            return get("textures/entity/shield/stripe_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldTriangleBottom() {
            return get("textures/entity/shield/triangle_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldTriangleTop() {
            return get("textures/entity/shield/triangle_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldTrianglesBottom() {
            return get("textures/entity/shield/triangles_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldTrianglesTop() {
            return get("textures/entity/shield/triangles_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldBase_2() {
            return get("textures/entity/shield_base.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldBaseNopattern() {
            return get("textures/entity/shield_base_nopattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerEndergolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityShulkerSpark() {
            return get("textures/entity/shulker/spark.png");
        }

        @Override
        public @Nullable Resource<Image> entitySweep() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieButcher() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieFarmer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieLibrarian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombiePriest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieSmith() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieVillager() {
            return get("textures/entity/zombie_villager/zombie_villager.png");
        }

        @Override
        public @Nullable Resource<Image> guiBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiWorldSelection() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAcaciaBoat() {
            return get("textures/item/acacia_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemBeetroot() {
            return get("textures/item/beetroot.png");
        }

        @Override
        public @Nullable Resource<Image> itemBeetrootSeeds() {
            return get("textures/item/beetroot_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemBeetrootSoup() {
            return get("textures/item/beetroot_soup.png");
        }

        @Override
        public @Nullable Resource<Image> itemBirchBoat() {
            return get("textures/item/birch_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrokenElytra() {
            return get("textures/item/broken_elytra.png");
        }

        @Override
        public @Nullable Resource<Image> itemChorusFruit() {
            return get("textures/item/chorus_fruit.png");
        }

        @Override
        public @Nullable Resource<Image> itemChorusFruitPopped() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemClock00() {
            return get("textures/item/clock_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock01() {
            return get("textures/item/clock_01.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock02() {
            return get("textures/item/clock_02.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock03() {
            return get("textures/item/clock_03.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock04() {
            return get("textures/item/clock_04.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock05() {
            return get("textures/item/clock_05.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock06() {
            return get("textures/item/clock_06.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock07() {
            return get("textures/item/clock_07.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock08() {
            return get("textures/item/clock_08.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock09() {
            return get("textures/item/clock_09.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock10() {
            return get("textures/item/clock_10.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock11() {
            return get("textures/item/clock_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock12() {
            return get("textures/item/clock_12.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock13() {
            return get("textures/item/clock_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock14() {
            return get("textures/item/clock_14.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock15() {
            return get("textures/item/clock_15.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock16() {
            return get("textures/item/clock_16.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock17() {
            return get("textures/item/clock_17.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock18() {
            return get("textures/item/clock_18.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock19() {
            return get("textures/item/clock_19.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock20() {
            return get("textures/item/clock_20.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock21() {
            return get("textures/item/clock_21.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock22() {
            return get("textures/item/clock_22.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock23() {
            return get("textures/item/clock_23.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock24() {
            return get("textures/item/clock_24.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock25() {
            return get("textures/item/clock_25.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock26() {
            return get("textures/item/clock_26.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock27() {
            return get("textures/item/clock_27.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock28() {
            return get("textures/item/clock_28.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock29() {
            return get("textures/item/clock_29.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock30() {
            return get("textures/item/clock_30.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock31() {
            return get("textures/item/clock_31.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock32() {
            return get("textures/item/clock_32.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock33() {
            return get("textures/item/clock_33.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock34() {
            return get("textures/item/clock_34.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock35() {
            return get("textures/item/clock_35.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock36() {
            return get("textures/item/clock_36.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock37() {
            return get("textures/item/clock_37.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock38() {
            return get("textures/item/clock_38.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock39() {
            return get("textures/item/clock_39.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock40() {
            return get("textures/item/clock_40.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock41() {
            return get("textures/item/clock_41.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock42() {
            return get("textures/item/clock_42.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock43() {
            return get("textures/item/clock_43.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock44() {
            return get("textures/item/clock_44.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock45() {
            return get("textures/item/clock_45.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock46() {
            return get("textures/item/clock_46.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock47() {
            return get("textures/item/clock_47.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock48() {
            return get("textures/item/clock_48.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock49() {
            return get("textures/item/clock_49.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock50() {
            return get("textures/item/clock_50.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock51() {
            return get("textures/item/clock_51.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock52() {
            return get("textures/item/clock_52.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock53() {
            return get("textures/item/clock_53.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock54() {
            return get("textures/item/clock_54.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock55() {
            return get("textures/item/clock_55.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock56() {
            return get("textures/item/clock_56.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock57() {
            return get("textures/item/clock_57.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock58() {
            return get("textures/item/clock_58.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock59() {
            return get("textures/item/clock_59.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock60() {
            return get("textures/item/clock_60.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock61() {
            return get("textures/item/clock_61.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock62() {
            return get("textures/item/clock_62.png");
        }

        @Override
        public @Nullable Resource<Image> itemClock63() {
            return get("textures/item/clock_63.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass00() {
            return get("textures/item/compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass01() {
            return get("textures/item/compass_01.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass02() {
            return get("textures/item/compass_02.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass03() {
            return get("textures/item/compass_03.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass04() {
            return get("textures/item/compass_04.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass05() {
            return get("textures/item/compass_05.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass06() {
            return get("textures/item/compass_06.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass07() {
            return get("textures/item/compass_07.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass08() {
            return get("textures/item/compass_08.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass09() {
            return get("textures/item/compass_09.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass10() {
            return get("textures/item/compass_10.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass11() {
            return get("textures/item/compass_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass12() {
            return get("textures/item/compass_12.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass13() {
            return get("textures/item/compass_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass14() {
            return get("textures/item/compass_14.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass15() {
            return get("textures/item/compass_15.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass16() {
            return get("textures/item/compass_16.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass17() {
            return get("textures/item/compass_17.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass18() {
            return get("textures/item/compass_18.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass19() {
            return get("textures/item/compass_19.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass20() {
            return get("textures/item/compass_20.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass21() {
            return get("textures/item/compass_21.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass22() {
            return get("textures/item/compass_22.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass23() {
            return get("textures/item/compass_23.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass24() {
            return get("textures/item/compass_24.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass25() {
            return get("textures/item/compass_25.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass26() {
            return get("textures/item/compass_26.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass27() {
            return get("textures/item/compass_27.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass28() {
            return get("textures/item/compass_28.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass29() {
            return get("textures/item/compass_29.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass30() {
            return get("textures/item/compass_30.png");
        }

        @Override
        public @Nullable Resource<Image> itemCompass31() {
            return get("textures/item/compass_31.png");
        }

        @Override
        public @Nullable Resource<Image> itemDarkOakBoat() {
            return get("textures/item/dark_oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemDragonBreath() {
            return get("textures/item/dragon_breath.png");
        }

        @Override
        public @Nullable Resource<Image> itemElytra() {
            return get("textures/item/elytra.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptyArmorSlotShield() {
            return get("textures/item/empty_armor_slot_shield.png");
        }

        @Override
        public @Nullable Resource<Image> itemEndCrystal() {
            return get("textures/item/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> itemJungleBoat() {
            return get("textures/item/jungle_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemOakBoat() {
            return get("textures/item/oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemPotionBottleLingering() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSpectralArrow() {
            return get("textures/item/spectral_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpruceBoat() {
            return get("textures/item/spruce_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemTippedArrowBase() {
            return get("textures/item/tipped_arrow_base.png");
        }

        @Override
        public @Nullable Resource<Image> itemTippedArrowHead() {
            return get("textures/item/tipped_arrow_head.png");
        }

    }

    static class ModelsImpl extends Minecraft182PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceSide() {
            return get("models/block/acacia_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeetrootsStage0() {
            return get("models/block/beetroots_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeetrootsStage1() {
            return get("models/block/beetroots_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeetrootsStage2() {
            return get("models/block/beetroots_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeetrootsStage3() {
            return get("models/block/beetroots_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceSide() {
            return get("models/block/birch_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPaneNoside() {
            return get("models/block/black_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPaneNosideAlt() {
            return get("models/block/black_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPanePost() {
            return get("models/block/black_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPaneSide() {
            return get("models/block/black_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPaneSideAlt() {
            return get("models/block/black_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlock() {
            return get("models/block/block.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPaneNoside() {
            return get("models/block/blue_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPaneNosideAlt() {
            return get("models/block/blue_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPanePost() {
            return get("models/block/blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPaneSide() {
            return get("models/block/blue_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPaneSideAlt() {
            return get("models/block/blue_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottle0() {
            return get("models/block/brewing_stand_bottle0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottle1() {
            return get("models/block/brewing_stand_bottle1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottle2() {
            return get("models/block/brewing_stand_bottle2.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandEmpty0() {
            return get("models/block/brewing_stand_empty0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandEmpty1() {
            return get("models/block/brewing_stand_empty1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandEmpty2() {
            return get("models/block/brewing_stand_empty2.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPaneNoside() {
            return get("models/block/brown_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPaneNosideAlt() {
            return get("models/block/brown_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPanePost() {
            return get("models/block/brown_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPaneSide() {
            return get("models/block/brown_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPaneSideAlt() {
            return get("models/block/brown_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockChainCommandBlock() {
            return get("models/block/chain_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockChainCommandBlockConditional() {
            return get("models/block/chain_command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusFlower() {
            return get("models/block/chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusFlowerDead() {
            return get("models/block/chorus_flower_dead.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlant() {
            return get("models/block/chorus_plant.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlantNoside() {
            return get("models/block/chorus_plant_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlantNoside1() {
            return get("models/block/chorus_plant_noside1.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlantNoside2() {
            return get("models/block/chorus_plant_noside2.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlantNoside3() {
            return get("models/block/chorus_plant_noside3.json");
        }

        @Override
        public @Nullable Resource<Model> blockChorusPlantSide() {
            return get("models/block/chorus_plant_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallSide() {
            return get("models/block/cobblestone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCommandBlockConditional() {
            return get("models/block/command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeDirectional() {
            return get("models/block/cube_directional.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPaneNoside() {
            return get("models/block/cyan_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPaneNosideAlt() {
            return get("models/block/cyan_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPanePost() {
            return get("models/block/cyan_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPaneSide() {
            return get("models/block/cyan_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPaneSideAlt() {
            return get("models/block/cyan_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceSide() {
            return get("models/block/dark_oak_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndBricks() {
            return get("models/block/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndRod() {
            return get("models/block/end_rod.json");
        }

        @Override
        public @Nullable Resource<Model> blockFenceSide() {
            return get("models/block/fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireFloor0() {
            return get("models/block/fire_floor0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireFloor1() {
            return get("models/block/fire_floor1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireSide0() {
            return get("models/block/fire_side0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireSide1() {
            return get("models/block/fire_side1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireSideAlt0() {
            return get("models/block/fire_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireSideAlt1() {
            return get("models/block/fire_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireUp0() {
            return get("models/block/fire_up0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireUp1() {
            return get("models/block/fire_up1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireUpAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireUpAlt0() {
            return get("models/block/fire_up_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireUpAlt1() {
            return get("models/block/fire_up_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFrostedIce0() {
            return get("models/block/frosted_ice_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockFrostedIce1() {
            return get("models/block/frosted_ice_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFrostedIce2() {
            return get("models/block/frosted_ice_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockFrostedIce3() {
            return get("models/block/frosted_ice_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNoside() {
            return get("models/block/glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNosideAlt() {
            return get("models/block/glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlassPanePost() {
            return get("models/block/glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneSide() {
            return get("models/block/glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneSideAlt() {
            return get("models/block/glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrassPath() {
            return get("models/block/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPaneNoside() {
            return get("models/block/gray_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPaneNosideAlt() {
            return get("models/block/gray_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPanePost() {
            return get("models/block/gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPaneSide() {
            return get("models/block/gray_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPaneSideAlt() {
            return get("models/block/gray_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPaneNoside() {
            return get("models/block/green_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPaneNosideAlt() {
            return get("models/block/green_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPanePost() {
            return get("models/block/green_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPaneSide() {
            return get("models/block/green_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPaneSideAlt() {
            return get("models/block/green_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabPurpur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsCap() {
            return get("models/block/iron_bars_cap.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsCapAlt() {
            return get("models/block/iron_bars_cap_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsPost() {
            return get("models/block/iron_bars_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsPostEnds() {
            return get("models/block/iron_bars_post_ends.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsSide() {
            return get("models/block/iron_bars_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronBarsSideAlt() {
            return get("models/block/iron_bars_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceSide() {
            return get("models/block/jungle_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPaneNoside() {
            return get("models/block/light_blue_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPaneNosideAlt() {
            return get("models/block/light_blue_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPanePost() {
            return get("models/block/light_blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPaneSide() {
            return get("models/block/light_blue_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPaneSideAlt() {
            return get("models/block/light_blue_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPaneNoside() {
            return get("models/block/lime_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPaneNosideAlt() {
            return get("models/block/lime_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPanePost() {
            return get("models/block/lime_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPaneSide() {
            return get("models/block/lime_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPaneSideAlt() {
            return get("models/block/lime_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPaneNoside() {
            return get("models/block/magenta_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPaneNosideAlt() {
            return get("models/block/magenta_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPanePost() {
            return get("models/block/magenta_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPaneSide() {
            return get("models/block/magenta_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPaneSideAlt() {
            return get("models/block/magenta_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneWallPost() {
            return get("models/block/mossy_cobblestone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneWallSide() {
            return get("models/block/mossy_cobblestone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceSide() {
            return get("models/block/nether_brick_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceSide() {
            return get("models/block/oak_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPaneNoside() {
            return get("models/block/orange_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPaneNosideAlt() {
            return get("models/block/orange_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPanePost() {
            return get("models/block/orange_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPaneSide() {
            return get("models/block/orange_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPaneSideAlt() {
            return get("models/block/orange_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPaneNoside() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNosideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPanePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPaneNoside() {
            return get("models/block/pink_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPaneNosideAlt() {
            return get("models/block/pink_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPanePost() {
            return get("models/block/pink_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPaneSide() {
            return get("models/block/pink_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPaneSideAlt() {
            return get("models/block/pink_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPaneNoside() {
            return get("models/block/purple_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPaneNosideAlt() {
            return get("models/block/purple_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPanePost() {
            return get("models/block/purple_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPaneSide() {
            return get("models/block/purple_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPaneSideAlt() {
            return get("models/block/purple_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurBlock() {
            return get("models/block/purpur_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpurOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpurPillarTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpurStairs() {
            return get("models/block/purpur_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPaneNoside() {
            return get("models/block/red_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPaneNosideAlt() {
            return get("models/block/red_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPanePost() {
            return get("models/block/red_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPaneSide() {
            return get("models/block/red_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPaneSideAlt() {
            return get("models/block/red_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSide0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSide1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSideAlt0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneSideAlt1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeatingCommandBlock() {
            return get("models/block/repeating_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeatingCommandBlockConditional() {
            return get("models/block/repeating_command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> blockSilverStainedGlassPaneNoside() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverStainedGlassPaneNosideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverStainedGlassPanePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverStainedGlassPaneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverStainedGlassPaneSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceSide() {
            return get("models/block/spruce_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockStructureBlock() {
            return get("models/block/structure_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockStructureBlockCorner() {
            return get("models/block/structure_block_corner.json");
        }

        @Override
        public @Nullable Resource<Model> blockStructureBlockData() {
            return get("models/block/structure_block_data.json");
        }

        @Override
        public @Nullable Resource<Model> blockStructureBlockLoad() {
            return get("models/block/structure_block_load.json");
        }

        @Override
        public @Nullable Resource<Model> blockStructureBlockSave() {
            return get("models/block/structure_block_save.json");
        }

        @Override
        public @Nullable Resource<Model> blockThinBlock() {
            return get("models/block/thin_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockTintedCross() {
            return get("models/block/tinted_cross.json");
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabPurpur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPaneNoside() {
            return get("models/block/white_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPaneNosideAlt() {
            return get("models/block/white_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPanePost() {
            return get("models/block/white_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPaneSide() {
            return get("models/block/white_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPaneSideAlt() {
            return get("models/block/white_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPaneNoside() {
            return get("models/block/yellow_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt() {
            return get("models/block/yellow_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPanePost() {
            return get("models/block/yellow_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPaneSide() {
            return get("models/block/yellow_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt() {
            return get("models/block/yellow_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaBoat() {
            return get("models/item/acacia_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeetroot() {
            return get("models/item/beetroot.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeetrootSeeds() {
            return get("models/item/beetroot_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeetrootSoup() {
            return get("models/item/beetroot_soup.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchBoat() {
            return get("models/item/birch_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemBottleLingering() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrokenElytra() {
            return get("models/item/broken_elytra.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainCommandBlock() {
            return get("models/item/chain_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemChorusFlower() {
            return get("models/item/chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> itemChorusFruit() {
            return get("models/item/chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> itemChorusFruitPopped() {
            return get("models/item/popped_chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> itemChorusPlant() {
            return get("models/item/chorus_plant.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock01() {
            return get("models/item/clock_01.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock02() {
            return get("models/item/clock_02.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock03() {
            return get("models/item/clock_03.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock04() {
            return get("models/item/clock_04.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock05() {
            return get("models/item/clock_05.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock06() {
            return get("models/item/clock_06.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock07() {
            return get("models/item/clock_07.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock08() {
            return get("models/item/clock_08.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock09() {
            return get("models/item/clock_09.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock10() {
            return get("models/item/clock_10.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock11() {
            return get("models/item/clock_11.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock12() {
            return get("models/item/clock_12.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock13() {
            return get("models/item/clock_13.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock14() {
            return get("models/item/clock_14.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock15() {
            return get("models/item/clock_15.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock16() {
            return get("models/item/clock_16.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock17() {
            return get("models/item/clock_17.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock18() {
            return get("models/item/clock_18.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock19() {
            return get("models/item/clock_19.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock20() {
            return get("models/item/clock_20.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock21() {
            return get("models/item/clock_21.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock22() {
            return get("models/item/clock_22.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock23() {
            return get("models/item/clock_23.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock24() {
            return get("models/item/clock_24.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock25() {
            return get("models/item/clock_25.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock26() {
            return get("models/item/clock_26.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock27() {
            return get("models/item/clock_27.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock28() {
            return get("models/item/clock_28.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock29() {
            return get("models/item/clock_29.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock30() {
            return get("models/item/clock_30.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock31() {
            return get("models/item/clock_31.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock32() {
            return get("models/item/clock_32.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock33() {
            return get("models/item/clock_33.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock34() {
            return get("models/item/clock_34.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock35() {
            return get("models/item/clock_35.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock36() {
            return get("models/item/clock_36.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock37() {
            return get("models/item/clock_37.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock38() {
            return get("models/item/clock_38.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock39() {
            return get("models/item/clock_39.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock40() {
            return get("models/item/clock_40.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock41() {
            return get("models/item/clock_41.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock42() {
            return get("models/item/clock_42.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock43() {
            return get("models/item/clock_43.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock44() {
            return get("models/item/clock_44.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock45() {
            return get("models/item/clock_45.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock46() {
            return get("models/item/clock_46.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock47() {
            return get("models/item/clock_47.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock48() {
            return get("models/item/clock_48.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock49() {
            return get("models/item/clock_49.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock50() {
            return get("models/item/clock_50.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock51() {
            return get("models/item/clock_51.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock52() {
            return get("models/item/clock_52.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock53() {
            return get("models/item/clock_53.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock54() {
            return get("models/item/clock_54.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock55() {
            return get("models/item/clock_55.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock56() {
            return get("models/item/clock_56.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock57() {
            return get("models/item/clock_57.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock58() {
            return get("models/item/clock_58.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock59() {
            return get("models/item/clock_59.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock60() {
            return get("models/item/clock_60.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock61() {
            return get("models/item/clock_61.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock62() {
            return get("models/item/clock_62.json");
        }

        @Override
        public @Nullable Resource<Model> itemClock63() {
            return get("models/item/clock_63.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass00() {
            return get("models/item/compass_00.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass01() {
            return get("models/item/compass_01.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass02() {
            return get("models/item/compass_02.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass03() {
            return get("models/item/compass_03.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass04() {
            return get("models/item/compass_04.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass05() {
            return get("models/item/compass_05.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass06() {
            return get("models/item/compass_06.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass07() {
            return get("models/item/compass_07.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass08() {
            return get("models/item/compass_08.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass09() {
            return get("models/item/compass_09.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass10() {
            return get("models/item/compass_10.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass11() {
            return get("models/item/compass_11.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass12() {
            return get("models/item/compass_12.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass13() {
            return get("models/item/compass_13.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass14() {
            return get("models/item/compass_14.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass15() {
            return get("models/item/compass_15.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass17() {
            return get("models/item/compass_17.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass18() {
            return get("models/item/compass_18.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass19() {
            return get("models/item/compass_19.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass20() {
            return get("models/item/compass_20.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass21() {
            return get("models/item/compass_21.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass22() {
            return get("models/item/compass_22.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass23() {
            return get("models/item/compass_23.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass24() {
            return get("models/item/compass_24.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass25() {
            return get("models/item/compass_25.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass26() {
            return get("models/item/compass_26.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass27() {
            return get("models/item/compass_27.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass28() {
            return get("models/item/compass_28.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass29() {
            return get("models/item/compass_29.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass30() {
            return get("models/item/compass_30.json");
        }

        @Override
        public @Nullable Resource<Model> itemCompass31() {
            return get("models/item/compass_31.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakBoat() {
            return get("models/item/dark_oak_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemDragonBreath() {
            return get("models/item/dragon_breath.json");
        }

        @Override
        public @Nullable Resource<Model> itemElytra() {
            return get("models/item/elytra.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndBricks() {
            return get("models/item/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndCrystal() {
            return get("models/item/end_crystal.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndRod() {
            return get("models/item/end_rod.json");
        }

        @Override
        public @Nullable Resource<Model> itemGenerated() {
            return get("models/item/generated.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrassPath() {
            return get("models/item/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> itemHandheld() {
            return get("models/item/handheld.json");
        }

        @Override
        public @Nullable Resource<Model> itemHandheldRod() {
            return get("models/item/handheld_rod.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleBoat() {
            return get("models/item/jungle_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpurBlock() {
            return get("models/item/purpur_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpurPillar() {
            return get("models/item/purpur_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpurSlab() {
            return get("models/item/purpur_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpurStairs() {
            return get("models/item/purpur_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemRepeatingCommandBlock() {
            return get("models/item/repeating_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemShield() {
            return get("models/item/shield.json");
        }

        @Override
        public @Nullable Resource<Model> itemShieldBlocking() {
            return get("models/item/shield_blocking.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkull() {
            return get("models/item/skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkullDragon() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSpectralArrow() {
            return get("models/item/spectral_arrow.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceBoat() {
            return get("models/item/spruce_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemStructureBlock() {
            return get("models/item/structure_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemTippedArrow() {
            return get("models/item/tipped_arrow.json");
        }

    }

    static class LanguagesImpl extends Minecraft180PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> beBy() {
            return get("lang/be_by.json");
        }

        @Override
        public @Nullable Resource<Language> brFr() {
            return get("lang/br_fr.json");
        }

        @Override
        public @Nullable Resource<Language> enNz() {
            return get("lang/en_nz.json");
        }

        @Override
        public @Nullable Resource<Language> enUd() {
            return get("lang/en_ud.json");
        }

        @Override
        public @Nullable Resource<Language> foFo() {
            return get("lang/fo_fo.json");
        }

        @Override
        public @Nullable Resource<Language> fyNl() {
            return get("lang/fy_nl.json");
        }

        @Override
        public @Nullable Resource<Language> gdGb() {
            return get("lang/gd_gb.json");
        }

        @Override
        public @Nullable Resource<Language> jboEn() {
            return get("lang/jbo_en.json");
        }

        @Override
        public @Nullable Resource<Language> kshDe() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> liLi() {
            return get("lang/li_li.json");
        }

        @Override
        public @Nullable Resource<Language> lolUs() {
            return get("lang/lol_us.json");
        }

        @Override
        public @Nullable Resource<Language> mkMk() {
            return get("lang/mk_mk.json");
        }

        @Override
        public @Nullable Resource<Language> soSo() {
            return get("lang/so_so.json");
        }

        @Override
        public @Nullable Resource<Language> sqAl() {
            return get("lang/sq_al.json");
        }

        @Override
        public @Nullable Resource<Language> tzlTzl() {
            return null;
        }

    }

    static class BlockSoundsImpl extends Minecraft142PlatformImpl.BlockSoundsImpl implements BlockSounds {

        public BlockSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockSound> fall() {
            return this.nexo.createKey("minecraft", "fall");
        }

        @Override
        public @NotNull Key<Key.BlockSound> hit() {
            return this.nexo.createKey("minecraft", "hit");
        }

    }

    static class BlockMobilitiesImpl extends Minecraft100PlatformImpl.BlockMobilitiesImpl implements BlockMobilities {

        public BlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockMobility> ignore() {
            return this.nexo.createKey("minecraft", "ignore");
        }

    }

    static class FluidSoundsImpl extends Minecraft100PlatformImpl.FluidSoundsImpl implements FluidSounds {

        public FluidSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.FluidSound> empty() {
            return this.nexo.createKey("minecraft", "empty");
        }

        @Override
        public @NotNull Key<Key.FluidSound> fill() {
            return this.nexo.createKey("minecraft", "fill");
        }

    }

    static class SoundChannelsImpl extends Minecraft172PlatformImpl.SoundChannelsImpl implements SoundChannels {

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SoundChannel> voice() {
            return this.nexo.createKey("minecraft", "voice");
        }

    }

    static class ModelTransformsImpl implements ModelTransforms {

        protected final @NotNull NexoMinecraft nexo;

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonLefthand() {
            return this.nexo.createKey("minecraft", "firstperson_lefthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonRighthand() {
            return this.nexo.createKey("minecraft", "firstperson_righthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.nexo.createKey("minecraft", "fixed");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> ground() {
            return this.nexo.createKey("minecraft", "ground");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> head() {
            return this.nexo.createKey("minecraft", "head");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> none() {
            return this.nexo.createKey("minecraft", "none");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonLefthand() {
            return this.nexo.createKey("minecraft", "thirdperson_lefthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonRighthand() {
            return this.nexo.createKey("minecraft", "thirdperson_righthand");
        }

    }

    static class ColorsImpl implements Colors {

        @Override
        public @Nullable Color adobeMap() {
            return MinecraftColors.resolve("color_orange_map");
        }

        @Override
        public @Nullable Color aquaText() {
            return MinecraftColors.resolve("aqua_text");
        }

        @Override
        public @Nullable Color blackDye() {
            return MinecraftColors.resolve("black_dye");
        }

        @Override
        public @Nullable Color blackFirework() {
            return MinecraftColors.resolve("black_firework");
        }

        @Override
        public @Nullable Color blackMap() {
            return MinecraftColors.resolve("color_black_map");
        }

        @Override
        public @Nullable Color blackText() {
            return MinecraftColors.resolve("black_text");
        }

        @Override
        public @Nullable Color blueDye() {
            return MinecraftColors.resolve("blue_dye");
        }

        @Override
        public @Nullable Color blueFirework() {
            return MinecraftColors.resolve("blue_firework");
        }

        @Override
        public @Nullable Color blueMap() {
            return MinecraftColors.resolve("color_blue_map");
        }

        @Override
        public @Nullable Color blueText() {
            return MinecraftColors.resolve("blue_text");
        }

        @Override
        public @Nullable Color brownDye() {
            return MinecraftColors.resolve("brown_dye");
        }

        @Override
        public @Nullable Color brownFirework() {
            return MinecraftColors.resolve("brown_firework");
        }

        @Override
        public @Nullable Color brownMap() {
            return MinecraftColors.resolve("color_brown_map");
        }

        @Override
        public @Nullable Color clayMap() {
            return MinecraftColors.resolve("clay_map");
        }

        @Override
        public @Nullable Color clothMap() {
            return MinecraftColors.resolve("wool_map");
        }

        @Override
        public @Nullable Color cyanDye() {
            return MinecraftColors.resolve("cyan_dye");
        }

        @Override
        public @Nullable Color cyanFirework() {
            return MinecraftColors.resolve("cyan_firework");
        }

        @Override
        public @Nullable Color cyanMap() {
            return MinecraftColors.resolve("color_cyan_map");
        }

        @Override
        public @Nullable Color darkAquaText() {
            return MinecraftColors.resolve("dark_aqua_text");
        }

        @Override
        public @Nullable Color darkBlueText() {
            return MinecraftColors.resolve("dark_blue_text");
        }

        @Override
        public @Nullable Color darkGrayText() {
            return MinecraftColors.resolve("dark_gray_text");
        }

        @Override
        public @Nullable Color darkGreenText() {
            return MinecraftColors.resolve("dark_green_text");
        }

        @Override
        public @Nullable Color darkPurpleText() {
            return MinecraftColors.resolve("dark_purple_text");
        }

        @Override
        public @Nullable Color darkRedText() {
            return MinecraftColors.resolve("dark_red_text");
        }

        @Override
        public @Nullable Color diamondMap() {
            return MinecraftColors.resolve("diamond_map");
        }

        @Override
        public @Nullable Color dirtMap() {
            return MinecraftColors.resolve("dirt_map");
        }

        @Override
        public @Nullable Color emeraldMap() {
            return MinecraftColors.resolve("emerald_map");
        }

        @Override
        public @Nullable Color foliageMap() {
            return MinecraftColors.resolve("plant_map");
        }

        @Override
        public @Nullable Color goldMap() {
            return MinecraftColors.resolve("gold_map");
        }

        @Override
        public @Nullable Color goldText() {
            return MinecraftColors.resolve("gold_text");
        }

        @Override
        public @Nullable Color grassMap() {
            return MinecraftColors.resolve("grass_map");
        }

        @Override
        public @Nullable Color grayDye() {
            return MinecraftColors.resolve("gray_dye");
        }

        @Override
        public @Nullable Color grayFirework() {
            return MinecraftColors.resolve("gray_firework");
        }

        @Override
        public @Nullable Color grayMap() {
            return MinecraftColors.resolve("color_gray_map");
        }

        @Override
        public @Nullable Color grayText() {
            return MinecraftColors.resolve("gray_text");
        }

        @Override
        public @Nullable Color greenDye() {
            return MinecraftColors.resolve("green_dye");
        }

        @Override
        public @Nullable Color greenFirework() {
            return MinecraftColors.resolve("green_firework");
        }

        @Override
        public @Nullable Color greenMap() {
            return MinecraftColors.resolve("color_green_map");
        }

        @Override
        public @Nullable Color greenText() {
            return MinecraftColors.resolve("green_text");
        }

        @Override
        public @Nullable Color iceMap() {
            return MinecraftColors.resolve("ice_map");
        }

        @Override
        public @Nullable Color ironMap() {
            return MinecraftColors.resolve("metal_map");
        }

        @Override
        public @Nullable Color lapisMap() {
            return MinecraftColors.resolve("lapis_map");
        }

        @Override
        public @Nullable Color lightBlueDye() {
            return MinecraftColors.resolve("light_blue_dye");
        }

        @Override
        public @Nullable Color lightBlueFirework() {
            return MinecraftColors.resolve("light_blue_firework");
        }

        @Override
        public @Nullable Color lightBlueMap() {
            return MinecraftColors.resolve("color_light_blue_map");
        }

        @Override
        public @Nullable Color lightPurpleText() {
            return MinecraftColors.resolve("light_purple_text");
        }

        @Override
        public @Nullable Color limeDye() {
            return MinecraftColors.resolve("lime_dye");
        }

        @Override
        public @Nullable Color limeFirework() {
            return MinecraftColors.resolve("lime_firework");
        }

        @Override
        public @Nullable Color limeMap() {
            return MinecraftColors.resolve("color_light_green_map");
        }

        @Override
        public @Nullable Color magentaDye() {
            return MinecraftColors.resolve("magenta_dye");
        }

        @Override
        public @Nullable Color magentaFirework() {
            return MinecraftColors.resolve("magenta_firework");
        }

        @Override
        public @Nullable Color magentaMap() {
            return MinecraftColors.resolve("color_magenta_map");
        }

        @Override
        public @Nullable Color netherrackMap() {
            return MinecraftColors.resolve("nether_map");
        }

        @Override
        public @Nullable Color obsidianMap() {
            return MinecraftColors.resolve("podzol_map");
        }

        @Override
        public @Nullable Color orangeDye() {
            return MinecraftColors.resolve("orange_dye");
        }

        @Override
        public @Nullable Color orangeFirework() {
            return MinecraftColors.resolve("orange_firework");
        }

        @Override
        public @Nullable Color pinkDye() {
            return MinecraftColors.resolve("pink_dye");
        }

        @Override
        public @Nullable Color pinkFirework() {
            return MinecraftColors.resolve("pink_firework");
        }

        @Override
        public @Nullable Color pinkMap() {
            return MinecraftColors.resolve("color_pink_map");
        }

        @Override
        public @Nullable Color purpleDye() {
            return MinecraftColors.resolve("purple_dye");
        }

        @Override
        public @Nullable Color purpleFirework() {
            return MinecraftColors.resolve("purple_firework");
        }

        @Override
        public @Nullable Color purpleMap() {
            return MinecraftColors.resolve("color_purple_map");
        }

        @Override
        public @Nullable Color quartzMap() {
            return MinecraftColors.resolve("quartz_map");
        }

        @Override
        public @Nullable Color redDye() {
            return MinecraftColors.resolve("red_dye");
        }

        @Override
        public @Nullable Color redFirework() {
            return MinecraftColors.resolve("red_firework");
        }

        @Override
        public @Nullable Color redMap() {
            return MinecraftColors.resolve("color_red_map");
        }

        @Override
        public @Nullable Color redText() {
            return MinecraftColors.resolve("red_text");
        }

        @Override
        public @Nullable Color sandMap() {
            return MinecraftColors.resolve("sand_map");
        }

        @Override
        public @Nullable Color silverDye() {
            return MinecraftColors.resolve("light_gray_dye");
        }

        @Override
        public @Nullable Color silverFirework() {
            return MinecraftColors.resolve("light_gray_firework");
        }

        @Override
        public @Nullable Color silverMap() {
            return MinecraftColors.resolve("color_light_gray_map");
        }

        @Override
        public @Nullable Color snowMap() {
            return MinecraftColors.resolve("snow_map");
        }

        @Override
        public @Nullable Color stoneMap() {
            return MinecraftColors.resolve("stone_map");
        }

        @Override
        public @Nullable Color tntMap() {
            return MinecraftColors.resolve("fire_map");
        }

        @Override
        public @Nullable Color waterMap() {
            return MinecraftColors.resolve("water_map");
        }

        @Override
        public @Nullable Color whiteDye() {
            return MinecraftColors.resolve("white_dye");
        }

        @Override
        public @Nullable Color whiteFirework() {
            return MinecraftColors.resolve("white_firework");
        }

        @Override
        public @Nullable Color whiteText() {
            return MinecraftColors.resolve("white_text");
        }

        @Override
        public @Nullable Color woodMap() {
            return MinecraftColors.resolve("wood_map");
        }

        @Override
        public @Nullable Color yellowDye() {
            return MinecraftColors.resolve("yellow_dye");
        }

        @Override
        public @Nullable Color yellowFirework() {
            return MinecraftColors.resolve("yellow_firework");
        }

        @Override
        public @Nullable Color yellowMap() {
            return MinecraftColors.resolve("color_yellow_map");
        }

        @Override
        public @Nullable Color yellowText() {
            return MinecraftColors.resolve("yellow_text");
        }

    }

}
