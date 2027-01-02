package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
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

public final class Minecraft1144PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1144Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1140Platform.Blocks blocks;
    private @Nullable Minecraft1140Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1140Platform.Entities entities;
    private @Nullable Minecraft1140Platform.Sounds sounds;
    private @Nullable Minecraft1140Platform.Particles particles;
    private @Nullable Minecraft1140Platform.Loots loots;
    private @Nullable Minecraft1140Platform.Biomes biomes;
    private @Nullable Minecraft1140Platform.Decorations decorations;
    private @Nullable Minecraft1140Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1140Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1140Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft1140Platform.Images images;
    private @Nullable Minecraft1140Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1140Platform.Languages languages;
    private @Nullable Minecraft1140Platform.Tags tags;
    private @Nullable Minecraft1140Platform.Keys keys;
    private @Nullable Colors colors;

    public Minecraft1144PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.14.4";
    }

    @Override
    public int dataVersion() {
        return 1976;
    }

    @Override
    public int assetVersion() {
        return 4;
    }

    @Override
    public @NotNull Minecraft1140Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1140PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1140Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1140PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft1140Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1140PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1140Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1140PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1140Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1140PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1140Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1140PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1140Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1140PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1140PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1140Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1140PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1140PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1140PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1140PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1140PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft1140Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1140PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1140PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft1140Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft1140PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft1140Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1140PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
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
        result.put(Feature.Type.BLOCK, buildMap(676, Minecraft1140PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(877, Minecraft1140PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft1140PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(794, Minecraft1140PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(56, Minecraft1140PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(751, Minecraft1140PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(70, Minecraft1140PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(924, Minecraft1140PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft1130Platform.ColorsDye dye;
        private @Nullable Minecraft1130Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft1140Platform.ColorsSign sign;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft1130Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft1130PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft1130Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft1130PlatformImpl.ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1140Platform.ColorsSign sign() {
            if (this.sign == null) {
                this.sign = new Minecraft1140PlatformImpl.ColorsSignImpl();
            }
            return this.sign;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color clay() {
            return MinecraftColors.resolve("map/clay");
        }

        @Override
        public @Nullable Color colorBlack() {
            return MinecraftColors.resolve("map/color_black");
        }

        @Override
        public @Nullable Color colorBlue() {
            return MinecraftColors.resolve("map/color_blue");
        }

        @Override
        public @Nullable Color colorBrown() {
            return MinecraftColors.resolve("map/color_brown");
        }

        @Override
        public @Nullable Color colorCyan() {
            return MinecraftColors.resolve("map/color_cyan");
        }

        @Override
        public @Nullable Color colorGray() {
            return MinecraftColors.resolve("map/color_gray");
        }

        @Override
        public @Nullable Color colorGreen() {
            return MinecraftColors.resolve("map/color_green");
        }

        @Override
        public @Nullable Color colorLightBlue() {
            return MinecraftColors.resolve("map/color_light_blue");
        }

        @Override
        public @Nullable Color colorLightGray() {
            return MinecraftColors.resolve("map/color_light_gray");
        }

        @Override
        public @Nullable Color colorLightGreen() {
            return MinecraftColors.resolve("map/color_light_green");
        }

        @Override
        public @Nullable Color colorMagenta() {
            return MinecraftColors.resolve("map/color_magenta");
        }

        @Override
        public @Nullable Color colorOrange() {
            return MinecraftColors.resolve("map/color_orange");
        }

        @Override
        public @Nullable Color colorPink() {
            return MinecraftColors.resolve("map/color_pink");
        }

        @Override
        public @Nullable Color colorPurple() {
            return MinecraftColors.resolve("map/color_purple");
        }

        @Override
        public @Nullable Color colorRed() {
            return MinecraftColors.resolve("map/color_red");
        }

        @Override
        public @Nullable Color colorYellow() {
            return MinecraftColors.resolve("map/color_yellow");
        }

        @Override
        public @Nullable Color diamond() {
            return MinecraftColors.resolve("map/diamond");
        }

        @Override
        public @Nullable Color dirt() {
            return MinecraftColors.resolve("map/dirt");
        }

        @Override
        public @Nullable Color emerald() {
            return MinecraftColors.resolve("map/emerald");
        }

        @Override
        public @Nullable Color fire() {
            return MinecraftColors.resolve("map/fire");
        }

        @Override
        public @Nullable Color gold() {
            return MinecraftColors.resolve("map/gold");
        }

        @Override
        public @Nullable Color grass() {
            return MinecraftColors.resolve("map/grass");
        }

        @Override
        public @Nullable Color ice() {
            return MinecraftColors.resolve("map/ice");
        }

        @Override
        public @Nullable Color lapis() {
            return MinecraftColors.resolve("map/lapis");
        }

        @Override
        public @Nullable Color metal() {
            return MinecraftColors.resolve("map/metal");
        }

        @Override
        public @Nullable Color nether() {
            return MinecraftColors.resolve("map/nether");
        }

        @Override
        public @Nullable Color plant() {
            return MinecraftColors.resolve("map/plant");
        }

        @Override
        public @Nullable Color podzol() {
            return MinecraftColors.resolve("map/podzol");
        }

        @Override
        public @Nullable Color quartz() {
            return MinecraftColors.resolve("map/quartz");
        }

        @Override
        public @Nullable Color sand() {
            return MinecraftColors.resolve("map/sand");
        }

        @Override
        public @Nullable Color snow() {
            return MinecraftColors.resolve("map/snow");
        }

        @Override
        public @Nullable Color stone() {
            return MinecraftColors.resolve("map/stone");
        }

        @Override
        public @Nullable Color terracottaBlack() {
            return MinecraftColors.resolve("map/terracotta_black");
        }

        @Override
        public @Nullable Color terracottaBlue() {
            return MinecraftColors.resolve("map/terracotta_blue");
        }

        @Override
        public @Nullable Color terracottaBrown() {
            return MinecraftColors.resolve("map/terracotta_brown");
        }

        @Override
        public @Nullable Color terracottaCyan() {
            return MinecraftColors.resolve("map/terracotta_cyan");
        }

        @Override
        public @Nullable Color terracottaGray() {
            return MinecraftColors.resolve("map/terracotta_gray");
        }

        @Override
        public @Nullable Color terracottaGreen() {
            return MinecraftColors.resolve("map/terracotta_green");
        }

        @Override
        public @Nullable Color terracottaLightBlue() {
            return MinecraftColors.resolve("map/terracotta_light_blue");
        }

        @Override
        public @Nullable Color terracottaLightGray() {
            return MinecraftColors.resolve("map/terracotta_light_gray");
        }

        @Override
        public @Nullable Color terracottaLightGreen() {
            return MinecraftColors.resolve("map/terracotta_light_green");
        }

        @Override
        public @Nullable Color terracottaMagenta() {
            return MinecraftColors.resolve("map/terracotta_magenta");
        }

        @Override
        public @Nullable Color terracottaOrange() {
            return MinecraftColors.resolve("map/terracotta_orange");
        }

        @Override
        public @Nullable Color terracottaPink() {
            return MinecraftColors.resolve("map/terracotta_pink");
        }

        @Override
        public @Nullable Color terracottaPurple() {
            return MinecraftColors.resolve("map/terracotta_purple");
        }

        @Override
        public @Nullable Color terracottaRed() {
            return MinecraftColors.resolve("map/terracotta_red");
        }

        @Override
        public @Nullable Color terracottaWhite() {
            return MinecraftColors.resolve("map/terracotta_white");
        }

        @Override
        public @Nullable Color terracottaYellow() {
            return MinecraftColors.resolve("map/terracotta_yellow");
        }

        @Override
        public @Nullable Color water() {
            return MinecraftColors.resolve("map/water");
        }

        @Override
        public @Nullable Color wood() {
            return MinecraftColors.resolve("map/wood");
        }

        @Override
        public @Nullable Color wool() {
            return MinecraftColors.resolve("map/wool");
        }

    }

}
