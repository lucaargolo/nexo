package dev.lucaargolo.nexo.codegen.mapping;

import com.google.gson.JsonArray;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.FeatureSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.ResourceSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.TagSpec;
import dev.lucaargolo.nexo.codegen.catalog.MetadataCatalog;
import dev.lucaargolo.nexo.codegen.catalog.LootCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import dev.lucaargolo.nexo.codegen.catalog.ImageCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.LegacyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.WorldCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.SoundCatalogs;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.DataDfuResult;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.DfuBatchResult;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public final class CatalogMappings {

    private static final Map<String, String> EARLY_ENTITIES = Map.ofEntries(
            Map.entry("area_effect_cloud", "area_effect_cloud"), Map.entry("armorstand", "armor_stand"),
            Map.entry("commandblock_minecart", "command_block_minecart"), Map.entry("endercrystal", "end_crystal"),
            Map.entry("ender_crystal", "end_crystal"), Map.entry("entity_horse", "horse"),
            Map.entry("evocation_fangs", "evoker_fangs"), Map.entry("eye_of_ender_signal", "eye_of_ender"),
            Map.entry("falling_sand", "falling_block"), Map.entry("fireworks_rocket", "firework_rocket"),
            Map.entry("fishing_float", "fishing_bobber"), Map.entry("fishing_hook", "fishing_bobber"),
            Map.entry("fireworks_rocket_entity", "firework_rocket"), Map.entry("item_stack", "item"),
            Map.entry("lava_slime", "magma_cube"), Map.entry("minecart_chest", "chest_minecart"),
            Map.entry("minecart_furnace", "furnace_minecart"), Map.entry("minecart_hopper", "hopper_minecart"), Map.entry("minecart_rideable", "minecart"),
            Map.entry("minecart_spawner", "spawner_minecart"), Map.entry("minecart_tnt", "tnt_minecart"), Map.entry("mushroom_cow", "mooshroom"),
            Map.entry("ozelot", "ocelot"), Map.entry("pig_zombie", "zombified_piglin"), Map.entry("primed_tnt", "tnt"),
            Map.entry("snow_man", "snow_golem"), Map.entry("thrown_enderpearl", "ender_pearl"), Map.entry("thrown_egg", "egg"),
            Map.entry("thrown_exp_bottle", "experience_bottle"), Map.entry("thrown_potion", "potion"), Map.entry("tipped_arrow", "arrow"),
            Map.entry("villager_golem", "iron_golem"), Map.entry("wither_boss", "wither"), Map.entry("xporb", "experience_orb")
    );

    private static final Map<String, String> HISTORICAL_PARTICLES = Map.of(
            "ambient_entity_effect", "entity_effect",
            "barrier", "block_marker",
            "light", "block_marker",
            "falling_cherry_leaves", "cherry_leaves",
            "gust_emitter", "gust_emitter_large"
    );

    private static final Map<String, String> HISTORICAL_COMMANDS = Map.of(
            "locatebiome", "locate",
            "placefeature", "place",
            "replaceitem", "item"
    );

    private static final List<String> BLOCK_MODEL_VARIANT_SUFFIXES = List.of(
            "_inventory", "_bottom", "_post", "_stage0", "_height2", "_floor0", "_ns", "_dot", "_bottom_left"
    );

    private static final Map<String, String> LEGACY_MODEL_ALIASES = Map.ofEntries(
            Map.entry("block/andesite_smooth", "block/polished_andesite"),
            Map.entry("block/diorite_smooth", "block/polished_diorite"),
            Map.entry("block/granite_smooth", "block/polished_granite"),
            Map.entry("block/anvil_undamaged", "block/anvil"),
            Map.entry("block/anvil_slightly_damaged", "block/chipped_anvil"),
            Map.entry("block/anvil_very_damaged", "block/damaged_anvil"),
            Map.entry("block/brick", "block/bricks"),
            Map.entry("block/daisy", "block/oxeye_daisy"),
            Map.entry("block/orchid", "block/blue_orchid"),
            Map.entry("block/houstonia", "block/azure_bluet"),
            Map.entry("block/enchanting_table_base", "block/enchanting_table"),
            Map.entry("block/farmland_dry", "block/farmland"),
            Map.entry("block/grass_normal", "block/grass_block"),
            Map.entry("block/grass_path", "block/dirt_path"),
            Map.entry("block/hanging_lantern", "block/lantern_hanging"),
            Map.entry("block/hay", "block/hay_block"),
            Map.entry("block/hay_side", "block/hay_block_horizontal"),
            Map.entry("block/lit_furnace", "block/furnace_on"),
            Map.entry("block/unlit_redstone_torch", "block/redstone_torch_off"),
            Map.entry("block/lit_redstone_lamp", "block/redstone_lamp_on"),
            Map.entry("block/lit_redstone_ore", "block/redstone_ore"),
            Map.entry("block/lit_pumpkin", "block/jack_o_lantern"),
            Map.entry("block/magma", "block/magma_block"),
            Map.entry("block/mob_spawner_cage", "block/spawner"),
            Map.entry("block/prismarine_dark", "block/dark_prismarine"),
            Map.entry("block/prismarine_rough", "block/prismarine"),
            Map.entry("block/quartz_chiseled", "block/chiseled_quartz_block"),
            Map.entry("block/quartz_column", "block/quartz_pillar"),
            Map.entry("block/quartz_lines", "block/quartz_pillar"),
            Map.entry("block/quartz_normal", "block/quartz_block"),
            Map.entry("block/red_nether_brick", "block/red_nether_bricks"),
            Map.entry("block/redstone_wire", "block/redstone_dust_dot"),
            Map.entry("block/sponge_wet", "block/wet_sponge"),
            Map.entry("block/activator_rail_flat", "block/activator_rail"),
            Map.entry("block/activator_rail_active_flat", "block/activator_rail_on"),
            Map.entry("block/detector_rail_flat", "block/detector_rail"),
            Map.entry("block/golden_rail_flat", "block/powered_rail"),
            Map.entry("block/golden_rail_active_flat", "block/powered_rail_on"),
            Map.entry("block/normal_rail_flat", "block/rail"),
            Map.entry("item/andesite_smooth", "item/polished_andesite"),
            Map.entry("item/diorite_smooth", "item/polished_diorite"),
            Map.entry("item/granite_smooth", "item/polished_granite"),
            Map.entry("item/anvil_intact", "item/anvil"),
            Map.entry("item/anvil_slightly_damaged", "item/chipped_anvil"),
            Map.entry("item/anvil_very_damaged", "item/damaged_anvil"),
            Map.entry("item/bottle_drinkable", "item/potion"),
            Map.entry("item/bottle_lingering", "item/lingering_potion"),
            Map.entry("item/bottle_splash", "item/splash_potion"),
            Map.entry("item/chiseled_stonebrick", "item/chiseled_stone_bricks"),
            Map.entry("item/cracked_stonebrick", "item/cracked_stone_bricks"),
            Map.entry("item/mossy_stonebrick", "item/mossy_stone_bricks"),
            Map.entry("item/clownfish", "item/tropical_fish"),
            Map.entry("item/double_fern", "item/large_fern"),
            Map.entry("item/double_grass", "item/tall_grass"),
            Map.entry("item/double_rose", "item/rose_bush"),
            Map.entry("item/houstonia", "item/azure_bluet"),
            Map.entry("item/lit_furnace", "item/furnace"),
            Map.entry("item/old_wood_slab", "item/petrified_oak_slab"),
            Map.entry("item/wood_old_slab", "item/petrified_oak_slab"),
            Map.entry("item/paeonia", "item/peony"),
            Map.entry("item/quartz_column", "item/quartz_pillar"),
            Map.entry("item/skull_char", "item/player_head"),
            Map.entry("item/skull_creeper", "item/creeper_head"),
            Map.entry("item/skull_dragon", "item/dragon_head"),
            Map.entry("item/skull_skeleton", "item/skeleton_skull"),
            Map.entry("item/skull_wither", "item/wither_skeleton_skull"),
            Map.entry("item/skull_zombie", "item/zombie_head"),
            Map.entry("item/sponge_wet", "item/wet_sponge"),
            Map.entry("item/syringa", "item/lilac"),
            Map.entry("item/totem", "item/totem_of_undying"),
            Map.entry("item/dye_black", "item/ink_sac"),
            Map.entry("item/dye_blue", "item/lapis_lazuli"),
            Map.entry("item/dye_brown", "item/cocoa_beans"),
            Map.entry("item/dye_white", "item/bone_meal")
    );

    private static final Map<String, String> EARLY_BIOMES = Map.ofEntries(
            Map.entry("badlands_plateau", "badlands"), Map.entry("beaches", "beach"), Map.entry("birch_forest_hills", "birch_forest"),
            Map.entry("cold_beach", "snowy_beach"), Map.entry("dark_forest_hills", "dark_forest"), Map.entry("desert_hills", "desert"),
            Map.entry("desert_lakes", "desert"), Map.entry("extreme_hills", "windswept_hills"), Map.entry("extreme_hills_edge", "windswept_hills"),
            Map.entry("extreme_hills_with_trees", "windswept_forest"), Map.entry("forest_hills", "forest"),
            Map.entry("giant_spruce_taiga", "old_growth_spruce_taiga"), Map.entry("giant_spruce_taiga_hills", "old_growth_spruce_taiga"),
            Map.entry("giant_tree_taiga", "old_growth_pine_taiga"), Map.entry("giant_tree_taiga_hills", "old_growth_pine_taiga"),
            Map.entry("gravelly_mountains", "windswept_gravelly_hills"), Map.entry("hell", "nether_wastes"), Map.entry("ice_flats", "snowy_plains"),
            Map.entry("ice_mountains", "snowy_plains"), Map.entry("ice_plains", "snowy_plains"), Map.entry("jungle_edge", "sparse_jungle"),
            Map.entry("jungle_hills", "jungle"), Map.entry("mesa", "badlands"), Map.entry("mesa_clear_rock", "badlands"),
            Map.entry("mesa_rock", "wooded_badlands"), Map.entry("modified_badlands_plateau", "badlands"),
            Map.entry("modified_gravelly_mountains", "windswept_gravelly_hills"), Map.entry("modified_jungle", "jungle"),
            Map.entry("modified_jungle_edge", "sparse_jungle"), Map.entry("modified_wooded_badlands_plateau", "wooded_badlands"),
            Map.entry("mountain_edge", "windswept_hills"), Map.entry("mountains", "windswept_hills"), Map.entry("mushroom_field_shore", "mushroom_fields"),
            Map.entry("mushroom_island", "mushroom_fields"), Map.entry("mushroom_island_shore", "mushroom_fields"),
            Map.entry("mutated_birch_forest", "old_growth_birch_forest"), Map.entry("mutated_birch_forest_hills", "old_growth_birch_forest"),
            Map.entry("mutated_desert", "desert"), Map.entry("mutated_extreme_hills", "windswept_gravelly_hills"),
            Map.entry("mutated_extreme_hills_with_trees", "windswept_gravelly_hills"), Map.entry("mutated_forest", "flower_forest"),
            Map.entry("mutated_ice_flats", "ice_spikes"), Map.entry("mutated_jungle", "jungle"), Map.entry("mutated_jungle_edge", "sparse_jungle"),
            Map.entry("mutated_mesa", "eroded_badlands"), Map.entry("mutated_mesa_clear_rock", "badlands"),
            Map.entry("mutated_mesa_rock", "wooded_badlands"), Map.entry("mutated_plains", "sunflower_plains"),
            Map.entry("mutated_redwood_taiga", "old_growth_spruce_taiga"), Map.entry("mutated_redwood_taiga_hills", "old_growth_spruce_taiga"),
            Map.entry("mutated_roofed_forest", "dark_forest"), Map.entry("mutated_savanna", "windswept_savanna"),
            Map.entry("mutated_savanna_rock", "windswept_savanna"), Map.entry("mutated_swampland", "swamp"), Map.entry("mutated_taiga", "taiga"),
            Map.entry("mutated_taiga_cold", "snowy_taiga"), Map.entry("nether", "nether_wastes"), Map.entry("redwood_taiga", "old_growth_pine_taiga"),
            Map.entry("redwood_taiga_hills", "old_growth_pine_taiga"), Map.entry("roofed_forest", "dark_forest"),
            Map.entry("savanna_rock", "savanna_plateau"), Map.entry("shattered_savanna", "windswept_savanna"),
            Map.entry("shattered_savanna_plateau", "windswept_savanna"), Map.entry("sky", "the_end"), Map.entry("smaller_extreme_hills", "windswept_hills"),
            Map.entry("snowy_mountains", "snowy_plains"), Map.entry("snowy_taiga_hills", "snowy_taiga"), Map.entry("snowy_taiga_mountains", "snowy_taiga"),
            Map.entry("snowy_tundra", "snowy_plains"), Map.entry("stone_beach", "stony_shore"), Map.entry("stone_shore", "stony_shore"),
            Map.entry("swamp_hills", "swamp"), Map.entry("swampland", "swamp"), Map.entry("taiga_cold", "snowy_taiga"),
            Map.entry("taiga_cold_hills", "snowy_taiga"), Map.entry("taiga_hills", "taiga"), Map.entry("taiga_mountains", "taiga"),
            Map.entry("tall_birch_forest", "old_growth_birch_forest"), Map.entry("tall_birch_hills", "old_growth_birch_forest"),
            Map.entry("void", "the_void"), Map.entry("wooded_badlands_plateau", "wooded_badlands"),
            Map.entry("wooded_hills", "forest"), Map.entry("wooded_mountains", "windswept_forest")
    );

    private static final Map<String, String> EARLY_ITEM_CATEGORIES = Map.of(
            "brewing", "ingredients", "decorations", "natural_blocks", "food", "food_and_drinks", "materials", "ingredients",
            "misc", "tools_and_utilities", "redstone", "redstone_blocks", "tools", "tools_and_utilities", "transportation", "tools_and_utilities"
    );

    private CatalogMappings() {}

    public static Map<String, Map<String, String>> buildLatestToCurrentMaps(
            String currentVersion,
            Map<String, Set<String>> currentRegs,
            Map<String, Set<String>> latestRegs,
            DfuBatchResult dfuResult
    ) {
        Map<String, Map<String, String>> result = new HashMap<>();
        Map<String, Map<String, String>> curRenames = dfuResult.renames().getOrDefault(currentVersion, Map.of());
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            if (spec.dfu() == null) {
                continue;
            }
            Map<String, String> inverse = new TreeMap<>();
            Map<String, String> oldToNew = curRenames.getOrDefault(spec.dfu(), Map.of());
            Set<String> latSet = latestRegs.get(spec.key());
            for (String curId : currentRegs.get(spec.key())) {
                if (latSet.contains(curId)) {
                    inverse.put(curId, curId);
                } else {
                    String renamed = oldToNew.get(curId);
                    if (renamed != null && latSet.contains(renamed)) {
                        inverse.putIfAbsent(renamed, curId);
                    }
                }
            }
            result.put(spec.key(), inverse);
        }
        return result;
    }

    public static DataDfuContext buildDataDfuContext(String currentVersion, String latestVersion, DataEntries currentData, DataDfuResult dataResult) {
        boolean same = currentVersion.equals(latestVersion);
        Map<String, String> compLatToCur = invertData(currentData.components(), dataResult.componentResults().getOrDefault(currentVersion, Map.of()), same, false);
        Map<String, String> attrLatToCur = invertData(currentData.attributes(), dataResult.attributeResults().getOrDefault(currentVersion, Map.of()), same, true);
        Map<String, String> aggAttr = new TreeMap<>();
        for (String release : new TreeSet<>(dataResult.attributeResults().keySet())) {
            aggAttr.putAll(dataResult.attributeResults().get(release));
        }
        return new DataDfuContext(dataResult.componentResults(), dataResult.attributeResults(), compLatToCur, attrLatToCur, aggAttr);
    }

    public static Map<String, Map<String, String>> deriveTagRenames(File cache, List<VersionSnapshot> allSnapshots) throws IOException {
        Map<String, Map<String, String>> renames = new LinkedHashMap<>();
        Map<String, Map<String, Set<String>>> contentsCache = new HashMap<>();
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            Map<String, String> specRenames = new TreeMap<>();
            VersionSnapshot previous = null;
            for (VersionSnapshot current : allSnapshots) {
                Set<String> prevTags = previous == null ? Set.of() : previous.catalogs().tags().getOrDefault(spec.key(), Set.of());
                Set<String> curTags = current.catalogs().tags().getOrDefault(spec.key(), Set.of());
                Set<String> disappeared = new TreeSet<>(prevTags);
                disappeared.removeAll(curTags);
                Set<String> appeared = new TreeSet<>(curTags);
                appeared.removeAll(prevTags);
                if (!prevTags.isEmpty() && !curTags.isEmpty() && KeyCatalogs.supportsTagFileSource(spec) && !disappeared.isEmpty() && !appeared.isEmpty()) {
                    Map<String, Set<String>> prevContents = loadTagContents(cache, previous, spec, contentsCache);
                    Map<String, Set<String>> curContents = loadTagContents(cache, current, spec, contentsCache);
                    Map<String, String> transition = new TreeMap<>();
                    Map<String, Set<String>> candidateOld = new TreeMap<>();
                    for (String oldId : disappeared) {
                        Set<String> oldValues = resolveTagValues(prevContents, oldId, previous.version(), spec.key(), new HashSet<>());
                        if (oldValues.isEmpty()) {
                            continue;
                        }
                        List<String> matches = appeared.stream()
                                .filter(n -> oldValues.equals(resolveTagValues(curContents, n, current.version(), spec.key(), new HashSet<>()))).toList();
                        if (matches.size() == 1) {
                            transition.put(oldId, matches.get(0));
                            candidateOld.computeIfAbsent(matches.get(0), k -> new TreeSet<>()).add(oldId);
                        } else if (matches.size() > 1) {
                            throw new IllegalStateException("Ambiguous tag rename for " + oldId + " in " + previous.version());
                        }
                    }
                    candidateOld.forEach((k, v) -> {
                        if (v.size() > 1) {
                            throw new IllegalStateException("Ambiguous tag rename targeting " + k + " in " + current.version());
                        }
                    });
                    transition.forEach(specRenames::putIfAbsent);
                }
                previous = current;
            }
            renames.put(spec.key(), specRenames);
        }
        return renames;
    }

    public static String shapeSignatureFromJsonArray(JsonArray values) {
        List<String> list = new ArrayList<>();
        values.forEach(v -> list.add(v.getAsString()));
        return shapeSignature(list);
    }

    public static String shapeSignature(List<String> values) {
        return values.stream().sorted().collect(Collectors.joining(","));
    }

    public static VersionMappings computeVersionMappings(
            VersionSnapshot snap,
            String currentVersion,
            Map<String, Set<String>> currentRegs,
            VersionCatalogs currentCatalogs,
            Map<String, Set<String>> latestRegs,
            DataEntries latestData,
            Map<String, Map<String, String>> latestToCurrent,
            DfuBatchResult dfuResult,
            DataDfuContext dataContext,
            Map<String, Map<String, String>> tagRenames,
            Map<String, Map<String, String>> legacyParticleAliases,
            SoundCatalogs soundCatalog,
            LootCatalogs lootAliases
    ) {
        Map<String, Map<String, String>> featureMaps = new LinkedHashMap<>();
        Map<String, Map<String, String>> legacyAliasMaps = new LinkedHashMap<>();
        Map<String, Map<String, String>> lookupMaps = new LinkedHashMap<>();
        Map<String, Map<String, String>> snapDfu = dfuResult.renames().getOrDefault(snap.version(), Map.of());
        DataEntries currentData = currentCatalogs.data();
        boolean isCurrent = snap.version().equals(currentVersion);
        boolean preFlat = LegacyCatalogs.preFlattening(snap.dataVersion());

        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            Set<String> verIds = snap.catalogs().features().get(spec.key());
            Set<String> curIds = currentRegs.get(spec.key());
            Set<String> latIds = latestRegs.get(spec.key());
            Map<String, String> dfuOldToNew = spec.dfu() != null ? snapDfu.getOrDefault(spec.dfu(), Map.of()) : Map.of();
            Map<String, String> latToCur = latestToCurrent.getOrDefault(spec.key(), Map.of());
            Map<String, String> verToCur = new TreeMap<>();

            if ("structures".equals(spec.key())) {
                boolean legacyIds = snap.dataVersion() >= MinecraftDownloads.MCMETA_1_14_DATA_VERSION
                        && snap.dataVersion() <= MinecraftDownloads.MCMETA_1_16_1_DATA_VERSION;
                for (String id : verIds) {
                    String target = legacyIds ? WorldCatalogs.resolveLegacyStructureId(id, curIds) : id;
                    if (curIds.contains(target)) {
                        verToCur.put(id, target);
                    } else if (legacyIds) {
                        throw new IllegalStateException("Unknown structure target '" + target + "' for '" + id + "' in " + snap.version());
                    }
                }
                featureMaps.put(spec.key(), verToCur);
                legacyAliasMaps.put(spec.key(), new TreeMap<>());
                lookupMaps.put(spec.key(), new TreeMap<>(verToCur));
                continue;
            }
            boolean metaNormalized = preFlat && ("blocks".equals(spec.key()) || "items".equals(spec.key()));
            for (String id : verIds) {
                if (isCurrent || (metaNormalized && curIds.contains(id))) {
                    verToCur.put(id, id);
                    continue;
                }
                String resolved = "particles".equals(spec.key()) ? legacyParticleAliases.getOrDefault(snap.version(), Map.of()).get(id) : null;
                if (resolved == null) {
                    resolved = resolveViaDfu(id, curIds, latIds, dfuOldToNew, latToCur, preFlat);
                }
                if (resolved == null) {
                    String norm = MinecraftNaming.legacyIdentifier(id);
                    String candidate = switch (spec.key()) {
                        case "entities" -> resolveBidirectional(id, norm, EARLY_ENTITIES, curIds, preFlat);
                        case "biomes" -> preFlat ? EARLY_BIOMES.getOrDefault(norm, norm) : null;
                        case "particles" -> resolveBidirectional(id, id, HISTORICAL_PARTICLES, curIds, false);
                        case "commands" -> resolveBidirectional(id, id, HISTORICAL_COMMANDS, curIds, false);
                        case "sounds" -> preFlat && "mob.slime".equals(id) ? "entity.slime.squish" : null;
                        default -> null;
                    };
                    if (candidate != null && curIds.contains(candidate)) {
                        resolved = candidate;
                    }
                }
                if (resolved == null && "itemCategories".equals(spec.key())) {
                    String candidate = EARLY_ITEM_CATEGORIES.getOrDefault(id, id);
                    if (curIds.contains(candidate)) {
                        resolved = candidate;
                    }
                }
                if (resolved == null && "loots".equals(spec.key())) {
                    resolved = lootAliases.resolve(id, snap.version());
                    if (resolved == null) {
                        resolved = resolveLootPath(id, curIds, snap.catalogs().features(), lookupMaps);
                    }
                    if (resolved == null) {
                        resolved = resolveSyntheticLoot(id, lookupMaps.getOrDefault("blocks", Map.of()), lookupMaps.getOrDefault("entities", Map.of()), curIds);
                    }
                    if (resolved == null) {
                        resolved = lootAliases.resolveLegacySynthetic(id);
                    }
                }
                if (resolved == null && "sounds".equals(spec.key())) {
                    resolved = soundCatalog.aliasesFor(snap.version()).get(id);
                }
                if (resolved != null) {
                    verToCur.put(id, resolved);
                }
            }
            Map<String, String> aliases = ("blocks".equals(spec.key()) || "items".equals(spec.key()))
                    ? legacyMetaAliases(snap, spec.key(), verToCur, curIds, latIds, dfuOldToNew, latToCur)
                    : new TreeMap<>();
            featureMaps.put(spec.key(), verToCur);
            legacyAliasMaps.put(spec.key(), aliases);
            lookupMaps.put(spec.key(), mergeFeatureLookup(verToCur, aliases));
        }

        Map<String, String> compToCur = resolveComponents(snap, isCurrent, currentData, latestData, dataContext);
        Map<String, String> attrToCur = resolveAttributes(snap, isCurrent, currentData, latestData, dataContext);
        Map<String, String> propToCur = resolveProperties(snap, isCurrent, currentData, featureMaps.get("blocks"), featureMaps.get("fluids"));

        ImageCatalogs.ImageIndex imageIndex = ImageCatalogs.buildIndex(currentVersion, currentCatalogs.resources().get("images"));
        Map<String, String> canonicalModelToCurrent = buildCanonicalModelIndex(currentCatalogs.resources().get("models"));
        Map<String, Map<String, String>> resourceMaps = new LinkedHashMap<>();
        for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
            Map<String, String> present = new TreeMap<>();
            Set<String> curSet = currentCatalogs.resources().get(spec.key());
            for (String id : snap.catalogs().resources().get(spec.key())) {
                if ("images".equals(spec.key())) {
                    String target = ImageCatalogs.resolveImage(
                            snap.version(), id, imageIndex,
                            lookupMaps.getOrDefault("blocks", Map.of()),
                            lookupMaps.getOrDefault("items", Map.of())
                    );
                    if (target != null) {
                        present.put(id, target);
                    }
                } else if ("shaders".equals(spec.key()) || curSet.contains(id)) {
                    present.put(id, id);
                } else if ("models".equals(spec.key())) {
                    String target = resolveSyntheticModel(
                            id, lookupMaps.getOrDefault("blocks", Map.of()), lookupMaps.getOrDefault("items", Map.of()),
                            curSet, canonicalModelToCurrent
                    );
                    if (target != null) {
                        present.put(id, target);
                    }
                }
            }
            resourceMaps.put(spec.key(), present);
        }

        Map<String, Map<String, String>> tagMaps = new LinkedHashMap<>();
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            Map<String, String> tagToCur = new TreeMap<>();
            Set<String> curSet = currentCatalogs.tags().get(spec.key());
            Map<String, String> renames = tagRenames.getOrDefault(spec.key(), Map.of());
            for (String id : snap.catalogs().tags().get(spec.key())) {
                String target = id;
                Set<String> visited = new HashSet<>();
                while (!curSet.contains(target) && renames.containsKey(target) && visited.add(target)) {
                    target = renames.get(target);
                }
                if (curSet.contains(target)) {
                    tagToCur.put(id, target);
                }
            }
            tagMaps.put(spec.key(), tagToCur);
        }

        return new VersionMappings(featureMaps, legacyAliasMaps, compToCur, attrToCur, propToCur, resourceMaps, tagMaps,
                snap.catalogs().resourceLocPrefixes());
    }

    public static NormalizedResult normalize(VersionSnapshot snapshot, VersionMappings rawMappings, boolean allFeatures) {
        Map<String, Set<String>> features = new LinkedHashMap<>(snapshot.catalogs().features());
        Map<String, Map<String, String>> featureMaps = allFeatures ? new LinkedHashMap<>() : new LinkedHashMap<>(rawMappings.featureMaps());
        Map<String, Map<String, String>> legacyAliasMaps = allFeatures ? new LinkedHashMap<>() : new LinkedHashMap<>(rawMappings.legacyAliasMaps());
        if (allFeatures) {
            for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
                normalizeFeature(spec.key(), snapshot, rawMappings, features, featureMaps, legacyAliasMaps);
            }
        } else {
            normalizeFeature("itemCategories", snapshot, rawMappings, features, featureMaps, legacyAliasMaps);
        }
        VersionCatalogs old = snapshot.catalogs();
        VersionSnapshot normalized = new VersionSnapshot(snapshot.version(), snapshot.dataVersion(), snapshot.assetVersion(),
                new VersionCatalogs(features, old.data(), old.resources(), old.tags(), old.legacyMetadata(), old.resourceLocPrefixes()));
        VersionMappings mappings = new VersionMappings(featureMaps, legacyAliasMaps, rawMappings.compToCur(), rawMappings.attrToCur(),
                rawMappings.propToCur(), rawMappings.resourceMaps(), rawMappings.tagMaps(), rawMappings.resourceLocPrefixes());
        return new NormalizedResult(normalized, mappings);
    }

    public static Map<String, String> mergeFeatureLookup(Map<String, String> logicalMap, Map<String, String> legacyAliasMap) {
        Map<String, String> merged = new TreeMap<>(legacyAliasMap);
        merged.putAll(logicalMap);
        return merged;
    }

    private static void normalizeFeature(
            String key,
            VersionSnapshot snapshot,
            VersionMappings rawMappings,
            Map<String, Set<String>> features,
            Map<String, Map<String, String>> featureMaps,
            Map<String, Map<String, String>> legacyAliasMaps
    ) {
        Map<String, String> rawMap = rawMappings.featureMaps().getOrDefault(key, Map.of());
        Map<String, String> aliases = new TreeMap<>(rawMappings.legacyAliasMaps().getOrDefault(key, Map.of()));
        boolean blockOrItem = "blocks".equals(key) || "items".equals(key);
        Set<String> rawIds = snapshot.catalogs().features().getOrDefault(key, Set.of());
        Set<String> logicalIds = new TreeSet<>();
        if (blockOrItem) {
            logicalIds.addAll(rawIds);
        } else {
            rawIds.forEach(id -> {
                if (rawMap.containsKey(id)) {
                    logicalIds.add(rawMap.get(id));
                }
            });
        }
        features.put(key, logicalIds);
        Map<String, String> logicalMap = new TreeMap<>();
        logicalIds.forEach(id -> logicalMap.put(id, blockOrItem ? rawMap.getOrDefault(id, id) : id));
        rawMap.forEach((k, v) -> {
            if ((!blockOrItem || !logicalIds.contains(k)) && !k.equals(v)) {
                aliases.putIfAbsent(k, v);
            }
        });
        aliases.entrySet().removeIf(e -> e.getKey().equals(e.getValue()));
        featureMaps.put(key, logicalMap);
        legacyAliasMaps.put(key, aliases);
    }

    private static Map<String, String> legacyMetaAliases(
            VersionSnapshot snap,
            String featureKey,
            Map<String, String> verToCur,
            Set<String> curIds,
            Set<String> latIds,
            Map<String, String> dfuOldToNew,
            Map<String, String> latToCur
    ) {
        MetadataCatalog meta = snap.catalogs().legacyMetadata();
        Map<String, String> raw = new TreeMap<>();
        if ("blocks".equals(featureKey)) {
            meta.blockStates().forEach((k, v) -> {
                if (v.containsKey(0)) {
                    raw.put(k, v.get(0).blockId());
                }
            });
        } else {
            meta.itemVariants().forEach((k, v) -> {
                if (v.containsKey(0)) {
                    raw.put(k, v.get(0));
                }
            });
        }
        Map<String, String> aliases = new TreeMap<>();
        boolean preFlat = LegacyCatalogs.preFlattening(snap.dataVersion());
        for (Map.Entry<String, String> entry : raw.entrySet()) {
            String target = entry.getValue();
            String mapped = curIds.contains(target) ? target : verToCur.get(target);
            if (mapped == null) {
                mapped = resolveViaDfu(target, curIds, latIds, dfuOldToNew, latToCur, preFlat);
            }
            if (mapped != null && curIds.contains(mapped) && !entry.getKey().equals(mapped)) {
                if ("tallgrass".equals(entry.getKey()) && curIds.contains("short_grass")) {
                    mapped = "short_grass";
                }
                aliases.put(entry.getKey(), mapped);
            }
        }
        return aliases;
    }

    private static String resolveViaDfu(
            String id,
            Set<String> curIds,
            Set<String> latIds,
            Map<String, String> dfuOldToNew,
            Map<String, String> latToCur,
            boolean preFlat
    ) {
        String renamed = dfuOldToNew.get(id);
        if (renamed != null) {
            if (curIds.contains(renamed)) {
                return renamed;
            }
            String downgraded = latToCur.get(renamed);
            if (downgraded != null) {
                return downgraded;
            }
        }
        if (!preFlat && curIds.contains(id)) {
            return id;
        }
        if (latIds.contains(id) && latToCur.containsKey(id)) {
            return latToCur.get(id);
        }
        return curIds.contains(id) ? id : null;
    }

    private static String resolveLootPath(String id, Set<String> curIds, Map<String, Set<String>> features, Map<String, Map<String, String>> lookups) {
        if (curIds.contains(id)) {
            return id;
        }
        int slash = id.indexOf('/');
        if (slash <= 0) {
            return null;
        }
        String prefix = id.substring(0, slash + 1);
        String suffix = id.substring(slash + 1);
        Set<String> candidates = new TreeSet<>();
        features.forEach((k, ids) -> {
            String mapped = ids.contains(suffix) ? lookups.getOrDefault(k, Map.of()).get(suffix) : null;
            if (mapped != null && curIds.contains(prefix + mapped)) {
                candidates.add(prefix + mapped);
            }
        });
        return candidates.size() == 1 ? candidates.iterator().next() : null;
    }

    private static String resolveSyntheticLoot(String lootId, Map<String, String> blockMap, Map<String, String> entityMap, Set<String> currentLoots) {
        if (lootId.startsWith("blocks/")) {
            String mapped = blockMap.get(lootId.substring("blocks/".length()));
            return mapped != null && currentLoots.contains("blocks/" + mapped) ? "blocks/" + mapped : null;
        }
        if (lootId.startsWith("entities/")) {
            String entityId = lootId.substring("entities/".length());
            String direct = entityMap.get(entityId);
            if (direct != null && currentLoots.contains("entities/" + direct)) {
                return "entities/" + direct;
            }
            Set<String> candidates = new TreeSet<>();
            entityMap.forEach((k, v) -> {
                if (MinecraftNaming.toSnakeId(k.replace(' ', '_')).equals(entityId) && currentLoots.contains("entities/" + v)) {
                    candidates.add("entities/" + v);
                }
            });
            return candidates.size() == 1 ? candidates.iterator().next() : null;
        }
        return null;
    }

    private static String resolveBidirectional(String id, String norm, Map<String, String> aliases, Set<String> curIds, boolean allowNorm) {
        String forward = aliases.getOrDefault(id, aliases.get(norm));
        if (forward != null && curIds.contains(forward)) {
            return forward;
        }
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            if (entry.getValue().equals(id) && curIds.contains(entry.getKey())) {
                return entry.getKey();
            }
        }
        return allowNorm && curIds.contains(norm) ? norm : null;
    }

    private static Map<String, String> buildCanonicalModelIndex(Set<String> currentModels) {
        Map<String, String> index = new LinkedHashMap<>();
        for (String curId : new TreeSet<>(currentModels)) {
            String canonical = canonicalModelId(curId);
            if (curId.equals(canonical)) {
                index.put(canonical, curId);
            } else {
                index.putIfAbsent(canonical, curId);
            }
        }
        return Map.copyOf(index);
    }

    private static String canonicalModelId(String id) {
        String alias = LEGACY_MODEL_ALIASES.get(id);
        if (alias != null) {
            return alias;
        }
        String prefix = id.startsWith("block/") ? "block/" : (id.startsWith("item/") ? "item/" : null);
        if (prefix == null) {
            return id;
        }
        String patterned = matchLegacyModelPattern(prefix, id.substring(prefix.length()));
        return patterned != null ? patterned : id;
    }

    private static String resolveSyntheticModel(
            String id,
            Map<String, String> blockMap,
            Map<String, String> itemMap,
            Set<String> currentModels,
            Map<String, String> canonicalModelToCurrent
    ) {
        String byCanonical = canonicalModelToCurrent.get(canonicalModelId(id));
        if (byCanonical != null) {
            return byCanonical;
        }
        String prefix = id.startsWith("block/") ? "block/" : (id.startsWith("item/") ? "item/" : null);
        if (prefix == null) {
            return null;
        }
        String leaf = id.substring(prefix.length());
        String mapped = ("block/".equals(prefix) ? blockMap : itemMap).get(leaf);
        String base = mapped != null ? mapped : leaf;
        if (currentModels.contains(prefix + base)) {
            return prefix + base;
        }
        if ("block/".equals(prefix)) {
            for (String suffix : BLOCK_MODEL_VARIANT_SUFFIXES) {
                if (currentModels.contains(prefix + base + suffix)) {
                    return prefix + base + suffix;
                }
            }
        }
        return null;
    }

    private static String matchLegacyModelPattern(String prefix, String leaf) {
        if (leaf.endsWith("_stained_hardened_clay")) {
            String color = leaf.substring(0, leaf.length() - "_stained_hardened_clay".length());
            return prefix + ("silver".equals(color) ? "light_gray" : color) + "_terracotta";
        }
        if (leaf.startsWith("silver_")) {
            return prefix + "light_gray_" + leaf.substring(7);
        }
        if ("item/".equals(prefix)) {
            if (leaf.startsWith("dye_")) {
                String color = leaf.substring(4);
                return prefix + ("silver".equals(color) ? "light_gray" : color) + "_dye";
            }
            if (leaf.endsWith("_monster_egg")) {
                String kind = leaf.substring(0, leaf.length() - "_monster_egg".length());
                String mappedKind = switch (kind) {
                    case "chiseled_brick" -> "chiseled_stone_bricks";
                    case "cracked_brick" -> "cracked_stone_bricks";
                    case "mossy_brick" -> "mossy_stone_bricks";
                    case "stone_brick" -> "stone_bricks";
                    default -> kind;
                };
                return prefix + "infested_" + mappedKind;
            }
        } else if ("block/".equals(prefix)) {
            if (leaf.startsWith("glass_")) {
                String color = leaf.substring(6);
                return prefix + ("silver".equals(color) ? "light_gray" : color) + "_stained_glass";
            }
            if (leaf.startsWith("hardened_clay_")) {
                String color = leaf.substring("hardened_clay_".length());
                return prefix + ("silver".equals(color) ? "light_gray" : color) + "_terracotta";
            }
            if (leaf.startsWith("infested_")) {
                return prefix + leaf.substring("infested_".length());
            }
            if (leaf.startsWith("double_")) {
                String rest = leaf.substring(7);
                if (rest.startsWith("fern_")) {
                    return prefix + "large_fern_" + rest.substring(5);
                }
                if (rest.startsWith("grass_")) {
                    return prefix + "tall_grass_" + rest.substring(6);
                }
                if (rest.startsWith("paeonia_")) {
                    return prefix + "peony_" + rest.substring(8);
                }
                if (rest.startsWith("rose_")) {
                    return prefix + "rose_bush_" + rest.substring(5);
                }
                if (rest.startsWith("syringa_")) {
                    return prefix + "lilac_" + rest.substring(8);
                }
                if (rest.startsWith("sunflower_")) {
                    return prefix + rest;
                }
            }
            if (leaf.endsWith("_bark")) {
                return prefix + leaf.substring(0, leaf.length() - 5) + "_wood";
            }
            if (leaf.endsWith("_log_side")) {
                return prefix + leaf.substring(0, leaf.length() - 5);
            }
            if (leaf.endsWith("_inner_stairs")) {
                return prefix + leaf.substring(0, leaf.length() - "_inner_stairs".length()) + "_stairs_inner";
            }
            if (leaf.endsWith("_outer_stairs")) {
                return prefix + leaf.substring(0, leaf.length() - "_outer_stairs".length()) + "_stairs_outer";
            }
            if (leaf.endsWith("_fence_gate_closed")) {
                return prefix + leaf.substring(0, leaf.length() - "_closed".length());
            }
            if (leaf.endsWith("_wall_gate_closed")) {
                return prefix + leaf.substring(0, leaf.length() - "_wall_gate_closed".length()) + "_fence_gate_wall";
            }
            if (leaf.endsWith("_wall_gate_open")) {
                return prefix + leaf.substring(0, leaf.length() - "_wall_gate_open".length()) + "_fence_gate_wall_open";
            }
            if (leaf.endsWith("_door_bottom")) {
                return prefix + leaf + "_left";
            }
            if (leaf.endsWith("_door_bottom_rh")) {
                return prefix + leaf.substring(0, leaf.length() - 3) + "_right";
            }
            if (leaf.endsWith("_door_top")) {
                return prefix + leaf + "_left";
            }
            if (leaf.endsWith("_door_top_rh")) {
                return prefix + leaf.substring(0, leaf.length() - 3) + "_right";
            }
        }
        return null;
    }

    private static Map<String, String> resolveComponents(VersionSnapshot snap, boolean isCurrent, DataEntries cur, DataEntries lat, DataDfuContext ctx) {
        Map<String, String> out = new TreeMap<>();
        if (isCurrent) {
            snap.catalogs().data().components().forEach(id -> out.put(id, id));
            return out;
        }
        Map<String, String> queried = ctx.componentResults().getOrDefault(snap.version(), Map.of());
        snap.catalogs().data().components().forEach(id -> {
            String target = resolveDataTarget(id, queried, lat.components(), cur.components(), ctx.latestComponentToCurrent(), false);
            if (target != null) {
                out.put(id, target);
            }
        });
        return out;
    }

    private static Map<String, String> resolveAttributes(VersionSnapshot snap, boolean isCurrent, DataEntries cur, DataEntries lat, DataDfuContext ctx) {
        Map<String, String> out = new TreeMap<>();
        if (isCurrent) {
            snap.catalogs().data().attributes().forEach(id -> out.put(id, id.replace('.', '/')));
            return out;
        }
        Map<String, String> queried = ctx.attributeResults().getOrDefault(snap.version(), Map.of());
        for (String id : snap.catalogs().data().attributes()) {
            String target = resolveDataTarget(id, queried, lat.attributes(), cur.attributes(), ctx.latestAttributeToCurrent(), true);
            if (target == null) {
                target = resolveDataTarget(id, ctx.aggregatedAttributeResults(), lat.attributes(), cur.attributes(), ctx.latestAttributeToCurrent(), true);
            }
            if (target == null && "horse.jump_strength".equals(id) && cur.attributes().contains("generic.jump_strength")) {
                target = "generic/jump_strength";
            }
            if (target != null) {
                out.put(id, target);
            }
        }
        return out;
    }

    private static Map<String, String> resolveProperties(
            VersionSnapshot snap,
            boolean isCurrent,
            DataEntries cur,
            Map<String, String> blockMap,
            Map<String, String> fluidMap
    ) {
        Map<String, String> out = new TreeMap<>();
        DataEntries data = snap.catalogs().data();
        if (isCurrent) {
            data.properties().forEach(p -> out.put(p, p));
        } else {
            for (String prop : data.properties()) {
                int slash = prop.lastIndexOf('/');
                String mappedBlock = slash > 0 ? blockMap.get(prop.substring(0, slash)) : null;
                if (mappedBlock != null) {
                    String exact = mappedBlock + "/" + prop.substring(slash + 1);
                    if (cur.properties().contains(exact) && shapeCompatible(data.propertyShapes().get(prop), cur.propertyShapes().get(exact))) {
                        out.put(prop, exact);
                    }
                }
            }
        }
        for (Map.Entry<String, String> entry : data.fluidPropertyShapes().entrySet()) {
            String id = entry.getKey();
            int slash = id.lastIndexOf('/');
            String mappedFluid = fluidMap.get(id.substring(0, slash));
            if (mappedFluid != null && entry.getValue().equals(cur.fluidPropertyShapes().get(mappedFluid + id.substring(slash)))) {
                String loc = DataEntries.fluidPropertyId(mappedFluid + id.substring(slash));
                out.put(DataEntries.fluidPropertyId(id), loc);
                if (!data.properties().contains(id)) {
                    out.put(id, loc);
                }
            }
        }
        return out;
    }

    private static Map<String, String> invertData(Set<String> curIds, Map<String, String> curToLat, boolean same, boolean attr) {
        Map<String, String> inv = new TreeMap<>();
        Set<String> ambiguous = new HashSet<>();
        for (String curId : new TreeSet<>(curIds)) {
            String latId = same ? curId : (curToLat.containsKey(curId) ? pickKey(curToLat.get(curId), curId) : curId);
            if (latId == null || ambiguous.contains(latId)) {
                continue;
            }
            String canonical = attr ? curId.replace('.', '/') : curId;
            String prev = inv.putIfAbsent(latId, canonical);
            if (prev != null && !prev.equals(canonical)) {
                inv.remove(latId);
                ambiguous.add(latId);
            }
        }
        return inv;
    }

    private static String pickKey(String result, String preferred) {
        if (result == null || result.isEmpty()) {
            return null;
        }
        String[] keys = result.split(",");
        return List.of(keys).contains(preferred) ? preferred : (keys.length == 1 ? keys[0] : null);
    }

    private static String resolveDataTarget(
            String oldId,
            Map<String, String> queried,
            Set<String> latIds,
            Set<String> curIds,
            Map<String, String> latToCur,
            boolean attr
    ) {
        List<String> latKeys = queried.containsKey(oldId)
                ? List.of(queried.getOrDefault(oldId, "").split(",")).stream().filter(k -> !k.isEmpty()).toList()
                : (latIds.contains(oldId) ? List.of(oldId) : List.of());
        Set<String> targets = new TreeSet<>();
        for (String k : latKeys) {
            String target = curIds.contains(k) ? (attr ? k.replace('.', '/') : k) : latToCur.get(k);
            if (target != null) {
                targets.add(target);
            }
        }
        return targets.size() == 1 ? targets.iterator().next() : (curIds.contains(oldId) ? (attr ? oldId.replace('.', '/') : oldId) : null);
    }

    private static boolean shapeCompatible(String a, String b) {
        if (a == null || b == null || a.equals(b)) {
            return true;
        }
        Set<String> vals = Set.of(b.split(","));
        return List.of(a.split(",")).stream().anyMatch(vals::contains);
    }

    private static Map<String, Set<String>> loadTagContents(
            File cache,
            VersionSnapshot snap,
            TagSpec spec,
            Map<String, Map<String, Set<String>>> cacheMap
    ) throws IOException {
        String key = snap.version() + "|" + spec.key();
        if (!cacheMap.containsKey(key)) {
            cacheMap.put(key, KeyCatalogs.loadTagContents(cache, snap, spec));
        }
        return cacheMap.get(key);
    }

    private static Set<String> resolveTagValues(Map<String, Set<String>> contents, String id, String version, String specKey, Set<String> visiting) {
        String key = MinecraftNaming.stripMinecraft(id);
        if (!visiting.add(key)) {
            throw new IllegalStateException("Cyclic tag reference '" + key + "' in " + version);
        }
        Set<String> values = contents.get(key);
        if (values == null) {
            visiting.remove(key);
            throw new IllegalStateException("Missing tag definition '" + key + "' in " + version);
        }
        Set<String> out = new TreeSet<>();
        try {
            for (String v : values) {
                if (v.startsWith("#")) {
                    out.addAll(resolveTagValues(contents, v.substring(1), version, specKey, visiting));
                } else {
                    out.add(MinecraftNaming.stripMinecraft(v));
                }
            }
        } finally {
            visiting.remove(key);
        }
        return out;
    }

    public record DataDfuContext(
            Map<String, Map<String, String>> componentResults,
            Map<String, Map<String, String>> attributeResults,
            Map<String, String> latestComponentToCurrent,
            Map<String, String> latestAttributeToCurrent,
            Map<String, String> aggregatedAttributeResults
    ) {}

    public record NormalizedResult(VersionSnapshot snapshot, VersionMappings mappings) {}

    public record VersionMappings(
            Map<String, Map<String, String>> featureMaps,
            Map<String, Map<String, String>> legacyAliasMaps,
            Map<String, String> compToCur,
            Map<String, String> attrToCur,
            Map<String, String> propToCur,
            Map<String, Map<String, String>> resourceMaps,
            Map<String, Map<String, String>> tagMaps,
            Map<String, String> resourceLocPrefixes
    ) {}

}
