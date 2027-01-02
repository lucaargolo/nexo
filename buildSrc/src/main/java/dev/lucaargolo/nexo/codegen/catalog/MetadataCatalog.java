package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.MetadataProbeResult;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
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
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public record MetadataCatalog(
        Map<String, Integer> blockIds,
        Map<String, Map<Integer, BlockState>> blockStates,
        Map<String, Map<Integer, String>> itemVariants,
        Set<String> damageItems,
        Map<String, Set<Integer>> sourceItemVariations
) {

    private static final String BLOCK_CLASS = "net/minecraft/init/Blocks";
    private static final String ITEM_CLASS = "net/minecraft/init/Items";
    private static final String BLOCKSTATES_PREFIX = "assets/minecraft/blockstates/";

    private static final List<String> ASSET_ID_PREFIXES = List.of(
            "assets/minecraft/blockstates/", "assets/minecraft/models/block/", "assets/minecraft/models/item/",
            "assets/minecraft/textures/blocks/", "assets/minecraft/textures/items/"
    );

    private static final Map<Integer, FlowerPotVariant> FLOWER_POTS = Map.ofEntries(
            Map.entry(0, new FlowerPotVariant("empty", "flower_pot")), Map.entry(1, new FlowerPotVariant("rose", "potted_poppy")),
            Map.entry(2, new FlowerPotVariant("dandelion", "potted_dandelion")), Map.entry(3, new FlowerPotVariant("oak_sapling", "potted_oak_sapling")),
            Map.entry(4, new FlowerPotVariant("spruce_sapling", "potted_spruce_sapling")), Map.entry(5, new FlowerPotVariant("birch_sapling", "potted_birch_sapling")),
            Map.entry(6, new FlowerPotVariant("jungle_sapling", "potted_jungle_sapling")), Map.entry(7, new FlowerPotVariant("mushroom_red", "potted_red_mushroom")),
            Map.entry(8, new FlowerPotVariant("mushroom_brown", "potted_brown_mushroom")), Map.entry(9, new FlowerPotVariant("cactus", "potted_cactus")),
            Map.entry(10, new FlowerPotVariant("dead_bush", "potted_dead_bush")), Map.entry(11, new FlowerPotVariant("fern", "potted_fern")),
            Map.entry(12, new FlowerPotVariant("acacia_sapling", "potted_acacia_sapling")), Map.entry(13, new FlowerPotVariant("dark_oak_sapling", "potted_dark_oak_sapling"))
    );

    private static final Map<String, String> TARGET_ALIASES = Map.ofEntries(
            Map.entry("short_grass", "tallgrass"), Map.entry("petrified_oak_slab", "wooden_slab"),
            Map.entry("water_cauldron", "cauldron"), Map.entry("smooth_stone", "stone_double_slab"),
            Map.entry("smooth_stone_slab", "stone_slab"), Map.entry("smooth_quartz", "quartz_double_slab"),
            Map.entry("quartz_pillar", "pillar quartz block"), Map.entry("damaged_anvil", "very damaged anvil"),
            Map.entry("mushroom_stem", "mushroom block skin stem"), Map.entry("redstone_wall_torch", "lit_redstone_torch_wall"),
            Map.entry("tropical_fish", "fish clownfish raw"), Map.entry("player_head", "skull player"),
            Map.entry("oak_slab", "oak wood slab"), Map.entry("spruce_slab", "spruce wood slab"),
            Map.entry("birch_slab", "birch wood slab"), Map.entry("jungle_slab", "jungle wood slab"),
            Map.entry("acacia_slab", "acacia wood slab"), Map.entry("dark_oak_slab", "dark oak wood slab"),
            Map.entry("glistering_melon_slice", "speckled_melon"), Map.entry("enchanted_golden_apple", "golden_apple"),
            Map.entry("melon_slice", "melon"), Map.entry("cooked_cod", "fish cod cooked"),
            Map.entry("music_disc_11", "record 11"), Map.entry("music_disc_13", "record 13"),
            Map.entry("music_disc_blocks", "record blocks"), Map.entry("music_disc_cat", "record cat"),
            Map.entry("music_disc_chirp", "record chirp"), Map.entry("music_disc_far", "record far"),
            Map.entry("music_disc_mall", "record mall"), Map.entry("music_disc_mellohi", "record mellohi"),
            Map.entry("music_disc_stal", "record stal"), Map.entry("music_disc_strad", "record strad"),
            Map.entry("music_disc_wait", "record wait"), Map.entry("music_disc_ward", "record ward")
    );

    private static final Map<String, List<String>> TOKEN_SYNONYMS = Map.ofEntries(
            Map.entry("terracotta", List.of("hardened clay", "stained hardened clay")),
            Map.entry("hardened", List.of("terracotta")), Map.entry("clay", List.of("terracotta")),
            Map.entry("dye", List.of("dye powder")), Map.entry("infested", List.of("monster egg")),
            Map.entry("chipped", List.of("slightly damaged")), Map.entry("cut", List.of("smooth")),
            Map.entry("smooth", List.of("cut")), Map.entry("tropical", List.of("clownfish")),
            Map.entry("pillar", List.of("column")), Map.entry("column", List.of("pillar")),
            Map.entry("log", List.of("wood")), Map.entry("wood", List.of("log")),
            Map.entry("zombified", List.of("zombie")), Map.entry("piglin", List.of("pigman"))
    );

    private static final Map<String, String> TARGET_BLOCKSTATE_FILES = Map.ofEntries(
            Map.entry("grass_block", "grass"), Map.entry("red_bed", "bed"),
            Map.entry("short_grass", "tall_grass"), Map.entry("tall_grass", "double_grass"),
            Map.entry("lilac", "syringa"), Map.entry("peony", "double_rose"), Map.entry("large_fern", "double_fern"),
            Map.entry("stone_bricks", "stonebrick"), Map.entry("chiseled_stone_bricks", "chiseled_stonebrick"),
            Map.entry("mossy_stone_bricks", "mossy_stonebrick"), Map.entry("cracked_stone_bricks", "cracked_stonebrick"),
            Map.entry("nether_bricks", "nether_brick"), Map.entry("terracotta", "hardened_clay"),
            Map.entry("powered_rail", "golden_rail"), Map.entry("quartz_pillar", "quartz_column"),
            Map.entry("redstone_wall_torch", "redstone_torch"), Map.entry("oak_door", "wooden_door"),
            Map.entry("oak_fence", "fence"), Map.entry("oak_fence_gate", "fence_gate"),
            Map.entry("oak_trapdoor", "trapdoor"), Map.entry("oak_button", "wooden_button"),
            Map.entry("oak_pressure_plate", "wooden_pressure_plate"), Map.entry("petrified_oak_slab", "wood_old_slab")
    );

    private static final Map<String, String> SOURCE_BLOCKSTATE_FILES = Map.of("double_plant", "double_grass");
    private static final Set<String> WALL_DIRS = Set.of("north", "east", "south", "west", "up");

    public static final MetadataCatalog EMPTY = new MetadataCatalog(Map.of(), Map.of(), Map.of(), Set.of(), Map.of());

    public MetadataCatalog {
        blockIds = Collections.unmodifiableMap(new TreeMap<>(blockIds));
        Map<String, Map<Integer, BlockState>> bs = new TreeMap<>();
        blockStates.forEach((k, v) -> bs.put(k, Collections.unmodifiableMap(new TreeMap<>(v))));
        blockStates = Collections.unmodifiableMap(bs);
        Map<String, Map<Integer, String>> iv = new TreeMap<>();
        itemVariants.forEach((k, v) -> iv.put(k, Collections.unmodifiableMap(new TreeMap<>(v))));
        itemVariants = Collections.unmodifiableMap(iv);
        damageItems = Collections.unmodifiableSet(new TreeSet<>(damageItems));
        Map<String, Set<Integer>> sv = new TreeMap<>();
        sourceItemVariations.forEach((k, v) -> sv.put(k, Collections.unmodifiableSet(new TreeSet<>(v))));
        sourceItemVariations = Collections.unmodifiableMap(sv);
    }

    public static MetadataCatalog source(Map<String, Integer> blockIds, Map<String, Set<Integer>> sourceItemVariations) {
        return new MetadataCatalog(blockIds, Map.of(), Map.of(), Set.of(), sourceItemVariations);
    }

    public static List<VersionSnapshot> applyMetadataCatalogs(
            List<VersionSnapshot> snapshots,
            MetadataProbeResult probeResult,
            Map<String, Map<String, String>> latestToCurrent,
            Map<String, Map<String, Map<String, String>>> dfuRenames,
            Map<String, Set<String>> currentFeatures,
            DataEntries currentData,
            File cache,
            Map<String, String> versionUrls
    ) throws IOException {
        Map<String, String> latestBlockToCur = latestToCurrent.getOrDefault("blocks", Map.of());
        Map<String, String> latestItemToCur = latestToCurrent.getOrDefault("items", Map.of());
        Set<String> curBlocks = currentFeatures.getOrDefault("blocks", Set.of());
        Set<String> curItems = currentFeatures.getOrDefault("items", Set.of());
        Set<String> curProps = currentData.properties();
        Map<String, String> propShapes = currentData.propertyShapes();

        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            if (!LegacyCatalogs.preFlattening(snap.dataVersion())) {
                result.add(snap);
                continue;
            }
            if (LegacyCatalogs.preRegistry(snap.version())) {
                result.add(earlyMetadata(snap, curBlocks, curItems));
                continue;
            }
            Map<String, Map<Integer, BlockState>> rawBlocks = probeResult.blockStates().getOrDefault(snap.version(), Map.of());
            Map<String, Map<Integer, String>> rawItems = probeResult.itemVariants().getOrDefault(snap.version(), Map.of());
            Map<String, Map<Integer, String>> itemFallbacks = probeResult.itemFallbacks().getOrDefault(snap.version(), Map.of());
            Map<String, Map<String, String>> verRenames = dfuRenames.getOrDefault(snap.version(), Map.of());
            Map<String, String> blockRenames = verRenames.getOrDefault("BLOCK_NAME", Map.of());
            Map<String, String> itemRenames = verRenames.getOrDefault("ITEM_NAME", Map.of());
            Validity validity = cache == null ? null : Validity.load(cache, versionUrls, snap.version(), snap.dataVersion(), blockRenames, itemRenames);
            MetadataCatalog source = snap.catalogs().legacyMetadata();

            Map<String, Map<Integer, BlockState>> resolvedBlocks = new TreeMap<>();
            Set<String> logicalBlocks = new TreeSet<>();
            for (String legacyBlock : source.blockIds().keySet()) {
                Map<Integer, BlockState> variants = rawBlocks.get(legacyBlock);
                if ((variants == null || variants.isEmpty()) && rawItems.containsKey(legacyBlock) && !rawItems.get(legacyBlock).isEmpty()) {
                    variants = new TreeMap<>();
                    Map<Integer, BlockState> targetMap = variants;
                    rawItems.get(legacyBlock).forEach((m, v) -> targetMap.put(m, new BlockState(v, Map.of())));
                }
                if (variants == null || variants.isEmpty()) {
                    throw new IllegalStateException("Missing legacy block metadata for '" + legacyBlock + "' in " + snap.version());
                }
                Map<Integer, BlockState> resolved = new TreeMap<>();
                for (Map.Entry<Integer, BlockState> v : variants.entrySet()) {
                    int meta = v.getKey();
                    BlockState rawState = v.getValue();
                    if ("flower_pot".equals(legacyBlock)) {
                        FlowerPotVariant fp = FLOWER_POTS.get(meta);
                        if (fp != null && (validity == null || validity.supportsFlowerPot(fp))) {
                            resolved.put(meta, new BlockState(fp.target(), Map.of()));
                            logicalBlocks.add(fp.target());
                        }
                        continue;
                    }
                    if (validity != null && !validity.supportsBlockVariant(rawState.blockId(), meta, legacyBlock, rawState.properties())) {
                        continue;
                    }
                    String target = resolveCurrentId(rawState.blockId(), blockRenames, latestBlockToCur, curBlocks);
                    if (target == null) {
                        throw new IllegalStateException("Unresolved legacy block target '" + rawState.blockId() + "' for '" + legacyBlock + ":" + meta + "'");
                    }
                    resolved.put(meta, new BlockState(target, normalizeProperties(target, rawState.properties(), curProps, propShapes, legacyBlock, meta, snap.version())));
                    logicalBlocks.add(target);
                }
                if (!resolved.isEmpty()) {
                    resolvedBlocks.put(legacyBlock, resolved);
                }
            }

            Map<String, Map<Integer, String>> resolvedItems = new TreeMap<>();
            Set<String> logicalItems = new TreeSet<>();
            for (String legacyItem : snap.catalogs().features().getOrDefault("items", Set.of())) {
                Map<Integer, String> variants = rawItems.get(legacyItem);
                if (variants == null || variants.isEmpty()) {
                    throw new IllegalStateException("Missing legacy item metadata for '" + legacyItem + "' in " + snap.version());
                }
                Map<Integer, String> resolved = new TreeMap<>();
                Map<Integer, String> fallbacks = itemFallbacks.getOrDefault(legacyItem, Map.of());
                for (Map.Entry<Integer, String> v : variants.entrySet()) {
                    int meta = v.getKey();
                    String rawTarget = v.getValue();
                    String target = resolveCurrentId(rawTarget, itemRenames, latestItemToCur, curItems);
                    String fb = fallbacks.get(meta);
                    String fbTarget = fb == null ? null : resolveCurrentId(fb, itemRenames, latestItemToCur, curItems);
                    if (validity != null && !validity.supportsItemVariant(rawTarget, meta, legacyItem)) {
                        if (fbTarget != null && validity.supportsItemVariant(fb, meta, legacyItem)) {
                            target = fbTarget;
                        } else {
                            continue;
                        }
                    }
                    if (target == null) {
                        target = fbTarget;
                    }
                    if (target == null) {
                        throw new IllegalStateException("Unresolved legacy item target '" + rawTarget + "' for '" + legacyItem + ":" + meta + "'");
                    }
                    resolved.put(meta, target);
                    logicalItems.add(target);
                }
                if (!resolved.isEmpty()) {
                    resolvedItems.put(legacyItem, resolved);
                }
            }

            MetadataCatalog metadata = new MetadataCatalog(
                    source.blockIds(), resolvedBlocks, resolvedItems, probeResult.damageItems().getOrDefault(snap.version(), Set.of()), Map.of()
            );
            Map<String, Set<String>> features = new LinkedHashMap<>(snap.catalogs().features());
            features.put("blocks", logicalBlocks);
            features.put("items", logicalItems);
            VersionCatalogs c = snap.catalogs();
            result.add(new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(),
                    new VersionCatalogs(features, c.data(), c.resources(), c.tags(), metadata, c.resourceLocPrefixes())));
        }
        return result;
    }

    private static VersionSnapshot earlyMetadata(VersionSnapshot snap, Set<String> curBlocks, Set<String> curItems) {
        VersionCatalogs c = snap.catalogs();
        MetadataCatalog src = c.legacyMetadata();
        Map<String, Map<Integer, BlockState>> blocks = new TreeMap<>();
        src.blockStates().forEach((id, vars) -> {
            Map<Integer, BlockState> kept = new TreeMap<>();
            vars.forEach((m, st) -> {
                if (curBlocks.contains(st.blockId())) {
                    kept.put(m, st);
                }
            });
            if (!kept.isEmpty()) {
                blocks.put(id, kept);
            }
        });
        Map<String, Map<Integer, String>> items = new TreeMap<>();
        src.itemVariants().forEach((id, vars) -> {
            Map<Integer, String> kept = new TreeMap<>();
            vars.forEach((m, t) -> {
                if (curItems.contains(t)) {
                    kept.put(m, t);
                }
            });
            if (!kept.isEmpty()) {
                items.put(id, kept);
            }
        });
        Set<String> logicalBlocks = new TreeSet<>();
        c.features().getOrDefault("blocks", Set.of()).forEach(id -> {
            String target = curBlocks.contains(id) ? id : (blocks.containsKey(id) && blocks.get(id).containsKey(0) ? blocks.get(id).get(0).blockId() : null);
            if (target != null && curBlocks.contains(target)) {
                logicalBlocks.add(target);
                blocks.putIfAbsent(id, Map.of(0, new BlockState(target, Map.of())));
            }
        });
        Set<String> logicalItems = new TreeSet<>();
        c.features().getOrDefault("items", Set.of()).forEach(id -> {
            String target = curItems.contains(id) ? id : (items.containsKey(id) ? items.get(id).get(0) : null);
            if (target != null && curItems.contains(target)) {
                logicalItems.add(target);
                items.putIfAbsent(id, Map.of(0, target));
            }
        });
        if (blocks.containsKey("red_bed")) {
            blocks.putIfAbsent("bed", blocks.get("red_bed"));
        }
        if (items.containsKey("red_bed")) {
            items.putIfAbsent("bed", items.get("red_bed"));
        }
        Set<String> damage = new TreeSet<>(src.damageItems());
        damage.retainAll(curItems);
        Map<String, Set<String>> features = new LinkedHashMap<>(c.features());
        features.put("blocks", logicalBlocks);
        features.put("items", logicalItems);
        return new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(), new VersionCatalogs(
                features, c.data(), c.resources(), c.tags(), new MetadataCatalog(src.blockIds(), blocks, items, damage, Map.of()), c.resourceLocPrefixes()
        ));
    }

    private static String resolveCurrentId(String target, Map<String, String> renames, Map<String, String> latestToCur, Set<String> curIds) {
        String mapped = latestToCur.get(target);
        if (mapped != null) {
            return mapped;
        }
        if (curIds.contains(target)) {
            return target;
        }
        String renamed = renames.get(target);
        if (renamed == null) {
            return null;
        }
        mapped = latestToCur.get(renamed);
        return mapped != null ? mapped : (curIds.contains(renamed) ? renamed : null);
    }

    private static Map<String, String> normalizeProperties(
            String targetBlock,
            Map<String, String> rawProps,
            Set<String> curProps,
            Map<String, String> propShapes,
            String legacyBlock,
            int meta,
            String version
    ) {
        Map<String, String> normalized = new TreeMap<>();
        boolean leaves = rawProps.containsKey("check_decay") || rawProps.containsKey("decayable");
        for (Map.Entry<String, String> e : rawProps.entrySet()) {
            String name = e.getKey();
            String val = e.getValue();
            if (leaves && "check_decay".equals(name)) {
                continue;
            }
            if (leaves && "decayable".equals(name)) {
                name = "persistent";
                val = "true".equals(val) ? "false" : "true";
            }
            String propId = targetBlock + "/" + name;
            if (!curProps.contains(propId)) {
                throw new IllegalStateException("Unknown property '" + propId + "' from '" + legacyBlock + ":" + meta + "' in " + version);
            }
            String shape = propShapes.get(propId);
            if (shape != null && !shape.isEmpty() && !Arrays.asList(shape.split(",")).contains(val)) {
                throw new IllegalStateException("Invalid value '" + val + "' for '" + propId + "' in " + version);
            }
            normalized.put(name, val);
        }
        return normalized;
    }

    public record BlockState(String blockId, Map<String, String> properties) {

        public BlockState {
            properties = Collections.unmodifiableMap(new TreeMap<>(properties));
        }

    }

    private record FlowerPotVariant(String contents, String target) {}

    private static final class BlockstateEvidence {

        private final Map<String, Set<String>> propertyValues = new TreeMap<>();
        private final List<Map<String, String>> variants = new ArrayList<>();
        private final List<Map<String, Set<String>>> multipartConditions = new ArrayList<>();

        private void finish() {
            this.variants.forEach(v -> v.forEach((k, val) -> this.propertyValues.computeIfAbsent(k, x -> new TreeSet<>()).add(val)));
            this.multipartConditions.forEach(c -> c.forEach((k, vals) -> this.propertyValues.computeIfAbsent(k, x -> new TreeSet<>()).addAll(vals)));
            this.propertyValues.values().stream()
                    .filter(vals -> !vals.isEmpty() && vals.stream().allMatch(v -> "true".equals(v) || "false".equals(v)))
                    .forEach(vals -> vals.addAll(List.of("true", "false")));
        }

    }

    private static final class Validity {

        private final Set<String> artifactIds = new HashSet<>();
        private final Set<String> canonicalTokens = new HashSet<>();
        private final Set<String> normalizedTokenSets = new HashSet<>();
        private final Set<String> entityCanonicalTokens = new HashSet<>();
        private final Set<String> entityNormalizedTokenSets = new HashSet<>();
        private final Set<String> blockClassNames = new HashSet<>();
        private final Set<String> itemClassNames = new HashSet<>();
        private final Set<String> legacyAliases = new HashSet<>();
        private final Map<String, Set<String>> reverseBlockRenames = new HashMap<>();
        private final Map<String, BlockstateEvidence> blockstates = new TreeMap<>();

        private Validity() {}

        private boolean supportsBlockVariant(String targetId, int meta, String sourceId, Map<String, String> properties) {
            boolean idOk = matchesCandidate(targetId, this.artifactIds, this.canonicalTokens, this.normalizedTokenSets)
                    || this.legacyAliases.contains(targetId)
                    || (meta == 15 && "double_stone_slab".equals(sourceId) && "smooth_quartz".equals(targetId)
                    && this.blockClassNames.contains(sourceId) && this.artifactIds.contains("quartz_block_top"))
                    || (meta == 0 && sourcePresent(sourceId));
            return idOk && supportsBlockProperties(targetId, sourceId, properties);
        }

        private boolean supportsFlowerPot(FlowerPotVariant variant) {
            BlockstateEvidence ev = this.blockstates.get("flower_pot");
            if (ev != null) {
                Set<String> contents = ev.propertyValues.get("contents");
                return contents != null && contents.contains(variant.contents());
            }
            return this.blockClassNames.contains("flower_pot") || this.itemClassNames.contains("flower_pot") || this.artifactIds.contains("flower_pot");
        }

        private boolean supportsItemVariant(String targetId, int meta, String sourceId) {
            if (targetId.endsWith("_spawn_egg") && targetId.length() > "_spawn_egg".length()) {
                String mob = targetId.substring(0, targetId.length() - "_spawn_egg".length());
                if (matchesCandidate(mob, Set.of(), this.entityCanonicalTokens, this.entityNormalizedTokenSets)) {
                    return true;
                }
            }
            return matchesCandidate(targetId, this.artifactIds, this.canonicalTokens, this.normalizedTokenSets)
                    || (meta == 0 && (this.legacyAliases.contains(targetId) || sourcePresent(sourceId)));
        }

        private boolean sourcePresent(String sourceId) {
            return this.blockClassNames.contains(sourceId) || this.itemClassNames.contains(sourceId)
                    || matchesCandidate(sourceId, this.artifactIds, this.canonicalTokens, this.normalizedTokenSets);
        }

        private boolean supportsBlockProperties(String targetId, String sourceId, Map<String, String> properties) {
            if (properties == null || properties.isEmpty()) {
                return true;
            }
            BlockstateEvidence ev = findBlockstate(targetId, sourceId);
            if (ev == null || ev.propertyValues.isEmpty()) {
                return true;
            }
            Map<String, String> checked = new TreeMap<>();
            boolean slab = targetId.endsWith("_slab");
            boolean wall = targetId.endsWith("_wall");
            boolean hasDecayable = ev.propertyValues.containsKey("decayable");
            for (Map.Entry<String, String> e : properties.entrySet()) {
                String name = e.getKey();
                String val = e.getValue() == null ? "" : e.getValue().toLowerCase(Locale.ROOT);
                if (slab && "type".equals(name)) {
                    if ("double".equals(val)) {
                        continue;
                    }
                    name = "half";
                }
                if (wall && WALL_DIRS.contains(name)) {
                    val = "none".equals(val) ? "false" : ("low".equals(val) || "tall".equals(val) ? "true" : val);
                }
                if ("persistent".equals(name) && hasDecayable) {
                    name = "decayable";
                    val = "true".equals(val) ? "false" : "true";
                }
                Set<String> allowed = ev.propertyValues.get(name);
                if (allowed != null) {
                    if (!allowed.contains(val)) {
                        return false;
                    }
                    checked.put(name, val);
                }
            }
            if (checked.isEmpty() || ev.variants.isEmpty()) {
                return true;
            }
            return ev.variants.stream().anyMatch(v -> checked.entrySet().stream().allMatch(e -> e.getValue().equals(v.get(e.getKey()))));
        }

        private BlockstateEvidence findBlockstate(String targetId, String sourceId) {
            for (String candidate : List.of(
                    SOURCE_BLOCKSTATE_FILES.getOrDefault(sourceId, ""),
                    TARGET_BLOCKSTATE_FILES.getOrDefault(targetId, ""),
                    targetId,
                    TARGET_ALIASES.containsKey(targetId) && !TARGET_ALIASES.get(targetId).contains(" ") ? TARGET_ALIASES.get(targetId) : ""
            )) {
                if (!candidate.isEmpty() && this.blockstates.containsKey(candidate)) {
                    return this.blockstates.get(candidate);
                }
            }
            for (String renamedSrc : this.reverseBlockRenames.getOrDefault(targetId, Set.of())) {
                if (this.blockstates.containsKey(renamedSrc)) {
                    return this.blockstates.get(renamedSrc);
                }
            }
            return sourceId != null ? this.blockstates.get(sourceId) : null;
        }

        private void addId(String id) {
            this.artifactIds.add(id);
            addText(id, this.canonicalTokens, this.normalizedTokenSets);
        }

        private void indexBlockstate(String filename, BlockstateEvidence ev) {
            addText(filename, this.canonicalTokens, this.normalizedTokenSets);
            for (Map<String, String> v : ev.variants) {
                if (!v.isEmpty()) {
                    StringBuilder sb = new StringBuilder(filename);
                    new TreeMap<>(v).forEach((k, val) -> sb.append(' ').append(k).append('=').append(val));
                    addText(sb.toString(), this.canonicalTokens, this.normalizedTokenSets);
                }
            }
            for (Map<String, Set<String>> c : ev.multipartConditions) {
                if (!c.isEmpty()) {
                    StringBuilder sb = new StringBuilder(filename);
                    new TreeMap<>(c).forEach((k, vals) -> new TreeSet<>(vals).forEach(val -> sb.append(' ').append(k).append('=').append(val)));
                    addText(sb.toString(), this.canonicalTokens, this.normalizedTokenSets);
                }
            }
        }

        private void indexLang(String keyName, String value, boolean entity) {
            Set<String> canon = entity ? this.entityCanonicalTokens : this.canonicalTokens;
            Set<String> sets = entity ? this.entityNormalizedTokenSets : this.normalizedTokenSets;
            addText(keyName, canon, sets);
            addText(value, canon, sets);
            Set<String> combined = new TreeSet<>(tokenize(keyName));
            combined.addAll(tokenize(value));
            if (!combined.isEmpty()) {
                sets.add(String.join(" ", combined));
            }
        }

        private static Validity load(
                File cache,
                Map<String, String> versionUrls,
                String version,
                int dataVersion,
                Map<String, String> blockRenames,
                Map<String, String> itemRenames
        ) throws IOException {
            File clientJar = MinecraftDownloads.legacyClientJar(cache, version, MinecraftDownloads.versionMeta(cache, version, versionUrls));
            boolean tsrg = dataVersion >= 1139 && !ReleaseMappings.usesCalamus(version);
            File mappingArchive = tsrg ? MinecraftDownloads.mcpConfigZip(cache, version) : ReleaseMappings.srgArchive(cache, version);
            Validity ev = parseArtifact(clientJar, ReleaseMappings.parseClassMap(mappingArchive));
            blockRenames.forEach((k, v) -> {
                if (ev.sourcePresent(k)) {
                    ev.legacyAliases.add(v);
                }
                ev.reverseBlockRenames.computeIfAbsent(v, ignored -> new TreeSet<>()).add(k);
            });
            itemRenames.forEach((k, v) -> {
                if (ev.sourcePresent(k)) {
                    ev.legacyAliases.add(v);
                }
            });
            return ev;
        }

        private static Validity parseArtifact(File clientJar, Map<String, String> legacyClasses) throws IOException {
            Validity ev = new Validity();
            try (ZipFile zip = new ZipFile(clientJar)) {
                for (String id : readClassIdentifiers(zip, legacyClasses.get(BLOCK_CLASS))) {
                    ev.blockClassNames.add(id);
                    ev.addId(id);
                }
                for (String id : readClassIdentifiers(zip, legacyClasses.get(ITEM_CLASS))) {
                    ev.itemClassNames.add(id);
                    ev.addId(id);
                }
                Set<String> entries = new TreeSet<>();
                for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                    ZipEntry e = en.nextElement();
                    if (!e.isDirectory()) {
                        entries.add(e.getName());
                    }
                }
                String langEntry = entries.stream()
                        .filter(n -> n.startsWith("assets/minecraft/lang/") && n.toLowerCase(Locale.ROOT).endsWith(".lang"))
                        .sorted((a, b) -> Boolean.compare("assets/minecraft/lang/en_us.lang".equalsIgnoreCase(b), "assets/minecraft/lang/en_us.lang".equalsIgnoreCase(a)))
                        .findFirst().orElseThrow(() -> new IllegalStateException("Missing lang file in " + clientJar));
                for (String line : new String(MinecraftDownloads.readEntry(zip, langEntry), StandardCharsets.UTF_8).split("\\r?\\n")) {
                    int eq = line.indexOf('=');
                    if (eq > 0) {
                        String key = line.substring(0, eq).trim();
                        String val = line.substring(eq + 1).trim();
                        if (key.startsWith("tile.") || key.startsWith("item.") || key.startsWith("entity.")) {
                            ev.indexLang(translationKeyName(key), val, key.startsWith("entity."));
                        }
                    }
                }
                for (String name : entries) {
                    for (String prefix : ASSET_ID_PREFIXES) {
                        if (name.startsWith(prefix)) {
                            int dot = name.lastIndexOf('.');
                            if (dot > prefix.length()) {
                                ev.addId(name.substring(prefix.length(), dot));
                            }
                            break;
                        }
                    }
                    if (name.startsWith(BLOCKSTATES_PREFIX) && name.endsWith(".json")) {
                        String fn = name.substring(BLOCKSTATES_PREFIX.length(), name.length() - 5);
                        BlockstateEvidence bs = parseBlockstate(MinecraftDownloads.readEntry(zip, name));
                        ev.blockstates.put(fn, bs);
                        ev.indexBlockstate(fn, bs);
                    }
                }
            }
            return ev;
        }

        private static BlockstateEvidence parseBlockstate(byte[] bytes) {
            BlockstateEvidence ev = new BlockstateEvidence();
            JsonObject data = MinecraftDownloads.readJsonBytes(bytes);
            JsonObject variants = data.getAsJsonObject("variants");
            if (variants != null) {
                for (String key : new TreeSet<>(variants.keySet())) {
                    Map<String, String> v = new TreeMap<>();
                    for (String part : key.contains("=") ? key.split(",") : new String[0]) {
                        int eq = part.indexOf('=');
                        if (eq > 0) {
                            v.put(part.substring(0, eq).trim(), part.substring(eq + 1).trim().toLowerCase(Locale.ROOT));
                        }
                    }
                    ev.variants.add(v);
                }
            }
            JsonArray mp = data.getAsJsonArray("multipart");
            if (mp != null) {
                mp.forEach(el -> {
                    if (el.isJsonObject()) {
                        collectMultipart(el.getAsJsonObject().get("when"), ev.multipartConditions);
                    }
                });
            }
            ev.finish();
            return ev;
        }

        private static void collectMultipart(JsonElement when, List<Map<String, Set<String>>> out) {
            if (when == null || when.isJsonNull()) {
                return;
            }
            if (when.isJsonArray()) {
                when.getAsJsonArray().forEach(ch -> collectMultipart(ch, out));
                return;
            }
            Map<String, Set<String>> c = new TreeMap<>();
            if (when.isJsonPrimitive()) {
                for (String part : when.getAsString().split(",")) {
                    int eq = part.indexOf('=');
                    if (eq > 0) {
                        Set<String> vals = splitPipe(part.substring(eq + 1));
                        if (!vals.isEmpty()) {
                            c.put(part.substring(0, eq).trim(), vals);
                        }
                    }
                }
            } else {
                JsonObject obj = when.getAsJsonObject();
                if (obj.has("OR") || obj.has("AND")) {
                    collectMultipart(obj.get("OR"), out);
                    collectMultipart(obj.get("AND"), out);
                    return;
                }
                obj.entrySet().forEach(e -> {
                    Set<String> vals = new TreeSet<>();
                    collectValues(e.getValue(), vals);
                    if (!vals.isEmpty()) {
                        c.put(e.getKey(), vals);
                    }
                });
            }
            if (!c.isEmpty()) {
                out.add(c);
            }
        }

        private static void collectValues(JsonElement el, Set<String> vals) {
            if (el != null && el.isJsonArray()) {
                el.getAsJsonArray().forEach(ch -> collectValues(ch, vals));
            } else if (el != null && el.isJsonPrimitive()) {
                vals.addAll(splitPipe(el.getAsString()));
            }
        }

        private static Set<String> splitPipe(String raw) {
            Set<String> vals = new TreeSet<>();
            for (String v : raw.split("\\|")) {
                if (!v.isBlank()) {
                    vals.add(v.trim().toLowerCase(Locale.ROOT));
                }
            }
            return vals;
        }

        private static Set<String> readClassIdentifiers(ZipFile zip, String internalName) throws IOException {
            Set<String> ids = new TreeSet<>();
            for (String v : ReleaseMappings.readUtf8Constants(MinecraftDownloads.readEntry(zip, internalName + ".class"))) {
                if (v.length() >= 2 && v.matches("[a-z][a-z0-9_]+")) {
                    ids.add(v);
                }
            }
            return ids;
        }

        private static String translationKeyName(String key) {
            String[] parts = key.split("\\.", -1);
            int end = parts.length > 1 && ("name".equals(parts[parts.length - 1]) || "desc".equals(parts[parts.length - 1]))
                    ? parts.length - 1 : parts.length;
            return end <= 1 ? "" : String.join(" ", Arrays.copyOfRange(parts, 1, end));
        }

        private static List<String> tokenize(String text) {
            if (text == null || text.isEmpty()) {
                return List.of();
            }
            String norm = text.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase(Locale.ROOT);
            List<String> res = new ArrayList<>();
            for (String raw : norm.split("[^a-z0-9]+")) {
                if (raw.isEmpty()) {
                    continue;
                }
                String tok = raw.length() > 3 && raw.endsWith("s") && !raw.endsWith("ss") ? raw.substring(0, raw.length() - 1) : raw;
                if ("silver".equals(tok)) {
                    res.addAll(List.of("light", "gray"));
                } else {
                    res.add(tok);
                }
            }
            for (int i = 0; i + 1 < res.size(); i++) {
                if (("big".equals(res.get(i)) || "roofed".equals(res.get(i))) && "oak".equals(res.get(i + 1))) {
                    res.set(i++, "dark");
                }
            }
            return res;
        }

        private static void addText(String text, Set<String> canonical, Set<String> tokenSets) {
            List<String> tokens = tokenize(text);
            if (!tokens.isEmpty()) {
                canonical.addAll(tokens);
                canonical.add(String.join("", tokens));
                tokenSets.add(String.join(" ", new TreeSet<>(tokens)));
            }
        }

        private static boolean matchesCandidate(String candidate, Set<String> exactIds, Set<String> canonical, Set<String> tokenSets) {
            if (candidate == null || candidate.isEmpty()) {
                return false;
            }
            if (exactIds.contains(candidate)) {
                return true;
            }
            List<String> aliases = TARGET_ALIASES.containsKey(candidate) ? List.of(candidate, TARGET_ALIASES.get(candidate)) : List.of(candidate);
            for (String cur : aliases) {
                if (exactIds.contains(cur)) {
                    return true;
                }
                List<String> base = tokenize(cur);
                if (base.isEmpty()) {
                    continue;
                }
                Set<List<String>> seqs = new LinkedHashSet<>();
                expandSequences(base, 0, new ArrayList<>(), seqs);
                for (List<String> seq : seqs) {
                    if (!seq.isEmpty() && (canonical.contains(String.join("", seq)) || tokenSets.contains(String.join(" ", new TreeSet<>(seq))))) {
                        return true;
                    }
                }
            }
            return false;
        }

        private static void expandSequences(List<String> tokens, int idx, List<String> cur, Set<List<String>> out) {
            if (idx == tokens.size()) {
                out.add(List.copyOf(cur));
                return;
            }
            String tok = tokens.get(idx);
            cur.add(tok);
            expandSequences(tokens, idx + 1, cur, out);
            cur.remove(cur.size() - 1);
            for (String rep : TOKEN_SYNONYMS.getOrDefault(tok, List.of())) {
                List<String> repToks = tokenize(rep);
                int prev = cur.size();
                cur.addAll(repToks);
                expandSequences(tokens, idx + 1, cur, out);
                while (cur.size() > prev) {
                    cur.remove(cur.size() - 1);
                }
            }
        }

    }

}
