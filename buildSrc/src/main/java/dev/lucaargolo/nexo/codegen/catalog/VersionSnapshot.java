package dev.lucaargolo.nexo.codegen.catalog;

import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

public record VersionSnapshot(String version, int dataVersion, int assetVersion, VersionCatalogs catalogs) {

    static final List<KeyCatalogMeta> KEY_CATALOG_SPECS = List.of(
            new KeyCatalogMeta("blockShapes", "BlockShapes", "Key.BlockShape"),
            new KeyCatalogMeta("blockSounds", "BlockSounds", "Key.BlockSound"),
            new KeyCatalogMeta("blockColors", "BlockColors", "Key.BlockColor"),
            new KeyCatalogMeta("blockMobilities", "BlockMobilities", "Key.BlockMobility"),
            new KeyCatalogMeta("itemRarities", "ItemRarities", "Key.ItemRarity"),
            new KeyCatalogMeta("fluidSounds", "FluidSounds", "Key.FluidSound"),
            new KeyCatalogMeta("soundChannels", "SoundChannels", "Key.SoundChannel"),
            new KeyCatalogMeta("biomeColors", "BiomeColors", "Key.BiomeColor"),
            new KeyCatalogMeta("biomeSounds", "BiomeSounds", "Key.BiomeSound"),
            new KeyCatalogMeta("biomePrecipitations", "BiomePrecipitations", "Key.BiomePrecipitation"),
            new KeyCatalogMeta("spawnCategories", "SpawnCategories", "Key.SpawnCategory"),
            new KeyCatalogMeta("renderLayers", "RenderLayers", "Key.RenderLayer"),
            new KeyCatalogMeta("modelTransforms", "ModelTransforms", "Key.ModelTransform"),
            new KeyCatalogMeta("modelLights", "ModelLights", "Key.ModelLight"),
            new KeyCatalogMeta("lightLayers", "LightLayers", "Key.LightLayer"),
            new KeyCatalogMeta("signals", "Signals", "Key.Signal")
    );

    public static final List<FeatureSpec> FEATURE_SPECS = List.of(
            new FeatureSpec("blocks", "Blocks", "dev.lucaargolo.nexo.api.feature.block.BlockBase", "BlockBase", "Feature.Type.BLOCK", "minecraft:block", "block", null, "BLOCK_NAME"),
            new FeatureSpec("items", "Items", "dev.lucaargolo.nexo.api.feature.item.ItemBase", "ItemBase", "Feature.Type.ITEM", "minecraft:item", "item", null, "ITEM_NAME"),
            new FeatureSpec("fluids", "Fluids", "dev.lucaargolo.nexo.api.feature.fluid.FluidBase", "FluidBase", "Feature.Type.FLUID", "minecraft:fluid", "fluid", null, "FLUID_NAME"),
            new FeatureSpec("itemCategories", "ItemCategories", "dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase", "ItemCategoryBase", "Feature.Type.ITEM_CATEGORY", "minecraft:creative_mode_tab", "creative_mode_tab", null, null),
            new FeatureSpec("entities", "Entities", "dev.lucaargolo.nexo.api.feature.entity.EntityBase", "EntityBase", "Feature.Type.ENTITY", "minecraft:entity_type", "entity_type", null, "ENTITY_NAME"),
            new FeatureSpec("sounds", "Sounds", "dev.lucaargolo.nexo.api.feature.sound.SoundBase", "SoundBase", "Feature.Type.SOUND", "minecraft:sound_event", "sound_event", null, null),
            new FeatureSpec("particles", "Particles", "dev.lucaargolo.nexo.api.feature.particle.ParticleBase", "ParticleBase", "Feature.Type.PARTICLE", "minecraft:particle_type", "particle_type", null, null),
            new FeatureSpec("loots", "Loots", "dev.lucaargolo.nexo.api.feature.loot.LootBase", "LootBase", "Feature.Type.LOOT", null, "loot_table", "data/minecraft/loot_table/", null),
            new FeatureSpec("biomes", "Biomes", "dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase", "BiomeBase", "Feature.Type.BIOME", null, "worldgen/biome", "data/minecraft/worldgen/biome/", "BIOME"),
            new FeatureSpec("decorations", "Decorations", "dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase", "DecorationBase", "Feature.Type.DECORATION", null, "worldgen/placed_feature", "data/minecraft/worldgen/placed_feature/", null),
            new FeatureSpec("structures", "Structures", "dev.lucaargolo.nexo.api.feature.world.structure.StructureBase", "StructureBase", "Feature.Type.STRUCTURE", null, "worldgen/structure", "data/minecraft/worldgen/structure/", null),
            new FeatureSpec("worlds", "Worlds", "dev.lucaargolo.nexo.api.feature.world.WorldBase", "WorldBase", "Feature.Type.WORLD", null, null, null, null),
            new FeatureSpec("commands", "Commands", "dev.lucaargolo.nexo.api.feature.command.CommandBase", "CommandBase", "Feature.Type.COMMAND", null, null, null, null)
    );

