package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.LegacyReleaseArtifacts;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;

import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class LootCatalogs {

    private static final Set<String> CHESTS_ADDED_IN_1_9 = Set.of("chests/end_city_treasure", "chests/igloo_chest");
    private static final List<String> LOOT_PREFIXES = List.of("assets/minecraft/loot_tables/", "data/minecraft/loot_tables/", "data/minecraft/loot_table/");
    private static final Map<String, List<String>> ENTITY_BRIDGES = Map.of(
            "pig_zombie", List.of("zombie_pigman"), "lava_slime", List.of("magma_cube"),
            "mushroom_cow", List.of("mooshroom"), "snow_man", List.of("snow_golem", "snowman"),
            "villager_golem", List.of("iron_golem"), "ozelot", List.of("ocelot"), "entity_horse", List.of("horse")
    );
    private static final List<String[]> EARLY_CHESTS = List.of(
            new String[]{"mineshaft", "StructureMineshaftPieces$Corridor", "abandoned_mineshaft"},
            new String[]{"stronghold", "StructureStrongholdPieces$ChestCorridor", "stronghold_corridor"},
            new String[]{"stronghold", "StructureStrongholdPieces$RoomCrossing", "stronghold_crossing"},
            new String[]{"stronghold", "StructureStrongholdPieces$Library", "stronghold_library"},
            new String[]{"village_plains", "StructureVillagePieces$House2", "village_blacksmith"},
            new String[]{"fortress", "StructureNetherBridgePieces$Corridor", "nether_bridge"},
            new String[]{"desert_pyramid", "ComponentScatteredFeaturePieces$DesertPyramid", "desert_pyramid"},
            new String[]{"jungle_pyramid", "ComponentScatteredFeaturePieces$JunglePyramid", "jungle_temple"},
            new String[]{"jungle_pyramid", "ComponentScatteredFeaturePieces$JunglePyramid", "jungle_temple_dispenser"}
    );

    private final Map<String, Map<String, String>> mappingsByVersion;

    private LootCatalogs(Map<String, Map<String, String>> mappingsByVersion) {
        this.mappingsByVersion = mappingsByVersion;
    }

    public String resolve(String id, String version) {
        return this.mappingsByVersion.getOrDefault(version, Map.of()).get(id);
    }

    public String resolveLegacySynthetic(String id) {
        return this.mappingsByVersion.values().stream().map(m -> m.get(id)).filter(t -> t != null).findFirst().orElse(null);
    }

    public static List<VersionSnapshot> applySyntheticLoots(File cache, Map<String, String> versionUrls, List<VersionSnapshot> snapshots) throws IOException {
        Map<String, Set<String>> earlyChests = readEarlyChests(cache, versionUrls, snapshots);
        int firstLootDv = -1;
        Set<String> refLoots = Set.of();
        Set<String> refChests = new TreeSet<>();
        Set<String> refFishing = new TreeSet<>();
        boolean has191 = snapshots.stream().anyMatch(s -> s.version().equals("1.9.1"));
        for (VersionSnapshot snap : snapshots) {
            Set<String> loots = snap.catalogs().features().getOrDefault("loots", Set.of());
            if (!loots.isEmpty()) {
                if (firstLootDv < 0) {
                    firstLootDv = snap.dataVersion();
                }
                if (has191 && !snap.version().equals("1.9.1")) {
                    continue;
                }
                refLoots = Set.copyOf(loots);
                loots.stream().filter(l -> l.startsWith("chests/")).forEach(refChests::add);
                loots.stream().filter(l -> l.startsWith("gameplay/fishing")).forEach(refFishing::add);
                break;
            }
        }
        Set<String> legacyChests = new TreeSet<>(refChests);
        legacyChests.removeAll(CHESTS_ADDED_IN_1_9);

        List<VersionSnapshot> out = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            Map<String, Set<String>> features = snap.catalogs().features();
            Set<String> loots = new TreeSet<>(features.getOrDefault("loots", Set.of()));
            if (snap.dataVersion() < firstLootDv) {
                for (String entity : features.getOrDefault("entities", Set.of())) {
                    loots.add(canonicalEntityLoot(entity, refLoots));
                }
                if (!LegacyCatalogs.preRegistry(snap.version())) {
                    loots.addAll(legacyChests);
                    loots.addAll(refFishing);
                } else {
                    loots.addAll(earlyChests.getOrDefault(snap.version(), Set.of()));
                }
            }
            if (snap.dataVersion() < MinecraftDownloads.MCMETA_1_14_DATA_VERSION) {
                features.getOrDefault("blocks", Set.of()).forEach(b -> loots.add("blocks/" + b));
            }
            if (loots.equals(features.getOrDefault("loots", Set.of()))) {
                out.add(snap);
            } else {
                Map<String, Set<String>> updated = new LinkedHashMap<>(features);
                updated.put("loots", loots);
                VersionCatalogs c = snap.catalogs();
                out.add(new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(),
                        new VersionCatalogs(updated, c.data(), c.resources(), c.tags(), c.legacyMetadata(), c.resourceLocPrefixes())));
            }
        }
        return out;
    }

    public static LootCatalogs deriveAliases(
            File cache,
            Map<String, String> versionUrls,
            List<VersionSnapshot> snapshots,
            String currentVersion,
            Set<String> currentLoots,
            Map<String, Map<String, Map<String, String>>> dfuRenames,
            Map<String, Map<String, Map<Integer, String>>> dfuMetaFlattening
    ) throws IOException {
        List<VersionSnapshot> sorted = new ArrayList<>(snapshots);
        sorted.sort(Comparator.comparing(s -> MinecraftNaming.versionSortKey(s.version())));
        List<Set<String>> lootIds = sorted.stream().map(s -> (Set<String>) new TreeSet<>(s.catalogs().features().get("loots"))).toList();
        int currentIdx = -1;
        for (int i = 0; i < sorted.size(); i++) {
            if (sorted.get(i).version().equals(currentVersion)) {
                currentIdx = i;
                break;
            }
        }
        Map<Integer, Map<String, String>> transitions = new TreeMap<>();
        Map<String, Map<String, String>> sigCache = new HashMap<>();
        for (int i = 0; i < sorted.size() - 1; i++) {
            VersionSnapshot src = sorted.get(i);
            VersionSnapshot dst = sorted.get(i + 1);
            Set<String> removed = new TreeSet<>(lootIds.get(i));
            removed.removeAll(lootIds.get(i + 1));
            Set<String> added = new TreeSet<>(lootIds.get(i + 1));
            added.removeAll(lootIds.get(i));
            if (removed.isEmpty() || added.isEmpty()) {
                continue;
            }
            Map<String, String> srcSigs = signatures(cache, versionUrls, src, dfuRenames, dfuMetaFlattening, sigCache);
            Map<String, String> dstSigs = signatures(cache, versionUrls, dst, dfuRenames, dfuMetaFlattening, sigCache);
            Map<String, List<String>> addedBySig = new TreeMap<>();
            added.forEach(n -> {
                String s = dstSigs.get(n);
                if (s != null && !"{}".equals(s)) {
                    addedBySig.computeIfAbsent(s, k -> new ArrayList<>()).add(n);
                }
            });
            Map<String, String> candidates = new TreeMap<>();
            for (String oldId : removed) {
                String direct = directRename(oldId, src.version(), dfuRenames);
                if (direct != null && added.contains(direct)) {
                    candidates.put(oldId, direct);
                    continue;
                }
                String sig = srcSigs.get(oldId);
                List<String> matches = sig != null && !"{}".equals(sig) ? addedBySig.getOrDefault(sig, List.of()) : List.of();
                if (matches.size() == 1) {
                    candidates.put(oldId, matches.get(0));
                } else if (matches.isEmpty()) {
                    String merged = entityMergeTarget(oldId, src, dst, lootIds.get(i), lootIds.get(i + 1), srcSigs, dstSigs);
                    if (merged != null) {
                        candidates.put(oldId, merged);
                    }
                }
            }
            Map<String, List<String>> rev = new TreeMap<>();
            candidates.forEach((k, v) -> rev.computeIfAbsent(v, x -> new ArrayList<>()).add(k));
            Map<String, String> accepted = new TreeMap<>();
            rev.forEach((target, olds) -> {
                if (olds.size() == 1) {
                    accepted.put(olds.get(0), target);
                }
            });
            if (!accepted.isEmpty()) {
                transitions.put(i, accepted);
            }
        }
        Map<String, Map<String, String>> mappings = new TreeMap<>();
        for (int i = 0; i < sorted.size(); i++) {
            Map<String, String> resolved = new TreeMap<>();
            for (String id : lootIds.get(i)) {
                String target = walkChain(lootIds, transitions, i, currentIdx, id);
                if (target != null && currentLoots.contains(target)) {
                    resolved.put(id, target);
                }
            }
            mappings.put(sorted.get(i).version(), Collections.unmodifiableMap(resolved));
        }
        return new LootCatalogs(Collections.unmodifiableMap(mappings));
    }

    private static Map<String, Set<String>> readEarlyChests(File cache, Map<String, String> urls, List<VersionSnapshot> releases) throws IOException {
        Map<String, Set<String>> byVer = new TreeMap<>();
        for (VersionSnapshot rel : releases) {
            if (!LegacyCatalogs.preRegistry(rel.version())) {
                continue;
            }
            ReleaseMappings m = LegacyReleaseArtifacts.load(cache, urls, rel.version()).mappings();
            String weighted = m.internalName("net.minecraft.util.WeightedRandomChestContent");
            String tileChest = m.internalName("net.minecraft.tileentity.TileEntityChest");
            Set<String> structures = rel.catalogs().features().getOrDefault("structures", Set.of());
            Set<String> loots = new TreeSet<>();
            for (String[] chest : EARLY_CHESTS) {
                if (structures.contains(chest[0]) && weighted != null
                        && usesCall(readClass(m, "net.minecraft.world.gen.structure." + chest[1]),
                                "Ljava/util/Random;" + (chest[2].endsWith("_dispenser") ? "IIII" : "III") + "[L" + weighted + ";I)")) {
                    loots.add("chests/" + chest[2]);
                }
            }
            if (usesCheckcast(readClass(m, "net.minecraft.world.gen.feature.WorldGenDungeons"), tileChest)) {
                loots.add("chests/simple_dungeon");
            }
            ClassNode bonus = readClass(m, "net.minecraft.world.gen.feature.WorldGeneratorBonusChest");
            if (usesCheckcast(bonus, tileChest) && weighted != null && usesCall(bonus, "Ljava/util/Random;[L" + weighted + ";")) {
                loots.add("chests/spawn_bonus_chest");
            }
            byVer.put(rel.version(), loots);
        }
        return byVer;
    }

    private static ClassNode readClass(ReleaseMappings m, String name) throws IOException {
        return m.classEntryName(name) == null ? null : ReleaseMappings.parseClass(m.readClassBytes(name));
    }

    private static boolean usesCall(ClassNode node, String descPart) {
        return node != null && node.methods.stream().flatMap(m -> List.of(m.instructions.toArray()).stream())
                .anyMatch(i -> i instanceof MethodInsnNode c && c.desc.contains(descPart));
    }

    private static boolean usesCheckcast(ClassNode node, String type) {
        return node != null && type != null && node.methods.stream().flatMap(m -> List.of(m.instructions.toArray()).stream())
                .anyMatch(i -> i instanceof TypeInsnNode t && t.getOpcode() == Opcodes.CHECKCAST && t.desc.equals(type));
    }

    private static String canonicalEntityLoot(String legacyEntityId, Set<String> refLoots) {
        String norm = MinecraftNaming.toSnakeId(legacyEntityId.trim().replaceAll("[^A-Za-z0-9_]+", "_"));
        if (refLoots.contains("entities/" + norm)) {
            return "entities/" + norm;
        }
        return ENTITY_BRIDGES.getOrDefault(norm, List.of()).stream()
                .map(b -> "entities/" + b).filter(refLoots::contains).findFirst().orElse("entities/" + norm);
    }

    private static String walkChain(List<Set<String>> lootIds, Map<Integer, Map<String, String>> transitions, int from, int cur, String id) {
        String current = id;
        int step = from < cur ? 1 : -1;
        for (int idx = from; idx != cur; idx += step) {
            String needle = current;
            String next = step > 0
                    ? transitions.getOrDefault(idx, Map.of()).get(current)
                    : transitions.getOrDefault(idx - 1, Map.of()).entrySet().stream()
                            .filter(e -> needle.equals(e.getValue())).map(Map.Entry::getKey).findFirst().orElse(null);
            if (next != null) {
                current = next;
            } else if (!lootIds.get(idx + step).contains(current)) {
                return null;
            }
        }
        return current;
    }

    private static String entityMergeTarget(
            String oldId,
            VersionSnapshot src,
            VersionSnapshot dst,
            Set<String> srcLoots,
            Set<String> dstLoots,
            Map<String, String> srcSigs,
            Map<String, String> dstSigs
    ) {
        if (!oldId.startsWith("entities/") || oldId.indexOf('/', 9) >= 0) {
            return null;
        }
        String oldEnt = oldId.substring(9);
        Set<String> srcEnts = src.catalogs().features().getOrDefault("entities", Set.of());
        Set<String> dstEnts = dst.catalogs().features().getOrDefault("entities", Set.of());
        String oldSig = srcSigs.get(oldId);
        if (!srcEnts.contains(oldEnt) || dstEnts.contains(oldEnt) || oldSig == null) {
            return null;
        }
        Set<String> cands = new TreeSet<>();
        for (int u = oldEnt.lastIndexOf('_'); u > 0; u = oldEnt.lastIndexOf('_', u - 1)) {
            String base = oldEnt.substring(0, u);
            String baseLoot = "entities/" + base;
            if (srcEnts.contains(base) && dstEnts.contains(base) && srcLoots.contains(baseLoot) && dstLoots.contains(baseLoot)
                    && oldSig.equals(srcSigs.get(baseLoot)) && oldSig.equals(dstSigs.get(baseLoot))) {
                cands.add(baseLoot);
            }
        }
        return cands.size() == 1 ? cands.iterator().next() : null;
    }

    private static String directRename(String id, String version, Map<String, Map<String, Map<String, String>>> dfuRenames) {
        Map<String, Map<String, String>> renames = dfuRenames.get(version);
        if (renames == null) {
            return null;
        }
        if (id.startsWith("blocks/")) {
            String suffix = id.substring(7);
            String r = renames.getOrDefault("BLOCK_NAME", Map.of()).get(suffix);
            return r == null || r.equals(suffix) ? null : "blocks/" + r;
        }
        if (id.startsWith("entities/")) {
            String suffix = id.substring(9);
            int slash = suffix.indexOf('/');
            String entity = slash < 0 ? suffix : suffix.substring(0, slash);
            String r = renames.getOrDefault("ENTITY_NAME", Map.of()).get(entity);
            return r == null || r.equals(entity) ? null : "entities/" + r + (slash < 0 ? "" : suffix.substring(slash));
        }
        return null;
    }

    private static Map<String, String> signatures(
            File cache,
            Map<String, String> versionUrls,
            VersionSnapshot snap,
            Map<String, Map<String, Map<String, String>>> dfuRenames,
            Map<String, Map<String, Map<Integer, String>>> dfuMeta,
            Map<String, Map<String, String>> sigCache
    ) throws IOException {
        Map<String, String> cached = sigCache.get(snap.version());
        if (cached != null) {
            return cached;
        }
        File jar = MinecraftDownloads.legacyClientJar(cache, snap.version(), MinecraftDownloads.versionMeta(cache, snap.version(), versionUrls));
        Map<String, String> itemRenames = dfuRenames.getOrDefault(snap.version(), Map.of()).getOrDefault("ITEM_NAME", Map.of());
        Map<String, Map<Integer, String>> metaFlat = dfuMeta.getOrDefault(snap.version(), Map.of());
        Map<String, String> sigs = new TreeMap<>();
        try (ZipFile zip = new ZipFile(jar)) {
            String prefix = null;
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                if (e.isDirectory() || !e.getName().endsWith(".json")) {
                    continue;
                }
                if (prefix == null) {
                    prefix = LOOT_PREFIXES.stream().filter(e.getName()::startsWith).findFirst().orElse(null);
                }
                if (prefix != null && e.getName().startsWith(prefix)) {
                    String id = e.getName().substring(prefix.length(), e.getName().length() - 5);
                    try (var reader = new InputStreamReader(zip.getInputStream(e), StandardCharsets.UTF_8)) {
                        sigs.put(id, canonical(normalizeJson(JsonParser.parseReader(reader), true, itemRenames, metaFlat)));
                    }
                }
            }
        }
        sigCache.put(snap.version(), sigs);
        return sigs;
    }

    private static JsonElement normalizeJson(JsonElement el, boolean top, Map<String, String> itemRenames, Map<String, Map<Integer, String>> metaFlat) {
        if (el.isJsonObject()) {
            JsonObject flattened = flattenLegacyItem(el.getAsJsonObject(), metaFlat);
            JsonObject obj = flattened != null ? flattened : el.getAsJsonObject();
            Map<String, JsonElement> out = new TreeMap<>();
            for (var e : obj.entrySet()) {
                String k = e.getKey();
                JsonElement v = e.getValue();
                if ((top && ("type".equals(k) || "random_sequence".equals(k))) || ("weight".equals(k) && isNum(v, 1))
                        || ("bonus_rolls".equals(k) && isNum(v, 0))
                        || ("type".equals(k) && v.isJsonPrimitive() && v.getAsJsonPrimitive().isString()
                        && "uniform".equals(MinecraftNaming.stripMinecraft(v.getAsString())))) {
                    continue;
                }
                if (("function".equals(k) || "condition".equals(k) || "type".equals(k)) && v.isJsonPrimitive() && v.getAsJsonPrimitive().isString()) {
                    out.put(k, new JsonPrimitive(MinecraftNaming.stripMinecraft(v.getAsString())));
                } else if ("name".equals(k) && v.isJsonPrimitive() && v.getAsJsonPrimitive().isString()) {
                    String name = MinecraftNaming.stripMinecraft(v.getAsString());
                    out.put(k, new JsonPrimitive(itemRenames.getOrDefault(name, name)));
                } else if ("properties".equals(k) && v.isJsonObject() && v.getAsJsonObject().keySet().equals(Set.of("on_fire"))) {
                    JsonObject flags = new JsonObject();
                    flags.add("is_on_fire", normalizeJson(v.getAsJsonObject().get("on_fire"), false, itemRenames, metaFlat));
                    JsonObject pred = new JsonObject();
                    pred.add("flags", flags);
                    out.put("predicate", pred);
                } else {
                    out.put(k, normalizeJson(v, false, itemRenames, metaFlat));
                }
            }
            JsonObject res = new JsonObject();
            out.forEach(res::add);
            return res;
        }
        if (el.isJsonArray()) {
            JsonArray arr = new JsonArray();
            el.getAsJsonArray().forEach(c -> arr.add(normalizeJson(c, false, itemRenames, metaFlat)));
            return arr;
        }
        if (el.isJsonPrimitive()) {
            JsonPrimitive p = el.getAsJsonPrimitive();
            return p.isString() ? new JsonPrimitive(MinecraftNaming.stripMinecraft(p.getAsString()))
                    : (p.isNumber() ? new JsonPrimitive(new BigDecimal(p.getAsString()).stripTrailingZeros()) : p);
        }
        return JsonNull.INSTANCE;
    }

    private static JsonObject flattenLegacyItem(JsonObject obj, Map<String, Map<Integer, String>> metaFlat) {
        JsonElement type = obj.get("type");
        JsonElement name = obj.get("name");
        JsonElement funcs = obj.get("functions");
        if (type == null || !type.isJsonPrimitive() || !"item".equals(MinecraftNaming.stripMinecraft(type.getAsString()))
                || name == null || !name.isJsonPrimitive() || funcs == null || !funcs.isJsonArray()) {
            return null;
        }
        JsonArray arr = funcs.getAsJsonArray();
        int idx = -1;
        for (int i = 0; i < arr.size(); i++) {
            JsonElement f = arr.get(i);
            if (f.isJsonObject() && f.getAsJsonObject().has("function")
                    && "set_data".equals(MinecraftNaming.stripMinecraft(f.getAsJsonObject().get("function").getAsString()))) {
                if (idx != -1) {
                    return null;
                }
                idx = i;
            }
        }
        JsonElement data = idx < 0 ? null : arr.get(idx).getAsJsonObject().get("data");
        if (data == null || !data.isJsonPrimitive() || !data.getAsJsonPrimitive().isNumber()) {
            return null;
        }
        int meta;
        try {
            BigDecimal bd = new BigDecimal(data.getAsString()).stripTrailingZeros();
            if (bd.scale() > 0) {
                return null;
            }
            meta = bd.intValueExact();
        } catch (ArithmeticException | NumberFormatException e) {
            return null;
        }
        String flattened = metaFlat.getOrDefault(MinecraftNaming.stripMinecraft(name.getAsString()), Map.of()).get(meta);
        if (flattened == null) {
            return null;
        }
        JsonObject copy = new JsonObject();
        obj.entrySet().forEach(e -> copy.add(e.getKey(), e.getValue()));
        copy.addProperty("name", "minecraft:" + flattened);
        JsonArray rem = new JsonArray();
        for (int i = 0; i < arr.size(); i++) {
            if (i != idx) {
                rem.add(arr.get(i));
            }
        }
        if (rem.isEmpty()) {
            copy.remove("functions");
        } else {
            copy.add("functions", rem);
        }
        return copy;
    }

    private static boolean isNum(JsonElement el, int expected) {
        try {
            return el != null && el.isJsonPrimitive() && el.getAsJsonPrimitive().isNumber()
                    && new BigDecimal(el.getAsString()).compareTo(BigDecimal.valueOf(expected)) == 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String canonical(JsonElement el) {
        if (el.isJsonObject()) {
            JsonObject obj = el.getAsJsonObject();
            return obj.keySet().stream().sorted().map(k -> new JsonPrimitive(k) + ":" + canonical(obj.get(k)))
                    .collect(Collectors.joining(",", "{", "}"));
        }
        if (el.isJsonArray()) {
            List<String> parts = new ArrayList<>();
            el.getAsJsonArray().forEach(e -> parts.add(canonical(e)));
            return "[" + String.join(",", parts) + "]";
        }
        if (el.isJsonPrimitive()) {
            JsonPrimitive p = el.getAsJsonPrimitive();
            return p.isString() ? p.toString() : (p.isNumber() ? new BigDecimal(p.getAsString()).stripTrailingZeros().toPlainString() : Boolean.toString(p.getAsBoolean()));
        }
        return "null";
    }

}
