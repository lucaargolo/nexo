package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameClassInfo;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameIndex;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.DfuBatchResult;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.ToIntFunction;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class WorldCatalogs {

    private static final String WORLD_PRESET_PATH = "data/minecraft/worldgen/world_preset/normal.json";
    private static final String MAPPED_WORLD_PROVIDER = "net/minecraft/world/WorldProvider";
    private static final String MAPPED_DIMENSION_TYPE = "net/minecraft/world/DimensionType";
    private static final String MAPPED_LEVEL_STEM = "net/minecraft/world/level/dimension/LevelStem";
    private static final String MAPPED_RESOURCE_KEY = "net/minecraft/resources/ResourceKey";
    private static final String MAPPED_RESOURCE_LOCATION = "net/minecraft/resources/ResourceLocation";

    private static final String MODERN_STRUCTURE_CLASS = "net.minecraft.world.gen.feature.structure.Structure";
    private static final String MODERN_STRUCTURE_PKG = "net.minecraft.world.gen.feature.structure.";
    private static final String LEGACY_STRUCTURE_CLASS = "net.minecraft.world.gen.structure.MapGenStructure";
    private static final String LEGACY_STRUCTURE_PKG = "net.minecraft.world.gen.structure.";
    private static final String LEGACY_COMPONENT_CLASS = "net.minecraft.world.gen.structure.StructureComponent";
    private static final String LEGACY_SCATTERED_PREFIX = "net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$";

    private static final Map<String, String> LEGACY_STRUCTURE_RENAMES = Map.of("ocean_ruin", "ocean_ruin_cold", "village", "village_plains");
    private static final Map<String, String> EARLY_GENERATORS = Map.of(
            "MapGenMineshaft", "mineshaft", "MapGenNetherBridge", "fortress", "MapGenStronghold", "stronghold",
            "MapGenVillage", "village", "MapGenScatteredFeature", "temple"
    );
    private static final Map<String, String> SCATTERED_REGISTRATIONS = Map.of(
            "TeDP", "desert_pyramid", "TeJP", "jungle_pyramid", "TeSH", "swamp_hut"
    );
    private static final Set<String> LEGACY_VILLAGE_TARGETS = Set.of("village_plains");
    private static final Set<String> MODERN_VILLAGE_TARGETS = Set.of("village_desert", "village_plains", "village_savanna", "village_taiga");

    private static final List<StructureSchema> STRUCTURE_SCHEMAS = List.of(
            new StructureSchema("worldgen/structure", "data/minecraft/worldgen/structure/"),
            new StructureSchema("worldgen/configured_structure_feature", "data/minecraft/worldgen/configured_structure_feature/"),
            new StructureSchema("structure_feature", null)
    );

    private static final String MCMETA_ARCHIVE_URL = "https://codeload.github.com/misode/mcmeta/zip/";
    private static final String DECORATION_BASELINE_VERSION = "1.16.2";
    private static final List<String> GATE_VERSIONS = List.of(
            "1.7.2", "1.8.8", "1.9.4", "1.10.2", "1.11.2", "1.12.2", "1.13.2", "1.14", "1.15", "1.16"
    );
    private static final Set<String> IGNORED_DECORATION_KEYS = Set.of(
            "decorators", "whitelist", "blacklist", "valid_blocks", "targets", "place_on", "place_in"
    );
    private static final Map<String, String> FEATURE_TYPE_MIN_VERSIONS = Map.ofEntries(
            Map.entry("chorus_plant", "1.9.4"), Map.entry("end_island", "1.9.4"),
            Map.entry("fossil", "1.10.2"), Map.entry("end_gateway", "1.11.2"),
            Map.entry("seagrass", "1.13.2"), Map.entry("kelp", "1.13.2"), Map.entry("sea_pickle", "1.13.2"),
            Map.entry("iceberg", "1.13.2"), Map.entry("blue_ice", "1.13.2"), Map.entry("freeze_top_layer", "1.13.2"),
            Map.entry("void_start_platform", "1.13.2"), Map.entry("coral_tree", "1.13.2"),
            Map.entry("coral_claw", "1.13.2"), Map.entry("coral_mushroom", "1.13.2"), Map.entry("bamboo", "1.14")
    );
    private static final Map<String, String> FEATURE_MIN_VERSIONS = Map.of(
            "trees_water", "1.14", "trees_mountain", "1.14", "trees_mountain_edge", "1.14",
            "trees_shattered_savanna", "1.14", "ore_gold_extra", "1.10.2", "ore_gravel_nether", "1.16"
    );
    private static final Map<String, String> BLOCK_MIN_VERSIONS = Map.of("granite", "1.8.8", "diorite", "1.8.8", "andesite", "1.8.8");
    private static final Map<String, String> LEGACY_ONLY_DECORATIONS = Map.of("end_platform", "1.13.2", "patch_melon_sparse", "1.13.2");

    private static final List<ModernDecorationRelease> MODERN_DECORATION_RELEASES = List.of(
            new ModernDecorationRelease("1.16.2", "69b4c7d926bbc5081288aca0ce447cb75848ffef", "1a39c5df572d5cefddc1044d7d049fead1c913b2", 79, 191, 150, "0f4894d7c5003c923b2bd81ec959e0a224f3e75d39eaf9d20d775d654d7c9de8"),
            new ModernDecorationRelease("1.16.3", "60499bad7868261bcd89b1adc994cc36cb9cba7a", "249d24e83abdbcf9ae2b3ff1d5756c5c545a72a4", 79, 191, 150, "0f4894d7c5003c923b2bd81ec959e0a224f3e75d39eaf9d20d775d654d7c9de8"),
            new ModernDecorationRelease("1.16.4", "8b869bbaaedef070ef9b632007edf6b17daf96ad", "6e79076e0cedc4d42deb1bc571cc3fa657f31512", 79, 191, 150, "0f4894d7c5003c923b2bd81ec959e0a224f3e75d39eaf9d20d775d654d7c9de8"),
            new ModernDecorationRelease("1.16.5", "cd112df1587b036c0e4b3a3bfbdcc36f69838525", "b443318b33dc16a3f91671b3ade44c051074281d", 79, 191, 150, "0f4894d7c5003c923b2bd81ec959e0a224f3e75d39eaf9d20d775d654d7c9de8"),
            new ModernDecorationRelease("1.17", "f4387e9f5a8adda84494d74605180f1cea3125e8", "34be1c74ab1af05109897ce813a62890882feec6", 81, 247, 168, "ba6aa939be1f47555799da538156158e09c674f9f7ca59c4d73c45f93947b3ed"),
            new ModernDecorationRelease("1.17.1", "65de3f17a5cdaa237bb1ca2d29b8df8149c57d27", "dea6c1b99bfdc63b947f9145216cd96d886549f9", 81, 247, 168, "ba6aa939be1f47555799da538156158e09c674f9f7ca59c4d73c45f93947b3ed")
    );

    private static final Map<String, Set<String>> MODERN_DECORATION_ALIASES = Map.ofEntries(
            Map.entry("birch_other", Set.of("trees_birch_and_oak")), Map.entry("brown_mushroom_giant", Set.of("brown_mushroom_old_growth")),
            Map.entry("dark_forest_vegetation_brown", Set.of("dark_forest_vegetation")), Map.entry("dark_forest_vegetation_red", Set.of("dark_forest_vegetation")),
            Map.entry("end_gateway", Set.of("end_gateway_return")), Map.entry("flower_forest", Set.of("flower_flower_forest")),
            Map.entry("flower_plain_decorated", Set.of("flower_plains")), Map.entry("forest_flower_trees", Set.of("trees_flower_forest")),
            Map.entry("forest_flower_vegetation", Set.of("forest_flowers")), Map.entry("forest_flower_vegetation_common", Set.of("flower_forest_flowers")),
            Map.entry("fossil", Set.of("fossil_upper")), Map.entry("lake_lava", Set.of("lake_lava_surface", "lake_lava_underground")),
            Map.entry("lake_water", Set.of()), Map.entry("mushroom_field_vegetation", Set.of("mushroom_island_vegetation")),
            Map.entry("oak_badlands", Set.of("trees_badlands")), Map.entry("ore_andesite", Set.of("ore_andesite_lower")),
            Map.entry("ore_coal", Set.of("ore_coal_lower")), Map.entry("ore_debris_large", Set.of("ore_ancient_debris_large")),
            Map.entry("ore_deepslate", Set.of("ore_tuff")), Map.entry("ore_diorite", Set.of("ore_diorite_lower")),
            Map.entry("ore_granite", Set.of("ore_granite_lower")), Map.entry("ore_iron", Set.of("ore_iron_middle")),
            Map.entry("ore_redstone", Set.of("ore_redstone_lower")), Map.entry("patch_berry_decorated", Set.of("patch_berry_rare")),
            Map.entry("patch_berry_sparse", Set.of("patch_berry_common")), Map.entry("patch_waterlilly", Set.of("patch_waterlily")),
            Map.entry("plain_vegetation", Set.of("trees_plains")), Map.entry("rare_dripstone_cluster", Set.of()),
            Map.entry("rare_small_dripstone", Set.of()), Map.entry("red_mushroom_giant", Set.of("red_mushroom_old_growth")),
            Map.entry("rooted_azalea_trees", Set.of("rooted_azalea_tree")), Map.entry("small_dripstone", Set.of("pointed_dripstone")),
            Map.entry("spring_lava_double", Set.of()), Map.entry("spruce_snowy", Set.of("trees_snowy")),
            Map.entry("swamp_tree", Set.of("trees_swamp")), Map.entry("taiga_vegetation", Set.of("trees_taiga")),
            Map.entry("trees_giant", Set.of("trees_old_growth_pine_taiga")), Map.entry("trees_giant_spruce", Set.of("trees_old_growth_spruce_taiga")),
            Map.entry("trees_jungle_edge", Set.of("trees_sparse_jungle")), Map.entry("trees_mountain", Set.of("trees_windswept_hills")),
            Map.entry("trees_mountain_edge", Set.of("trees_windswept_forest")), Map.entry("trees_shattered_savanna", Set.of("trees_windswept_savanna"))
    );

    static final List<String> STRUCTURE_SUMMARY_KEYS = List.of(
            "worldgen/structure", "worldgen/configured_structure_feature", "structure_feature"
    );

    private WorldCatalogs() {}

    public static List<VersionSnapshot> populateWorlds(File cache, Map<String, String> versionUrls, List<VersionSnapshot> snapshots) throws IOException {
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            result.add(withFeature(snap, "worlds", Collections.unmodifiableSortedSet(new TreeSet<>(resolveWorlds(cache, versionUrls, snap)))));
        }
        return result;
    }

    public static Set<String> loadSummaryStructures(File cache, String version, JsonObject registries, Map<String, String> versionUrls) throws IOException {
        StructureSchema schema = STRUCTURE_SCHEMAS.stream()
                .filter(s -> registries.has(s.summaryKey()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing structure registry schema in mcmeta summary for " + version));
        String source = "mcmeta summary '" + schema.summaryKey() + "' for " + version;
        JsonArray array = registries.getAsJsonArray(schema.summaryKey());
        if (!array.isEmpty()) {
            Set<String> ids = new TreeSet<>();
            for (JsonElement entry : array) {
                if (!ids.add(normalizeId(entry.getAsString(), source))) {
                    throw new IllegalStateException("Duplicate structure id in " + source);
                }
            }
            return Collections.unmodifiableSet(ids);
        }
        if (schema.dataPackPath() == null) {
            throw new IllegalStateException("Empty " + source + " with no data-pack fallback");
        }
        File clientJar = MinecraftDownloads.legacyClientJar(cache, version, MinecraftDownloads.versionMeta(cache, version, versionUrls));
        return readDataPackStructures(clientJar, schema.dataPackPath(), version);
    }

    public static List<VersionSnapshot> populateLegacyStructures(
            File cache,
            Map<String, String> versionUrls,
            List<VersionSnapshot> snapshots,
            Map<String, GameIndex> gameIndexes,
            Set<String> currentStructures
    ) throws IOException {
        for (Map.Entry<String, String> entry : LEGACY_STRUCTURE_RENAMES.entrySet()) {
            if (!currentStructures.contains(entry.getValue())) {
                throw new IllegalStateException("Unknown current structure target '" + entry.getValue() + "' for '" + entry.getKey() + "'");
            }
        }
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            String release = snap.version();
            if (MinecraftNaming.versionSortKey(release).compareTo(MinecraftNaming.versionSortKey("1.14")) >= 0) {
                result.add(snap);
                continue;
            }
            JsonObject meta = MinecraftDownloads.versionMeta(cache, release, versionUrls);
            File jar = LegacyCatalogs.preRegistry(release)
                    ? MinecraftDownloads.legacyClientJar(cache, release, meta)
                    : MinecraftDownloads.legacyServerJar(cache, release, meta);
            GameIndex index = gameIndexes.get(release);
            if (index == null) {
                throw new IllegalStateException("Missing game index for legacy version " + release);
            }
            result.add(withFeature(snap, "structures", extractLegacyStructures(jar, index, release, currentStructures)));
        }
        return result;
    }

    public static String resolveLegacyStructureId(String id, Set<String> currentStructures) {
        if (currentStructures.contains(id)) {
            return id;
        }
        String alias = LEGACY_STRUCTURE_RENAMES.get(id);
        if (alias != null) {
            if (!currentStructures.contains(alias)) {
                throw new IllegalStateException("Unknown current structure target '" + alias + "' for '" + id + "'");
            }
            return alias;
        }
        String normalized = id.replace("_", "").toLowerCase(Locale.ROOT);
        Set<String> matches = new TreeSet<>();
        for (String candidate : currentStructures) {
            if (candidate.replace("_", "").toLowerCase(Locale.ROOT).equals(normalized)) {
                matches.add(candidate);
            }
        }
        if (matches.size() == 1) {
            return matches.iterator().next();
        }
        throw new IllegalStateException("Cannot resolve legacy structure id '" + id + "' (matches=" + matches + ")");
    }

    public static List<VersionSnapshot> applyDecorations(
            File cache,
            Map<String, String> versionUrls,
            List<VersionSnapshot> snapshots,
            Set<String> currentDecorations,
            DfuBatchResult dfuResult,
            Map<String, Map<String, Set<String>>> decorationBlockStates
    ) throws IOException {
        validateDecorationAliases(currentDecorations);
        List<VersionSnapshot> withHistory = applyDecorationHistory(cache, versionUrls, snapshots, currentDecorations, dfuResult, decorationBlockStates);
        return applyModernDecorations(cache, withHistory, currentDecorations);
    }

    // --- Worlds ---

    private static Set<String> resolveWorlds(File cache, Map<String, String> versionUrls, VersionSnapshot snapshot) throws IOException {
        String version = snapshot.version();
        int dv = snapshot.dataVersion();
        if (dv < 169) {
            String cls = resolveMappedClasses(cache, version, dv, versionUrls, List.of(MAPPED_WORLD_PROVIDER)).get(MAPPED_WORLD_PROVIDER);
            return mapLegacyNumericDimensions(readLegacyWorldProviderIds(clientJar(cache, version, versionUrls), cls, version), version);
        }
        if (LegacyCatalogs.preFlattening(dv) || "1.13".equals(version)) {
            String dimCls = "1.13".equals(version) ? "net/minecraft/world/dimension/DimensionType" : MAPPED_DIMENSION_TYPE;
            String cls = resolveMappedClasses(cache, version, dv, versionUrls, List.of(dimCls)).get(dimCls);
            return mapLegacyNumericDimensions(readLegacyEnumDimensionIds(clientJar(cache, version, versionUrls), cls, version), version);
        }
        if (dv < 2566) {
            File jar = clientJar(cache, version, versionUrls);
            return readDimensionTypeRegistrations(jar, findDimensionTypeClass(jar, version), version);
        }
        if (dv < 2578) {
            Map<String, String> m = resolveMappedClasses(cache, version, dv, versionUrls, List.of(MAPPED_LEVEL_STEM, MAPPED_RESOURCE_KEY, MAPPED_RESOURCE_LOCATION));
            return readLevelStemBuiltinDimensions(clientJar(cache, version, versionUrls), m, version);
        }
        File regFile = new File(new File(new File(cache, "mcmeta"), version), "registries.json");
        if (regFile.isFile()) {
            List<String> raw = new ArrayList<>();
            MinecraftDownloads.readJson(regFile).getAsJsonArray("dimension").forEach(e -> raw.add(e.getAsString()));
            return normalizeAll(raw, "mcmeta dimension for " + version);
        }
        Set<String> existing = snapshot.catalogs().features().getOrDefault("worlds", Set.of());
        if (!existing.isEmpty()) {
            return normalizeAll(existing, "existing worlds for " + version);
        }
        JsonObject preset = MinecraftDownloads.readJsonBytes(MinecraftDownloads.readZipBytes(clientJar(cache, version, versionUrls), WORLD_PRESET_PATH));
        return normalizeAll(preset.getAsJsonObject("dimensions").keySet(), "world preset for " + version);
    }

    private static File clientJar(File cache, String version, Map<String, String> versionUrls) throws IOException {
        return MinecraftDownloads.legacyClientJar(cache, version, MinecraftDownloads.versionMeta(cache, version, versionUrls));
    }

    private static Set<String> normalizeAll(Iterable<String> rawIds, String source) {
        Set<String> ids = new TreeSet<>();
        for (String id : rawIds) {
            ids.add(normalizeId(id, source));
        }
        return Collections.unmodifiableSet(ids);
    }

    private static Set<Integer> readLegacyWorldProviderIds(File jar, String internalName, String version) throws IOException {
        ClassNode node = readClass(jar, internalName);
        String factoryDesc = "(I)L" + internalName + ";";
        MethodNode factory = node.methods.stream()
                .filter(m -> (m.access & Opcodes.ACC_STATIC) != 0 && factoryDesc.equals(m.desc))
                .findFirst().orElseThrow(() -> new IllegalStateException("Missing WorldProvider factory in " + internalName + " for " + version));
        AbstractInsnNode[] insns = factory.instructions.toArray();
        Set<Integer> ids = new TreeSet<>();
        for (int i = 0; i < insns.length; i++) {
            int next = insns[i] instanceof VarInsnNode var && var.getOpcode() == Opcodes.ILOAD && var.var == 0 ? nextReal(insns, i + 1) : -1;
            if (next < 0) {
                continue;
            }
            Integer constant = ReleaseMappings.intConst(insns[next]);
            int jumpIdx = constant != null ? nextReal(insns, next + 1) : next;
            if (jumpIdx < 0 || !(insns[jumpIdx] instanceof JumpInsnNode j) || j.getOpcode() != (constant != null ? Opcodes.IF_ICMPNE : Opcodes.IFNE)) {
                continue;
            }
            int branch = nextReal(insns, jumpIdx + 1);
            if (branch >= 0 && insns[branch] instanceof TypeInsnNode type && type.getOpcode() == Opcodes.NEW) {
                ids.add(constant != null ? constant : 0);
            }
        }
        return ids;
    }

    private static Set<Integer> readLegacyEnumDimensionIds(File jar, String internalName, String version) throws IOException {
        AbstractInsnNode[] insns = requireClinit(readClass(jar, internalName), version).instructions.toArray();
        Set<Integer> ids = new TreeSet<>();
        for (int i = 0; i < insns.length; i++) {
            if (!(insns[i] instanceof TypeInsnNode type) || type.getOpcode() != Opcodes.NEW || !internalName.equals(type.desc)) {
                continue;
            }
            List<Integer> ints = new ArrayList<>();
            for (int j = i + 1; j < insns.length; j++) {
                if (insns[j] instanceof MethodInsnNode call && call.getOpcode() == Opcodes.INVOKESPECIAL
                        && internalName.equals(call.owner) && "<init>".equals(call.name)) {
                    ids.add(ints.get(1));
                    break;
                }
                Integer val = ReleaseMappings.intConst(insns[j]);
                if (val != null) {
                    ints.add(val);
                }
            }
        }
        return ids;
    }

    private static Set<String> mapLegacyNumericDimensions(Set<Integer> numericIds, String version) {
        Set<String> ids = new TreeSet<>();
        for (int numericId : numericIds) {
            ids.add(switch (numericId) {
                case 0 -> "overworld";
                case -1 -> "the_nether";
                case 1 -> "the_end";
                default -> throw new IllegalStateException("Unknown legacy dimension id " + numericId + " in " + version);
            });
        }
        return Collections.unmodifiableSet(ids);
    }

    private static String findDimensionTypeClass(File jar, String version) throws IOException {
        List<String> candidates = new ArrayList<>();
        try (ZipFile zip = new ZipFile(jar)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.isDirectory() || !entry.getName().endsWith(".class") || entry.getName().contains("$")) {
                    continue;
                }
                ClassNode shape = new ClassNode();
                new ClassReader(MinecraftDownloads.readEntry(zip, entry)).accept(shape, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                if (hasDimensionTypeShape(shape)) {
                    candidates.add(entry.getName().substring(0, entry.getName().length() - 6));
                }
            }
        }
        if (candidates.size() != 1) {
            throw new IllegalStateException("Expected 1 DimensionType class in " + version + ", found " + candidates);
        }
        return candidates.get(0);
    }

    private static boolean hasDimensionTypeShape(ClassNode node) {
        if ((node.access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ENUM | Opcodes.ACC_ANNOTATION | Opcodes.ACC_ABSTRACT)) != 0) {
            return false;
        }
        String selfDesc = "L" + node.name + ";";
        boolean hasSelf = node.fields.stream().anyMatch(f -> (f.access & Opcodes.ACC_STATIC) != 0 && selfDesc.equals(f.desc));
        String regDesc = "(Ljava/lang/String;" + selfDesc + ")" + selfDesc;
        return hasSelf && node.methods.stream().anyMatch(m -> (m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE)) == (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE)
                && regDesc.equals(m.desc));
    }

    private static Set<String> readDimensionTypeRegistrations(File jar, String internalName, String version) throws IOException {
        AbstractInsnNode[] insns = requireClinit(readClass(jar, internalName), version).instructions.toArray();
        String regDesc = "(Ljava/lang/String;L" + internalName + ";)L" + internalName + ";";
        Set<String> ids = new TreeSet<>();
        for (int i = 0; i < insns.length; i++) {
            if (!(insns[i] instanceof MethodInsnNode call) || call.getOpcode() != Opcodes.INVOKESTATIC
                    || !internalName.equals(call.owner) || !regDesc.equals(call.desc)) {
                continue;
            }
            int newIdx = -1;
            for (int j = prevReal(insns, i - 1); j >= 0; j = prevReal(insns, j - 1)) {
                if (insns[j] instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && internalName.equals(t.desc)) {
                    newIdx = j;
                    break;
                }
                if (insns[j] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC) {
                    break;
                }
            }
            for (int j = prevReal(insns, newIdx - 1); j >= 0; j = prevReal(insns, j - 1)) {
                if (insns[j] instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                    ids.add(normalizeId(s, "DimensionType in " + version));
                    break;
                }
                if (insns[j] instanceof MethodInsnNode
                        || (insns[j] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC)
                        || (insns[j] instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW)) {
                    break;
                }
            }
        }
        return Collections.unmodifiableSet(ids);
    }

    private static Set<String> readLevelStemBuiltinDimensions(File jar, Map<String, String> mappings, String version) throws IOException {
        String levelStem = mappings.get(MAPPED_LEVEL_STEM);
        String resourceKey = mappings.get(MAPPED_RESOURCE_KEY);
        String resourceLocation = mappings.get(MAPPED_RESOURCE_LOCATION);
        ClassNode node = readClass(jar, levelStem);
        Set<String> keyFields = new LinkedHashSet<>();
        for (FieldNode f : node.fields) {
            if ((f.access & Opcodes.ACC_STATIC) != 0 && f.desc.equals("L" + resourceKey + ";")) {
                keyFields.add(f.name);
            }
        }
        Set<String> ids = new TreeSet<>();
        String lastStr = null;
        String lastLoc = null;
        String lastKey = null;
        for (AbstractInsnNode insn : requireClinit(node, version).instructions) {
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                lastStr = s;
            } else if (insn instanceof MethodInsnNode call) {
                if (call.getOpcode() == Opcodes.INVOKESPECIAL && resourceLocation.equals(call.owner)
                        && "<init>".equals(call.name) && "(Ljava/lang/String;)V".equals(call.desc)) {
                    lastLoc = lastStr;
                } else if (call.getOpcode() == Opcodes.INVOKESTATIC && resourceKey.equals(call.owner)
                        && Type.getReturnType(call.desc).getSort() == Type.OBJECT
                        && resourceKey.equals(Type.getReturnType(call.desc).getInternalName())) {
                    lastKey = lastLoc;
                    lastLoc = null;
                }
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC
                    && levelStem.equals(f.owner) && keyFields.contains(f.name) && lastKey != null) {
                ids.add(normalizeId(lastKey, "LevelStem in " + version));
                lastKey = null;
            }
        }
        return Collections.unmodifiableSet(ids);
    }

    private static Map<String, String> resolveMappedClasses(
            File cache,
            String version,
            int dataVersion,
            Map<String, String> versionUrls,
            List<String> names
    ) throws IOException {
        if (dataVersion >= 4786) {
            Map<String, String> id = new HashMap<>();
            names.forEach(n -> id.put(n, n));
            return id;
        }
        File file;
        if (dataVersion >= 2225) {
            JsonObject m = MinecraftDownloads.versionMeta(cache, version, versionUrls).getAsJsonObject("downloads").getAsJsonObject("client_mappings");
            file = MinecraftDownloads.cachedDownloadVerified(cache, "mappings/official-" + version + ".txt", m.get("url").getAsString(), m.get("sha1").getAsString());
        } else if (dataVersion >= 1139 && !ReleaseMappings.usesCalamus(version)) {
            file = MinecraftDownloads.mcpConfigZip(cache, version.startsWith("1.14") ? "1.14" : version);
        } else {
            file = ReleaseMappings.srgArchive(cache, version);
        }
        return ReleaseMappings.parseClassMap(file);
    }

    // --- Structures ---

    private static Set<String> readDataPackStructures(File jarFile, String prefix, String version) throws IOException {
        Set<String> ids = new TreeSet<>();
        try (ZipFile zip = new ZipFile(jarFile)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String name = entry.getName();
                if (entry.isDirectory() || !name.startsWith(prefix) || !name.endsWith(".json")) {
                    continue;
                }
                String id = normalizeId(name.substring(prefix.length(), name.length() - 5), name + " in " + version);
                JsonObject def = MinecraftDownloads.readJsonBytes(MinecraftDownloads.readEntry(zip, entry));
                if (!def.has("type") || def.get("type").getAsString().isBlank()) {
                    throw new IllegalStateException("Missing structure type for '" + id + "' in " + version);
                }
                ids.add(id);
            }
        }
        return Collections.unmodifiableSet(ids);
    }

    private static Set<String> extractLegacyStructures(File jarFile, GameIndex index, String version, Set<String> currentStructures) throws IOException {
        boolean modern = index.classes().containsKey(MODERN_STRUCTURE_CLASS);
        String baseInternal = internalName(index, modern ? MODERN_STRUCTURE_CLASS : LEGACY_STRUCTURE_CLASS, version);
        String pkg = modern ? MODERN_STRUCTURE_PKG : LEGACY_STRUCTURE_PKG;
        Set<String> targets = new TreeSet<>();
        try (ZipFile jar = new ZipFile(jarFile)) {
            for (Map.Entry<String, GameClassInfo> entry : index.classes().entrySet()) {
                String mapped = entry.getKey();
                String clsEntry = entry.getValue().classEntry();
                if (!mapped.startsWith(pkg) || clsEntry.isEmpty() || jar.getEntry(clsEntry) == null) {
                    continue;
                }
                ClassNode node = ReleaseMappings.parseClass(MinecraftDownloads.readEntry(jar, clsEntry));
                if ((node.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_INTERFACE)) != 0 || !ReleaseMappings.isSubclass(jar, node.superName, baseInternal)) {
                    continue;
                }
                String rawName = LegacyCatalogs.preRegistry(version)
                        ? EARLY_GENERATORS.get(mapped.substring(mapped.lastIndexOf('.') + 1))
                        : literalStringReturn(node);
                if (rawName == null) {
                    if (LegacyCatalogs.preRegistry(version)) {
                        continue;
                    }
                    throw new IllegalStateException("Legacy structure " + mapped + " has no literal getStructureName() in " + version);
                }
                String norm = toSnakeCase(rawName);
                if ("temple".equals(norm)) {
                    continue;
                }
                targets.addAll(resolveLegacyStructureTargets(jar, index, mapped, norm, version, modern, currentStructures));
            }
            if (!modern) {
                extractScatteredComponents(jar, index, version, currentStructures, targets);
                if (version.startsWith("1.8") && !targets.containsAll(SCATTERED_REGISTRATIONS.values())) {
                    extractScatteredRegistrations(jar, index, version, targets);
                }
            }
        }
        return targets;
    }

    private static void extractScatteredComponents(
            ZipFile jar,
            GameIndex index,
            String version,
            Set<String> currentStructures,
            Set<String> targets
    ) throws IOException {
        if (!index.classes().containsKey(LEGACY_COMPONENT_CLASS)) {
            return;
        }
        String compBase = internalName(index, LEGACY_COMPONENT_CLASS, version);
        for (Map.Entry<String, GameClassInfo> entry : index.classes().entrySet()) {
            String mapped = entry.getKey();
            String clsEntry = entry.getValue().classEntry();
            if (!mapped.startsWith(LEGACY_SCATTERED_PREFIX) || clsEntry.isEmpty() || jar.getEntry(clsEntry) == null) {
                continue;
            }
            ClassNode node = ReleaseMappings.parseClass(MinecraftDownloads.readEntry(jar, clsEntry));
            if ((node.access & (Opcodes.ACC_ABSTRACT | Opcodes.ACC_INTERFACE)) != 0 || !ReleaseMappings.isSubclass(jar, node.superName, compBase)) {
                continue;
            }
            String simple = mapped.substring(LEGACY_SCATTERED_PREFIX.length());
            if (!simple.isEmpty() && simple.indexOf('$') < 0) {
                targets.addAll(resolveLegacyStructureTargets(jar, index, mapped, toSnakeCase(simple), version, false, currentStructures));
            }
        }
    }

    private static void extractScatteredRegistrations(ZipFile jar, GameIndex index, String version, Set<String> targets) throws IOException {
        String compBase = internalName(index, LEGACY_COMPONENT_CLASS, version);
        for (Enumeration<? extends ZipEntry> entries = jar.entries(); entries.hasMoreElements();) {
            ZipEntry entry = entries.nextElement();
            if (!entry.getName().endsWith(".class") || entry.getName().contains("/")) {
                continue;
            }
            for (MethodNode method : ReleaseMappings.parseClass(MinecraftDownloads.readEntry(jar, entry)).methods) {
                AbstractInsnNode prev = null;
                AbstractInsnNode before = null;
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof MethodInsnNode call && "(Ljava/lang/Class;Ljava/lang/String;)V".equals(call.desc)
                            && prev instanceof LdcInsnNode name && before instanceof LdcInsnNode type && type.cst instanceof Type piece
                            && SCATTERED_REGISTRATIONS.containsKey(name.cst) && ReleaseMappings.isSubclass(jar, piece.getInternalName(), compBase)) {
                        targets.add(SCATTERED_REGISTRATIONS.get(name.cst));
                    }
                    if (insn.getOpcode() >= 0) {
                        before = prev;
                        prev = insn;
                    }
                }
            }
        }
    }

    private static Set<String> resolveLegacyStructureTargets(
            ZipFile jar,
            GameIndex index,
            String mappedClass,
            String normalizedId,
            String version,
            boolean modern,
            Set<String> currentStructures
    ) throws IOException {
        Set<String> targets = new TreeSet<>();
        if (currentStructures.contains(normalizedId)) {
            targets.add(normalizedId);
        }
        GameClassInfo typeInfo = index.classes().get(mappedClass + "$Type");
        if (typeInfo != null && !typeInfo.classEntry().isEmpty() && jar.getEntry(typeInfo.classEntry()) != null) {
            ClassNode node = ReleaseMappings.parseClass(MinecraftDownloads.readEntry(jar, typeInfo.classEntry()));
            Set<String> names = new TreeSet<>();
            node.methods.stream().filter(m -> "<clinit>".equals(m.name)).forEach(m -> {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s && s.matches("[A-Z][A-Z0-9_]*")) {
                        names.add(s);
                    }
                }
            });
            if (names.isEmpty()) {
                node.fields.stream().filter(f -> (f.access & Opcodes.ACC_ENUM) != 0 && f.name.matches("[A-Z][A-Z0-9_]*")).forEach(f -> names.add(f.name));
            }
            for (String typeName : names) {
                String lower = typeName.toLowerCase(Locale.ROOT);
                String candidate = normalizedId + "_" + lower;
                if (currentStructures.contains(candidate)) {
                    targets.add(candidate);
                } else if (("normal".equals(lower) || "default".equals(lower)) && currentStructures.contains(normalizedId)) {
                    targets.add(normalizedId);
                } else {
                    throw new IllegalStateException("Legacy structure type " + typeName + " of " + mappedClass + " has no target '" + candidate + "'");
                }
            }
        }
        if (mappedClass.lastIndexOf('.') > 0 && mappedClass.endsWith("Structure")) {
            GameClassInfo cfgInfo = index.classes().get(mappedClass.substring(0, mappedClass.length() - 9) + "Config");
            if (cfgInfo != null && cfgInfo.fields().contains("isBeached")) {
                targets.add(normalizedId + "_beached");
            }
        }
        if ("village".equals(normalizedId)) {
            targets.addAll(!modern ? LEGACY_VILLAGE_TARGETS : (version.startsWith("1.13") ? MODERN_VILLAGE_TARGETS : Set.of()));
        }
        return targets;
    }

    // --- Decorations (History + Modern 1.16.2..1.17.1) ---

    private static void validateDecorationAliases(Set<String> currentDecorations) {
        MODERN_DECORATION_ALIASES.forEach((k, targets) -> targets.forEach(t -> {
            if (!currentDecorations.contains(t)) {
                throw new IllegalStateException("Unknown modern decoration target '" + t + "' for '" + k + "'");
            }
        }));
    }

    private static List<VersionSnapshot> applyDecorationHistory(
            File cache,
            Map<String, String> versionUrls,
            List<VersionSnapshot> snapshots,
            Set<String> currentDecorations,
            DfuBatchResult dfuResult,
            Map<String, Map<String, Set<String>>> decorationBlockStates
    ) throws IOException {
        Map<String, VersionSnapshot> byVer = new HashMap<>();
        snapshots.forEach(s -> byVer.put(s.version(), s));
        Map<String, Integer> gateIndices = new LinkedHashMap<>();
        for (int i = 0; i < GATE_VERSIONS.size(); i++) {
            gateIndices.put(GATE_VERSIONS.get(i), i);
        }
        VersionSnapshot baselineSnap = byVer.get(DECORATION_BASELINE_VERSION);
        Set<String> baselineBlocks = baselineSnap.catalogs().features().get("blocks");
        Map<String, String> baselineBlockRenames = blockRenames(dfuResult, baselineSnap.version());
        Map<String, String> globalRenames = new TreeMap<>();
        new TreeMap<>(dfuResult.renames()).values().forEach(k -> k.getOrDefault("BLOCK_NAME", Map.of()).forEach(globalRenames::putIfAbsent));
        Set<String> legacyVersions = new HashSet<>();
        LegacyCatalogs.LEGACY_VERSIONS.forEach(s -> legacyVersions.add(s.version()));

        Map<String, Set<String>> blocksByVersion = new LinkedHashMap<>();
        Map<String, String> biomeFirstVersion = new TreeMap<>();
        for (String gateVer : GATE_VERSIONS) {
            VersionSnapshot snap = byVer.get(gateVer);
            Set<String> latestNames = new TreeSet<>();
            Map<String, String> verRenames = blockRenames(dfuResult, gateVer);
            Map<String, Set<String>> states = LegacyCatalogs.preFlattening(snap.dataVersion())
                    ? decorationBlockStates.getOrDefault(gateVer, Map.of()) : Map.of();
            for (String rawBlock : snap.catalogs().features().getOrDefault("blocks", Set.of())) {
                Set<String> mapped = states.get(rawBlock);
                if (mapped != null && !mapped.isEmpty()) {
                    latestNames.addAll(mapped);
                } else {
                    latestNames.add(verRenames.getOrDefault(rawBlock, rawBlock));
                }
                latestNames.add(rawBlock);
            }
            if (legacyVersions.contains(gateVer)) {
                String prefix = "assets/minecraft/blockstates/";
                for (String entry : MinecraftDownloads.readZipEntryNames(clientJar(cache, gateVer, versionUrls))) {
                    if (entry.startsWith(prefix) && entry.endsWith(".json")) {
                        String id = entry.substring(prefix.length(), entry.length() - 5);
                        if (!id.isEmpty() && id.indexOf('/') < 0) {
                            latestNames.add(verRenames.getOrDefault(id, globalRenames.getOrDefault(id, id)));
                        }
                    }
                }
            }
            blocksByVersion.put(gateVer, Collections.unmodifiableSet(latestNames));
            snap.catalogs().features().getOrDefault("biomes", Set.of()).forEach(b -> biomeFirstVersion.putIfAbsent(b, gateVer));
        }

        ModernDecorationRelease baselineRel = MODERN_DECORATION_RELEASES.stream()
                .filter(r -> DECORATION_BASELINE_VERSION.equals(r.version())).findFirst().orElseThrow();
        ReleaseContents baseline = readModernDecorationRelease(cache, baselineRel, true);
        FeatureEvaluator eval = new FeatureEvaluator(baseline, baselineBlocks, baselineBlockRenames, blocksByVersion, gateIndices);

        Map<String, String> targetMinVersions = new TreeMap<>();
        for (String rawId : baseline.rawIds()) {
            Set<String> targets = MODERN_DECORATION_ALIASES.containsKey(rawId)
                    ? MODERN_DECORATION_ALIASES.get(rawId) : (currentDecorations.contains(rawId) ? Set.of(rawId) : null);
            if (targets == null) {
                throw new IllegalStateException("Unresolved decoration baseline feature '" + rawId + "'");
            }
            int idx = Math.max(eval.featureIndex(rawId), Math.max(
                    modernBiomeIndex(rawId, baseline, biomeFirstVersion, gateIndices),
                    FEATURE_MIN_VERSIONS.containsKey(rawId) ? gateIndices.get(FEATURE_MIN_VERSIONS.get(rawId)) : 0
            ));
            String minVer = GATE_VERSIONS.get(idx);
            targets.forEach(t -> targetMinVersions.merge(t, minVer, (a, b) -> gateIndices.get(b) < gateIndices.get(a) ? b : a));
        }

        String baselineOrder = MinecraftNaming.versionSortKey(DECORATION_BASELINE_VERSION);
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            String order = MinecraftNaming.versionSortKey(snap.version());
            if (order.compareTo(baselineOrder) >= 0) {
                result.add(snap);
                continue;
            }
            Set<String> decorations = new TreeSet<>(snap.catalogs().features().getOrDefault("decorations", Set.of()));
            decorations.retainAll(currentDecorations);
            targetMinVersions.forEach((k, v) -> {
                if (order.compareTo(MinecraftNaming.versionSortKey(v)) >= 0) {
                    decorations.add(k);
                }
            });
            LEGACY_ONLY_DECORATIONS.forEach((k, v) -> {
                if (order.compareTo(MinecraftNaming.versionSortKey(v)) <= 0) {
                    decorations.add(k);
                }
            });
            result.add(withFeature(snap, "decorations", decorations));
        }
        return result;
    }

    private static List<VersionSnapshot> applyModernDecorations(File cache, List<VersionSnapshot> snapshots, Set<String> currentDecorations) throws IOException {
        Map<String, Set<String>> canonicalByVer = new TreeMap<>();
        Set<String> usedAliases = new HashSet<>();
        for (ModernDecorationRelease release : MODERN_DECORATION_RELEASES) {
            Set<String> canonical = new TreeSet<>();
            for (String rawId : readModernDecorationRelease(cache, release, false).rawIds()) {
                if (MODERN_DECORATION_ALIASES.containsKey(rawId)) {
                    usedAliases.add(rawId);
                    canonical.addAll(MODERN_DECORATION_ALIASES.get(rawId));
                } else if (currentDecorations.contains(rawId)) {
                    canonical.add(rawId);
                } else {
                    throw new IllegalStateException("Unresolved modern decoration '" + rawId + "' in " + release.version());
                }
            }
            canonicalByVer.put(release.version(), canonical);
        }
        if (usedAliases.size() != MODERN_DECORATION_ALIASES.size()) {
            Set<String> stale = new TreeSet<>(MODERN_DECORATION_ALIASES.keySet());
            stale.removeAll(usedAliases);
            throw new IllegalStateException("Stale modern decoration aliases: " + stale);
        }
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            Set<String> canonical = canonicalByVer.get(snap.version());
            result.add(canonical != null ? withFeature(snap, "decorations", new TreeSet<>(canonical)) : snap);
        }
        return result;
    }

    private static ReleaseContents readModernDecorationRelease(File cache, ModernDecorationRelease rel, boolean includeFeatures) throws IOException {
        File archive = MinecraftDownloads.cachedDownloadVerified(
                cache, "mcmeta/" + rel.version() + "/source-" + rel.revision() + ".zip", MCMETA_ARCHIVE_URL + rel.revision(), rel.archiveSha1()
        );
        String root = "mcmeta-" + rel.revision() + "/";
        String biomePrefix = root + "data/minecraft/worldgen/biome/";
        String cfgPrefix = root + "data/minecraft/worldgen/configured_feature/";
        Set<String> configured = new TreeSet<>();
        Map<String, JsonObject> cfgFeatures = new TreeMap<>();
        Set<String> rawIds = new TreeSet<>();
        Map<String, Set<String>> rawBiomes = new TreeMap<>();
        try (ZipFile zip = new ZipFile(archive)) {
            int biomeCount = 0;
            for (Enumeration<? extends ZipEntry> entries = zip.entries(); entries.hasMoreElements();) {
                ZipEntry entry = entries.nextElement();
                String name = entry.getName();
                if (entry.isDirectory() || !name.endsWith(".json")) {
                    continue;
                }
                if (name.startsWith(cfgPrefix)) {
                    String id = name.substring(cfgPrefix.length(), name.length() - 5);
                    if (!id.isEmpty()) {
                        configured.add(id);
                        if (includeFeatures) {
                            cfgFeatures.put(id, MinecraftDownloads.readJsonBytes(MinecraftDownloads.readEntry(zip, entry)));
                        }
                    }
                } else if (name.startsWith(biomePrefix)) {
                    biomeCount++;
                    String biomeId = name.substring(biomePrefix.length(), name.length() - 5);
                    JsonObject biome = MinecraftDownloads.readJsonBytes(MinecraftDownloads.readEntry(zip, entry));
                    for (JsonElement stage : biome.getAsJsonArray("features")) {
                        for (JsonElement feat : stage.getAsJsonArray()) {
                            String id = MinecraftNaming.stripMinecraft(feat.getAsString());
                            rawIds.add(id);
                            if (includeFeatures) {
                                rawBiomes.computeIfAbsent(id, ignored -> new TreeSet<>()).add(biomeId);
                            }
                        }
                    }
                }
            }
            if (configured.size() != rel.configuredCount() || biomeCount != rel.biomeCount() || rawIds.size() != rel.rawPlacedCount()) {
                throw new IllegalStateException("Decoration archive count mismatch for " + rel.version());
            }
        }
        if (!MinecraftDownloads.sha256Hex(String.join("\n", rawIds)).equals(rel.rawDigest())) {
            throw new IllegalStateException("Raw decoration digest mismatch for " + rel.version());
        }
        return new ReleaseContents(rawIds, cfgFeatures, rawBiomes);
    }

    private static int modernBiomeIndex(String rawId, ReleaseContents baseline, Map<String, String> biomeFirst, Map<String, Integer> gateIndices) {
        Set<String> biomes = baseline.rawFeatureBiomes().get(rawId);
        int oldIdx = gateIndices.get("1.7.2");
        if (biomes == null || biomes.isEmpty()) {
            return oldIdx;
        }
        int modernThreshold = gateIndices.get("1.14");
        int firstModern = GATE_VERSIONS.size() - 1;
        for (String biome : biomes) {
            int idx = gateIndices.getOrDefault(biomeFirst.getOrDefault(biome, "1.16"), GATE_VERSIONS.size() - 1);
            if (idx < modernThreshold) {
                return oldIdx;
            }
            firstModern = Math.min(firstModern, idx);
        }
        return firstModern;
    }

    private static Map<String, String> blockRenames(DfuBatchResult dfu, String version) {
        Map<String, Map<String, String>> byKind = dfu.renames().get(version);
        return byKind != null ? byKind.getOrDefault("BLOCK_NAME", Map.of()) : Map.of();
    }

    // --- Shared Helpers ---

    private static VersionSnapshot withFeature(VersionSnapshot snap, String key, Set<String> values) {
        VersionCatalogs old = snap.catalogs();
        Map<String, Set<String>> features = new LinkedHashMap<>(old.features());
        features.put(key, values);
        return new VersionSnapshot(
                snap.version(), snap.dataVersion(), snap.assetVersion(),
                new VersionCatalogs(features, old.data(), old.resources(), old.tags(), old.legacyMetadata(), old.resourceLocPrefixes())
        );
    }

    private static String normalizeId(String rawId, String source) {
        String id = MinecraftNaming.stripMinecraft(rawId);
        if (id.isBlank() || !id.matches("[a-z0-9_./-]+") || id.startsWith("/") || id.endsWith("/")
                || id.contains("//") || id.contains("..") || id.contains(":")) {
            throw new IllegalStateException("Invalid id '" + rawId + "' in " + source);
        }
        return id;
    }

    private static String internalName(GameIndex index, String mappedClass, String version) {
        GameClassInfo info = index.classes().get(mappedClass);
        if (info == null || !info.classEntry().endsWith(".class")) {
            throw new IllegalStateException("Missing mapped class " + mappedClass + " for " + version);
        }
        return info.classEntry().substring(0, info.classEntry().length() - 6);
    }

    private static String literalStringReturn(ClassNode node) {
        for (MethodNode m : node.methods) {
            if (!"()Ljava/lang/String;".equals(m.desc)) {
                continue;
            }
            String constant = null;
            for (AbstractInsnNode insn : m.instructions) {
                if (insn.getOpcode() < 0) {
                    continue;
                }
                if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s && constant == null) {
                    constant = s;
                } else if (insn.getOpcode() == Opcodes.ARETURN && constant != null) {
                    return constant;
                } else {
                    constant = null;
                }
            }
        }
        return null;
    }

    private static String toSnakeCase(String raw) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < raw.length(); i++) {
            char ch = raw.charAt(i);
            if (ch == '_' || ch == '-' || Character.isWhitespace(ch)) {
                if (!sb.isEmpty() && sb.charAt(sb.length() - 1) != '_') {
                    sb.append('_');
                }
            } else {
                if (Character.isUpperCase(ch) && !sb.isEmpty() && sb.charAt(sb.length() - 1) != '_'
                        && (Character.isLowerCase(sb.charAt(sb.length() - 1)) || (i + 1 < raw.length() && Character.isLowerCase(raw.charAt(i + 1))))) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(ch));
            }
        }
        return sb.toString().replaceAll("_+$", "");
    }

    private static ClassNode readClass(File jar, String internalName) throws IOException {
        try (ZipFile zip = new ZipFile(jar)) {
            return ReleaseMappings.parseClass(MinecraftDownloads.readEntry(zip, internalName + ".class"));
        }
    }

    private static MethodNode requireClinit(ClassNode node, String version) {
        return node.methods.stream()
                .filter(m -> "<clinit>".equals(m.name))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing <clinit> in " + node.name + " for " + version));
    }

    private static int nextReal(AbstractInsnNode[] insns, int start) {
        return findReal(insns, start, 1);
    }

    private static int prevReal(AbstractInsnNode[] insns, int start) {
        return findReal(insns, start, -1);
    }

    private static int findReal(AbstractInsnNode[] insns, int start, int step) {
        for (int i = start; i >= 0 && i < insns.length; i += step) {
            if (insns[i].getOpcode() >= 0) {
                return i;
            }
        }
        return -1;
    }

    private record StructureSchema(String summaryKey, String dataPackPath) {}

    private record ReleaseContents(Set<String> rawIds, Map<String, JsonObject> configuredFeatures, Map<String, Set<String>> rawFeatureBiomes) {}

    private record ModernDecorationRelease(
            String version,
            String revision,
            String archiveSha1,
            int biomeCount,
            int configuredCount,
            int rawPlacedCount,
            String rawDigest
    ) {}

    private static final class FeatureEvaluator {

        private final ReleaseContents baseline;
        private final Set<String> baselineBlocks;
        private final Map<String, String> baselineBlockRenames;
        private final Map<String, Set<String>> blocksByVersion;
        private final Map<String, Integer> gateIndices;
        private final Map<String, String> blockMinVersions = new HashMap<>();
        private final Map<String, Integer> featureIndices = new HashMap<>();
        private final Set<String> evaluating = new HashSet<>();

        private FeatureEvaluator(
                ReleaseContents baseline,
                Set<String> baselineBlocks,
                Map<String, String> baselineBlockRenames,
                Map<String, Set<String>> blocksByVersion,
                Map<String, Integer> gateIndices
        ) {
            this.baseline = baseline;
            this.baselineBlocks = baselineBlocks;
            this.baselineBlockRenames = baselineBlockRenames;
            this.blocksByVersion = blocksByVersion;
            this.gateIndices = gateIndices;
        }

        private int featureIndex(String rawId) {
            Integer cached = this.featureIndices.get(rawId);
            if (cached != null) {
                return cached;
            }
            if (!this.evaluating.add(rawId)) {
                return 0;
            }
            JsonObject feature = this.baseline.configuredFeatures().get(rawId);
            int idx = feature == null ? GATE_VERSIONS.size() - 1 : jsonIndex(feature);
            this.evaluating.remove(rawId);
            this.featureIndices.put(rawId, idx);
            return idx;
        }

        private int jsonIndex(JsonElement el) {
            if (el == null || el.isJsonNull()) {
                return 0;
            }
            if (el.isJsonPrimitive() && el.getAsJsonPrimitive().isString()) {
                String raw = el.getAsString();
                if (raw.startsWith("minecraft:")) {
                    String block = MinecraftNaming.stripMinecraft(raw);
                    if (this.baselineBlocks.contains(block)) {
                        return blockIndex(block);
                    }
                }
                return 0;
            }
            if (el.isJsonArray()) {
                return minIndex(el.getAsJsonArray(), this::jsonIndex);
            }
            return el.isJsonObject() ? objectIndex(el.getAsJsonObject()) : 0;
        }

        private int objectIndex(JsonObject obj) {
            if (obj.has("features") && obj.get("features").isJsonArray()) {
                int min = minIndex(obj.getAsJsonArray("features"),
                        e -> featureOrJsonIndex(e.isJsonObject() && e.getAsJsonObject().has("feature") ? e.getAsJsonObject().get("feature") : e));
                return obj.has("default") && !obj.getAsJsonArray("features").isEmpty() ? Math.min(min, featureOrJsonIndex(obj.get("default"))) : min;
            }
            if (obj.has("entries") && obj.get("entries").isJsonArray()) {
                return minIndex(obj.getAsJsonArray("entries"),
                        e -> jsonIndex(e.isJsonObject() && e.getAsJsonObject().has("data") ? e.getAsJsonObject().get("data") : e));
            }
            int result = 0;
            for (Map.Entry<String, JsonElement> e : obj.entrySet()) {
                String key = e.getKey();
                if (IGNORED_DECORATION_KEYS.contains(key)) {
                    continue;
                }
                JsonElement val = e.getValue();
                if ("type".equals(key) && val.isJsonPrimitive() && val.getAsJsonPrimitive().isString()) {
                    String minVer = FEATURE_TYPE_MIN_VERSIONS.get(MinecraftNaming.stripMinecraft(val.getAsString()));
                    if (minVer != null) {
                        result = Math.max(result, this.gateIndices.get(minVer));
                    }
                } else if ("feature".equals(key) || ("default".equals(key) && val.isJsonPrimitive() && val.getAsJsonPrimitive().isString())) {
                    result = Math.max(result, featureOrJsonIndex(val));
                } else {
                    result = Math.max(result, jsonIndex(val));
                }
            }
            return result;
        }

        private int minIndex(JsonArray arr, ToIntFunction<JsonElement> fn) {
            if (arr.isEmpty()) {
                return 0;
            }
            int min = GATE_VERSIONS.size() - 1;
            for (JsonElement child : arr) {
                min = Math.min(min, fn.applyAsInt(child));
            }
            return min;
        }

        private int featureOrJsonIndex(JsonElement el) {
            return el.isJsonPrimitive() && el.getAsJsonPrimitive().isString()
                    ? featureIndex(MinecraftNaming.stripMinecraft(el.getAsString()))
                    : jsonIndex(el);
        }

        private int blockIndex(String rawBlock) {
            String minVer = this.blockMinVersions.get(rawBlock);
            if (minVer == null) {
                minVer = BLOCK_MIN_VERSIONS.get(rawBlock);
            }
            if (minVer == null) {
                String target = this.baselineBlockRenames.getOrDefault(rawBlock, rawBlock);
                minVer = GATE_VERSIONS.get(GATE_VERSIONS.size() - 1);
                for (String gateVer : GATE_VERSIONS) {
                    if (this.blocksByVersion.getOrDefault(gateVer, Set.of()).contains(target)) {
                        minVer = gateVer;
                        break;
                    }
                }
            }
            this.blockMinVersions.put(rawBlock, minVer);
            return this.gateIndices.get(minVer);
        }

    }

}
