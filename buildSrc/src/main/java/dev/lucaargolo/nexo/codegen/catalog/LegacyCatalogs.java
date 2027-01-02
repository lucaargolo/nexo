package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.codegen.catalog.FluidCatalogs.FluidData;
import dev.lucaargolo.nexo.codegen.catalog.MetadataCatalog.BlockState;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming.Qualification;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.FeatureSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.ResourceSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.TagSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.LegacyReleaseArtifacts;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class LegacyCatalogs {

    private static final String MCDATA_REVISION = "0472b895985a7be903a86dfd8ce814c1edb8d8d2";
    private static final String MCDATA_BASE = "https://raw.githubusercontent.com/PrismarineJS/minecraft-data/" + MCDATA_REVISION + "/data/";
    private static final Pattern LEGACY_MOB_NAME = Pattern.compile("[A-Z][A-Za-z0-9]*");
    private static final Map<String, Integer> LEGACY_ENTITY_ANCHORS = Map.of(
            "Creeper", 50, "Zombie", 54, "PigZombie", 57, "LavaSlime", 62, "EntityHorse", 100, "Villager", 120
    );

    private static final Map<String, String> HISTORICAL_BLOCK_NAMES = Map.ofEntries(
            Map.entry("blockDiamond", "diamond_block"), Map.entry("blockGold", "gold_block"), Map.entry("blockIron", "iron_block"),
            Map.entry("blockEmerald", "emerald_block"), Map.entry("blockCoal", "coal_block"), Map.entry("blockRedstone", "redstone_block"),
            Map.entry("blockLapis", "lapis_block"), Map.entry("oreLapis", "lapis_ore"), Map.entry("stoneMoss", "mossy_cobblestone"),
            Map.entry("enchantmentTable", "enchanting_table"), Map.entry("mobSpawner", "spawner"), Map.entry("fence", "oak_fence"),
            Map.entry("fenceGate", "oak_fence_gate"), Map.entry("doorWood", "oak_door"), Map.entry("trapdoor", "oak_trapdoor"),
            Map.entry("netherBrick", "nether_bricks"), Map.entry("vine", "vine"), Map.entry("reeds", "sugar_cane"),
            Map.entry("daylightDetector", "daylight_detector"), Map.entry("clayHardened", "terracotta"), Map.entry("hayBlock", "hay_block"),
            Map.entry("bed", "red_bed"), Map.entry("crops", "wheat"), Map.entry("portal", "nether_portal"), Map.entry("redstoneDust", "redstone_wire"),
            Map.entry("wood", "oak_planks"), Map.entry("log", "oak_log"), Map.entry("leaves", "oak_leaves"), Map.entry("sapling", "oak_sapling"),
            Map.entry("tallgrass", "dead_bush"), Map.entry("sign", "oak_sign"), Map.entry("deadbush", "dead_bush"),
            Map.entry("stairsWood", "oak_stairs"), Map.entry("stairsWoodOak", "oak_stairs"), Map.entry("stairsWoodBirch", "birch_stairs"),
            Map.entry("stairsWoodSpruce", "spruce_stairs"), Map.entry("stairsWoodJungle", "jungle_stairs"),
            Map.entry("cobbleWall", "cobblestone_wall"), Map.entry("flowerPot", "flower_pot"),
            Map.entry("weightedPlate_light", "light_weighted_pressure_plate"), Map.entry("weightedPlate_heavy", "heavy_weighted_pressure_plate")
    );
    private static final Map<String, String> HISTORICAL_BLOCK_TYPES = Map.of(
            "net.minecraft.block.BlockFlowerPot", "flower_pot", "net.minecraft.block.BlockPistonExtension", "piston_head",
            "net.minecraft.block.BlockPistonMoving", "moving_piston", "net.minecraft.block.BlockWall", "cobblestone_wall"
    );
    private static final Map<String, String> HISTORICAL_ITEM_NAMES = Map.ofEntries(
            Map.entry("bed", "red_bed"), Map.entry("boat", "oak_boat"), Map.entry("doorWood", "oak_door"), Map.entry("sign", "oak_sign"),
            Map.entry("helmetCloth", "leather_helmet"), Map.entry("chestplateCloth", "leather_chestplate"), Map.entry("leggingsCloth", "leather_leggings"),
            Map.entry("helmetChain", "chainmail_helmet"), Map.entry("chestplateChain", "chainmail_chestplate"),
            Map.entry("leggingsChain", "chainmail_leggings"), Map.entry("bootsChain", "chainmail_boots"),
            Map.entry("porkchopRaw", "porkchop"), Map.entry("chickenRaw", "chicken"), Map.entry("beefRaw", "beef"), Map.entry("beefCooked", "cooked_beef"),
            Map.entry("fishRaw", "cod"), Map.entry("fishCooked", "cooked_cod"), Map.entry("milk", "milk_bucket"),
            Map.entry("reeds", "sugar_cane"), Map.entry("slimeball", "slime_ball"), Map.entry("seeds", "wheat_seeds"), Map.entry("melon", "melon_slice"),
            Map.entry("minecartChest", "chest_minecart"), Map.entry("minecartFurnace", "furnace_minecart"),
            Map.entry("minecartTnt", "tnt_minecart"), Map.entry("minecartHopper", "hopper_minecart"),
            Map.entry("eyeOfEnder", "ender_eye"), Map.entry("speckledMelon", "glistering_melon_slice"), Map.entry("expBottle", "experience_bottle"),
            Map.entry("writingBook", "writable_book"), Map.entry("netherquartz", "quartz"), Map.entry("diode", "repeater"),
            Map.entry("comparator", "comparator"), Map.entry("emptyMap", "map"), Map.entry("map", "filled_map"), Map.entry("clay", "clay_ball"),
            Map.entry("horsearmormetal", "iron_horse_armor"), Map.entry("horsearmorgold", "golden_horse_armor"),
            Map.entry("horsearmordiamond", "diamond_horse_armor")
    );

    public static final int FLATTENING_DATA_VERSION = 1451;

    public static final List<LegacyVersionSpec> LEGACY_VERSIONS = List.of(
            new LegacyVersionSpec("1.7.2", "1.7", 0), new LegacyVersionSpec("1.7.4", "1.7", 0), new LegacyVersionSpec("1.7.5", "1.7", 0),
            new LegacyVersionSpec("1.7.6", "1.7", 0), new LegacyVersionSpec("1.7.8", "1.7", 0), new LegacyVersionSpec("1.7.9", "1.7", 0),
            new LegacyVersionSpec("1.7.10", "1.7", 0), new LegacyVersionSpec("1.8.8", "1.8", 100), new LegacyVersionSpec("1.9.4", "1.9.4", 184),
            new LegacyVersionSpec("1.10.2", "1.10.2", 512), new LegacyVersionSpec("1.11.2", "1.11.2", 922),
            new LegacyVersionSpec("1.12.2", "1.12.2", 1343), new LegacyVersionSpec("1.13.2", "1.13.2", 1631)
    );

    private LegacyCatalogs() {}

    public static List<VersionSnapshot> loadSnapshots(File cache, Map<String, String> versionUrls, List<Qualification> qualifications) throws IOException {
        File mcdataCache = new File(new File(cache, "mcdata"), MCDATA_REVISION);
        Files.createDirectories(mcdataCache.toPath());
        JsonObject pcPaths = MinecraftDownloads.fetchJsonCached(new File(mcdataCache, "dataPaths.json"), MCDATA_BASE + "dataPaths.json").getAsJsonObject("pc");
        Map<String, LegacyVersionSpec> specs = new TreeMap<>();
        for (LegacyVersionSpec legacy : LEGACY_VERSIONS) {
            specs.put(legacy.version(), legacy);
        }
        for (Qualification entry : qualifications) {
            String ver = entry.artifactVersion();
            if (MinecraftNaming.versionSortKey(ver).compareTo(MinecraftNaming.versionSortKey("1.14")) < 0) {
                specs.computeIfAbsent(ver, id -> {
                    String[] p = id.split("\\.");
                    String fam = p[0] + "." + p[1];
                    return new LegacyVersionSpec(id, pcPaths.has(id) ? id : fam, "1.8".equals(fam) ? 100 : 0);
                });
            }
        }
        List<VersionSnapshot> snapshots = new ArrayList<>();
        for (LegacyVersionSpec declared : specs.values()) {
            LegacyReleaseArtifacts artifacts = LegacyReleaseArtifacts.load(cache, versionUrls, declared.version());
            int dv = MinecraftNaming.versionSortKey(declared.version()).compareTo(MinecraftNaming.versionSortKey("1.9")) >= 0
                    ? readDataVersion(artifacts) : declared.dataVersion();
            LegacyVersionSpec legacy = new LegacyVersionSpec(declared.version(), declared.mcdataKey(), dv);
            JsonObject paths = pcPaths.getAsJsonObject(legacy.mcdataKey());
            VersionCatalogs catalogs = preRegistry(legacy.version())
                    ? loadEarlyCatalogs(cache, artifacts)
                    : loadLegacyCatalogs(mcdataCache, legacy, paths == null ? new JsonObject() : paths, cache, versionUrls, artifacts);
            snapshots.add(new VersionSnapshot(legacy.version(), legacy.dataVersion(), legacyAssetVersion(legacy.version()), catalogs));
        }
        return snapshots;
    }

    public static boolean preRegistry(String version) {
        return MinecraftNaming.versionSortKey(version).compareTo(MinecraftNaming.versionSortKey("1.7")) < 0;
    }

    public static boolean preFlattening(int dataVersion) {
        return dataVersion < FLATTENING_DATA_VERSION;
    }

    public static List<VersionSnapshot> populateHistoricalAttributes(
            File cache,
            Map<String, String> versionUrls,
            List<VersionSnapshot> snapshots
    ) throws IOException {
        File mcdataCache = new File(new File(cache, "mcdata"), MCDATA_REVISION);
        Files.createDirectories(mcdataCache.toPath());
        JsonObject pcPaths = MinecraftDownloads.fetchJsonCached(new File(mcdataCache, "dataPaths.json"), MCDATA_BASE + "dataPaths.json").getAsJsonObject("pc");
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            DataEntries data = snap.catalogs().data();
            if (!data.attributes().isEmpty()) {
                result.add(snap);
                continue;
            }
            JsonObject pathsObj = resolveAttributePaths(pcPaths, snap.version());
            if (pathsObj == null) {
                result.add(snap);
                continue;
            }
            Set<String> candidates = new TreeSet<>();
            for (JsonElement el : readMcdata(mcdataCache, pathsObj.get("attributes").getAsString() + "/attributes.json")) {
                candidates.add(el.getAsJsonObject().get("resource").getAsString());
            }
            if (candidates.isEmpty()) {
                result.add(snap);
                continue;
            }
            File jar = MinecraftDownloads.legacyClientJar(cache, snap.version(), MinecraftDownloads.versionMeta(cache, snap.version(), versionUrls));
            Set<String> strings = ReleaseMappings.readStringConstants(jar, "Minecraft " + snap.version());
            Set<String> attrs = new TreeSet<>();
            for (String res : candidates) {
                if (strings.contains(res)) {
                    attrs.add(MinecraftNaming.canonicalAttributeId(res));
                }
            }
            DataEntries withAttrs = new DataEntries(data.components(), attrs, data.properties(), data.propertyShapes(), data.fluidPropertyShapes());
            VersionCatalogs c = snap.catalogs();
            result.add(new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(),
                    new VersionCatalogs(c.features(), withAttrs, c.resources(), c.tags(), c.legacyMetadata(), c.resourceLocPrefixes())));
        }
        return result;
    }

    static JsonArray readMcdata(File mcdataCache, String relative) throws IOException {
        return MinecraftDownloads.fetchJsonArrayCached(new File(mcdataCache, relative.replace('/', '_')), MCDATA_BASE + relative);
    }

    // --- 1.7..1.13.2 Legacy Loading ---

    private static VersionCatalogs loadLegacyCatalogs(
            File mcdataCache,
            LegacyVersionSpec legacy,
            JsonObject pathsObj,
            File cache,
            Map<String, String> versionUrls,
            LegacyReleaseArtifacts artifacts
    ) throws IOException {
        Map<String, Set<String>> features = emptyMap(VersionSnapshot.FEATURE_SPECS.stream().map(FeatureSpec::key).toList());
        Map<String, Set<Integer>> sourceItemVars = new TreeMap<>();
        Map<String, Integer> legacyBlockIds = new TreeMap<>();
        Set<String> properties = new TreeSet<>();
        Map<String, String> propertyShapes = new TreeMap<>();

        boolean validate = LEGACY_VERSIONS.stream().noneMatch(s -> s.version().equals(legacy.version()));
        Set<String> strings = validate ? ReleaseMappings.readStringConstants(artifacts.client(), "Minecraft " + legacy.version()) : Set.of();

        if (pathsObj.has("blocks")) {
            for (JsonElement el : readMcdata(mcdataCache, pathsObj.get("blocks").getAsString() + "/blocks.json")) {
                JsonObject obj = el.getAsJsonObject();
                String name = obj.get("name").getAsString();
                if (!hasString(validate, strings, name)) {
                    continue;
                }
                features.get("blocks").add(name);
                if (obj.has("id") && obj.get("id").isJsonPrimitive()) {
                    legacyBlockIds.put(name, obj.get("id").getAsInt());
                }
                if (obj.has("states") && obj.get("states").isJsonArray()) {
                    obj.getAsJsonArray("states").forEach(stEl -> {
                        if (stEl.isJsonObject() && stEl.getAsJsonObject().has("name")) {
                            JsonObject st = stEl.getAsJsonObject();
                            String prop = name + "/" + st.get("name").getAsString();
                            properties.add(prop);
                            propertyShapes.putIfAbsent(prop, legacyStateShape(st));
                        }
                    });
                }
            }
        }
        if (pathsObj.has("items")) {
            for (JsonElement el : readMcdata(mcdataCache, pathsObj.get("items").getAsString() + "/items.json")) {
                JsonObject obj = el.getAsJsonObject();
                String name = obj.get("name").getAsString();
                if (!hasString(validate, strings, name)) {
                    continue;
                }
                features.get("items").add(name);
                if (obj.has("variations") && obj.get("variations").isJsonArray()) {
                    obj.getAsJsonArray("variations").forEach(ve -> {
                        if (ve.isJsonObject() && ve.getAsJsonObject().has("metadata")) {
                            sourceItemVars.computeIfAbsent(name, ignored -> new TreeSet<>()).add(ve.getAsJsonObject().get("metadata").getAsInt());
                        }
                    });
                }
            }
        }
        if (pathsObj.has("entities")) {
            JsonArray arr = readMcdata(mcdataCache, pathsObj.get("entities").getAsString() + "/entities.json");
            arr.forEach(el -> {
                JsonObject obj = el.getAsJsonObject();
                if (obj.has("name")) {
                    String name = obj.get("name").getAsString();
                    if (hasString(validate, strings, name) || (obj.has("displayName") && strings.contains(obj.get("displayName").getAsString().replace(" ", "")))) {
                        features.get("entities").add(name);
                    }
                }
            });
            Set<Integer> eggMeta = spawnEggCandidates(arr);
            if (!eggMeta.isEmpty()) {
                sourceItemVars.put("spawn_egg", new TreeSet<>(eggMeta));
            }
        }
        if (pathsObj.has("biomes")) {
            Set<Integer> numBiomes = legacy.dataVersion() < 169 && validate ? readBiomeIds(artifacts) : Set.of();
            readMcdata(mcdataCache, pathsObj.get("biomes").getAsString() + "/biomes.json").forEach(el -> {
                JsonObject obj = el.getAsJsonObject();
                if (obj.has("name")) {
                    String name = obj.get("name").getAsString();
                    if (hasString(validate, strings, name) || (obj.has("id") && numBiomes.contains(obj.get("id").getAsInt()))
                            || (obj.has("displayName") && strings.contains(obj.get("displayName").getAsString()))) {
                        features.get("biomes").add(name);
                    }
                }
            });
        }
        if (validate) {
            Map<String, Integer> biomes = readNumericRegistry(artifacts, "net.minecraft.world.biome.Biome");
            if (!biomes.isEmpty()) {
                features.get("biomes").clear();
                features.get("biomes").addAll(biomes.keySet());
            }
        }

        Map<String, Set<String>> resources = emptyMap(VersionSnapshot.RESOURCE_SPECS.stream().map(ResourceSpec::key).toList());
        Map<String, Set<String>> tags = emptyMap(VersionSnapshot.TAG_SPECS.stream().map(TagSpec::key).toList());
        MinecraftDownloads.collectAssetIndexResources(cache, legacy.version(), artifacts.metadata(), resources);
        SoundCatalogs.collectLegacySounds(cache, legacy.version(), artifacts.metadata(), features.get("sounds"));
        if (legacy.dataVersion() >= 169 && artifacts.server() != null) {
            collectLegacyJarCatalogs(artifacts.server(), preFlattening(legacy.dataVersion()) ? "assets/minecraft/loot_tables/" : "data/minecraft/loot_tables/", features, tags);
        }
        if (!preFlattening(legacy.dataVersion())) {
            addFlattenedBlocksAndItems(artifacts, features);
        }
        File mapZip = legacy.dataVersion() >= 1139 && !ReleaseMappings.usesCalamus(legacy.version())
                ? MinecraftDownloads.mcpConfigZip(cache, legacy.version()) : ReleaseMappings.srgArchive(cache, legacy.version());
        FluidData fluidData = FluidCatalogs.extractLegacyFluidData(artifacts.client(), mapZip);
        features.get("fluids").addAll(fluidData.ids());
        features.get("particles").addAll(SoundCatalogs.readLegacyParticleIds(cache, legacy, artifacts.client()));
        Map<String, String> prefixes = new LinkedHashMap<>();
        MinecraftDownloads.collectArchiveResources(artifacts.client(), legacy.version(), resources, prefixes);
        features.get("itemCategories").addAll(MinecraftDownloads.loadItemCategories(cache, versionUrls, legacy.version()));

        return new VersionCatalogs(
                features, new DataEntries(Set.of(), Set.of(), properties, propertyShapes, fluidData.propertyShapes()),
                resources, tags, MetadataCatalog.source(legacyBlockIds, sourceItemVars), prefixes
        );
    }

    private static void collectLegacyJarCatalogs(
            File jarFile,
            String lootPrefix,
            Map<String, Set<String>> features,
            Map<String, Set<String>> tags
    ) throws IOException {
        try (ZipFile zip = new ZipFile(jarFile)) {
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                String name = e.getName();
                if (e.isDirectory() || !name.endsWith(".json")) {
                    continue;
                }
                if (name.startsWith(lootPrefix)) {
                    features.get("loots").add(name.substring(lootPrefix.length(), name.length() - 5));
                } else if (name.startsWith("data/minecraft/tags/")) {
                    String rel = name.substring("data/minecraft/tags/".length(), name.length() - 5);
                    int slash = rel.indexOf('/');
                    if (slash > 0) {
                        String key = switch (rel.substring(0, slash)) {
                            case "blocks" -> "blockTags";
                            case "items" -> "itemTags";
                            case "fluids" -> "fluidTags";
                            case "entity_types" -> "entityTags";
                            default -> null;
                        };
                        if (key != null && slash + 1 < rel.length()) {
                            tags.get(key).add(rel.substring(slash + 1));
                        }
                    }
                }
            }
        }
    }

    private static Set<Integer> spawnEggCandidates(JsonArray entities) {
        Set<Integer> mobIds = new TreeSet<>();
        Map<String, Integer> byName = new TreeMap<>();
        for (JsonElement el : entities) {
            if (!el.isJsonObject()) {
                return Set.of();
            }
            JsonObject ent = el.getAsJsonObject();
            JsonElement type = ent.get("type");
            if (type == null || !type.isJsonPrimitive() || !"mob".equals(type.getAsString())) {
                continue;
            }
            JsonElement nameEl = ent.get("name");
            JsonElement idEl = ent.get("id");
            if (!(nameEl instanceof JsonPrimitive np) || !np.isString() || !(idEl instanceof JsonPrimitive ip) || !ip.isNumber()) {
                return Set.of();
            }
            String name = np.getAsString();
            int id = ip.getAsInt();
            if (!LEGACY_MOB_NAME.matcher(name).matches() || id < 40) {
                return Set.of();
            }
            mobIds.add(id);
            byName.putIfAbsent(name, id);
        }
        if (mobIds.isEmpty() || LEGACY_ENTITY_ANCHORS.entrySet().stream().anyMatch(a -> !a.getValue().equals(byName.get(a.getKey())))) {
            return Set.of();
        }
        return Collections.unmodifiableSet(mobIds);
    }

    // --- 1.0..1.6.4 Early Registry Evidence ---

    private static VersionCatalogs loadEarlyCatalogs(File cache, LegacyReleaseArtifacts artifacts) throws IOException {
        Map<String, Set<String>> features = emptyMap(VersionSnapshot.FEATURE_SPECS.stream().map(FeatureSpec::key).toList());
        Map<String, Set<String>> resources = emptyMap(VersionSnapshot.RESOURCE_SPECS.stream().map(ResourceSpec::key).toList());
        Map<String, Set<String>> tags = emptyMap(VersionSnapshot.TAG_SPECS.stream().map(TagSpec::key).toList());
        MetadataCatalog metadata = fillEarlyRegistries(cache, artifacts, features);
        MinecraftDownloads.collectAssetIndexResources(cache, artifacts.version(), artifacts.metadata(), resources);
        Map<String, String> prefixes = new LinkedHashMap<>();
        MinecraftDownloads.collectArchiveResources(artifacts.client(), artifacts.version(), resources, prefixes);
        return new VersionCatalogs(features, new DataEntries(Set.of(), Set.of(), Set.of(), Map.of(), Map.of()), resources, tags, metadata, prefixes);
    }

    private static MetadataCatalog fillEarlyRegistries(File cache, LegacyReleaseArtifacts artifacts, Map<String, Set<String>> features) throws IOException {
        Map<String, String> lang = readLanguage(cache, artifacts);
        Map<String, String> blockFields = new TreeMap<>();
        Map<String, String> itemTypes = new TreeMap<>();
        Map<String, String> blockAliases = new TreeMap<>();
        Map<String, String> itemAliases = new TreeMap<>();
        Map<String, Integer> blocks = readNamedInitializers(artifacts, "net.minecraft.block.Block", "tile.", lang, blockFields, new TreeMap<>(), blockAliases);
        if (hasImplicitAirBlock(artifacts, blocks)) {
            blocks.putIfAbsent("air", 0);
        }
        if (blocks.containsKey("snow") && blocks.containsKey("snow_block")) {
            recordAlias(blockAliases, "snow_layer", "snow");
        }
        Map<String, Integer> items = readNamedInitializers(artifacts, "net.minecraft.item.Item", "item.", lang, new TreeMap<>(), itemTypes, itemAliases);
        features.get("blocks").addAll(blocks.keySet());
        features.get("items").addAll(items.keySet());
        Set<String> blockItems = readBlockItems(artifacts, blocks);
        blockItems.remove("air");
        features.get("items").addAll(blockItems);
        Set<String> records = readRecords(artifacts);
        if (!records.isEmpty()) {
            features.get("items").remove("music_disc");
            features.get("items").addAll(records);
        }
        features.get("biomes").addAll(readNamedInitializers(artifacts, "net.minecraft.world.biome.BiomeGenBase", "", Map.of(), new TreeMap<>(), new TreeMap<>(), new TreeMap<>()).keySet());
        features.get("entities").addAll(readEntities(artifacts));

        Set<String> strings = ReleaseMappings.readStringConstants(artifacts.client(), "Minecraft " + artifacts.version());
        Set<String> indexedSounds = new TreeSet<>();
        artifacts.assets().keySet().stream()
                .filter(k -> k.endsWith(".ogg") && (k.startsWith("sound/") || k.startsWith("newsound/") || (k.startsWith("sound3/") && strings.contains("sound3"))))
                .forEach(k -> {
                    String stem = k.substring(k.indexOf('/') + 1, k.length() - 4).replace('/', '.');
                    indexedSounds.add(stem);
                    indexedSounds.add(stem.replaceFirst("[0-9]+$", ""));
                });
        strings.stream().filter(indexedSounds::contains).forEach(features.get("sounds")::add);
        readBlockSoundNames(artifacts, indexedSounds, features.get("sounds"));

        ClassNode renderer = readClass(artifacts, "net.minecraft.client.renderer.RenderGlobal");
        if (renderer != null) {
            renderer.methods.forEach(m -> {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String id && id.matches("[a-zA-Z][a-zA-Z0-9_]+")
                            && ReleaseMappings.nextInsn(insn) instanceof MethodInsnNode call && "java/lang/String".equals(call.owner) && "equals".equals(call.name)) {
                        features.get("particles").add(id);
                    }
                }
            });
        }
        readFluids(artifacts, features.get("fluids"));
        readDecorations(artifacts, blockFields, features.get("decorations"));
        lang.keySet().stream().filter(k -> k.startsWith("itemGroup.") && strings.contains(k.substring(10)))
                .forEach(k -> features.get("itemCategories").add(MinecraftNaming.legacyIdentifier(k.substring(10))));
        return withAliases(colorVariants(artifacts, features, blocks, lang, durabilityItems(artifacts, itemTypes)), blockAliases, itemAliases, items.keySet());
    }

    private static MetadataCatalog withAliases(
            MetadataCatalog catalog,
            Map<String, String> blockAliases,
            Map<String, String> itemAliases,
            Set<String> explicitItemTargets
    ) {
        Map<String, Map<Integer, BlockState>> blockStates = new TreeMap<>(catalog.blockStates());
        Map<String, Map<Integer, String>> itemVariants = new TreeMap<>(catalog.itemVariants());
        blockAliases.forEach((k, v) -> {
            if (!k.equals(v)) {
                blockStates.putIfAbsent(k, Map.of(0, new BlockState(v, Map.of())));
            }
        });
        Map<String, String> mergedItemAliases = new TreeMap<>(itemAliases);
        blockAliases.forEach((k, v) -> {
            if (!k.equals(v) && !explicitItemTargets.contains(v)) {
                mergedItemAliases.putIfAbsent(k, v);
            }
        });
        mergedItemAliases.forEach((k, v) -> {
            if (!k.equals(v)) {
                itemVariants.putIfAbsent(k, Map.of(0, v));
            }
        });
        return new MetadataCatalog(catalog.blockIds(), blockStates, itemVariants, catalog.damageItems(), catalog.sourceItemVariations());
    }

    private static MetadataCatalog colorVariants(
            LegacyReleaseArtifacts artifacts,
            Map<String, Set<String>> features,
            Map<String, Integer> blocks,
            Map<String, String> lang,
            Set<String> durabilityItems
    ) throws IOException {
        ClassNode dye = readClass(artifacts, "net.minecraft.item.ItemDye");
        ClassNode cloth = readClass(artifacts, "net.minecraft.item.ItemCloth");
        Map<Integer, String> dyes = new TreeMap<>();
        Map<Integer, String> wool = new TreeMap<>();
        Map<Integer, String> carpet = new TreeMap<>();
        Map<Integer, String> terracotta = new TreeMap<>();
        Set<String> clothBlocks = clothBlockNames(artifacts, cloth);
        if (dye != null) {
            boolean reversed = cloth != null && reversedClothColors(artifacts, dye.name, cloth);
            MethodNode clinit = clinit(dye);
            if (clinit != null) {
                for (AbstractInsnNode insn : clinit.instructions) {
                    if (!(insn instanceof LdcInsnNode c) || !(c.cst instanceof String color)
                            || ReleaseMappings.nextInsn(insn) == null || ReleaseMappings.nextInsn(insn).getOpcode() != Opcodes.AASTORE) {
                        continue;
                    }
                    Integer idx = ReleaseMappings.intConst(ReleaseMappings.prevInsn(insn));
                    if (idx == null || idx < 0 || idx > 15) {
                        continue;
                    }
                    String colorId = "silver".equals(color) ? "light_gray" : MinecraftNaming.legacyIdentifier(color);
                    String dyeName = lang.get("item.dyePowder." + color + ".name");
                    if (dyeName != null) {
                        String lbl = MinecraftNaming.legacyIdentifier(dyeName);
                        dyes.put(idx, Set.of("ink_sac", "lapis_lazuli", "cocoa_beans", "bone_meal").contains(lbl) ? lbl : colorId + "_dye");
                    }
                    if (reversed && lang.containsKey("tile.cloth." + color + ".name")) {
                        wool.put(15 - idx, colorId + "_wool");
                    }
                    if (reversed && clothBlocks.contains("woolCarpet") && lang.containsKey("tile.woolCarpet." + color + ".name")) {
                        carpet.put(15 - idx, colorId + "_carpet");
                    }
                    if (reversed && clothBlocks.contains("clayHardenedStained") && lang.containsKey("tile.clayHardenedStained." + color + ".name")) {
                        terracotta.put(15 - idx, colorId + "_terracotta");
                    }
                }
            }
        }
        features.get("items").addAll(dyes.values());
        Map<String, Map<Integer, String>> itemVars = new TreeMap<>();
        if (!dyes.isEmpty()) {
            itemVars.put("dye", dyes);
        }
        Map<String, Map<Integer, BlockState>> blockVars = new TreeMap<>();
        addBlockVars("wool", "wool", wool, features, blockVars, itemVars);
        addBlockVars("carpet", "carpet", carpet, features, blockVars, itemVars);
        addBlockVars("stained_hardened_clay", "stained_clay", terracotta, features, blockVars, itemVars);
        addItemVars("spawn_egg", "spawn", readSpawnEggs(artifacts), features, itemVars);
        addItemVars("skull", "head", variantNames(readClass(artifacts, "net.minecraft.item.ItemSkull"), Map.of(
                "skeleton", "skeleton_skull", "wither", "wither_skeleton_skull", "zombie", "zombie_head", "char", "player_head", "creeper", "creeper_head"
        ), ""), features, itemVars);
        addItemVars("coal", "coal", readCoal(artifacts), features, itemVars);
        addBlockVars("stone_slab", "stone_slab", variantNames(readClass(artifacts, "net.minecraft.block.BlockStoneSlab"), Map.of(
                "stone", "smooth_stone_slab", "sand", "sandstone_slab", "wood", "petrified_oak_slab", "cobble", "cobblestone_slab",
                "brick", "brick_slab", "smoothStoneBrick", "stone_brick_slab", "netherBrick", "nether_brick_slab", "quartz", "quartz_slab"
        ), ""), features, blockVars, itemVars);
        addBlockVars("monster_egg", "monster_egg", variantNames(readClass(artifacts, "net.minecraft.block.BlockSilverfish"), Map.of(
                "stone", "infested_stone", "cobble", "infested_cobblestone", "brick", "infested_stone_bricks"
        ), ""), features, blockVars, itemVars);
        Map<Integer, String> tallGrass = variantNames(readClass(artifacts, "net.minecraft.block.BlockTallGrass"), Map.of(
                "deadbush", "dead_bush", "tallgrass", "short_grass", "fern", "fern"
        ), "");
        if (tallGrass.isEmpty() && lang.keySet().containsAll(List.of("tile.tallgrass.shrub.name", "tile.tallgrass.grass.name", "tile.tallgrass.fern.name"))) {
            tallGrass = Map.of(0, "dead_bush", 1, "short_grass", 2, "fern");
        }
        addBlockVars("tallgrass", "grass", tallGrass, features, blockVars, itemVars);
        Map<String, String> wood = Map.of("oak", "oak", "spruce", "spruce", "birch", "birch", "jungle", "jungle");
        ClassNode planks = readClass(artifacts, "net.minecraft.block.BlockWood");
        Map<Integer, String> plankNames = variantNames(planks, wood, "_planks");
        if (plankNames.isEmpty() && hasPlankTextureSwitch(planks)) {
            plankNames = Map.of(0, "oak_planks", 1, "spruce_planks", 2, "birch_planks", 3, "jungle_planks");
        }
        addBlockVars("planks", "wooden_planks", plankNames, features, blockVars, itemVars);
        for (String[] w : List.of(
                new String[]{"sapling", "sapling", "BlockSapling", "_sapling"}, new String[]{"log", "wood", "BlockOldLog", "_log"},
                new String[]{"leaves", "leaves", "BlockLeaves", "_leaves"}, new String[]{"wooden_slab", "wooden_slab", "BlockWoodSlab", "_slab"}
        )) {
            addBlockVars(w[0], w[1], variantNames(readClass(artifacts, "net.minecraft.block." + w[2]), wood, w[3]), features, blockVars, itemVars);
        }
        addBlockVars("stonebricksmooth", "stone_bricks", variantNames(readClass(artifacts, "net.minecraft.block.BlockStoneBrick"), Map.of(
                "default", "stone_bricks", "mossy", "mossy_stone_bricks", "cracked", "cracked_stone_bricks", "chiseled", "chiseled_stone_bricks"
        ), ""), features, blockVars, itemVars);
        ClassNode sandstone = readClass(artifacts, "net.minecraft.block.BlockSandStone");
        Map<Integer, String> sandNames = variantNames(sandstone, Map.of("default", "sandstone", "chiseled", "chiseled_sandstone", "smooth", "cut_sandstone"), "");
        if (sandNames.isEmpty() && hasSandstoneTextures(sandstone)) {
            sandNames = Map.of(0, "sandstone", 1, "chiseled_sandstone", 2, "cut_sandstone");
        }
        addBlockVars("sandstone", "sandstone", sandNames, features, blockVars, itemVars);
        Map<Integer, String> wallVars = variantNames(readClass(artifacts, "net.minecraft.block.BlockWall"), Map.of("normal", "cobblestone_wall", "mossy", "mossy_cobblestone_wall"), "");
        if (!wallVars.isEmpty() && lang.keySet().containsAll(List.of("tile.cobbleWall.normal.name", "tile.cobbleWall.mossy.name"))) {
            addBlockVars("cobblestone_wall", "cobblestone_wall", wallVars, features, blockVars, itemVars);
        }
        return new MetadataCatalog(blocks, blockVars, itemVars, durabilityItems, Map.of());
    }

    private static Map<String, Integer> readNamedInitializers(
            LegacyReleaseArtifacts artifacts,
            String mappedClass,
            String prefix,
            Map<String, String> lang,
            Map<String, String> regFields,
            Map<String, String> regTypes,
            Map<String, String> aliases
    ) throws IOException {
        Map<String, Integer> ids = new LinkedHashMap<>();
        ClassNode node = readClass(artifacts, mappedClass);
        MethodNode m = clinit(node);
        if (m == null) {
            return ids;
        }
        Set<String> unlocMethods = new TreeSet<>(artifacts.mappings().sourceMethodNames(mappedClass, "setUnlocalizedName"));
        Integer id = null;
        String allocated = null;
        String unloc = null;
        List<String> names = new ArrayList<>();
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof TypeInsnNode type && insn.getOpcode() == Opcodes.NEW) {
                allocated = type.desc;
                id = ReleaseMappings.intConst(ReleaseMappings.nextInsn(ReleaseMappings.nextInsn(insn)));
                unloc = null;
                names.clear();
            } else if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String name
                    && name.matches("[A-Za-z0-9_ .-]+") && hasLangEvidence(lang, prefix, name)) {
                names.add(name);
                if (unloc == null && ReleaseMappings.nextInsn(insn) instanceof MethodInsnNode call && unlocMethods.contains(call.name)
                        && (call.owner.equals(node.name) || mappedClass.equals(artifacts.mappings().mappedClassName(call.owner)))) {
                    unloc = name;
                }
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && f.owner.equals(node.name)) {
                boolean cast = insn.getPrevious() instanceof TypeInsnNode c && c.getOpcode() == Opcodes.CHECKCAST && f.desc.equals("L" + c.desc + ";");
                String mappedAlloc = allocated == null ? null : artifacts.mappings().mappedClassName(allocated);
                String typeId = "tile.".equals(prefix) && mappedAlloc != null ? HISTORICAL_BLOCK_TYPES.get(mappedAlloc) : null;
                if (allocated != null && id != null && (!names.isEmpty() || typeId != null)
                        && (f.desc.equals("L" + node.name + ";") || f.desc.equals("L" + allocated + ";") || cast)) {
                    String name = unloc != null ? unloc : (names.isEmpty() ? typeId : names.get(names.size() - 1));
                    String loc = lang.getOrDefault(prefix + name + ".name", name);
                    String norm = switch (prefix) {
                        case "tile." -> typeId != null ? typeId : historicalBlockName(name, id, loc);
                        case "item." -> HISTORICAL_ITEM_NAMES.getOrDefault(name, MinecraftNaming.legacyIdentifier(loc));
                        default -> MinecraftNaming.legacyIdentifier(loc);
                    };
                    ids.putIfAbsent(norm, id);
                    regFields.put(f.name, norm);
                    regTypes.put(norm, allocated);
                    recordAlias(aliases, MinecraftNaming.legacyIdentifier(name), norm);
                    recordAlias(aliases, MinecraftNaming.legacyIdentifier(loc), norm);
                }
                allocated = null;
                unloc = null;
                names.clear();
            }
        }
        return ids;
    }

    private static String historicalBlockName(String raw, int id, String localized) {
        String fixed = switch (id) {
            case 4 -> "cobblestone";
            case 37 -> "flower".equals(raw) ? "dandelion" : null;
            case 38 -> "rose".equals(raw) ? "poppy" : null;
            case 39 -> "mushroom".equals(raw) ? "brown_mushroom" : null;
            case 40 -> "mushroom".equals(raw) ? "red_mushroom" : null;
            case 67 -> "cobblestone_stairs";
            case 70 -> "pressurePlate".equals(raw) ? "stone_pressure_plate" : null;
            case 72 -> "pressurePlate".equals(raw) ? "oak_pressure_plate" : null;
            case 77 -> "button".equals(raw) ? "stone_button" : null;
            case 78 -> "snow";
            case 80 -> "snow_block";
            case 86 -> "carved_pumpkin";
            case 91 -> "jack_o_lantern";
            case 98 -> "stone_bricks";
            case 99 -> "mushroom".equals(raw) ? "brown_mushroom_block" : null;
            case 100 -> "mushroom".equals(raw) ? "red_mushroom_block" : null;
            case 143 -> "button".equals(raw) ? "oak_button" : null;
            default -> null;
        };
        return fixed != null ? fixed : HISTORICAL_BLOCK_NAMES.getOrDefault(raw, MinecraftNaming.legacyIdentifier(localized));
    }

    private static Set<Integer> readBiomeIds(LegacyReleaseArtifacts artifacts) throws IOException {
        ClassNode biome = readClass(artifacts, "net.minecraft.world.biome.BiomeGenBase");
        Set<Integer> ids = new TreeSet<>();
        MethodNode clinit = clinit(biome);
        if (clinit == null) {
            return ids;
        }
        String self = "L" + biome.name + ";";
        Set<String> mutations = new TreeSet<>();
        for (MethodNode m : biome.methods) {
            if (m.desc.equals("()" + self)) {
                for (AbstractInsnNode insn : m.instructions) {
                    if (Integer.valueOf(128).equals(ReleaseMappings.intConst(insn))
                            && ReleaseMappings.nextInsn(insn) != null && ReleaseMappings.nextInsn(insn).getOpcode() == Opcodes.IADD) {
                        mutations.add(m.name);
                    }
                }
            }
        }
        Map<String, Integer> fields = new TreeMap<>();
        Integer ctorId = null;
        Integer refId = null;
        for (AbstractInsnNode insn : clinit.instructions) {
            if (insn instanceof TypeInsnNode && insn.getOpcode() == Opcodes.NEW) {
                ctorId = ReleaseMappings.intConst(ReleaseMappings.nextInsn(ReleaseMappings.nextInsn(insn)));
            } else if (insn instanceof FieldInsnNode f && f.owner.equals(biome.name) && f.desc.equals(self)) {
                if (f.getOpcode() == Opcodes.PUTSTATIC) {
                    if (ctorId != null) {
                        fields.put(f.name, ctorId);
                        ids.add(ctorId);
                    }
                    ctorId = null;
                } else if (f.getOpcode() == Opcodes.GETSTATIC) {
                    refId = fields.get(f.name);
                }
            } else if (refId != null && insn instanceof MethodInsnNode call && call.owner.equals(biome.name)
                    && call.desc.equals("()" + self) && mutations.contains(call.name)) {
                ids.add(refId + 128);
            } else if (refId != null && Integer.valueOf(128).equals(ReleaseMappings.intConst(insn))
                    && ReleaseMappings.nextInsn(insn) != null && ReleaseMappings.nextInsn(insn).getOpcode() == Opcodes.IADD
                    && ReleaseMappings.nextInsn(ReleaseMappings.nextInsn(insn)) instanceof MethodInsnNode call
                    && call.owner.equals(biome.name) && call.desc.equals("(I)" + self)) {
                ids.add(refId + 128);
            }
        }
        return ids;
    }

    private static void addFlattenedBlocksAndItems(LegacyReleaseArtifacts artifacts, Map<String, Set<String>> features) throws IOException {
        ClassNode block = readClass(artifacts, "net.minecraft.block.Block");
        if (block == null) {
            return;
        }
        String sig = "(Ljava/lang/String;L" + block.name + ";)V";
        try (ZipFile zip = new ZipFile(artifacts.client())) {
            for (MethodNode m : block.methods) {
                Set<String> names = new TreeSet<>();
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof LdcInsnNode l && l.cst instanceof String n && n.matches("[a-z0-9_]+")
                            && zip.getEntry("assets/minecraft/blockstates/" + n + ".json") != null) {
                        names.add(n);
                    } else if (isReg(insn, block.name, sig)) {
                        if (names.size() == 1) {
                            String reg = names.iterator().next();
                            features.get("blocks").add(reg);
                            if (zip.getEntry("assets/minecraft/models/item/" + reg + ".json") != null) {
                                features.get("items").add(reg);
                            }
                        }
                        names.clear();
                    }
                }
            }
        }
    }

    private static Map<String, Integer> readNumericRegistry(LegacyReleaseArtifacts artifacts, String mappedClass) throws IOException {
        ClassNode node = readClass(artifacts, mappedClass);
        Map<String, Integer> result = new TreeMap<>();
        if (node == null) {
            return result;
        }
        String desc = "(ILjava/lang/String;L" + node.name + ";)V";
        for (MethodNode m : node.methods) {
            String name = null;
            Integer id = null;
            AbstractInsnNode prev = null;
            for (AbstractInsnNode insn : m.instructions) {
                if (name == null && insn instanceof LdcInsnNode l && l.cst instanceof String lit && lit.matches("[a-z0-9_:./-]+")) {
                    id = ReleaseMappings.intConst(prev);
                    if (id != null) {
                        name = MinecraftNaming.stripMinecraft(lit);
                    }
                } else if (isReg(insn, node.name, desc)) {
                    if (name != null && id != null) {
                        result.putIfAbsent(name, id);
                    }
                    name = null;
                    id = null;
                }
                if (insn.getOpcode() >= 0) {
                    prev = insn;
                }
            }
        }
        return result;
    }

    private static int readDataVersion(LegacyReleaseArtifacts artifacts) throws IOException {
        ClassNode node = readClass(artifacts, "net.minecraft.world.storage.WorldInfo");
        Set<Integer> versions = new TreeSet<>();
        if (node != null) {
            for (MethodNode m : node.methods) {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof LdcInsnNode l && "DataVersion".equals(l.cst)) {
                        AbstractInsnNode val = ReleaseMappings.nextInsn(insn);
                        Integer ver = ReleaseMappings.intConst(val);
                        if (ver != null && ReleaseMappings.nextInsn(val) instanceof MethodInsnNode s && "(Ljava/lang/String;I)V".equals(s.desc)) {
                            versions.add(ver);
                        }
                    }
                }
            }
        }
        if (versions.size() != 1) {
            throw new IOException("Expected 1 DataVersion in WorldInfo for " + artifacts.version() + ", found " + versions);
        }
        return versions.iterator().next();
    }

    private static boolean hasImplicitAirBlock(LegacyReleaseArtifacts artifacts, Map<String, Integer> blocks) throws IOException {
        if (blocks.containsKey("air") || blocks.containsValue(0)) {
            return false;
        }
        ClassNode block = readClass(artifacts, "net.minecraft.block.Block");
        MethodNode m = clinit(block);
        if (m == null) {
            return false;
        }
        String arrDesc = "[L" + block.name + ";";
        Set<String> regFields = new TreeSet<>();
        block.fields.stream().filter(f -> (f.access & Opcodes.ACC_STATIC) != 0 && arrDesc.equals(f.desc)).forEach(f -> regFields.add(f.name));
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && f.owner.equals(block.name) && regFields.contains(f.name)) {
                return true;
            }
        }
        return false;
    }

    private static void readBlockSoundNames(LegacyReleaseArtifacts artifacts, Set<String> indexed, Set<String> sounds) throws IOException {
        MethodNode clinit = clinit(readClass(artifacts, "net.minecraft.block.Block"));
        ClassNode soundType = readClass(artifacts, "net.minecraft.block.Block$SoundType");
        if (clinit == null || soundType == null) {
            return;
        }
        Set<String> prefixes = new TreeSet<>();
        for (MethodNode m : soundType.methods) {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof LdcInsnNode l && ("step.".equals(l.cst) || "dig.".equals(l.cst))) {
                    prefixes.add((String) l.cst);
                }
            }
        }
        for (AbstractInsnNode insn : clinit.instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String name && name.matches("[a-z_]+")
                    && ReleaseMappings.nextInsn(ReleaseMappings.nextInsn(ReleaseMappings.nextInsn(l))) instanceof MethodInsnNode call
                    && call.owner.equals(soundType.name) && "<init>".equals(call.name) && "(Ljava/lang/String;FF)V".equals(call.desc)) {
                prefixes.stream().map(p -> p + name).filter(indexed::contains).forEach(sounds::add);
            }
        }
    }

    private static void readFluids(LegacyReleaseArtifacts artifacts, Set<String> fluids) throws IOException {
        MethodNode clinit = clinit(readClass(artifacts, "net.minecraft.block.Block"));
        String flowing = artifacts.mappings().internalName("net.minecraft.block.BlockDynamicLiquid");
        String still = artifacts.mappings().internalName("net.minecraft.block.BlockStaticLiquid");
        if (clinit == null) {
            return;
        }
        String alloc = "";
        for (AbstractInsnNode insn : clinit.instructions) {
            if (insn instanceof TypeInsnNode t && insn.getOpcode() == Opcodes.NEW) {
                alloc = t.desc;
            } else if (insn instanceof LdcInsnNode l && ("water".equals(l.cst) || "lava".equals(l.cst))) {
                if (alloc.equals(flowing)) {
                    fluids.add("flowing_" + l.cst);
                } else if (alloc.equals(still)) {
                    fluids.add((String) l.cst);
                }
            } else if (insn.getOpcode() == Opcodes.PUTSTATIC) {
                alloc = "";
            }
        }
    }

    private static void readDecorations(LegacyReleaseArtifacts artifacts, Map<String, String> blockFields, Set<String> decorations) throws IOException {
        ClassNode forest = readClass(artifacts, "net.minecraft.world.biome.BiomeGenForest");
        if (forest != null) {
            String oak = "L" + artifacts.mappings().internalName("net.minecraft.world.gen.feature.WorldGenTrees") + ";";
            String birch = "L" + artifacts.mappings().internalName("net.minecraft.world.gen.feature.WorldGenForest") + ";";
            for (MethodNode m : forest.methods) {
                Set<String> gens = new TreeSet<>();
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETFIELD) {
                        gens.add(f.desc);
                    } else if (insn instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW) {
                        gens.add("L" + t.desc + ";");
                    }
                }
                if (gens.contains(oak) && gens.contains(birch)) {
                    decorations.add("trees_birch_and_oak");
                    break;
                }
            }
        }
        ClassNode dec = readClass(artifacts, "net.minecraft.world.biome.BiomeDecorator");
        String minable = artifacts.mappings().internalName("net.minecraft.world.gen.feature.WorldGenMinable");
        if (dec != null && minable != null) {
            String block = artifacts.mappings().internalName("net.minecraft.block.Block");
            Map<String, String> ores = Map.of(
                    "coal_ore", "ore_coal_lower", "iron_ore", "ore_iron_middle", "gold_ore", "ore_gold",
                    "diamond_ore", "ore_diamond", "redstone_ore", "ore_redstone_lower", "lapis_ore", "ore_lapis"
            );
            for (MethodNode m : dec.methods) {
                String ore = null;
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof TypeInsnNode && insn.getOpcode() == Opcodes.NEW) {
                        ore = null;
                    } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && f.owner.equals(block)) {
                        String n = blockFields.get(f.name);
                        ore = n == null ? null : ores.get(n);
                    } else if (insn instanceof MethodInsnNode c && "<init>".equals(c.name) && c.owner.equals(minable) && ore != null) {
                        decorations.add(ore);
                    }
                }
            }
        }
    }

    private static Map<Integer, String> variantNames(ClassNode node, Map<String, String> names, String suffix) {
        MethodNode m = clinit(node);
        if (m == null) {
            return Map.of();
        }
        TreeMap<Integer, String> arr = new TreeMap<>();
        Integer len = null;
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof TypeInsnNode a && insn.getOpcode() == Opcodes.ANEWARRAY && "java/lang/String".equals(a.desc)) {
                len = ReleaseMappings.intConst(insn.getPrevious());
                arr.clear();
            } else if (insn instanceof LdcInsnNode l && l.cst instanceof String n
                    && ReleaseMappings.nextInsn(insn) != null && ReleaseMappings.nextInsn(insn).getOpcode() == Opcodes.AASTORE) {
                Integer idx = ReleaseMappings.intConst(insn.getPrevious());
                if (idx != null && names.containsKey(n)) {
                    arr.put(idx, names.get(n) + suffix);
                }
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && "[Ljava/lang/String;".equals(f.desc)) {
                if (len != null && len > 0 && arr.size() == len && arr.firstKey() == 0 && arr.lastKey() == len - 1) {
                    return arr;
                }
                arr.clear();
            }
        }
        return Map.of();
    }

    private static Set<String> clothBlockNames(LegacyReleaseArtifacts artifacts, ClassNode cloth) throws IOException {
        ClassNode block = readClass(artifacts, "net.minecraft.block.Block");
        Set<String> names = new TreeSet<>();
        if (block != null && cloth != null) {
            for (MethodNode m : block.methods) {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof MethodInsnNode c && c.owner.equals(cloth.name) && "<init>".equals(c.name)
                            && ReleaseMappings.nextInsn(insn) instanceof LdcInsnNode l && l.cst instanceof String n) {
                        names.add(n);
                    }
                }
            }
        }
        return names;
    }

    private static Map<Integer, String> readCoal(LegacyReleaseArtifacts artifacts) throws IOException {
        ClassNode coal = readClass(artifacts, "net.minecraft.item.ItemCoal");
        if (coal != null) {
            for (MethodNode m : coal.methods) {
                for (AbstractInsnNode insn : m.instructions) {
                    if (Integer.valueOf(1).equals(ReleaseMappings.intConst(insn)) && ReleaseMappings.nextInsn(insn) instanceof JumpInsnNode j && j.getOpcode() == Opcodes.IF_ICMPNE
                            && ReleaseMappings.nextInsn(j) instanceof LdcInsnNode sp && "item.charcoal".equals(sp.cst)
                            && ReleaseMappings.nextInsn(j.label) instanceof LdcInsnNode base && "item.coal".equals(base.cst)) {
                        return Map.of(0, "coal", 1, "charcoal");
                    }
                }
            }
        }
        return Map.of();
    }

    private static Map<Integer, String> readSpawnEggs(LegacyReleaseArtifacts artifacts) throws IOException {
        Map<Integer, String> eggs = new TreeMap<>();
        ClassNode ents = readClass(artifacts, "net.minecraft.entity.EntityList");
        MethodNode m = clinit(ents);
        if (m == null || artifacts.mappings().classEntryName("net.minecraft.item.ItemMonsterPlacer") == null) {
            return eggs;
        }
        for (AbstractInsnNode insn : m.instructions) {
            if (!(insn instanceof LdcInsnNode l) || !(l.cst instanceof Type)
                    || !(ReleaseMappings.nextInsn(insn) instanceof LdcInsnNode name) || !(name.cst instanceof String id)) {
                continue;
            }
            AbstractInsnNode num = ReleaseMappings.nextInsn(name);
            AbstractInsnNode pri = ReleaseMappings.nextInsn(num);
            AbstractInsnNode sec = ReleaseMappings.nextInsn(pri);
            Integer meta = ReleaseMappings.intConst(num);
            if (meta != null && ReleaseMappings.intConst(pri) != null && ReleaseMappings.intConst(sec) != null
                    && isReg(ReleaseMappings.nextInsn(sec), ents.name, "(Ljava/lang/Class;Ljava/lang/String;III)V")) {
                String mob = switch (id) {
                    case "PigZombie" -> "zombified_piglin";
                    case "LavaSlime" -> "magma_cube";
                    case "MushroomCow" -> "mooshroom";
                    case "Ozelot" -> "ocelot";
                    case "EntityHorse" -> "horse";
                    default -> MinecraftNaming.legacyIdentifier(id);
                };
                eggs.put(meta, mob + "_spawn_egg");
            }
        }
        return eggs;
    }

    private static boolean hasPlankTextureSwitch(ClassNode node) {
        return node != null && node.methods.stream().filter(m -> "(II)I".equals(m.desc)).anyMatch(m -> {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof TableSwitchInsnNode t && t.min == 1 && t.max == 3
                        && Integer.valueOf(4).equals(ReleaseMappings.intConst(ReleaseMappings.nextInsn(t.dflt)))
                        && Integer.valueOf(198).equals(ReleaseMappings.intConst(ReleaseMappings.nextInsn(t.labels.get(0))))
                        && Integer.valueOf(214).equals(ReleaseMappings.intConst(ReleaseMappings.nextInsn(t.labels.get(1))))
                        && Integer.valueOf(199).equals(ReleaseMappings.intConst(ReleaseMappings.nextInsn(t.labels.get(2))))) {
                    return true;
                }
            }
            return false;
        });
    }

    private static boolean hasSandstoneTextures(ClassNode node) {
        return node != null && node.methods.stream().filter(m -> "(II)I".equals(m.desc)).anyMatch(m -> {
            Set<Integer> tex = new TreeSet<>();
            for (AbstractInsnNode insn : m.instructions) {
                Integer v = ReleaseMappings.intConst(insn);
                if (v != null && ReleaseMappings.nextInsn(insn) != null && ReleaseMappings.nextInsn(insn).getOpcode() == Opcodes.IRETURN) {
                    tex.add(v);
                }
            }
            return tex.containsAll(Set.of(192, 229, 230));
        });
    }

    private static boolean reversedClothColors(LegacyReleaseArtifacts artifacts, String dye, ClassNode cloth) throws IOException {
        for (MethodNode m : cloth.methods) {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof FieldInsnNode f && f.owner.equals(dye) && "[Ljava/lang/String;".equals(f.desc)) {
                    for (AbstractInsnNode v = ReleaseMappings.nextInsn(insn); v != null && v.getOpcode() != Opcodes.AALOAD; v = ReleaseMappings.nextInsn(v)) {
                        if (v instanceof MethodInsnNode c && c.getOpcode() == Opcodes.INVOKESTATIC && "(I)I".equals(c.desc) && reversesColorIndex(artifacts, c)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean reversesColorIndex(LegacyReleaseArtifacts artifacts, MethodInsnNode call) throws IOException {
        String mapped = artifacts.mappings().mappedClassName(call.owner);
        ClassNode owner = mapped == null ? null : readClass(artifacts, mapped);
        if (owner == null) {
            return false;
        }
        for (MethodNode m : owner.methods) {
            if (!m.name.equals(call.name) || !m.desc.equals(call.desc)) {
                continue;
            }
            List<Integer> ops = new ArrayList<>();
            for (AbstractInsnNode insn : m.instructions) {
                if (insn.getOpcode() >= 0) {
                    ops.add(insn.getOpcode());
                }
                if (insn instanceof IntInsnNode c && c.operand != 15) {
                    return false;
                }
            }
            return ops.equals(List.of(Opcodes.ILOAD, Opcodes.ICONST_M1, Opcodes.IXOR, Opcodes.BIPUSH, Opcodes.IAND, Opcodes.IRETURN))
                    || ops.equals(List.of(Opcodes.BIPUSH, Opcodes.ILOAD, Opcodes.ISUB, Opcodes.IRETURN));
        }
        return false;
    }

    private static Set<String> readBlockItems(LegacyReleaseArtifacts artifacts, Map<String, Integer> blocks) throws IOException {
        ClassNode blockCls = readClass(artifacts, "net.minecraft.block.Block");
        ClassNode itemCls = readClass(artifacts, "net.minecraft.item.Item");
        String blockItem = artifacts.mappings().internalName("net.minecraft.item.ItemBlock");
        if (blockCls == null || itemCls == null || blockItem == null) {
            return new TreeSet<>();
        }
        String arr = "[L" + blockCls.name + ";";
        for (ClassNode node : List.of(itemCls, blockCls)) {
            MethodNode m = clinit(node);
            if (m == null) {
                continue;
            }
            boolean reads = false;
            boolean creates = false;
            for (AbstractInsnNode insn : m.instructions) {
                reads |= insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && f.desc.equals(arr);
                creates |= insn instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && t.desc.equals(blockItem);
            }
            if (reads && creates) {
                return new TreeSet<>(blocks.keySet());
            }
        }
        return new TreeSet<>();
    }

    private static Set<String> readRecords(LegacyReleaseArtifacts artifacts) throws IOException {
        String rec = artifacts.mappings().internalName("net.minecraft.item.ItemRecord");
        MethodNode m = clinit(readClass(artifacts, "net.minecraft.item.Item"));
        Set<String> ids = new TreeSet<>();
        if (rec == null || m == null) {
            return ids;
        }
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String n && n.matches("[a-z0-9_]+")
                    && ReleaseMappings.nextInsn(insn) instanceof MethodInsnNode c && c.owner.equals(rec)
                    && "<init>".equals(c.name) && "(ILjava/lang/String;)V".equals(c.desc)) {
                ids.add("music_disc_" + n);
            }
        }
        return ids;
    }

    private static Set<String> durabilityItems(LegacyReleaseArtifacts artifacts, Map<String, String> itemTypes) throws IOException {
        String base = artifacts.mappings().internalName("net.minecraft.item.Item");
        if (base == null) {
            return Set.of();
        }
        String setterDesc = "(I)L" + base + ";";
        Set<String> setters = new TreeSet<>(artifacts.mappings().sourceMethodNames("net.minecraft.item.Item", "setMaxDamage"));
        ClassNode flint = setters.isEmpty() ? readClass(artifacts, "net.minecraft.item.ItemFlintAndSteel") : null;
        if (flint != null) {
            flint.methods.stream().filter(m -> "<init>".equals(m.name)).forEach(m -> {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof MethodInsnNode c && c.desc.equals(setterDesc) && Integer.valueOf(64).equals(ReleaseMappings.intConst(insn.getPrevious()))) {
                        setters.add(c.name);
                    }
                }
            });
        }
        Map<String, Boolean> checked = new TreeMap<>();
        Set<String> res = new TreeSet<>();
        for (Map.Entry<String, String> e : itemTypes.entrySet()) {
            if (checked.containsKey(e.getValue()) ? checked.get(e.getValue())
                    : Boolean.TRUE.equals(checked.put(e.getValue(), hasDurability(artifacts, e.getValue(), base, setters, setterDesc)))
                    || Boolean.TRUE.equals(checked.get(e.getValue()))) {
                res.add(e.getKey());
            }
        }
        return res;
    }

    private static boolean hasDurability(LegacyReleaseArtifacts artifacts, String type, String base, Set<String> setters, String desc) throws IOException {
        while (type != null && !type.equals(base)) {
            String name = artifacts.mappings().mappedClassName(type);
            ClassNode node = name == null ? null : readClass(artifacts, name);
            if (node == null) {
                break;
            }
            boolean mat = Set.of("net.minecraft.item.ItemTool", "net.minecraft.item.ItemSword", "net.minecraft.item.ItemArmor").contains(name);
            for (MethodNode m : node.methods) {
                if (!"<init>".equals(m.name)) {
                    continue;
                }
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof MethodInsnNode c && c.desc.equals(desc) && setters.contains(c.name)) {
                        Integer val = ReleaseMappings.intConst(insn.getPrevious());
                        if (val != null ? val > 0 : mat && insn.getPrevious() instanceof MethodInsnNode) {
                            return true;
                        }
                    }
                }
            }
            type = node.superName;
        }
        return false;
    }

    private static Set<String> readEntities(LegacyReleaseArtifacts artifacts) throws IOException {
        MethodNode m = clinit(readClass(artifacts, "net.minecraft.entity.EntityList"));
        Set<String> ids = new TreeSet<>();
        if (m != null) {
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof LdcInsnNode l && l.cst instanceof Type && ReleaseMappings.nextInsn(insn) instanceof LdcInsnNode n
                        && n.cst instanceof String id && ReleaseMappings.intConst(ReleaseMappings.nextInsn(n)) != null) {
                    ids.add(MinecraftNaming.legacyIdentifier(id));
                }
            }
        }
        return ids;
    }

    private static Map<String, String> readLanguage(File cache, LegacyReleaseArtifacts artifacts) throws IOException {
        String text = null;
        try (ZipFile zip = new ZipFile(artifacts.client())) {
            for (String p : List.of("assets/minecraft/lang/en_US.lang", "assets/minecraft/lang/en_us.lang", "lang/en_US.lang")) {
                ZipEntry e = zip.getEntry(p);
                if (e != null) {
                    text = new String(MinecraftDownloads.readEntry(zip, e), StandardCharsets.UTF_8);
                    break;
                }
            }
        }
        if (text == null) {
            for (String p : List.of("minecraft/lang/en_US.lang", "lang/en_US.lang")) {
                if (artifacts.assets().has(p)) {
                    String hash = artifacts.assets().getAsJsonObject(p).get("hash").getAsString();
                    String sub = hash.substring(0, 2) + "/" + hash;
                    text = Files.readString(MinecraftDownloads.cachedDownloadVerified(cache, "objects/" + sub,
                            "https://resources.download.minecraft.net/" + sub, hash).toPath());
                    break;
                }
            }
        }
        Map<String, String> out = new TreeMap<>();
        for (String line : text == null ? new String[0] : text.split("\\R")) {
            int eq = line.indexOf('=');
            if (eq > 0 && !line.stripLeading().startsWith("#")) {
                out.put(line.substring(0, eq).strip(), line.substring(eq + 1).strip());
            }
        }
        return out;
    }

    private static boolean hasLangEvidence(Map<String, String> lang, String prefix, String name) {
        if (prefix.isEmpty() || lang.containsKey(prefix + name + ".name") || lang.containsKey(prefix + name)) {
            return true;
        }
        String vp = prefix + name + ".";
        return lang.keySet().stream().anyMatch(k -> k.startsWith(vp) && k.endsWith(".name"));
    }

    private static void addItemVars(String id, String reg, Map<Integer, String> vars, Map<String, Set<String>> features, Map<String, Map<Integer, String>> items) {
        if (!vars.isEmpty()) {
            features.get("items").remove(reg);
            features.get("items").addAll(vars.values());
            items.put(id, vars);
        }
    }

    private static void addBlockVars(
            String id,
            String reg,
            Map<Integer, String> vars,
            Map<String, Set<String>> features,
            Map<String, Map<Integer, BlockState>> blocks,
            Map<String, Map<Integer, String>> items
    ) {
        if (vars.isEmpty()) {
            return;
        }
        features.get("blocks").remove(reg);
        features.get("items").remove(reg);
        features.get("blocks").addAll(vars.values());
        features.get("items").addAll(vars.values());
        Map<Integer, BlockState> states = new TreeMap<>();
        vars.forEach((idx, t) -> states.put(idx, new BlockState(t, Map.of())));
        blocks.put(id, states);
        items.put(id, vars);
    }

    private static void recordAlias(Map<String, String> aliases, String alias, String target) {
        if (!alias.isEmpty() && !alias.equals(target)) {
            aliases.putIfAbsent(alias, target);
        }
    }

    private static JsonObject resolveAttributePaths(JsonObject pcPaths, String version) {
        JsonObject exact = pcPaths.getAsJsonObject(version);
        if (exact != null && exact.has("attributes")) {
            return exact;
        }
        int dot = version.lastIndexOf('.');
        JsonObject fam = dot > 0 ? pcPaths.getAsJsonObject(version.substring(0, dot)) : null;
        return fam != null && fam.has("attributes") ? fam : null;
    }

    private static String legacyStateShape(JsonObject state) {
        if (state.has("values") && state.get("values").isJsonArray()) {
            return CatalogMappings.shapeSignatureFromJsonArray(state.getAsJsonArray("values"));
        }
        String type = state.has("type") ? state.get("type").getAsString() : "";
        int count = state.has("num_values") ? state.get("num_values").getAsInt() : 0;
        if ("bool".equals(type)) {
            return "false,true";
        }
        List<String> values = new ArrayList<>();
        if ("int".equals(type)) {
            for (int i = 0; i < count; i++) {
                values.add(Integer.toString(i));
            }
        }
        return CatalogMappings.shapeSignature(values);
    }

    private static int legacyAssetVersion(String version) {
        String key = MinecraftNaming.versionSortKey(version);
        String[] bounds = {"1.6.1", "1.9", "1.11", "1.13"};
        for (int i = 0; i < bounds.length; i++) {
            if (key.compareTo(MinecraftNaming.versionSortKey(bounds[i])) < 0) {
                return i;
            }
        }
        return bounds.length;
    }

    private static Map<String, Set<String>> emptyMap(List<String> keys) {
        Map<String, Set<String>> map = new LinkedHashMap<>();
        keys.forEach(k -> map.put(k, new TreeSet<>()));
        return map;
    }

    private static ClassNode readClass(LegacyReleaseArtifacts artifacts, String mappedClass) throws IOException {
        return artifacts.mappings().classEntryName(mappedClass) == null
                ? null : ReleaseMappings.parseClass(artifacts.mappings().readClassBytes(mappedClass));
    }

    private static MethodNode clinit(ClassNode node) {
        return node == null ? null : node.methods.stream().filter(m -> "<clinit>".equals(m.name)).findFirst().orElse(null);
    }

    private static boolean hasString(boolean validate, Set<String> strings, String name) {
        return !validate || strings.contains(name) || strings.contains("minecraft:" + name);
    }

    private static boolean isReg(AbstractInsnNode insn, String owner, String desc) {
        return insn instanceof MethodInsnNode c && c.getOpcode() == Opcodes.INVOKESTATIC && c.owner.equals(owner) && c.desc.equals(desc);
    }

    public record LegacyVersionSpec(String version, String mcdataKey, int dataVersion) {}

}
