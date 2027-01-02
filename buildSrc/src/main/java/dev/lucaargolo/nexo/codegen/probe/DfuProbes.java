package dev.lucaargolo.nexo.codegen.probe;

import dev.lucaargolo.nexo.codegen.catalog.MetadataCatalog.BlockState;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.FeatureSpec;
import dev.lucaargolo.nexo.codegen.catalog.LegacyCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.MinecraftProcess;
import org.gradle.api.logging.Logger;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public final class DfuProbes {

    private final MinecraftProcess process;
    private final Logger logger;

    public DfuProbes(MinecraftProcess process, Logger logger) {
        this.process = process;
        this.logger = logger;
    }

    public MetadataProbeResult resolveLegacyMetadata(
            File cache,
            String latestClasspath,
            int latestJava,
            int latestDataVersion,
            List<VersionSnapshot> snapshots
    ) throws IOException {
        Set<String> queries = new TreeSet<>();
        for (VersionSnapshot snap : snapshots) {
            if (!isDfuEligible(snap) || !LegacyCatalogs.preFlattening(snap.dataVersion())) {
                continue;
            }
            String prefix = snap.version() + ":" + snap.dataVersion();
            snap.catalogs().legacyMetadata().blockIds().forEach((b, id) -> queries.add(prefix + "\tBLOCK\t" + b + "\t" + id));
            Map<String, Set<Integer>> srcVars = snap.catalogs().legacyMetadata().sourceItemVariations();
            snap.catalogs().features().getOrDefault("items", Set.of()).forEach(item -> {
                String varArg = srcVars.getOrDefault(item, Set.of()).stream().map(Object::toString).collect(Collectors.joining(","));
                queries.add(prefix + "\tITEM\t" + item + "\t" + (varArg.isEmpty() ? "-" : varArg));
            });
        }
        if (queries.isEmpty()) {
            return new MetadataProbeResult(Map.of(), Map.of(), Map.of(), Map.of());
        }
        List<String> lines = runBatch(cache, "dfu-metadata-probe", "input.tsv", "output.tsv", latestJava, latestClasspath, "metadata", latestDataVersion, queries);
        Map<String, Map<String, Map<Integer, BlockState>>> blockStates = new HashMap<>();
        Map<String, Map<String, Map<Integer, String>>> itemVariants = new HashMap<>();
        Map<String, Map<String, Map<Integer, String>>> itemFallbacks = new HashMap<>();
        Map<String, Set<String>> damageItems = new TreeMap<>();
        for (String line : lines) {
            String[] p = line.split("\t", -1);
            if (p.length < 5) {
                continue;
            }
            if ("BLOCK".equals(p[1]) && p.length >= 6 && !p[4].isEmpty()) {
                blockStates.computeIfAbsent(p[0], k -> new TreeMap<>()).computeIfAbsent(p[2], k -> new TreeMap<>())
                        .put(Integer.parseInt(p[3]), parseBlockState(p[4], p[5]));
            } else if ("ITEM".equals(p[1]) && !p[4].isEmpty()) {
                int meta = Integer.parseInt(p[3]);
                itemVariants.computeIfAbsent(p[0], k -> new TreeMap<>()).computeIfAbsent(p[2], k -> new TreeMap<>()).put(meta, p[4]);
                if (p.length >= 6 && !p[5].isEmpty()) {
                    itemFallbacks.computeIfAbsent(p[0], k -> new TreeMap<>()).computeIfAbsent(p[2], k -> new TreeMap<>()).put(meta, p[5]);
                }
            } else if ("DAMAGE_ITEM".equals(p[1])) {
                damageItems.computeIfAbsent(p[0], k -> new TreeSet<>()).add(p[2]);
            }
        }
        return new MetadataProbeResult(blockStates, itemVariants, itemFallbacks, damageItems);
    }

    public DfuBatchResult resolveAllDfuRenames(
            File cache,
            String latestClasspath,
            int latestJava,
            int latestDataVersion,
            List<VersionSnapshot> snapshots,
            Map<String, Set<String>> latestRegs,
            Map<String, Map<String, Map<Integer, String>>> metaFlattening
    ) throws IOException {
        Set<String> queries = new TreeSet<>();
        for (VersionSnapshot snap : snapshots) {
            if (!isDfuEligible(snap) || snap.dataVersion() >= latestDataVersion) {
                continue;
            }
            for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
                if (spec.dfu() == null) {
                    continue;
                }
                Set<String> latestIds = latestRegs.get(spec.key());
                for (String id : snap.catalogs().features().get(spec.key())) {
                    if (!latestIds.contains(id) || LegacyCatalogs.preFlattening(snap.dataVersion())) {
                        queries.add(snap.version() + ":" + snap.dataVersion() + "\t" + spec.dfu() + "\t" + id);
                    }
                }
            }
        }
        if (queries.isEmpty()) {
            return new DfuBatchResult(Map.of(), metaFlattening);
        }
        Map<String, Map<String, Map<String, String>>> renames = new HashMap<>();
        for (String line : runBatch(cache, "dfu-probe-batch", "input.tsv", "output.tsv", latestJava, latestClasspath, "rename", latestDataVersion, queries)) {
            String[] p = line.split("\t", -1);
            if (p.length == 4) {
                renames.computeIfAbsent(p[0], k -> new HashMap<>()).computeIfAbsent(p[1], k -> new TreeMap<>()).put(p[2], p[3]);
            }
        }
        return new DfuBatchResult(renames, metaFlattening);
    }

    public Map<String, Map<String, Set<String>>> resolveDecorationBlockStates(List<VersionSnapshot> snapshots, MetadataProbeResult metadata) {
        Map<String, Map<String, Set<String>>> results = new HashMap<>();
        for (VersionSnapshot snap : snapshots) {
            if (!isDfuEligible(snap) || !LegacyCatalogs.preFlattening(snap.dataVersion())) {
                continue;
            }
            metadata.blockStates().getOrDefault(snap.version(), Map.of()).forEach((block, states) -> {
                Set<String> targets = new TreeSet<>();
                states.values().forEach(st -> targets.add(st.blockId()));
                if (!targets.isEmpty()) {
                    results.computeIfAbsent(snap.version(), k -> new TreeMap<>()).put(block, targets);
                }
            });
        }
        return results;
    }

    public Map<String, String> probeFluidProperties(File cache, String classpath, int javaMajor, String label) throws IOException {
        File dir = new File(cache, "dfu-data-probe");
        Files.createDirectories(dir.toPath());
        File out = new File(dir, "fluids-" + label + ".tsv");
        Files.deleteIfExists(out.toPath());
        run(dir, javaMajor, classpath, "fluids", out.getAbsolutePath());
        Map<String, String> result = new TreeMap<>();
        Files.readAllLines(out.toPath(), StandardCharsets.UTF_8).stream().map(l -> l.split("\t", -1))
                .filter(p -> p.length >= 4 && "FLUID".equals(p[0])).forEach(p -> result.put(p[1] + "/" + p[2], p[3]));
        return result;
    }

    public DataDfuResult resolveDataDfuRenames(
            File cache,
            String latestClasspath,
            int latestJava,
            int latestDataVersion,
            String currentVersion,
            List<VersionSnapshot> snapshots,
            DataEntries latestData
    ) throws IOException {
        Set<String> queries = new TreeSet<>();
        for (VersionSnapshot snap : snapshots) {
            if (!isDfuEligible(snap) || snap.dataVersion() >= latestDataVersion) {
                continue;
            }
            boolean isCur = snap.version().equals(currentVersion);
            String prefix = snap.version() + ":" + snap.dataVersion();
            snap.catalogs().data().components().stream().filter(id -> isCur || !latestData.components().contains(id))
                    .forEach(id -> queries.add(prefix + "\tCOMPONENT\t" + id));
            snap.catalogs().data().attributes().stream().filter(id -> isCur || !latestData.attributes().contains(id))
                    .forEach(id -> queries.add(prefix + "\tATTRIBUTE\t" + id));
        }
        if (queries.isEmpty()) {
            return new DataDfuResult(Map.of(), Map.of());
        }
        Map<String, Map<String, String>> comps = new HashMap<>();
        Map<String, Map<String, String>> attrs = new HashMap<>();
        for (String line : runBatch(cache, "dfu-data-probe", "data-input.tsv", "data-output.tsv", latestJava, latestClasspath, "data", latestDataVersion, queries)) {
            String[] p = line.split("\t", -1);
            if (p.length >= 4) {
                ("COMPONENT".equals(p[1]) ? comps : attrs).computeIfAbsent(p[0], k -> new TreeMap<>()).put(p[2], p[3]);
            }
        }
        return new DataDfuResult(comps, attrs);
    }

    private List<String> runBatch(
            File cache,
            String dirName,
            String inName,
            String outName,
            int javaVer,
            String cp,
            String mode,
            int targetDv,
            Set<String> queries
    ) throws IOException {
        File dir = new File(cache, dirName);
        Files.createDirectories(dir.toPath());
        File inFile = new File(dir, inName);
        File outFile = new File(dir, outName);
        Files.write(inFile.toPath(), queries, StandardCharsets.UTF_8);
        Files.deleteIfExists(outFile.toPath());
        this.logger.lifecycle("Running DFU {} probe ({} queries -> {})...", mode, queries.size(), targetDv);
        run(dir, javaVer, cp, mode, Integer.toString(targetDv), inFile.getAbsolutePath(), outFile.getAbsolutePath());
        return outFile.isFile() ? Files.readAllLines(outFile.toPath(), StandardCharsets.UTF_8) : List.of();
    }

    private void run(File probeDir, int javaVersion, String minecraftClasspath, String mode, String... arguments) throws IOException {
        File codeSource;
        try {
            codeSource = new File(DfuProbeMain.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        } catch (URISyntaxException e) {
            throw new IOException("Could not locate DfuProbeMain", e);
        }
        String[] cmd = new String[4 + arguments.length];
        cmd[0] = "-cp";
        cmd[1] = codeSource.getAbsolutePath() + File.pathSeparator + minecraftClasspath;
        cmd[2] = DfuProbeMain.class.getName();
        cmd[3] = mode;
        System.arraycopy(arguments, 0, cmd, 4, arguments.length);
        this.process.run(probeDir, javaVersion, cmd);
    }

    private static boolean isDfuEligible(VersionSnapshot snap) {
        return snap.dataVersion() >= 0 && MinecraftNaming.versionSortKey(snap.version()).compareTo(MinecraftNaming.versionSortKey("1.7.2")) >= 0;
    }

    private static BlockState parseBlockState(String targetId, String encoded) {
        Map<String, String> props = new TreeMap<>();
        if (!encoded.isEmpty()) {
            for (String entry : encoded.split(";")) {
                int eq = entry.indexOf('=');
                if (eq > 0) {
                    props.put(entry.substring(0, eq), entry.substring(eq + 1));
                }
            }
        }
        return new BlockState(targetId, props);
    }

    public record DfuBatchResult(Map<String, Map<String, Map<String, String>>> renames, Map<String, Map<String, Map<Integer, String>>> metaFlattening) {}

    public record MetadataProbeResult(
            Map<String, Map<String, Map<Integer, BlockState>>> blockStates,
            Map<String, Map<String, Map<Integer, String>>> itemVariants,
            Map<String, Map<String, Map<Integer, String>>> itemFallbacks,
            Map<String, Set<String>> damageItems
    ) {}

    public record DataDfuResult(Map<String, Map<String, String>> componentResults, Map<String, Map<String, String>> attributeResults) {}

}
