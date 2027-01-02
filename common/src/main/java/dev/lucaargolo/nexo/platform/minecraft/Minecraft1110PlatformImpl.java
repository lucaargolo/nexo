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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft190Platform.Keys keys;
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
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl();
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
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft190Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft190PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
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
        result.put(Feature.Type.SOUND, buildMap(610, Minecraft1110PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(77, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(469, Minecraft1110PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(97, Minecraft1102PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(57, Minecraft1110PlatformImpl::applyCommandsMap));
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft190Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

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
        public @NotNull Minecraft190Platform.SoundsEnchant enchant() {
            if (this.enchant == null) {
                this.enchant = new Minecraft190PlatformImpl.SoundsEnchantImpl(this.nexo);
            }
            return this.enchant;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft190PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft172PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft190PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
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

        @Override
        public @NotNull Minecraft172Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft172PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft161Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft161Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft161PlatformImpl.ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull Minecraft174Platform.ImagesEffect effect() {
            if (this.effect == null) {
                this.effect = new Minecraft174PlatformImpl.ImagesEffectImpl(this.nexo);
            }
            return this.effect;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft161PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft161PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull ImagesItem item() {
            if (this.item == null) {
                this.item = new ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft180Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft180PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft161PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft161PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft161PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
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

    static class SoundsBlockImpl extends Minecraft1100PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerBoxClose() {
            return get("block.shulker_box.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerBoxOpen() {
            return get("block.shulker_box.open");
        }

    }

    static class SoundsEntityImpl extends Minecraft1100PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianFlop() {
            return get("entity.elder_guardian.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerAmbient() {
            return get("entity.evoker.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerCastSpell() {
            return get("entity.evoker.cast_spell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerDeath() {
            return get("entity.evoker.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerHurt() {
            return get("entity.evoker.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerPrepareAttack() {
            return get("entity.evoker.prepare_attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerPrepareSummon() {
            return get("entity.evoker.prepare_summon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerPrepareWololo() {
            return get("entity.evoker.prepare_wololo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerFangsAttack() {
            return get("entity.evoker_fangs.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaAmbient() {
            return get("entity.llama.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaAngry() {
            return get("entity.llama.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaChest() {
            return get("entity.llama.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaDeath() {
            return get("entity.llama.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaEat() {
            return get("entity.llama.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaHurt() {
            return get("entity.llama.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaSpit() {
            return get("entity.llama.spit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaStep() {
            return get("entity.llama.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaSwag() {
            return get("entity.llama.swag");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleChest() {
            return get("entity.mule.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vexAmbient() {
            return get("entity.vex.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vexCharge() {
            return get("entity.vex.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vexDeath() {
            return get("entity.vex.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vexHurt() {
            return get("entity.vex.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vindicatorAmbient() {
            return get("entity.vindicator.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vindicatorDeath() {
            return get("entity.vindicator.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vindicatorHurt() {
            return get("entity.vindicator.hurt");
        }

    }

    static class SoundsItemImpl extends Minecraft190PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipElytra() {
            return get("item.armor.equip_elytra");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bottleEmpty() {
            return get("item.bottle.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> totemUse() {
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

    static class LootsBlockImpl extends Minecraft190PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackShulkerBox() {
            return get("blocks/black_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueShulkerBox() {
            return get("blocks/blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> boneBlock() {
            return get("blocks/bone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownShulkerBox() {
            return get("blocks/brown_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanShulkerBox() {
            return get("blocks/cyan_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayShulkerBox() {
            return get("blocks/gray_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenShulkerBox() {
            return get("blocks/green_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueShulkerBox() {
            return get("blocks/light_blue_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeShulkerBox() {
            return get("blocks/lime_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaShulkerBox() {
            return get("blocks/magenta_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magmaBlock() {
            return get("blocks/magma_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherWartBlock() {
            return get("blocks/nether_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> observer() {
            return get("blocks/observer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeShulkerBox() {
            return get("blocks/orange_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkShulkerBox() {
            return get("blocks/pink_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redNetherBricks() {
            return get("blocks/red_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redShulkerBox() {
            return get("blocks/red_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shulkerBox() {
            return get("blocks/shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteShulkerBox() {
            return get("blocks/white_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowShulkerBox() {
            return get("blocks/yellow_shulker_box");
        }

    }

    static class LootsChestImpl extends Minecraft191PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> woodlandMansion() {
            return get("chests/woodland_mansion");
        }

    }

    static class LootsEntityImpl extends Minecraft1100PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> donkey() {
            return get("entities/donkey");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> evoker() {
            return get("entities/evoker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> husk() {
            return get("entities/husk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> llama() {
            return get("entities/llama");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mule() {
            return get("entities/mule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> vex() {
            return get("entities/vex");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> vindicator() {
            return get("entities/vindicator");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombieVillager() {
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

    static class ImagesBlockImpl extends Minecraft1100PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> observerBack() {
            return get("textures/block/observer_back.png");
        }

        @Override
        public @Nullable Resource<Image> observerBackLit() {
            return get("textures/block/observer_back_on.png");
        }

        @Override
        public @Nullable Resource<Image> observerFront() {
            return get("textures/block/observer_front.png");
        }

        @Override
        public @Nullable Resource<Image> observerSide() {
            return get("textures/block/observer_side.png");
        }

        @Override
        public @Nullable Resource<Image> observerTop() {
            return get("textures/block/observer_top.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopBlack() {
            return get("textures/block/black_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopBlue() {
            return get("textures/block/blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopBrown() {
            return get("textures/block/brown_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopCyan() {
            return get("textures/block/cyan_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopGray() {
            return get("textures/block/gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopGreen() {
            return get("textures/block/green_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopLightBlue() {
            return get("textures/block/light_blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopLime() {
            return get("textures/block/lime_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopMagenta() {
            return get("textures/block/magenta_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopOrange() {
            return get("textures/block/orange_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopPink() {
            return get("textures/block/pink_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopPurple() {
            return get("textures/block/purple_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopRed() {
            return get("textures/block/red_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopSilver() {
            return get("textures/block/light_gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopWhite() {
            return get("textures/block/white_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerTopYellow() {
            return get("textures/block/yellow_shulker_box.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1100PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> illagerEvoker() {
            return get("textures/entity/illager/evoker.png");
        }

        @Override
        public @Nullable Resource<Image> illagerFangs() {
            return get("textures/entity/illager/evoker_fangs.png");
        }

        @Override
        public @Nullable Resource<Image> illagerVex() {
            return get("textures/entity/illager/vex.png");
        }

        @Override
        public @Nullable Resource<Image> illagerVexCharging() {
            return get("textures/entity/illager/vex_charging.png");
        }

        @Override
        public @Nullable Resource<Image> illagerVindicator() {
            return get("textures/entity/illager/vindicator.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorBlack() {
            return get("textures/entity/llama/decor/black.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorBlue() {
            return get("textures/entity/llama/decor/blue.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorBrown() {
            return get("textures/entity/llama/decor/brown.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorCyan() {
            return get("textures/entity/llama/decor/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorGray() {
            return get("textures/entity/llama/decor/gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorGreen() {
            return get("textures/entity/llama/decor/green.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorLightBlue() {
            return get("textures/entity/llama/decor/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorLime() {
            return get("textures/entity/llama/decor/lime.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorMagenta() {
            return get("textures/entity/llama/decor/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorOrange() {
            return get("textures/entity/llama/decor/orange.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorPink() {
            return get("textures/entity/llama/decor/pink.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorPurple() {
            return get("textures/entity/llama/decor/purple.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorRed() {
            return get("textures/entity/llama/decor/red.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorSilver() {
            return get("textures/entity/llama/decor/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorWhite() {
            return get("textures/entity/llama/decor/white.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorDecorYellow() {
            return get("textures/entity/llama/decor/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> llamaLlama() {
            return get("textures/entity/llama/creamy.png");
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaBrown() {
            return get("textures/entity/llama/brown.png");
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaCreamy() {
            return get("textures/entity/llama/creamy.png");
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaGray() {
            return get("textures/entity/llama/gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaWhite() {
            return get("textures/entity/llama/white.png");
        }

        @Override
        public @Nullable Resource<Image> llamaSpit() {
            return get("textures/entity/llama/spit.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerBlack() {
            return get("textures/entity/shulker/shulker_black.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerBlue() {
            return get("textures/entity/shulker/shulker_blue.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerBrown() {
            return get("textures/entity/shulker/shulker_brown.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerCyan() {
            return get("textures/entity/shulker/shulker_cyan.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerGray() {
            return get("textures/entity/shulker/shulker_gray.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerGreen() {
            return get("textures/entity/shulker/shulker_green.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerLightBlue() {
            return get("textures/entity/shulker/shulker_light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerLime() {
            return get("textures/entity/shulker/shulker_lime.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerMagenta() {
            return get("textures/entity/shulker/shulker_magenta.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerOrange() {
            return get("textures/entity/shulker/shulker_orange.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerPink() {
            return get("textures/entity/shulker/shulker_pink.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerPurple() {
            return get("textures/entity/shulker/shulker_purple.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerRed() {
            return get("textures/entity/shulker/shulker_red.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerSilver() {
            return get("textures/entity/shulker/shulker_light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerWhite() {
            return get("textures/entity/shulker/shulker_white.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerYellow() {
            return get("textures/entity/shulker/shulker_yellow.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft190PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerShulkerBox() {
            return get("textures/gui/container/shulker_box.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1100PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> mapFilledMarkings() {
            return get("textures/item/filled_map_markings.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShell() {
            return get("textures/item/shulker_shell.png");
        }

        @Override
        public @Nullable Resource<Image> totem() {
            return get("textures/item/totem_of_undying.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1100PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> observer() {
            return get("models/block/observer.json");
        }

        @Override
        public @Nullable Resource<Model> observerPowered() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1100PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackShulkerBox() {
            return get("models/item/black_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blueShulkerBox() {
            return get("models/item/blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> brownShulkerBox() {
            return get("models/item/brown_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> cyanShulkerBox() {
            return get("models/item/cyan_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> grayShulkerBox() {
            return get("models/item/gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> greenShulkerBox() {
            return get("models/item/green_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueShulkerBox() {
            return get("models/item/light_blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> limeShulkerBox() {
            return get("models/item/lime_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> magentaShulkerBox() {
            return get("models/item/magenta_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> observer() {
            return get("models/item/observer.json");
        }

        @Override
        public @Nullable Resource<Model> orangeShulkerBox() {
            return get("models/item/orange_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> pinkShulkerBox() {
            return get("models/item/pink_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> purpleShulkerBox() {
            return get("models/item/purple_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> redShulkerBox() {
            return get("models/item/red_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> shulkerBox() {
            return get("models/item/shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> shulkerShell() {
            return get("models/item/shulker_shell.json");
        }

        @Override
        public @Nullable Resource<Model> silverShulkerBox() {
            return get("models/item/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> totem() {
            return get("models/item/totem_of_undying.json");
        }

        @Override
        public @Nullable Resource<Model> whiteShulkerBox() {
            return get("models/item/white_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> yellowShulkerBox() {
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
