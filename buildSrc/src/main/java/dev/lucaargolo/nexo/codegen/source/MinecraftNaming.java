package dev.lucaargolo.nexo.codegen.source;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.catalog.LegacyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.WorldCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.Manifest;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Predicate;

public final class MinecraftNaming {

    private static final String MCMETA_VERSIONS_URL = "https://raw.githubusercontent.com/misode/mcmeta/summary/versions/data.min.json";

    private static final Map<String, String> KEYWORD_REMAPS = Map.ofEntries(
            Map.entry("default", "standard"), Map.entry("break", "destroy"), Map.entry("void", "empty"), Map.entry("null", "none"),
            Map.entry("new", "fresh"), Map.entry("class", "kind"), Map.entry("switch", "toggle"), Map.entry("continue", "resume"),
            Map.entry("return", "back"), Map.entry("short", "brief"), Map.entry("long", "lengthy"), Map.entry("double", "dual"),
            Map.entry("float", "floating"), Map.entry("static", "still"), Map.entry("final", "end"), Map.entry("native", "builtin"),
            Map.entry("public", "open"), Map.entry("private", "closed"), Map.entry("protected", "guarded"), Map.entry("package", "bundle"),
            Map.entry("import", "bring"), Map.entry("super", "parent"), Map.entry("this", "self"), Map.entry("try", "attempt"),
            Map.entry("catch", "grab"), Map.entry("throw", "toss"), Map.entry("while", "during"), Map.entry("for", "loop"),
            Map.entry("if", "when"), Map.entry("else", "otherwise"), Map.entry("case", "variant"), Map.entry("true", "yes"), Map.entry("false", "no")
    );

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", "default",
            "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "goto", "if", "implements", "import",
            "instanceof", "int", "interface", "long", "native", "new", "package", "private", "protected", "public", "return",
            "short", "static", "strictfp", "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try",
            "void", "volatile", "while", "true", "false", "null"
    );

    private static final Set<String> COMMAND_METHOD_RESERVED = Set.of(
            "clone", "finalize", "getClass", "hashCode", "notify", "notifyAll", "toString", "wait"
    );

    private MinecraftNaming() {}

    public static String toMethodName(String id) {
        StringBuilder sb = new StringBuilder();
        for (String part : id.split("[^a-zA-Z0-9]+")) {
            if (part.isEmpty()) {
                continue;
            }
            if (sb.isEmpty()) {
                sb.append(part.toLowerCase(Locale.ROOT));
            } else {
                sb.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1).toLowerCase(Locale.ROOT));
            }
        }
        String name = sb.toString();
        if (name.isEmpty() || Character.isDigit(name.charAt(0))) {
            name = "_" + name;
        }
        return KEYWORD_REMAPS.getOrDefault(name, JAVA_KEYWORDS.contains(name) ? name + "_" : name);
    }

    public static String versionClassName(String version) {
        return "Minecraft" + compactSemver(version) + "Platform";
    }

    public static String versionMethodName(String version) {
        return "v" + compactSemver(version);
    }

    public static String stripMinecraft(String fullId) {
        return fullId.startsWith("minecraft:") ? fullId.substring(10) : fullId;
    }

    public static boolean isValidLocationPath(String value) {
        return value != null && value.matches("[a-zA-Z0-9._+-]+(/[a-zA-Z0-9._+-]+)*");
    }

    public static Map<String, String> assignMethodNames(Set<String> ids) {
        return assignNames(ids, Set.of());
    }

    public static Map<String, String> assignCommandMethodNames(Set<String> ids) {
        return assignNames(ids, COMMAND_METHOD_RESERVED);
    }

    public static String canonicalAttributeId(String resource) {
        String[] parts = resource.split("\\.", -1);
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (!sb.isEmpty()) {
                sb.append('.');
            }
            sb.append(toSnakeId(p));
        }
        return sb.toString();
    }

    public static String versionSortKey(String version) {
        StringBuilder sb = new StringBuilder();
        for (String part : version.split("\\.")) {
            sb.append(String.format(Locale.ROOT, "%05d.", Integer.parseInt(part)));
        }
        return sb.toString();
    }

    public static String legacyIdentifier(String name) {
        return toSnakeId(name.replace(' ', '_').replace('-', '_'));
    }

    public static String toSnakeId(String name) {
        StringBuilder sb = new StringBuilder();
        char prev = 0;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0 && (Character.isLowerCase(prev) || Character.isDigit(prev)) && sb.charAt(sb.length() - 1) != '_') {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(c));
            } else if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            } else if (c == '_' && !sb.isEmpty() && sb.charAt(sb.length() - 1) != '_') {
                sb.append('_');
            }
            prev = c;
        }
        return sb.toString().replaceAll("^_+|_+$", "");
    }

    public static List<VersionSnapshot> loadAllVersionSnapshots(
            File cache,
            Map<String, String> versionUrls,
            VersionSnapshot current,
            VersionSnapshot latest,
            ReleaseQualifications qualifications,
            List<String> releaseOrder
    ) throws Exception {
        String curVer = current.version();
        String latVer = latest.version();
        int latDv = latest.dataVersion();
        List<VersionSnapshot> snapshots = LegacyCatalogs.loadSnapshots(cache, versionUrls, qualifications.entries());

        File mcmetaCache = new File(cache, "mcmeta");
        Files.createDirectories(mcmetaCache.toPath());
        JsonArray mcmetaVersions = MinecraftDownloads.fetchJsonArrayCached(new File(mcmetaCache, "versions-" + latVer + ".json"), MCMETA_VERSIONS_URL);

        List<McmetaVersionEntry> releases = new ArrayList<>();
        for (JsonElement elem : mcmetaVersions) {
            JsonObject obj = elem.getAsJsonObject();
            if ("release".equals(obj.get("type").getAsString()) && obj.get("data_version").getAsInt() <= latDv) {
                releases.add(new McmetaVersionEntry(obj.get("id").getAsString(), obj.get("data_version").getAsInt(), obj.get("resource_pack_version").getAsInt()));
            }
        }
        releases.sort(Comparator.comparingInt(McmetaVersionEntry::dataVersion).thenComparing(McmetaVersionEntry::id));

        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            List<Future<VersionSnapshot>> futures = new ArrayList<>(releases.size());
            for (McmetaVersionEntry rel : releases) {
                futures.add(pool.submit(() -> {
                    if (rel.id().equals(curVer)) {
                        return current;
                    }
                    if (rel.id().equals(latVer)) {
                        return latest;
                    }
                    VersionCatalogs catalogs = MinecraftDownloads.loadMcmetaCatalogs(mcmetaCache, cache, versionUrls, rel.id(), rel.dataVersion());
                    return new VersionSnapshot(rel.id(), rel.dataVersion(), rel.assetVersion(), catalogs);
                }));
            }
            for (Future<VersionSnapshot> f : futures) {
                snapshots.add(f.get());
            }
        } finally {
            pool.shutdown();
        }
        if (snapshots.stream().noneMatch(s -> s.version().equals(curVer))) {
            snapshots.add(current);
        }
        if (snapshots.stream().noneMatch(s -> s.version().equals(latVer))) {
            snapshots.add(latest);
        }
        snapshots = LegacyCatalogs.populateHistoricalAttributes(cache, versionUrls, snapshots);
        snapshots = WorldCatalogs.populateWorlds(cache, versionUrls, snapshots);
        snapshots.sort(Comparator.comparingInt(s -> releaseOrder.indexOf(s.version())));
        return snapshots;
    }

    private static String compactSemver(String version) {
        String[] parts = version.split("\\.");
        if (parts.length < 2 || parts.length > 3) {
            throw new IllegalArgumentException("Expected 2- or 3-part Minecraft version: " + version);
        }
        return parts[0] + parts[1] + (parts.length == 3 ? parts[2] : "0");
    }

    private static Map<String, String> assignNames(Set<String> ids, Set<String> reserved) {
        Map<String, String> out = new LinkedHashMap<>();
        Set<String> used = new HashSet<>(reserved);
        for (String id : ids) {
            String m = toMethodName(id);
            String base = reserved.contains(m) ? m + "Command" : m;
            String cand = base;
            for (int s = 2; !used.add(cand); s++) {
                cand = base + "_" + s;
            }
            out.put(id, cand);
        }
        return out;
    }

    public record Qualification(String version, String artifactVersion) {}

    public record ReleaseQualifications(List<Qualification> entries, Map<String, String> aliases) {

        public ReleaseQualifications {
            entries = List.copyOf(entries);
            aliases = Collections.unmodifiableMap(new LinkedHashMap<>(aliases));
        }

        public List<VersionSnapshot> select(List<VersionSnapshot> evidence, Predicate<String> supportsArtifacts) {
            Map<String, VersionSnapshot> byVer = new HashMap<>();
            evidence.forEach(s -> byVer.put(s.version(), s));
            List<VersionSnapshot> selected = new ArrayList<>();
            for (Qualification e : this.entries) {
                VersionSnapshot snap = byVer.get(e.artifactVersion());
                if (snap != null) {
                    selected.add(snap);
                } else if (supportsArtifacts.test(e.artifactVersion())) {
                    throw new IllegalStateException("Missing artifact snapshot for " + e.version());
                }
            }
            return List.copyOf(selected);
        }

        public Map<String, String> lookupAliases() {
            Map<String, String> result = new LinkedHashMap<>(this.aliases);
            for (Qualification e : this.entries) {
                if (!e.version().equals(e.artifactVersion())) {
                    result.put(e.version(), e.artifactVersion());
                }
            }
            return Collections.unmodifiableMap(result);
        }

        public static List<String> parseVersions(String value) {
            if (value == null) {
                return List.of();
            }
            List<String> versions = new ArrayList<>();
            for (String token : value.split(",")) {
                if (!token.isBlank()) {
                    versions.add(token.trim());
                }
            }
            return List.copyOf(versions);
        }

        public static String latestVersion(List<String> versions) {
            String last = versions.get(versions.size() - 1);
            return "1.0.0".equals(last) ? "1.0" : last;
        }

        public static ReleaseQualifications load(Manifest manifest, String current, List<String> versions) {
            String latest = latestVersion(versions);
            Map<String, Integer> order = new HashMap<>();
            for (int i = 0; i < manifest.releases().size(); i++) {
                order.put(manifest.releases().get(i), i);
            }
            List<Qualification> entries = new ArrayList<>();
            Set<String> qualified = new HashSet<>();
            int prev = -1;
            for (String version : versions) {
                String artifact = "1.0.0".equals(version) ? "1.0" : version;
                Integer pos = order.get(artifact);
                if (!qualified.add(artifact) || pos == null || pos <= prev) {
                    throw new IllegalArgumentException("Invalid release qualification: " + version);
                }
                entries.add(new Qualification(version, artifact));
                prev = pos;
            }
            Map<String, String> aliases = new LinkedHashMap<>();
            String owner = null;
            for (String v : manifest.releases().subList(0, order.get(latest) + 1)) {
                if (qualified.contains(v)) {
                    owner = v;
                } else if (owner != null) {
                    aliases.put(v, owner);
                }
            }
            return new ReleaseQualifications(entries, aliases);
        }

    }

    private record McmetaVersionEntry(String id, int dataVersion, int assetVersion) {}

}
