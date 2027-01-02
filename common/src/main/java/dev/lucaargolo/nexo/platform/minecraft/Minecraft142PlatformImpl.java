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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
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
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Keys keys() {
        if (this.keys == null) {
            this.keys = new KeysImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(271, Minecraft142PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(543, Minecraft142PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(61, Minecraft142PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(279, Minecraft142PlatformImpl::applySoundsMap));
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
                "entity.generic.swim", "entity.minecart.inside", "entity.minecart.riding", "entity.pig.step", "entity.player.levelup", "entity.sheep.shear", "entity.sheep.step", "entity.skeleton.death",
                "entity.skeleton.step", "entity.spider.step", "entity.wither.ambient", "entity.wither.death", "entity.wither.hurt", "entity.wither.shoot", "entity.wither.spawn", "entity.wolf.step",
                "entity.zombie.infect", "entity.zombie.step", "entity.zombie_villager.converted", "entity.zombie_villager.cure"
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft100Platform.SoundsItem item;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable Minecraft100Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft100PlatformImpl.SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull SoundsBlock block() {
            if (this.block == null) {
                this.block = new SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft100PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft131Platform.LootsChest chest;
        private @Nullable LootsEntity entity;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft131Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft131PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.ImagesAchievement achievement;
        private @Nullable ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable Minecraft100Platform.ImagesEnvironment environment;
        private @Nullable Minecraft110Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable Minecraft131Platform.ImagesItem item;
        private @Nullable ImagesMisc misc;
        private @Nullable ImagesMob mob;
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
        public @NotNull ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new ImagesArmorImpl(this.nexo);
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
        public @NotNull Minecraft110Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft110PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft131Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft131PlatformImpl.ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new ImagesMobImpl(this.nexo);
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
        private @Nullable ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ModelsBlock block() {
            if (this.block == null) {
                this.block = new ModelsBlockImpl(this.nexo);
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft100Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft100Platform.FluidSounds fluidSound;
        private @Nullable Minecraft100Platform.SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft100Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable SpawnCategories spawnCategory;
        private @Nullable Minecraft100Platform.RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft100Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull Minecraft100Platform.ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull Minecraft100Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft100PlatformImpl.SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft100PlatformImpl.BiomeSoundsImpl(this.nexo);
            }
            return this.biomeSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
            }
            return this.biomePrecipitation;
        }

        @Override
        public @NotNull SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft100Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft100PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new ModelTransformsImpl(this.nexo);
            }
            return this.modelTransform;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull Minecraft100Platform.LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Minecraft100Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft100PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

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

    static class SoundsBlockImpl extends Minecraft131PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilDestroy() {
            return get("block.anvil.destroy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilLand() {
            return get("block.anvil.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilUse() {
            return get("block.anvil.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grassBreak() {
            return get("block.grass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gravelBreak() {
            return get("block.gravel.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandBreak() {
            return get("block.sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandStep() {
            return get("block.sand.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowBreak() {
            return get("block.snow.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowStep() {
            return get("block.snow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneBreak() {
            return get("block.stone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodBreak() {
            return get("block.wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woolBreak() {
            return get("block.wool.break");
        }

    }

    static class SoundsEntityImpl extends Minecraft121PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> batAmbient() {
            return get("entity.bat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> batDeath() {
            return get("entity.bat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> batHurt() {
            return get("entity.bat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> batTakeoff() {
            return get("entity.bat.takeoff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenStep() {
            return get("entity.chicken.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowStep() {
            return get("entity.cow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonDeath() {
            return get("entity.ender_dragon.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonFlap() {
            return get("entity.ender_dragon.flap");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonGrowl() {
            return get("entity.ender_dragon.growl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonHurt() {
            return get("entity.ender_dragon.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanScream() {
            return get("entity.enderman.scream");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanStare() {
            return get("entity.enderman.stare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericSwim() {
            return get("entity.generic.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> minecartInside() {
            return get("entity.minecart.inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> minecartRiding() {
            return get("entity.minecart.riding");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigStep() {
            return get("entity.pig.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerLevelup() {
            return get("entity.player.levelup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sheepShear() {
            return get("entity.sheep.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sheepStep() {
            return get("entity.sheep.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonDeath() {
            return get("entity.skeleton.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonStep() {
            return get("entity.skeleton.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spiderStep() {
            return get("entity.spider.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherAmbient() {
            return get("entity.wither.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherDeath() {
            return get("entity.wither.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherHurt() {
            return get("entity.wither.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherShoot() {
            return get("entity.wither.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherSpawn() {
            return get("entity.wither.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfStep() {
            return get("entity.wolf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieInfect() {
            return get("entity.zombie.infect");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieStep() {
            return get("entity.zombie.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerConverted() {
            return get("entity.zombie_villager.converted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerCure() {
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

    static class LootsBlockImpl extends Minecraft131PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> anvil() {
            return get("blocks/anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> beacon() {
            return get("blocks/beacon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> carrots() {
            return get("blocks/carrots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobblestoneWall() {
            return get("blocks/cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> flowerPot() {
            return get("blocks/flower_pot");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyCobblestoneWall() {
            return get("blocks/mossy_cobblestone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakButton() {
            return get("blocks/oak_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> potatoes() {
            return get("blocks/potatoes");
        }

    }

    static class LootsEntityImpl extends Minecraft121PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bat() {
            return get("entities/bat");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witch() {
            return get("entities/witch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wither() {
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

    static class ImagesArmorImpl extends Minecraft100PlatformImpl.ImagesArmorImpl implements ImagesArmor {

        public ImagesArmorImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> cloth1B() {
            return get("textures/models/armor/leather_layer_1_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> cloth2B() {
            return get("textures/models/armor/leather_layer_2_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> witherarmor() {
            return get("textures/entity/wither/wither_armor.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft131PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> beacon() {
            return get("textures/gui/container/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> repair() {
            return get("textures/gui/container/anvil.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft100PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> beacon() {
            return get("textures/entity/beacon_beam.png");
        }

        @Override
        public @Nullable Resource<Image> beam() {
            return get("textures/entity/beacon_beam.png");
        }

    }

    static class ImagesMobImpl extends Minecraft121PlatformImpl.ImagesMobImpl implements ImagesMob {

        public ImagesMobImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bat() {
            return get("textures/entity/bat.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonWither() {
            return get("textures/entity/skeleton/wither_skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> villagerWitch() {
            return get("textures/entity/witch.png");
        }

        @Override
        public @Nullable Resource<Image> wither() {
            return get("textures/entity/wither/wither.png");
        }

        @Override
        public @Nullable Resource<Image> witherInvul() {
            return get("textures/entity/wither/wither_invulnerable.png");
        }

        @Override
        public @Nullable Resource<Image> wolfCollar() {
            return get("textures/entity/wolf/wolf_collar.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillager() {
            return get("textures/entity/zombie_villager/zombie_villager.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft131PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> anvil() {
            return get("models/block/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> beacon() {
            return get("models/block/beacon.json");
        }

        @Override
        public @Nullable Resource<Model> carrots() {
            return get("models/block/carrots_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWall() {
            return get("models/block/cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> commandBlock() {
            return get("models/block/command_block.json");
        }

        @Override
        public @Nullable Resource<Model> flowerPot() {
            return get("models/block/flower_pot.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWall() {
            return get("models/block/mossy_cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> oakButton() {
            return get("models/block/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> potatoes() {
            return get("models/block/potatoes_stage0.json");
        }

    }

    static class ModelsItemImpl extends Minecraft131PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> anvil() {
            return get("models/item/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> bakedPotato() {
            return get("models/item/baked_potato.json");
        }

        @Override
        public @Nullable Resource<Model> batSpawnEgg() {
            return get("models/item/bat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> beacon() {
            return get("models/item/beacon.json");
        }

        @Override
        public @Nullable Resource<Model> carrot() {
            return get("models/item/carrot.json");
        }

        @Override
        public @Nullable Resource<Model> carrotOnAStick() {
            return get("models/item/carrot_on_a_stick.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWall() {
            return get("models/item/cobblestone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> commandBlock() {
            return get("models/item/command_block.json");
        }

        @Override
        public @Nullable Resource<Model> creeperHead() {
            return get("models/item/creeper_head.json");
        }

        @Override
        public @Nullable Resource<Model> flowerPot() {
            return get("models/item/flower_pot.json");
        }

        @Override
        public @Nullable Resource<Model> goldenCarrot() {
            return get("models/item/golden_carrot.json");
        }

        @Override
        public @Nullable Resource<Model> itemFrame() {
            return get("models/item/item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> map() {
            return get("models/item/map.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWall() {
            return get("models/item/mossy_cobblestone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> netherStar() {
            return get("models/item/nether_star.json");
        }

        @Override
        public @Nullable Resource<Model> oakButton() {
            return get("models/item/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> playerHead() {
            return get("models/item/player_head.json");
        }

        @Override
        public @Nullable Resource<Model> poisonousPotato() {
            return get("models/item/poisonous_potato.json");
        }

        @Override
        public @Nullable Resource<Model> potato() {
            return get("models/item/potato.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinPie() {
            return get("models/item/pumpkin_pie.json");
        }

        @Override
        public @Nullable Resource<Model> skeletonSkull() {
            return get("models/item/skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> witchSpawnEgg() {
            return get("models/item/witch_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> witherSkeletonSkull() {
            return get("models/item/wither_skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> zombieHead() {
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