    public static final List<ResourceSpec> RESOURCE_SPECS = List.of(
            new ResourceSpec("shaders", "Shaders", "dev.lucaargolo.nexo.api.resource.shader.Shader", "Resource<Shader>", "Resource.Type.SHADER", null, "assets/minecraft/shaders/core/", Pattern.compile("\\.(json|vsh|fsh)$"), "shaders/core/", ""),
            new ResourceSpec("images", "Images", "dev.lucaargolo.nexo.api.resource.image.Image", "Resource<Image>", "Resource.Type.IMAGE", "texture", "assets/minecraft/textures/", Pattern.compile("\\.png$"), "textures/", ".png"),
            new ResourceSpec("models", "Models", "dev.lucaargolo.nexo.api.resource.model.Model", "Resource<Model>", "Resource.Type.MODEL", "model", "assets/minecraft/models/", Pattern.compile("\\.json$"), "models/", ".json"),
            new ResourceSpec("fonts", "Fonts", "dev.lucaargolo.nexo.api.resource.font.Font", "Resource<Font>", "Resource.Type.FONT", "font", "assets/minecraft/font/", Pattern.compile("\\.json$"), "font/", ".json"),
            new ResourceSpec("languages", "Languages", "dev.lucaargolo.nexo.api.resource.language.Language", "Resource<Language>", "Resource.Type.LANGUAGE", null, "assets/minecraft/lang/", Pattern.compile("\\.(json|lang)$"), "lang/", ".json")
    );

    public static final List<TagSpec> TAG_SPECS = List.of(
            new TagSpec("blockTags", "BlockTags", "Feature.Type.BLOCK", null, "tag/block", "data/minecraft/tags/block/"),
            new TagSpec("itemTags", "ItemTags", "Feature.Type.ITEM", null, "tag/item", "data/minecraft/tags/item/"),
            new TagSpec("fluidTags", "FluidTags", "Feature.Type.FLUID", null, "tag/fluid", "data/minecraft/tags/fluid/"),
            new TagSpec("entityTags", "EntityTags", "Feature.Type.ENTITY", null, "tag/entity_type", "data/minecraft/tags/entity_type/"),
            new TagSpec("recipeTags", "RecipeTags", "Feature.Type.RECIPE", "minecraft:recipe_type", "recipe_type", null),
            new TagSpec("biomeTags", "BiomeTags", "Feature.Type.BIOME", null, "tag/worldgen/biome", "data/minecraft/tags/worldgen/biome/"),
            new TagSpec("structureTags", "StructureTags", "Feature.Type.STRUCTURE", null, "tag/worldgen/structure", "data/minecraft/tags/worldgen/structure/")
    );

    public VersionSnapshot(String version, int dataVersion, VersionCatalogs catalogs) {
        this(version, dataVersion, 0, catalogs);
    }

    public VersionSnapshot withCommands(Set<String> commands) {
        Map<String, Set<String>> updated = new LinkedHashMap<>(this.catalogs.features());
        Set<String> valid = new TreeSet<>();
        for (String command : commands) {
            if (MinecraftNaming.isValidLocationPath(command)) {
                valid.add(command);
            }
        }
        updated.put("commands", Collections.unmodifiableSortedSet(new TreeSet<>(valid)));
        return new VersionSnapshot(this.version, this.dataVersion, this.assetVersion, new VersionCatalogs(
                updated, this.catalogs.data(), this.catalogs.resources(), this.catalogs.tags(),
                this.catalogs.legacyMetadata(), this.catalogs.resourceLocPrefixes()
        ));
    }

    public record FeatureSpec(String key, String nestedName, String imp, String type, String ftype, String reg, String mcmetaKey, String jarPrefix, String dfu) {}

    public record ResourceSpec(
            String key,
            String nestedName,
            String imp,
            String type,
            String rtype,
            String mcmetaKey,
            String assetPrefix,
            Pattern extPattern,
            String locPrefix,
            String locSuffix
    ) {}

    public record TagSpec(String key, String nestedName, String ftype, String reg, String mcmetaKey, String jarPrefix) {}

    public record DataEntries(
            Set<String> components,
            Set<String> attributes,
            Set<String> properties,
            Map<String, String> propertyShapes,
            Map<String, String> fluidPropertyShapes
    ) {

        public DataEntries {
            components = Collections.unmodifiableSet(new LinkedHashSet<>(components));
            attributes = Collections.unmodifiableSet(new LinkedHashSet<>(attributes));
            properties = Collections.unmodifiableSet(new LinkedHashSet<>(properties));
            propertyShapes = Collections.unmodifiableMap(new LinkedHashMap<>(propertyShapes));
            fluidPropertyShapes = Collections.unmodifiableMap(new LinkedHashMap<>(fluidPropertyShapes));
        }

        public Set<String> propertyIds() {
            Set<String> ids = new TreeSet<>(this.properties);
            for (String id : this.fluidPropertyShapes.keySet()) {
                ids.add(id);
                ids.add(fluidPropertyId(id));
            }
            return ids;
        }

        public static String fluidPropertyId(String id) {
            return "fluid/" + id;
        }

    }

    public record VersionCatalogs(
            Map<String, Set<String>> features,
            DataEntries data,
            Map<String, Set<String>> resources,
            Map<String, Set<String>> tags,
            MetadataCatalog legacyMetadata,
            Map<String, String> resourceLocPrefixes
    ) {

        public VersionCatalogs {
            features = immutableStringSets(features);
            resources = immutableStringSets(resources);
            tags = immutableStringSets(tags);
            resourceLocPrefixes = Collections.unmodifiableMap(new LinkedHashMap<>(resourceLocPrefixes));
        }

        private static Map<String, Set<String>> immutableStringSets(Map<String, Set<String>> source) {
            Map<String, Set<String>> copy = new LinkedHashMap<>();
            source.forEach((k, v) -> copy.put(k, Collections.unmodifiableSortedSet(new TreeSet<>(v))));
            return Collections.unmodifiableMap(copy);
        }

    }

    record KeyCatalogMeta(String accessor, String nestedName, String keyType) {}

}
