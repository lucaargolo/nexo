package dev.lucaargolo.nexo.codegen.source;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.MetadataCatalog;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameClassInfo;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.FeatureSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.ResourceSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.WorldCatalogs;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes;
import org.gradle.api.logging.Logger;
import org.gradle.jvm.toolchain.JavaLanguageVersion;
import org.gradle.jvm.toolchain.JavaToolchainService;
import org.gradle.process.ExecOperations;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class MinecraftDownloads {

    private static final String MANIFEST_URL = "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";
    private static final String MCMETA_SUMMARY_BASE = "https://raw.githubusercontent.com/misode/mcmeta/%s-summary/";
    private static final String REGISTRIES_REPORT = "generated/reports/registries.json";
    private static final String BLOCKS_REPORT = "generated/reports/blocks.json";
    private static final String CORE_SHADER_PREFIX = "assets/minecraft/shaders/core/";
    private static final String PROGRAM_SHADER_PREFIX = "assets/minecraft/shaders/program/";
    private static final String TAB_CLASS = "net.minecraft.world.item.CreativeModeTab";
    private static final String TABS_CLASS = "net.minecraft.world.item.CreativeModeTabs";
    private static final List<String> TAB_LABEL_CLASSES = List.of(TAB_CLASS, "net.minecraft.item.ItemGroup", "net.minecraft.creativetab.CreativeTabs");

    public static final String MCP_MAVEN_BASE = "https://maven.minecraftforge.net/de/oceanlabs/mcp/";
    public static final int MCMETA_1_14_DATA_VERSION = 1952;
    public static final int MCMETA_1_16_1_DATA_VERSION = 2567;

    private MinecraftDownloads() {}

    // --- Downloads & Manifest ---

    public static Manifest loadManifest(File cache, String... requiredVersions) throws IOException {
        File file = new File(cache, "version_manifest_v2.json");
        JsonObject manifest = file.isFile() ? readJson(file) : null;
        if (manifest == null || !containsVersions(manifest, requiredVersions)) {
            downloadFile(MANIFEST_URL, file);
            manifest = readJson(file);
        }
        Map<String, String> urls = new HashMap<>();
        List<String> releases = new ArrayList<>();
        for (JsonElement el : manifest.getAsJsonArray("versions")) {
            JsonObject e = el.getAsJsonObject();
            String id = e.get("id").getAsString();
            urls.put(id, e.get("url").getAsString());
            if ("release".equals(e.get("type").getAsString()) || "1.5".equals(id)) {
                releases.add(id);
            }
        }
        Collections.reverse(releases);
        return new Manifest(manifest.getAsJsonObject("latest").get("release").getAsString(), Map.copyOf(urls), List.copyOf(releases));
    }

    public static JsonObject versionMeta(File cache, String version, Map<String, String> versionUrls) throws IOException {
        String url = versionUrls.get(version);
        if (url == null) {
            throw new IllegalStateException("Missing version metadata URL for " + version);
        }
        String rel = "meta-" + version + ".json";
        String[] segs = URI.create(url).getPath().split("/");
        if (segs.length >= 3 && "packages".equals(segs[segs.length - 3]) && segs[segs.length - 2].matches("[0-9a-f]{40}")) {
            return readJson(cachedDownloadVerified(cache, rel, url, segs[segs.length - 2]));
        }
        return fetchJsonCached(new File(cache, rel), url);
    }

    public static File cachedDownload(File cache, String relative, String url) throws IOException {
        File file = new File(cache, relative);
        if (!file.exists()) {
            downloadFile(url, file);
        }
        return file;
    }

    public static File cachedDownloadVerified(File cache, String relative, String url, String sha1) throws IOException {
        File file = new File(cache, relative);
        if (file.isFile() && sha1Hex(file).equalsIgnoreCase(sha1)) {
            return file;
        }
        Path parent = file.toPath().getParent();
        Files.createDirectories(parent);
        Path tmp = Files.createTempFile(parent, file.getName() + ".", ".tmp");
        try {
            try (InputStream in = URI.create(url).toURL().openStream()) {
                Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
            }
            if (!sha1Hex(tmp.toFile()).equalsIgnoreCase(sha1)) {
                throw new IOException("SHA-1 mismatch for " + relative);
            }
            Files.move(tmp, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return file;
        } finally {
            Files.deleteIfExists(tmp);
        }
    }

    public static File legacyServerJar(File cache, String version, JsonObject meta) throws IOException {
        JsonObject srv = meta.getAsJsonObject("downloads").getAsJsonObject("server");
        return cachedDownloadVerified(cache, "server-" + version + ".jar", srv.get("url").getAsString(), srv.get("sha1").getAsString());
    }

    public static File legacyClientJar(File cache, String version, JsonObject meta) throws IOException {
        JsonObject cli = meta.getAsJsonObject("downloads").getAsJsonObject("client");
        return cachedDownloadVerified(cache, "client-" + version + ".jar", cli.get("url").getAsString(), cli.get("sha1").getAsString());
    }

    public static Set<String> readZipEntryNames(File zipFile) throws IOException {
        Set<String> names = new HashSet<>();
        try (ZipFile zip = new ZipFile(zipFile)) {
            zip.stream().map(ZipEntry::getName).forEach(names::add);
        }
        return names;
    }

    public static byte[] readZipBytes(File zipFile, String entryName) throws IOException {
        try (ZipFile zip = new ZipFile(zipFile)) {
            return readEntry(zip, entryName);
        }
    }

    public static byte[] readEntry(ZipFile zip, String name) throws IOException {
        ZipEntry e = zip.getEntry(name);
        if (e == null) {
            throw new IOException("Missing " + name + " in " + zip.getName());
        }
        return readEntry(zip, e);
    }

    public static byte[] readEntry(ZipFile zip, ZipEntry entry) throws IOException {
        try (InputStream in = zip.getInputStream(entry)) {
            return in.readAllBytes();
        }
    }

    public static File mcpConfigZip(File cache, String mcpVersion) throws IOException {
        String url = MCP_MAVEN_BASE + "mcp_config/" + mcpVersion + "/mcp_config-" + mcpVersion + ".zip";
        String rel = "mappings/mcp_config/" + mcpVersion + ".zip";
        return "1.13.2".equals(mcpVersion)
                ? cachedDownloadVerified(cache, rel, url, "b2e3d59e19521e1040e11d97db22d41bb9065a38")
                : cachedDownload(cache, rel, url);
    }

    public static JsonObject fetchJsonCached(File file, String url) throws IOException {
        if (!file.exists()) {
            downloadFile(url, file);
        }
        return readJson(file);
    }

    public static JsonArray fetchJsonArrayCached(File file, String url) throws IOException {
        if (!file.exists()) {
            downloadFile(url, file);
        }
        try (var r = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(r).getAsJsonArray();
        }
    }

    public static JsonObject readJson(File file) throws IOException {
        try (var r = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(r).getAsJsonObject();
        }
    }

    public static JsonObject readJsonBytes(byte[] bytes) {
        return JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonObject();
    }

    public static void downloadFile(String url, File target) throws IOException {
        Files.createDirectories(target.toPath().getParent());
        File tmp = new File(target.getParentFile(), target.getName() + ".tmp");
        try (InputStream in = URI.create(url).toURL().openStream()) {
            Files.copy(in, tmp.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
        Files.move(tmp.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    public static String sha1Hex(File file) throws IOException {
        return hashHex("SHA-1", Files.readAllBytes(file.toPath()));
    }

    public static String sha256Hex(byte[] bytes) {
        return hashHex("SHA-256", bytes);
    }

    public static String sha256Hex(File file) throws IOException {
        return sha256Hex(Files.readAllBytes(file.toPath()));
    }

    public static String sha256Hex(String text) {
        return sha256Hex(text.getBytes(StandardCharsets.UTF_8));
    }

    // --- Reports & Mcmeta Catalogs ---

    public static LoadedRelease loadCurrentRelease(
            MinecraftProcess process,
            DfuProbes probes,
            Logger logger,
            File cache,
            String version,
            int javaVersion,
            Set<File> classpathFiles,
            String classpath,
            Map<String, String> versionUrls
    ) throws IOException {
        File mcJar = findMinecraftJar(classpathFiles);
        File runDir = new File(cache, "current-" + version);
        if (!new File(runDir, REGISTRIES_REPORT).exists()) {
            Files.createDirectories(runDir.toPath());
            logger.lifecycle("Running Minecraft {} data generator...", version);
            process.run(runDir, javaVersion, "-cp", classpath, "net.minecraft.data.Main", "--reports");
        }
        JsonObject meta = versionUrls.containsKey(version) ? versionMeta(cache, version, versionUrls) : null;
        return readReportRelease(probes, cache, version, javaVersion, classpath, runDir, mcJar, mcJar, meta, "current");
    }

    public static LoadedRelease loadLatestRelease(
            MinecraftProcess process,
            DfuProbes probes,
            Logger logger,
            File cache,
            String version,
            Map<String, String> versionUrls
    ) throws IOException {
        JsonObject meta = versionMeta(cache, version, versionUrls);
        JsonObject dl = meta.getAsJsonObject("downloads");
        int javaVer = meta.has("javaVersion") ? meta.getAsJsonObject("javaVersion").get("majorVersion").getAsInt() : 21;
        File serverJar = cachedDownload(cache, "server-" + version + ".jar", dl.getAsJsonObject("server").get("url").getAsString());
        File clientJar = cachedDownload(cache, "client-" + version + ".jar", dl.getAsJsonObject("client").get("url").getAsString());
        File runDir = new File(cache, "run-" + version);
        if (!new File(runDir, REGISTRIES_REPORT).exists()) {
            Files.createDirectories(runDir.toPath());
            logger.lifecycle("Running Minecraft {} data generator with Java {}...", version, javaVer);
            process.run(runDir, javaVer, "-DbundlerMainClass=net.minecraft.data.Main", "-jar", serverJar.getAbsolutePath(), "--reports");
        }
        File mcJar = new File(runDir, "versions/" + version + "/server-" + version + ".jar");
        List<String> cp = new ArrayList<>(List.of(mcJar.getAbsolutePath()));
        File libsDir = new File(runDir, "libraries");
        if (libsDir.exists()) {
            try (Stream<Path> walk = Files.walk(libsDir.toPath())) {
                walk.filter(p -> Files.isRegularFile(p) && p.getFileName().toString().endsWith(".jar"))
                        .sorted(Comparator.comparing(Path::toString)).forEach(p -> cp.add(p.toAbsolutePath().toString()));
            }
        }
        return readReportRelease(probes, cache, version, javaVer, String.join(File.pathSeparator, cp), runDir, mcJar, clientJar, meta, "latest");
    }

    public static VersionCatalogs loadMcmetaCatalogs(
            File mcmetaCache,
            File cache,
            Map<String, String> versionUrls,
            String version,
            int dataVersion
    ) throws IOException {
        File verDir = new File(mcmetaCache, version);
        Files.createDirectories(verDir.toPath());
        String base = String.format(Locale.ROOT, MCMETA_SUMMARY_BASE, version);
        JsonObject registries = fetchJsonCached(new File(verDir, "registries.json"), base + "registries/data.min.json");
        JsonObject blocks = fetchJsonCached(new File(verDir, "blocks.json"), base + "blocks/data.min.json");

        Map<String, Set<String>> features = new LinkedHashMap<>();
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            Set<String> ids = new TreeSet<>();
            if ("structures".equals(spec.key())) {
                ids.addAll(WorldCatalogs.loadSummaryStructures(cache, version, registries, versionUrls));
            } else if (spec.mcmetaKey() != null) {
                addArrayIds(registries, resolveMcmetaKey(registries, spec.mcmetaKey()), ids);
            }
            features.put(spec.key(), ids);
        }
        if (features.get("itemCategories").isEmpty()) {
            features.put("itemCategories", loadItemCategories(cache, versionUrls, version));
        }

        Set<String> comps = new TreeSet<>();
        Set<String> attrs = new TreeSet<>();
        addArrayIds(registries, "data_component_type", comps);
        addArrayIds(registries, "attribute", attrs);
        Set<String> props = new TreeSet<>();
        Map<String, String> propShapes = new TreeMap<>();
        blocks.entrySet().forEach(be -> {
            if (be.getValue().isJsonArray() && !be.getValue().getAsJsonArray().isEmpty() && be.getValue().getAsJsonArray().get(0).isJsonObject()) {
                addBlockProperties(MinecraftNaming.stripMinecraft(be.getKey()), be.getValue().getAsJsonArray().get(0).getAsJsonObject(), props, propShapes);
            }
        });
        Map<String, Set<String>> resources = new LinkedHashMap<>();
        for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
            Set<String> ids = new TreeSet<>();
            addArrayIds(registries, spec.mcmetaKey(), ids);
            if ("fonts".equals(spec.key())) {
                ids.removeIf(id -> id.isEmpty() || id.startsWith("include/"));
            } else {
                ids.remove("");
            }
            resources.put(spec.key(), ids);
        }
        if (versionUrls.containsKey(version)) {
            collectAssetIndexResources(cache, version, fetchJsonCached(new File(cache, "meta-" + version + ".json"), versionUrls.get(version)), resources);
        }
        Map<String, String> prefixes = new LinkedHashMap<>();
        collectArchiveResources(legacyClientJar(cache, version, versionMeta(cache, version, versionUrls)), version, Map.of("shaders", resources.get("shaders")), prefixes);
        return new VersionCatalogs(
                features, new DataEntries(comps, attrs, props, propShapes, Map.of()),
                resources, KeyCatalogs.loadMcmetaTagIds(cache, version, registries), MetadataCatalog.EMPTY, prefixes
        );
    }

    // --- Resources, Assets & Creative Tabs ---

    public static JsonObject cachedAssetIndex(File cache, String version, JsonObject versionMeta) throws IOException {
        JsonObject ai = versionMeta.getAsJsonObject("assetIndex");
        return readJson(cachedDownloadVerified(cache, "asset-index-" + version + ".json", ai.get("url").getAsString(), ai.get("sha1").getAsString()));
    }

    public static void collectAssetIndexResources(File cache, String version, JsonObject versionMeta, Map<String, Set<String>> resources) throws IOException {
        JsonObject objects = cachedAssetIndex(cache, version, versionMeta).getAsJsonObject("objects");
        boolean unnamespaced = objects.keySet().stream().noneMatch(k -> k.startsWith("minecraft/") || k.startsWith("assets/minecraft/"));
        for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
            Set<String> target = resources.get(spec.key());
            String prefix = spec.assetPrefix();
            if (target == null || prefix == null) {
                continue;
            }
            for (String key : objects.keySet()) {
                String rel = key.startsWith(prefix) ? key.substring(prefix.length())
                        : (prefix.startsWith("assets/") && key.startsWith(prefix.substring(7)) ? key.substring(prefix.length() - 7)
                        : (unnamespaced && prefix.startsWith("assets/minecraft/") && key.startsWith(prefix.substring(17)) ? key.substring(prefix.length() - 17) : null));
                String id = rel == null ? null : normalizeResourceId(spec, rel);
                if (id != null) {
                    target.add(id);
                }
            }
        }
    }

    public static void collectArchiveResources(
            File jarFile,
            String version,
            Map<String, Set<String>> resources,
            Map<String, String> resourceLocPrefixes
    ) throws IOException {
        boolean legacy = MinecraftNaming.versionSortKey(version).compareTo(MinecraftNaming.versionSortKey("1.6")) < 0;
        ResourceSpec shaderSpec = VersionSnapshot.RESOURCE_SPECS.stream().filter(s -> "shaders".equals(s.key())).findFirst().orElseThrow();
        Set<String> coreShaders = new TreeSet<>();
        Set<String> progShaders = new TreeSet<>();
        try (ZipFile zip = new ZipFile(jarFile)) {
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                if (e.isDirectory()) {
                    continue;
                }
                String name = e.getName();
                if (legacy && name.startsWith("lang/") && name.endsWith(".lang") && resources.containsKey("languages")) {
                    resources.get("languages").add(name.substring(5, name.length() - 5).toLowerCase(Locale.ROOT));
                } else if (legacy && name.endsWith(".png") && !name.startsWith("assets/minecraft/")
                        && !name.startsWith("META-INF/") && resources.containsKey("images")) {
                    resources.get("images").add(name.substring(0, name.length() - 4).toLowerCase(Locale.ROOT));
                } else if (name.startsWith(CORE_SHADER_PREFIX)) {
                    String id = normalizeResourceId(shaderSpec, name.substring(CORE_SHADER_PREFIX.length()));
                    if (id != null) {
                        coreShaders.add(id);
                    }
                } else if (name.startsWith(PROGRAM_SHADER_PREFIX) && name.endsWith(".json")) {
                    String id = name.substring(PROGRAM_SHADER_PREFIX.length(), name.length() - 5);
                    if (!id.isEmpty()) {
                        progShaders.add(id);
                    }
                } else {
                    for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
                        if (!"shaders".equals(spec.key()) && spec.assetPrefix() != null
                                && name.startsWith(spec.assetPrefix()) && resources.containsKey(spec.key())) {
                            String id = normalizeResourceId(spec, name.substring(spec.assetPrefix().length()));
                            if (id != null) {
                                resources.get(spec.key()).add(id);
                            }
                        }
                    }
                }
            }
        }
        Set<String> shaderTarget = resources.get("shaders");
        if (shaderTarget != null && (!coreShaders.isEmpty() || !progShaders.isEmpty())) {
            boolean useCore = !coreShaders.isEmpty();
            shaderTarget.addAll(useCore ? coreShaders : progShaders);
            if (resourceLocPrefixes != null) {
                resourceLocPrefixes.put("shaders", useCore ? "shaders/core/" : "shaders/program/");
            }
        }
    }

    public static List<VersionSnapshot> applySyntheticResourceIndex(List<VersionSnapshot> snapshots) {
        int firstModelsDv = snapshots.stream().filter(s -> !s.catalogs().resources().getOrDefault("models", Set.of()).isEmpty())
                .mapToInt(VersionSnapshot::dataVersion).min().orElseThrow();
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            VersionCatalogs c = snap.catalogs();
            Map<String, Set<String>> res = c.resources();
            TreeSet<String> models = new TreeSet<>(res.getOrDefault("models", Set.of()));
            if (snap.dataVersion() < firstModelsDv) {
                c.features().getOrDefault("blocks", Set.of()).forEach(b -> models.add("block/" + b));
                c.features().getOrDefault("items", Set.of()).forEach(i -> models.add("item/" + i));
            }
            TreeSet<String> fonts = new TreeSet<>(res.getOrDefault("fonts", Set.of()));
            res.getOrDefault("images", Set.of()).forEach(img -> {
                if ("font/ascii".equals(img) || "font/default".equals(img)) {
                    fonts.add("default");
                } else if ("font/ascii_sga".equals(img) || "font/alternate".equals(img)) {
                    fonts.add("alt");
                } else if (img.startsWith("font/unicode_page_") || img.startsWith("font/glyph_")) {
                    fonts.add("uniform");
                }
            });
            if (models.equals(res.getOrDefault("models", Set.of())) && fonts.equals(res.getOrDefault("fonts", Set.of()))) {
                result.add(snap);
            } else {
                Map<String, Set<String>> updated = new LinkedHashMap<>();
                res.forEach((k, v) -> updated.put(k, Collections.unmodifiableSortedSet(new TreeSet<>(v))));
                updated.put("models", Collections.unmodifiableSortedSet(models));
                updated.put("fonts", Collections.unmodifiableSortedSet(fonts));
                result.add(new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(),
                        new VersionCatalogs(c.features(), c.data(), Collections.unmodifiableMap(updated), c.tags(), c.legacyMetadata(), c.resourceLocPrefixes())));
            }
        }
        return Collections.unmodifiableList(result);
    }

    public static Set<String> loadItemCategories(File cache, Map<String, String> versionUrls, String version) throws IOException {
        ReleaseMappings mappings = ReleaseMappings.load(cache, versionUrls, version);
        GameClassInfo tabs = mappings.index().classes().get(TABS_CLASS);
        if (tabs != null) {
            Set<String> ids = new TreeSet<>();
            tabs.fieldTypes().forEach((name, type) -> {
                if (TAB_CLASS.equals(type)) {
                    ids.add(MinecraftNaming.toSnakeId(name));
                }
            });
            return ids;
        }
        for (String cls : TAB_LABEL_CLASSES) {
            String entry = mappings.internalName(cls);
            if (entry != null) {
                Set<String> ids = new TreeSet<>();
                readTabConstructorLabels(mappings.clientJar(), entry).forEach(l -> ids.add(MinecraftNaming.toSnakeId(l)));
                return ids;
            }
        }
        throw new IOException("Missing mapped creative tab class in " + version);
    }

    // --- Internal Helpers ---

    private static LoadedRelease readReportRelease(
            DfuProbes probes,
            File cache,
            String version,
            int javaVersion,
            String classpath,
            File runDir,
            File minecraftJar,
            File resourceJar,
            JsonObject meta,
            String label
    ) throws IOException {
        JsonObject registries = readJson(new File(runDir, REGISTRIES_REPORT));
        Map<String, Set<String>> features = new LinkedHashMap<>();
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            Set<String> ids = new TreeSet<>();
            if (spec.reg() != null && registries.has(spec.reg())) {
                registries.getAsJsonObject(spec.reg()).getAsJsonObject("entries").keySet().forEach(id -> ids.add(MinecraftNaming.stripMinecraft(id)));
            } else if (spec.jarPrefix() != null) {
                try (ZipFile zip = new ZipFile(minecraftJar)) {
                    zip.stream().map(ZipEntry::getName).filter(n -> n.startsWith(spec.jarPrefix()) && n.endsWith(".json"))
                            .forEach(n -> ids.add(n.substring(spec.jarPrefix().length(), n.length() - 5)));
                }
            }
            features.put(spec.key(), ids);
        }
        Map<String, Set<String>> resources = new LinkedHashMap<>();
        VersionSnapshot.RESOURCE_SPECS.forEach(s -> resources.put(s.key(), new TreeSet<>()));
        Map<String, String> prefixes = new LinkedHashMap<>();
        collectArchiveResources(resourceJar, version, resources, prefixes);
        if (meta != null) {
            collectAssetIndexResources(cache, version, meta, resources);
        }
        Set<String> comps = new TreeSet<>();
        Set<String> attrs = new TreeSet<>();
        addReportRegistryIds(registries, "minecraft:data_component_type", comps);
        addReportRegistryIds(registries, "minecraft:attribute", attrs);
        Set<String> props = new TreeSet<>();
        Map<String, String> propShapes = new TreeMap<>();
        File blocksFile = new File(runDir, BLOCKS_REPORT);
        if (blocksFile.exists()) {
            readJson(blocksFile).entrySet().forEach(be -> {
                JsonObject p = be.getValue().getAsJsonObject().getAsJsonObject("properties");
                if (p != null) {
                    addBlockProperties(MinecraftNaming.stripMinecraft(be.getKey()), p, props, propShapes);
                }
            });
        }
        DataEntries data = new DataEntries(comps, attrs, props, propShapes, Map.copyOf(probes.probeFluidProperties(cache, classpath, javaVersion, label)));
        VersionCatalogs catalogs = new VersionCatalogs(features, data, resources, KeyCatalogs.readReportTagIds(registries, minecraftJar), MetadataCatalog.EMPTY, prefixes);
        JsonObject vjson = readJsonBytes(readZipBytes(minecraftJar, "version.json"));
        JsonElement pv = vjson.get("pack_version");
        int assetVer = pv.isJsonPrimitive() ? pv.getAsInt()
                : pv.getAsJsonObject().get(pv.getAsJsonObject().has("resource") ? "resource" : "resource_major").getAsInt();
        return new LoadedRelease(new VersionSnapshot(version, vjson.get("world_version").getAsInt(), assetVer, catalogs), javaVersion, classpath);
    }

    private static void addReportRegistryIds(JsonObject registries, String key, Set<String> target) {
        if (registries.has(key)) {
            registries.getAsJsonObject(key).getAsJsonObject("entries").keySet().forEach(id -> target.add(MinecraftNaming.stripMinecraft(id)));
        }
    }

    private static void addArrayIds(JsonObject registries, String key, Set<String> target) {
        if (key != null && registries.has(key) && registries.get(key).isJsonArray()) {
            registries.getAsJsonArray(key).forEach(e -> target.add(MinecraftNaming.stripMinecraft(e.getAsString())));
        }
    }

    private static void addBlockProperties(String blockId, JsonObject propsObj, Set<String> props, Map<String, String> propShapes) {
        propsObj.entrySet().forEach(pe -> {
            String prop = blockId + "/" + pe.getKey();
            props.add(prop);
            if (pe.getValue().isJsonArray()) {
                propShapes.putIfAbsent(prop, CatalogMappings.shapeSignatureFromJsonArray(pe.getValue().getAsJsonArray()));
            }
        });
    }

    private static File findMinecraftJar(Set<File> files) throws IOException {
        for (File f : files) {
            if (f.isFile() && f.getName().endsWith(".jar")) {
                try (ZipFile zip = new ZipFile(f)) {
                    if (zip.getEntry("version.json") != null) {
                        return f;
                    }
                }
            }
        }
        throw new IllegalStateException("Could not locate Minecraft resources JAR with version.json on :common classpath");
    }

    private static String resolveMcmetaKey(JsonObject registries, String canonicalKey) {
        if (registries.has(canonicalKey)) {
            return canonicalKey;
        }
        int slash = canonicalKey.lastIndexOf('/');
        if (slash < 0 || slash == canonicalKey.length() - 1) {
            return null;
        }
        String leaf = canonicalKey.substring(slash + 1);
        if (registries.has(leaf)) {
            return leaf;
        }
        List<String> matches = registries.keySet().stream().filter(k -> k.endsWith("/" + leaf)).toList();
        return matches.size() == 1 ? matches.get(0) : null;
    }

    private static String normalizeResourceId(ResourceSpec spec, String relPath) {
        Matcher m = spec.extPattern().matcher(relPath);
        if (!m.find()) {
            return null;
        }
        String id = m.replaceFirst("");
        if (id.isEmpty() || ("fonts".equals(spec.key()) && id.startsWith("include/"))) {
            return null;
        }
        if ("languages".equals(spec.key())) {
            id = id.toLowerCase(Locale.ROOT);
            return "deprecated".equals(id) ? null : id;
        }
        if ("images".equals(spec.key())) {
            return id.startsWith("blocks/") ? "block/" + id.substring(7) : (id.startsWith("items/") ? "item/" + id.substring(6) : id);
        }
        return id;
    }

    private static Set<String> readTabConstructorLabels(File clientJar, String classInternal) throws IOException {
        try (ZipFile zip = new ZipFile(clientJar)) {
            ClassNode node = ReleaseMappings.parseClass(readEntry(zip, classInternal + ".class"));
            String baseDesc = "L" + classInternal + ";";
            MethodNode clinit = node.methods.stream().filter(m -> "<clinit>".equals(m.name)).findFirst().orElseThrow();
            Map<String, String> labels = new LinkedHashMap<>();
            String curLabel = null;
            String lastStr = null;
            for (AbstractInsnNode insn : clinit.instructions) {
                if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                    lastStr = s;
                } else if (insn instanceof MethodInsnNode call && "<init>".equals(call.name) && ReleaseMappings.isSubclass(zip, call.owner, classInternal)) {
                    Type[] args = Type.getArgumentTypes(call.desc);
                    if (args.length >= 2 && "Ljava/lang/String;".equals(args[args.length - 1].getDescriptor()) && args[args.length - 2].getSort() == Type.INT) {
                        curLabel = lastStr;
                        lastStr = null;
                    }
                } else if (insn instanceof FieldInsnNode f && f.owner.equals(classInternal) && f.desc.equals(baseDesc)) {
                    if (f.getOpcode() == Opcodes.GETSTATIC) {
                        curLabel = labels.get(f.name);
                    } else if (f.getOpcode() == Opcodes.PUTSTATIC) {
                        labels.put(f.name, curLabel);
                        curLabel = null;
                        lastStr = null;
                    }
                }
            }
            return new TreeSet<>(labels.values());
        }
    }

    private static boolean containsVersions(JsonObject manifest, String... required) {
        if (required == null || required.length == 0) {
            return true;
        }
        Set<String> avail = new HashSet<>();
        manifest.getAsJsonArray("versions").forEach(e -> avail.add(e.getAsJsonObject().get("id").getAsString()));
        return List.of(required).stream().allMatch(v -> v == null || avail.contains(v));
    }

    private static String hashHex(String alg, byte[] bytes) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance(alg).digest(bytes));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(alg + " unavailable", e);
        }
    }

    public record Manifest(String latestRelease, Map<String, String> versionUrls, List<String> releases) {}

    public record LoadedRelease(VersionSnapshot snapshot, int javaVersion, String classpath) {}

    public record LegacyReleaseArtifacts(
            String version,
            JsonObject metadata,
            File client,
            File server,
            JsonObject assets,
            ReleaseMappings mappings,
            int javaVersion
    ) {

        public static LegacyReleaseArtifacts load(File cache, Map<String, String> versionUrls, String version) throws IOException {
            JsonObject meta = versionMeta(cache, version, versionUrls);
            File client = legacyClientJar(cache, version, meta);
            File server = meta.getAsJsonObject("downloads").has("server") ? legacyServerJar(cache, version, meta) : null;
            JsonObject assets = cachedAssetIndex(cache, version, meta).getAsJsonObject("objects");
            ReleaseMappings mappings = ReleaseMappings.load(cache, versionUrls, version);
            JsonObject java = meta.getAsJsonObject("javaVersion");
            return new LegacyReleaseArtifacts(version, meta, client, server, assets, mappings, java == null ? 8 : java.get("majorVersion").getAsInt());
        }

    }

    public static final class MinecraftProcess {

        private final JavaToolchainService toolchains;
        private final ExecOperations execOperations;

        public MinecraftProcess(JavaToolchainService toolchains, ExecOperations execOperations) {
            this.toolchains = toolchains;
            this.execOperations = execOperations;
        }

        public void run(File workingDirectory, int javaVersion, String... arguments) {
            String executable = this.toolchains.launcherFor(spec -> spec.getLanguageVersion().set(JavaLanguageVersion.of(javaVersion)))
                    .get().getExecutablePath().getAsFile().getAbsolutePath();
            this.execOperations.exec(spec -> {
                spec.setWorkingDir(workingDirectory);
                spec.setExecutable(executable);
                spec.args((Object[]) arguments);
            });
        }

    }

}
