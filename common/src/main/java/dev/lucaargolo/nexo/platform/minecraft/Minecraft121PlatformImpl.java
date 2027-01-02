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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft100Platform.Keys keys;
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
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft100PlatformImpl.KeysImpl(this.nexo);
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
        private @Nullable Minecraft110Platform.LootsChest chest;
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
        public @NotNull Minecraft110Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft110PlatformImpl.LootsChestImpl(this.nexo);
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
        private @Nullable Minecraft100Platform.ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable Minecraft100Platform.ImagesEnvironment environment;
        private @Nullable Minecraft110Platform.ImagesFont font;
        private @Nullable Minecraft100Platform.ImagesGui gui;
        private @Nullable Minecraft100Platform.ImagesItem item;
        private @Nullable Minecraft100Platform.ImagesMisc misc;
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
        public @NotNull Minecraft100Platform.ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new Minecraft100PlatformImpl.ImagesArmorImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft100PlatformImpl.ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft100PlatformImpl.ImagesMiscImpl(this.nexo);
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

    static class SoundsBlockImpl extends Minecraft100PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lavaAmbient() {
            return get("block.lava.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lavaPop() {
            return get("block.lava.pop");
        }

    }

    static class SoundsEntityImpl extends Minecraft100PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catAmbient() {
            return get("entity.cat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catHurt() {
            return get("entity.cat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catPurr() {
            return get("entity.cat.purr");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catPurreow() {
            return get("entity.cat.purreow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemAttack() {
            return get("entity.iron_golem.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemDeath() {
            return get("entity.iron_golem.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemHurt() {
            return get("entity.iron_golem.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemStep() {
            return get("entity.iron_golem.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieAttackIronDoor() {
            return get("entity.zombie.attack_iron_door");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieAttackWoodenDoor() {
            return get("entity.zombie.attack_wooden_door");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieBreakWoodenDoor() {
            return get("entity.zombie.break_wooden_door");
        }

    }

    static class LootsBlockImpl extends Minecraft100PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneLamp() {
            return get("blocks/redstone_lamp");
        }

    }

    static class LootsEntityImpl extends Minecraft100PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironGolem() {
            return get("entities/iron_golem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ocelot() {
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

    static class ImagesMobImpl extends Minecraft100PlatformImpl.ImagesMobImpl implements ImagesMob {

        public ImagesMobImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> catBlack() {
            return get("textures/entity/cat/all_black.png");
        }

        @Override
        public @Nullable Resource<Image> catRed() {
            return get("textures/entity/cat/red.png");
        }

        @Override
        public @Nullable Resource<Image> catSiamese() {
            return get("textures/entity/cat/siamese.png");
        }

        @Override
        public @Nullable Resource<Image> ozelot() {
            return get("textures/entity/cat/ocelot.png");
        }

        @Override
        public @Nullable Resource<Image> villagerGolem() {
            return get("textures/entity/iron_golem/iron_golem.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft100PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> redstoneLamp() {
            return get("models/block/redstone_lamp.json");
        }

    }

    static class ModelsItemImpl extends Minecraft110PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> experienceBottle() {
            return get("models/item/experience_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> fireCharge() {
            return get("models/item/fire_charge.json");
        }

        @Override
        public @Nullable Resource<Model> ocelotSpawnEgg() {
            return get("models/item/ocelot_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneLamp() {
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
