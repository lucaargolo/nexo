package dev.lucaargolo.nexo.codegen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.gradle.api.DefaultTask;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Classpath;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.Optional;
import org.gradle.api.tasks.TaskAction;
import org.gradle.jvm.toolchain.JavaLanguageVersion;
import org.gradle.jvm.toolchain.JavaToolchainService;
import org.gradle.process.ExecOperations;

import javax.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public abstract class GenerateMinecraftTask extends DefaultTask {

    private static final String MANIFEST_URL = "https://piston-meta.mojang.com/mc/game/version_manifest_v2.json";
    private static final List<String> DEFAULT_WORLDS = List.of("overworld", "the_nether", "the_end");
    private static final List<String> DEFAULT_FLUID_PROPERTIES = List.of(
            "water/falling",
            "flowing_water/falling",
            "flowing_water/level",
            "lava/falling",
            "flowing_lava/falling",
            "flowing_lava/level"
    );

    private static final List<FeatureSpec> FEATURE_SPECS = List.of(
            new FeatureSpec("blocks", "block", "MinecraftBlocks", "MinecraftBlocksImpl", "dev.lucaargolo.nexo.api.feature.block.BlockBase", "BlockBase", "Feature.Type.BLOCK", "minecraft:block", null, "BLOCK_NAME"),
            new FeatureSpec("items", "item", "MinecraftItems", "MinecraftItemsImpl", "dev.lucaargolo.nexo.api.feature.item.ItemBase", "ItemBase", "Feature.Type.ITEM", "minecraft:item", null, "ITEM_NAME"),
            new FeatureSpec("fluids", "fluid", "MinecraftFluids", "MinecraftFluidsImpl", "dev.lucaargolo.nexo.api.feature.fluid.FluidBase", "FluidBase", "Feature.Type.FLUID", "minecraft:fluid", null, "FLUID_NAME"),
            new FeatureSpec("itemCategories", "item", "MinecraftItemCategories", "MinecraftItemCategoriesImpl", "dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase", "ItemCategoryBase", "Feature.Type.ITEM_CATEGORY", "minecraft:creative_mode_tab", null, null),
            new FeatureSpec("entities", "entity", "MinecraftEntities", "MinecraftEntitiesImpl", "dev.lucaargolo.nexo.api.feature.entity.EntityBase", "EntityBase", "Feature.Type.ENTITY", "minecraft:entity_type", null, "ENTITY_NAME"),
            new FeatureSpec("sounds", "sound", "MinecraftSounds", "MinecraftSoundsImpl", "dev.lucaargolo.nexo.api.feature.sound.SoundBase", "SoundBase", "Feature.Type.SOUND", "minecraft:sound_event", null, null),
            new FeatureSpec("particles", "particle", "MinecraftParticles", "MinecraftParticlesImpl", "dev.lucaargolo.nexo.api.feature.particle.ParticleBase", "ParticleBase", "Feature.Type.PARTICLE", "minecraft:particle_type", null, null),
            new FeatureSpec("loots", "loot", "MinecraftLoots", "MinecraftLootsImpl", "dev.lucaargolo.nexo.api.feature.loot.LootBase", "LootBase", "Feature.Type.LOOT", null, "data/minecraft/loot_table/", null),
            new FeatureSpec("biomes", "world.biome", "MinecraftBiomes", "MinecraftBiomesImpl", "dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase", "BiomeBase", "Feature.Type.BIOME", null, "data/minecraft/worldgen/biome/", "BIOME"),
            new FeatureSpec("decorations", "world.decoration", "MinecraftDecorations", "MinecraftDecorationsImpl", "dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase", "DecorationBase", "Feature.Type.DECORATION", null, "data/minecraft/worldgen/placed_feature/", null),
            new FeatureSpec("structures", "world.structure", "MinecraftStructures", "MinecraftStructuresImpl", "dev.lucaargolo.nexo.api.feature.world.structure.StructureBase", "StructureBase", "Feature.Type.STRUCTURE", null, "data/minecraft/worldgen/structure/", null),
            new FeatureSpec("worlds", "world", "MinecraftWorlds", "MinecraftWorldsImpl", "dev.lucaargolo.nexo.api.feature.world.WorldBase", "WorldBase", "Feature.Type.WORLD", null, null, null)
    );

    private static final List<ResourceSpec> RESOURCE_SPECS = List.of(
            new ResourceSpec("shaders", "shader", "MinecraftShaders", "MinecraftShadersImpl", "dev.lucaargolo.nexo.api.resource.shader.ShaderResource", "ShaderResource", "Resource.Type.SHADER", "assets/minecraft/shaders/core/", Pattern.compile("\\.(json|vsh|fsh)$"), "shaders/core/", ""),
            new ResourceSpec("images", "image", "MinecraftImages", "MinecraftImagesImpl", "dev.lucaargolo.nexo.api.resource.image.ImageResource", "ImageResource", "Resource.Type.IMAGE", "assets/minecraft/textures/", Pattern.compile("\\.png$"), "textures/", ".png"),
            new ResourceSpec("models", "model", "MinecraftModels", "MinecraftModelsImpl", "dev.lucaargolo.nexo.api.resource.model.ModelResource", "ModelResource", "Resource.Type.MODEL", "assets/minecraft/models/", Pattern.compile("\\.json$"), "models/", ".json"),
            new ResourceSpec("fonts", "font", "MinecraftFonts", "MinecraftFontsImpl", "dev.lucaargolo.nexo.api.resource.font.FontResource", "FontResource", "Resource.Type.FONT", "assets/minecraft/font/", Pattern.compile("\\.json$"), "font/", ".json"),
            new ResourceSpec("languages", "language", "MinecraftLanguages", "MinecraftLanguagesImpl", "dev.lucaargolo.nexo.api.resource.language.LanguageResource", "LanguageResource", "Resource.Type.LANGUAGE", "assets/minecraft/lang/", Pattern.compile("\\.json$"), "lang/", ".json")
    );

    private static final List<TagSpec> TAG_SPECS = List.of(
            new TagSpec("blockTags", "block", "MinecraftBlockTags", "MinecraftBlockTagsImpl", null, "data/minecraft/tags/block/"),
            new TagSpec("itemTags", "item", "MinecraftItemTags", "MinecraftItemTagsImpl", null, "data/minecraft/tags/item/"),
            new TagSpec("fluidTags", "fluid", "MinecraftFluidTags", "MinecraftFluidTagsImpl", null, "data/minecraft/tags/fluid/"),
            new TagSpec("entityTags", "entity", "MinecraftEntityTags", "MinecraftEntityTagsImpl", null, "data/minecraft/tags/entity_type/"),
            new TagSpec("recipeTags", "recipe", "MinecraftRecipeTags", "MinecraftRecipeTagsImpl", "minecraft:recipe_type", null),
            new TagSpec("biomeTags", "world.biome", "MinecraftBiomeTags", "MinecraftBiomeTagsImpl", null, "data/minecraft/tags/worldgen/biome/"),
            new TagSpec("structureTags", "world.structure", "MinecraftStructureTags", "MinecraftStructureTagsImpl", null, "data/minecraft/tags/worldgen/structure/")
    );

    @Input
    public abstract Property<String> getMinecraftVersion();

    @Input
    @Optional
    public abstract Property<String> getLatestMinecraftVersion();

    @Input
    public abstract Property<Integer> getCurrentJavaVersion();

    @Classpath
    public abstract ConfigurableFileCollection getCommonClasspath();

    @Internal
    public abstract DirectoryProperty getCacheDir();

    @Internal
    public abstract DirectoryProperty getApiOutputDir();

    @Internal
    public abstract DirectoryProperty getCommonOutputDir();

    @TaskAction
    public void generate() throws Exception {
        File cache = getCacheDir().get().getAsFile();
        Files.createDirectories(cache.toPath());

        String currentVersion = getMinecraftVersion().get();
        File currentMcJar = findMinecraftJar(getCommonClasspath().getFiles());
        int currentDataVersion = readDataVersion(currentMcJar);
        File currentRunDir = new File(cache, "current-" + currentVersion);
        File currentReports = new File(currentRunDir, "generated/reports/registries.json");
        if (!currentReports.exists()) {
            Files.createDirectories(currentRunDir.toPath());
            String javaExe = javaExecutable(getCurrentJavaVersion().get());
            getLogger().lifecycle("Running Minecraft {} data generator from NeoGradle classpath...", currentVersion);
            getExecOperations().exec(spec -> {
                spec.setWorkingDir(currentRunDir);
                spec.setExecutable(javaExe);
                spec.args("-cp", getCommonClasspath().getAsPath(), "net.minecraft.data.Main", "--reports");
            });
        }

        Map<String, Set<String>> currentRegs = extractFeatures(currentReports, currentMcJar);
        Map<String, Set<String>> currentResources = extractResources(currentMcJar);
        Map<String, Set<String>> currentTags = extractTags(currentReports, currentMcJar);
        File currentBlocksReport = new File(currentRunDir, "generated/reports/blocks.json");
        DataEntries currentData = extractDataEntries(currentReports, currentBlocksReport);

        JsonObject manifest = fetchJson(MANIFEST_URL);
        Map<String, String> versionUrls = new HashMap<>();
        for (JsonElement elem : manifest.getAsJsonArray("versions")) {
            JsonObject entry = elem.getAsJsonObject();
            versionUrls.put(entry.get("id").getAsString(), entry.get("url").getAsString());
        }
        String currentUrl = versionUrls.get(currentVersion);
        if (currentUrl != null) {
            JsonObject currentMeta = fetchJson(currentUrl);
            collectAssetIndexLanguages(cache, currentVersion, currentMeta, currentResources.get("languages"));
        }

        String latestVersion = getLatestMinecraftVersion().getOrElse(manifest.getAsJsonObject("latest").get("release").getAsString());
        Map<String, Set<String>> latestRegs;
        Map<String, Set<String>> latestResources;
        Map<String, Set<String>> latestTags;
        DataEntries latestData;
        Map<String, Map<String, String>> dfuRenames = Map.of();

        if (latestVersion.equals(currentVersion)) {
            latestRegs = currentRegs;
            latestResources = currentResources;
            latestTags = currentTags;
            latestData = currentData;
        } else {
            String latestUrl = versionUrls.get(latestVersion);
            if (latestUrl == null) {
                throw new IllegalStateException("Minecraft version '" + latestVersion + "' not found in Mojang manifest");
            }
            JsonObject latestMeta = fetchJson(latestUrl);
            JsonObject downloads = latestMeta.getAsJsonObject("downloads");
            String serverUrl = downloads.getAsJsonObject("server").get("url").getAsString();
            String clientUrl = downloads.getAsJsonObject("client").get("url").getAsString();
            int latestJava = latestMeta.has("javaVersion")
                    ? latestMeta.getAsJsonObject("javaVersion").get("majorVersion").getAsInt()
                    : 21;

            File latestServerJar = new File(cache, "server-" + latestVersion + ".jar");
            if (!latestServerJar.exists()) {
                getLogger().lifecycle("Downloading Minecraft {} server JAR...", latestVersion);
                downloadFile(serverUrl, latestServerJar);
            }

            File latestClientJar = new File(cache, "client-" + latestVersion + ".jar");
            if (!latestClientJar.exists()) {
                getLogger().lifecycle("Downloading Minecraft {} client JAR...", latestVersion);
                downloadFile(clientUrl, latestClientJar);
            }

            File latestRunDir = new File(cache, "run-" + latestVersion);
            File latestReports = new File(latestRunDir, "generated/reports/registries.json");
            if (!latestReports.exists()) {
                Files.createDirectories(latestRunDir.toPath());
                String javaExe = javaExecutable(latestJava);
                getLogger().lifecycle("Running Minecraft {} data generator with Java {}...", latestVersion, latestJava);
                getExecOperations().exec(spec -> {
                    spec.setWorkingDir(latestRunDir);
                    spec.setExecutable(javaExe);
                    spec.args("-DbundlerMainClass=net.minecraft.data.Main", "-jar", latestServerJar.getAbsolutePath(), "--reports");
                });
            }

            File unpackedLatestJar = new File(latestRunDir, "versions/" + latestVersion + "/server-" + latestVersion + ".jar");
            int latestDataVersion = readDataVersion(unpackedLatestJar);
            latestRegs = extractFeatures(latestReports, unpackedLatestJar);
            latestResources = extractResources(latestClientJar);
            latestTags = extractTags(latestReports, unpackedLatestJar);
            File latestBlocksReport = new File(latestRunDir, "generated/reports/blocks.json");
            latestData = extractDataEntries(latestReports, latestBlocksReport);
            collectAssetIndexLanguages(cache, latestVersion, latestMeta, latestResources.get("languages"));

            if (currentDataVersion < latestDataVersion) {
                dfuRenames = resolveDfuRenames(cache, latestRunDir, unpackedLatestJar, latestJava, currentDataVersion, latestDataVersion, currentRegs, latestRegs);
            }
        }

        File apiFeatureDir = new File(getApiOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/api/platform/minecraft/feature");
        File commonFeatureDir = new File(getCommonOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/platform/minecraft/feature");
        for (FeatureSpec spec : FEATURE_SPECS) {
            Set<String> curSet = currentRegs.get(spec.key());
            Set<String> latSet = latestRegs.get(spec.key());
            Map<String, String> oldToNew = spec.dfu() != null
                    ? dfuRenames.getOrDefault(spec.dfu(), Map.of())
                    : Map.of();

            Map<String, String> canonicalToCurrent = new TreeMap<>();
            Set<String> allCanonical = new TreeSet<>(latSet);
            for (String curId : curSet) {
                if (latSet.contains(curId)) {
                    canonicalToCurrent.put(curId, curId);
                } else {
                    String renamed = oldToNew.get(curId);
                    if (renamed != null && latSet.contains(renamed)) {
                        canonicalToCurrent.put(renamed, curId);
                        getLogger().lifecycle("DFU rename ({}): {} ({}) -> {} ({})", spec.key(), curId, currentVersion, renamed, latestVersion);
                    } else {
                        allCanonical.add(curId);
                        canonicalToCurrent.put(curId, curId);
                    }
                }
            }

            Map<String, String> idToMethod = assignMethodNames(allCanonical);
            String subPath = spec.pkg().replace('.', '/');
            File apiSubDir = new File(apiFeatureDir, subPath);
            File commonSubDir = new File(commonFeatureDir, subPath);
            Files.createDirectories(apiSubDir.toPath());
            Files.createDirectories(commonSubDir.toPath());

            generateFeatureApiInterface(
                    new File(apiSubDir, spec.iface() + ".java"),
                    "dev.lucaargolo.nexo.api.platform.minecraft.feature." + spec.pkg(),
                    spec.iface(),
                    spec.imp(),
                    spec.type(),
                    spec.ftype(),
                    idToMethod
            );
            generateCommonFeatureImpl(new File(commonSubDir, spec.impl() + ".java"), spec, idToMethod, canonicalToCurrent);
        }

        generateData(new File(apiFeatureDir, "data"), new File(commonFeatureDir, "data"), currentData, latestData, dfuRenames.getOrDefault("BLOCK_NAME", Map.of()));

        File apiResourceDir = new File(getApiOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/api/platform/minecraft/resource");
        File commonResourceDir = new File(getCommonOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/platform/minecraft/resource");
        for (ResourceSpec spec : RESOURCE_SPECS) {
            Set<String> curSet = currentResources.get(spec.key());
            Set<String> latSet = latestResources.get(spec.key());
            Set<String> allCanonical = new TreeSet<>(latSet);
            allCanonical.addAll(curSet);

            Map<String, String> idToMethod = assignMethodNames(allCanonical);
            String subPath = spec.pkg().replace('.', '/');
            File apiSubDir = new File(apiResourceDir, subPath);
            File commonSubDir = new File(commonResourceDir, subPath);
            Files.createDirectories(apiSubDir.toPath());
            Files.createDirectories(commonSubDir.toPath());

            generateApiInterface(
                    new File(apiSubDir, spec.iface() + ".java"),
                    "dev.lucaargolo.nexo.api.platform.minecraft.resource." + spec.pkg(),
                    spec.iface(),
                    spec.imp(),
                    spec.type(),
                    idToMethod
            );
            generateCommonResourceImpl(new File(commonSubDir, spec.impl() + ".java"), spec, idToMethod, curSet);
        }

        File apiTagDir = new File(getApiOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/api/platform/minecraft/tag");
        File commonTagDir = new File(getCommonOutputDir().get().getAsFile(), "dev/lucaargolo/nexo/platform/minecraft/tag");
        for (TagSpec spec : TAG_SPECS) {
            Set<String> curSet = currentTags.get(spec.key());
            Set<String> latSet = latestTags.get(spec.key());
            Set<String> allCanonical = new TreeSet<>(latSet);
            allCanonical.addAll(curSet);

            Map<String, String> idToMethod = assignMethodNames(allCanonical);
            String subPath = spec.pkg().replace('.', '/');
            File apiSubDir = new File(apiTagDir, subPath);
            File commonSubDir = new File(commonTagDir, subPath);
            Files.createDirectories(apiSubDir.toPath());
            Files.createDirectories(commonSubDir.toPath());

            generateApiInterface(
                    new File(apiSubDir, spec.iface() + ".java"),
                    "dev.lucaargolo.nexo.api.platform.minecraft.tag." + spec.pkg(),
                    spec.iface(),
                    "dev.lucaargolo.nexo.api.feature.Feature",
                    "Feature.Tag",
                    idToMethod
            );
            generateCommonTagImpl(new File(commonSubDir, spec.impl() + ".java"), spec, idToMethod, curSet);
        }

        getLogger().lifecycle("Generated Minecraft platform ({} + {}) into api/ and common/ src/main/java", currentVersion, latestVersion);
    }

    @Inject
    protected abstract JavaToolchainService getToolchainService();

    @Inject
    protected abstract ExecOperations getExecOperations();

    private Map<String, Map<String, String>> resolveDfuRenames(
            File cache,
            File latestRunDir,
            File unpackedLatestJar,
            int latestJava,
            int fromDataVersion,
            int toDataVersion,
            Map<String, Set<String>> currentRegs,
            Map<String, Set<String>> latestRegs
    ) throws Exception {
        List<String> probeLines = new ArrayList<>();
        for (FeatureSpec spec : FEATURE_SPECS) {
            if (spec.dfu() == null) {
                continue;
            }
            for (String oldId : currentRegs.get(spec.key())) {
                if (!latestRegs.get(spec.key()).contains(oldId)) {
                    probeLines.add(spec.dfu() + "\t" + oldId);
                }
            }
        }
        if (probeLines.isEmpty()) {
            return Map.of();
        }

        File probeCodeSource = new File(DfuRenameProbe.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        List<String> cpEntries = new ArrayList<>();
        cpEntries.add(probeCodeSource.getAbsolutePath());
        cpEntries.add(unpackedLatestJar.getAbsolutePath());
        File libsDir = new File(latestRunDir, "libraries");
        if (libsDir.exists()) {
            try (Stream<Path> walk = Files.walk(libsDir.toPath())) {
                walk.filter(p -> Files.isRegularFile(p) && p.getFileName().toString().endsWith(".jar"))
                        .forEach(p -> cpEntries.add(p.toAbsolutePath().toString()));
            }
        }
        String cp = String.join(File.pathSeparator, cpEntries);

        File probeDir = new File(cache, "dfu-probe");
        Files.createDirectories(probeDir.toPath());
        File inFile = new File(probeDir, "input.tsv");
        File outFile = new File(probeDir, "output.tsv");
        Files.write(inFile.toPath(), probeLines, StandardCharsets.UTF_8);

        String javaExe = javaExecutable(latestJava);
        getExecOperations().exec(spec -> {
            spec.setWorkingDir(probeDir);
            spec.setExecutable(javaExe);
            spec.args(
                    "-cp", cp,
                    DfuRenameProbe.class.getName(),
                    Integer.toString(fromDataVersion),
                    Integer.toString(toDataVersion),
                    inFile.getAbsolutePath(),
                    outFile.getAbsolutePath()
            );
        });

        Map<String, Map<String, String>> result = new HashMap<>();
        for (String line : Files.readAllLines(outFile.toPath(), StandardCharsets.UTF_8)) {
            String[] parts = line.split("\t");
            if (parts.length == 3) {
                result.computeIfAbsent(parts[0], ignored -> new LinkedHashMap<>()).put(parts[1], parts[2]);
            }
        }
        return result;
    }

    private String javaExecutable(int major) {
        return getToolchainService().launcherFor(spec ->
                spec.getLanguageVersion().set(JavaLanguageVersion.of(major))
        ).get().getExecutablePath().getAsFile().getAbsolutePath();
    }

    private static JsonObject fetchJson(String url) throws IOException {
        try (InputStream in = URI.create(url).toURL().openStream();
             InputStreamReader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    private static JsonObject readJson(File file) throws IOException {
        try (var reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        }
    }

    private static void downloadFile(String url, File target) throws IOException {
        try (InputStream in = URI.create(url).toURL().openStream()) {
            Files.copy(in, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static File findMinecraftJar(Set<File> files) throws IOException {
        for (File f : files) {
            if (!f.isFile() || !f.getName().endsWith(".jar")) {
                continue;
            }
            try (ZipFile zip = new ZipFile(f)) {
                if (zip.getEntry("version.json") != null) {
                    return f;
                }
            }
        }
        throw new IllegalStateException("Could not locate Minecraft resources JAR with version.json on :common classpath");
    }

    private static int readDataVersion(File jarFile) throws IOException {
        try (ZipFile zip = new ZipFile(jarFile)) {
            ZipEntry entry = zip.getEntry("version.json");
            if (entry == null) {
                throw new IllegalStateException("Missing version.json in " + jarFile);
            }
            try (InputStreamReader reader = new InputStreamReader(zip.getInputStream(entry), StandardCharsets.UTF_8)) {
                return JsonParser.parseReader(reader).getAsJsonObject().get("world_version").getAsInt();
            }
        }
    }

    private static Map<String, Set<String>> extractFeatures(File reportsFile, File jarFile) throws IOException {
        JsonObject registries = readJson(reportsFile);
        Map<String, Set<String>> result = new HashMap<>();
        for (FeatureSpec spec : FEATURE_SPECS) {
            Set<String> ids = new TreeSet<>();
            if (spec.reg() != null) {
                JsonObject registry = registries.getAsJsonObject(spec.reg());
                if (registry != null) {
                    for (String fullId : registry.getAsJsonObject("entries").keySet()) {
                        ids.add(stripMinecraft(fullId));
                    }
                }
            } else if (spec.jarPrefix() != null) {
                try (ZipFile zip = new ZipFile(jarFile)) {
                    Enumeration<? extends ZipEntry> entries = zip.entries();
                    while (entries.hasMoreElements()) {
                        String name = entries.nextElement().getName();
                        if (name.startsWith(spec.jarPrefix()) && name.endsWith(".json")) {
                            ids.add(name.substring(spec.jarPrefix().length(), name.length() - ".json".length()));
                        }
                    }
                }
            } else if (spec.key().equals("worlds")) {
                ids.addAll(DEFAULT_WORLDS);
            }
            result.put(spec.key(), ids);
        }
        return result;
    }

    private static Map<String, Set<String>> extractTags(File reportsFile, File jarFile) throws IOException {
        JsonObject registries = readJson(reportsFile);
        Map<String, Set<String>> result = new HashMap<>();
        for (TagSpec spec : TAG_SPECS) {
            Set<String> ids = new TreeSet<>();
            if (spec.reg() != null) {
                JsonObject registry = registries.getAsJsonObject(spec.reg());
                if (registry != null) {
                    for (String fullId : registry.getAsJsonObject("entries").keySet()) {
                        ids.add(stripMinecraft(fullId));
                    }
                }
            }
            result.put(spec.key(), ids);
        }
        try (ZipFile zip = new ZipFile(jarFile)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (!name.endsWith(".json")) {
                    continue;
                }
                for (TagSpec spec : TAG_SPECS) {
                    if (spec.jarPrefix() != null && name.startsWith(spec.jarPrefix())) {
                        String id = name.substring(spec.jarPrefix().length(), name.length() - ".json".length());
                        if (!id.isEmpty()) {
                            result.get(spec.key()).add(id);
                        }
                    }
                }
            }
        }
        return result;
    }

    private static Map<String, Set<String>> extractResources(File jarFile) throws IOException {
        Map<String, Set<String>> result = new HashMap<>();
        for (ResourceSpec spec : RESOURCE_SPECS) {
            result.put(spec.key(), new TreeSet<>());
        }
        try (ZipFile zip = new ZipFile(jarFile)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                for (ResourceSpec spec : RESOURCE_SPECS) {
                    if (name.startsWith(spec.assetPrefix())) {
                        String rel = name.substring(spec.assetPrefix().length());
                        if (spec.extPattern().matcher(rel).find()) {
                            String id = spec.extPattern().matcher(rel).replaceFirst("");
                            if (!id.isEmpty()
                                    && !(spec.key().equals("languages") && id.equals("deprecated"))
                                    && !(spec.key().equals("fonts") && id.startsWith("include/"))) {
                                result.get(spec.key()).add(id);
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    private static void collectAssetIndexLanguages(File cache, String version, JsonObject versionMeta, Set<String> target) throws IOException {
        JsonObject assetIndex = versionMeta.getAsJsonObject("assetIndex");
        if (assetIndex == null || !assetIndex.has("url")) {
            return;
        }
        File indexFile = new File(cache, "asset-index-" + version + ".json");
        if (!indexFile.exists()) {
            downloadFile(assetIndex.get("url").getAsString(), indexFile);
        }
        JsonObject objects = readJson(indexFile).getAsJsonObject("objects");
        if (objects == null) {
            return;
        }
        String prefix = "minecraft/lang/";
        for (String key : objects.keySet()) {
            if (key.startsWith(prefix) && key.endsWith(".json")) {
                String id = key.substring(prefix.length(), key.length() - ".json".length());
                if (!id.isEmpty() && !id.equals("deprecated")) {
                    target.add(id);
                }
            }
        }
    }

    private static String stripMinecraft(String fullId) {
        return fullId.startsWith("minecraft:") ? fullId.substring("minecraft:".length()) : fullId;
    }

    private static Map<String, String> assignMethodNames(Set<String> ids) {
        Map<String, String> idToMethod = new LinkedHashMap<>();
        Set<String> used = new HashSet<>();
        for (String id : ids) {
            String base = MinecraftNaming.toMethodName(id);
            String candidate = base;
            int suffix = 2;
            while (!used.add(candidate)) {
                candidate = base + "_" + suffix;
                suffix++;
            }
            idToMethod.put(id, candidate);
        }
        return idToMethod;
    }

    private static void generateFeatureApiInterface(
            File file,
            String pkg,
            String className,
            String returnImport,
            String returnType,
            String featureTypeExpr,
            Map<String, String> idToMethod
    ) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(pkg).append(";\n\n");
        sb.append("import dev.lucaargolo.nexo.api.feature.Feature;\n");
        sb.append("import ").append(returnImport).append(";\n");
        sb.append("import dev.lucaargolo.nexo.api.util.Location;\n");
        sb.append("import org.jetbrains.annotations.ApiStatus;\n");
        sb.append("import org.jetbrains.annotations.NotNull;\n\n");
        sb.append("@ApiStatus.NonExtendable\n");
        sb.append("public interface ").append(className).append(" {\n");

        for (Map.Entry<String, String> entry : idToMethod.entrySet()) {
            sb.append("\n");
            sb.append("    default @NotNull Feature.Identity<").append(returnType).append("> ").append(entry.getValue()).append("() {\n");
            sb.append("        return Feature.Identity.unbound(").append(featureTypeExpr).append(", Location.of(\"minecraft\", \"").append(entry.getKey()).append("\"));\n");
            sb.append("    }\n");
        }

        sb.append("\n}\n");
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void generateApiInterface(
            File file,
            String pkg,
            String className,
            String returnImport,
            String returnType,
            Map<String, String> idToMethod
    ) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(pkg).append(";\n\n");
        sb.append("import ").append(returnImport).append(";\n");
        sb.append("import org.jetbrains.annotations.ApiStatus;\n");
        sb.append("import org.jetbrains.annotations.Nullable;\n\n");
        sb.append("@ApiStatus.NonExtendable\n");
        sb.append("public interface ").append(className).append(" {\n");

        for (String method : idToMethod.values()) {
            sb.append("\n");
            sb.append("    default @Nullable ").append(returnType).append(" ").append(method).append("() {\n");
            sb.append("        return null;\n");
            sb.append("    }\n");
        }

        sb.append("\n}\n");
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void generateCommonFeatureImpl(
            File file,
            FeatureSpec spec,
            Map<String, String> idToMethod,
            Map<String, String> canonicalToCurrent
    ) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("package dev.lucaargolo.nexo.platform.minecraft.feature.").append(spec.pkg()).append(";\n\n");
        sb.append("import dev.lucaargolo.nexo.NexoMinecraft;\n");
        sb.append("import dev.lucaargolo.nexo.api.feature.Feature;\n");
        sb.append("import ").append(spec.imp()).append(";\n");
        sb.append("import dev.lucaargolo.nexo.api.platform.minecraft.feature.").append(spec.pkg()).append('.').append(spec.iface()).append(";\n");
        if (!spec.key().equals("loots")) {
            sb.append("import dev.lucaargolo.nexo.api.util.Location;\n");
        }
        if (spec.key().equals("loots")) {
            sb.append("import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;\n");
            sb.append("import net.minecraft.core.registries.Registries;\n");
            sb.append("import net.minecraft.resources.ResourceKey;\n");
            sb.append("import net.minecraft.resources.ResourceLocation;\n");
        }
        sb.append("import org.jetbrains.annotations.NotNull;\n\n");
        sb.append("public final class ").append(spec.impl()).append(" implements ").append(spec.iface()).append(" {\n\n");
        sb.append("    private final @NotNull NexoMinecraft nexo;\n\n");
        sb.append("    public ").append(spec.impl()).append("(@NotNull NexoMinecraft nexo) {\n");
        sb.append("        this.nexo = nexo;\n");
        sb.append("    }\n");

        for (Map.Entry<String, String> entry : canonicalToCurrent.entrySet()) {
            String method = idToMethod.get(entry.getKey());
            String resolvedId = entry.getValue();
            sb.append("\n");
            sb.append("    @Override\n");
            sb.append("    public @NotNull Feature.Identity<").append(spec.type()).append("> ").append(method).append("() {\n");
            sb.append("        return get(\"").append(resolvedId).append("\");\n");
            sb.append("    }\n");
        }

        sb.append("\n");
        sb.append("    private @NotNull Feature.Identity<").append(spec.type()).append("> get(@NotNull String id) {\n");
        if (spec.key().equals("loots")) {
            sb.append("        return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();\n");
        } else {
            sb.append("        return this.nexo.getFeature(").append(spec.ftype()).append(", Location.of(\"minecraft\", id));\n");
        }
        sb.append("    }\n");
        sb.append("\n}\n");
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static DataEntries extractDataEntries(File reportsFile, File blocksReportFile) throws IOException {
        JsonObject registries = readJson(reportsFile);
        Set<String> components = new TreeSet<>();
        JsonObject compReg = registries.getAsJsonObject("minecraft:data_component_type");
        if (compReg != null) {
            for (String fullId : compReg.getAsJsonObject("entries").keySet()) {
                components.add(stripMinecraft(fullId));
            }
        }
        Set<String> attributes = new TreeSet<>();
        JsonObject attrReg = registries.getAsJsonObject("minecraft:attribute");
        if (attrReg != null) {
            for (String fullId : attrReg.getAsJsonObject("entries").keySet()) {
                attributes.add(stripMinecraft(fullId));
            }
        }
        Set<String> properties = new TreeSet<>(DEFAULT_FLUID_PROPERTIES);
        if (blocksReportFile.exists()) {
            JsonObject blocks = readJson(blocksReportFile);
            for (Map.Entry<String, JsonElement> blockEntry : blocks.entrySet()) {
                String blockId = stripMinecraft(blockEntry.getKey());
                JsonObject blockObj = blockEntry.getValue().getAsJsonObject();
                JsonObject propsObj = blockObj.getAsJsonObject("properties");
                if (propsObj != null) {
                    for (String propName : propsObj.keySet()) {
                        properties.add(blockId + "/" + propName);
                    }
                }
            }
        }
        return new DataEntries(components, attributes, properties);
    }

    private static void generateData(
            File apiSubDir,
            File commonSubDir,
            DataEntries currentData,
            DataEntries latestData,
            Map<String, String> blockOldToNew
    ) throws IOException {
        Files.createDirectories(apiSubDir.toPath());
        Files.createDirectories(commonSubDir.toPath());

        // 1. Data components -> MinecraftData
        Map<String, String> canonicalCompToCurrent = new TreeMap<>();
        Set<String> allComponents = new TreeSet<>(latestData.components());
        allComponents.addAll(currentData.components());
        for (String id : currentData.components()) {
            canonicalCompToCurrent.put(id, id);
        }
        generateDataDomain(apiSubDir, commonSubDir, "MinecraftData", "MinecraftDataImpl", "DataBase<?>", "get", allComponents, canonicalCompToCurrent);

        // 2. Attributes -> MinecraftAttributes (map 1.21.1 category-prefixed names like generic.max_health -> max_health)
        Map<String, String> canonicalAttrToCurrent = new TreeMap<>();
        Set<String> allAttributes = new TreeSet<>(latestData.attributes());
        for (String curAttr : currentData.attributes()) {
            String curPath = curAttr.replace('.', '/');
            if (latestData.attributes().contains(curAttr)) {
                canonicalAttrToCurrent.put(curAttr, curPath);
            } else {
                int dot = curAttr.indexOf('.');
                String stripped = dot >= 0 ? curAttr.substring(dot + 1) : curAttr;
                if (latestData.attributes().contains(stripped)) {
                    canonicalAttrToCurrent.put(stripped, curPath);
                } else {
                    allAttributes.add(curAttr);
                    canonicalAttrToCurrent.put(curAttr, curPath);
                }
            }
        }
        generateDataDomain(
                apiSubDir,
                commonSubDir,
                "MinecraftAttributes",
                "MinecraftAttributesImpl",
                "DataBase<Double>",
                "getDouble",
                allAttributes,
                canonicalAttrToCurrent
        );

        // 3. Block & fluid properties -> MinecraftProperties (apply DFU block renames like chain/axis -> iron_chain/axis)
        Map<String, String> canonicalPropToCurrent = new TreeMap<>();
        Set<String> allProperties = new TreeSet<>(latestData.properties());
        for (String curProp : currentData.properties()) {
            if (latestData.properties().contains(curProp)) {
                canonicalPropToCurrent.put(curProp, curProp);
            } else {
                int slash = curProp.indexOf('/');
                String blockId = slash >= 0 ? curProp.substring(0, slash) : curProp;
                String propName = slash >= 0 ? curProp.substring(slash + 1) : "";
                String renamedBlock = blockOldToNew.get(blockId);
                String renamedProp = renamedBlock != null ? renamedBlock + "/" + propName : null;
                if (renamedProp != null && latestData.properties().contains(renamedProp)) {
                    canonicalPropToCurrent.put(renamedProp, curProp);
                } else {
                    allProperties.add(curProp);
                    canonicalPropToCurrent.put(curProp, curProp);
                }
            }
        }
        generateDataDomain(
                apiSubDir,
                commonSubDir,
                "MinecraftProperties",
                "MinecraftPropertiesImpl",
                "DataBase.Constrained<?>",
                "getConstrained",
                allProperties,
                canonicalPropToCurrent
        );
    }

    private static void generateDataDomain(
            File apiSubDir,
            File commonSubDir,
            String ifaceName,
            String implName,
            String returnType,
            String helperName,
            Set<String> allCanonical,
            Map<String, String> canonicalToCurrent
    ) throws IOException {
        Map<String, String> idToMethod = assignMethodNames(allCanonical);

        generateFeatureApiInterface(
                new File(apiSubDir, ifaceName + ".java"),
                "dev.lucaargolo.nexo.api.platform.minecraft.feature.data",
                ifaceName,
                "dev.lucaargolo.nexo.api.feature.data.DataBase",
                returnType,
                "Feature.Type.data()",
                idToMethod
        );

        StringBuilder implSb = new StringBuilder();
        implSb.append("package dev.lucaargolo.nexo.platform.minecraft.feature.data;\n\n");
        implSb.append("import dev.lucaargolo.nexo.NexoMinecraft;\n");
        if (helperName.equals("getDouble")) {
            implSb.append("import dev.lucaargolo.nexo.api.Nexo;\n");
        }
        implSb.append("import dev.lucaargolo.nexo.api.feature.Feature;\n");
        if (!helperName.equals("get")) {
            implSb.append("import dev.lucaargolo.nexo.feature.MinecraftFeature;\n");
        }
        implSb.append("import dev.lucaargolo.nexo.api.feature.data.DataBase;\n");
        implSb.append("import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.").append(ifaceName).append(";\n");
        implSb.append("import dev.lucaargolo.nexo.api.util.Location;\n");
        implSb.append("import org.jetbrains.annotations.NotNull;\n\n");
        implSb.append("public final class ").append(implName).append(" implements ").append(ifaceName).append(" {\n\n");
        implSb.append("    private final @NotNull NexoMinecraft nexo;\n\n");
        implSb.append("    public ").append(implName).append("(@NotNull NexoMinecraft nexo) {\n");
        implSb.append("        this.nexo = nexo;\n");
        implSb.append("    }\n");

        for (Map.Entry<String, String> entry : canonicalToCurrent.entrySet()) {
            String method = idToMethod.get(entry.getKey());
            implSb.append("\n");
            implSb.append("    @Override\n");
            implSb.append("    public @NotNull Feature.Identity<").append(returnType).append("> ").append(method).append("() {\n");
            implSb.append("        return ").append(helperName).append("(\"").append(entry.getValue()).append("\");\n");
            implSb.append("    }\n");
        }

        implSb.append("\n");
        if (helperName.equals("get")) {
            implSb.append("    private @NotNull Feature.Identity<DataBase<?>> get(@NotNull String id) {\n");
            implSb.append("        return this.nexo.getFeature(Feature.Type.data(), Location.of(\"minecraft\", id));\n");
            implSb.append("    }\n");
        } else if (helperName.equals("getDouble")) {
            implSb.append("    private @NotNull Feature.Identity<DataBase<Double>> getDouble(@NotNull String id) {\n");
            implSb.append("        return MinecraftFeature.filter(\n");
            implSb.append("                this.nexo,\n");
            implSb.append("                this.nexo.getFeature(Feature.Type.data(), Location.of(\"minecraft\", id)),\n");
            implSb.append("                data -> data.initial() instanceof Double ? Nexo.<DataBase<Double>>type(DataBase.class).cast(data) : null\n");
            implSb.append("        );\n");
            implSb.append("    }\n");
        } else {
            implSb.append("    private @NotNull Feature.Identity<DataBase.Constrained<?>> getConstrained(@NotNull String id) {\n");
            implSb.append("        return MinecraftFeature.filter(\n");
            implSb.append("                this.nexo,\n");
            implSb.append("                this.nexo.getFeature(Feature.Type.data(), Location.of(\"minecraft\", id)),\n");
            implSb.append("                data -> data instanceof DataBase.Constrained<?> constrained ? constrained : null\n");
            implSb.append("        );\n");
            implSb.append("    }\n");
        }
        implSb.append("\n}\n");
        Files.writeString(new File(commonSubDir, implName + ".java").toPath(), implSb.toString(), StandardCharsets.UTF_8);
    }

    private static void generateCommonResourceImpl(File file, ResourceSpec spec, Map<String, String> idToMethod, Set<String> currentIds) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("package dev.lucaargolo.nexo.platform.minecraft.resource.").append(spec.pkg()).append(";\n\n");
        sb.append("import dev.lucaargolo.nexo.NexoMinecraft;\n");
        sb.append("import dev.lucaargolo.nexo.api.platform.minecraft.resource.").append(spec.pkg()).append('.').append(spec.iface()).append(";\n");
        sb.append("import dev.lucaargolo.nexo.api.resource.Resource;\n");
        sb.append("import ").append(spec.imp()).append(";\n");
        sb.append("import dev.lucaargolo.nexo.api.util.Location;\n");
        sb.append("import org.jetbrains.annotations.NotNull;\n");
        sb.append("import org.jetbrains.annotations.Nullable;\n\n");
        sb.append("public final class ").append(spec.impl()).append(" implements ").append(spec.iface()).append(" {\n\n");
        sb.append("    private final @NotNull NexoMinecraft nexo;\n\n");
        sb.append("    public ").append(spec.impl()).append("(@NotNull NexoMinecraft nexo) {\n");
        sb.append("        this.nexo = nexo;\n");
        sb.append("    }\n");

        for (String id : currentIds) {
            String method = idToMethod.get(id);
            sb.append("\n");
            sb.append("    @Override\n");
            sb.append("    public @Nullable ").append(spec.type()).append(" ").append(method).append("() {\n");
            sb.append("        return get(\"").append(spec.locPrefix()).append(id).append(spec.locSuffix()).append("\");\n");
            sb.append("    }\n");
        }

        sb.append("\n");
        sb.append("    private @Nullable ").append(spec.type()).append(" get(@NotNull String path) {\n");
        sb.append("        return this.nexo.getResource(").append(spec.rtype()).append(", Location.of(\"minecraft\", path));\n");
        sb.append("    }\n");
        sb.append("\n}\n");
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private static void generateCommonTagImpl(File file, TagSpec spec, Map<String, String> idToMethod, Set<String> currentIds) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("package dev.lucaargolo.nexo.platform.minecraft.tag.").append(spec.pkg()).append(";\n\n");
        sb.append("import dev.lucaargolo.nexo.api.feature.Feature;\n");
        sb.append("import dev.lucaargolo.nexo.api.platform.minecraft.tag.").append(spec.pkg()).append('.').append(spec.iface()).append(";\n");
        sb.append("import org.jetbrains.annotations.NotNull;\n\n");
        sb.append("public final class ").append(spec.impl()).append(" implements ").append(spec.iface()).append(" {\n");

        for (String id : currentIds) {
            String method = idToMethod.get(id);
            sb.append("\n");
            sb.append("    @Override\n");
            sb.append("    public @NotNull Feature.Tag ").append(method).append("() {\n");
            sb.append("        return get(\"").append(id).append("\");\n");
            sb.append("    }\n");
        }

        sb.append("\n");
        sb.append("    private static @NotNull Feature.Tag get(@NotNull String id) {\n");
        sb.append("        return Feature.Tag.of(\"minecraft\", id);\n");
        sb.append("    }\n");
        sb.append("\n}\n");
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private record FeatureSpec(String key, String pkg, String iface, String impl, String imp, String type, String ftype, String reg, String jarPrefix, String dfu) {}

    private record ResourceSpec(
            String key,
            String pkg,
            String iface,
            String impl,
            String imp,
            String type,
            String rtype,
            String assetPrefix,
            Pattern extPattern,
            String locPrefix,
            String locSuffix
    ) {}

    private record TagSpec(String key, String pkg, String iface, String impl, String reg, String jarPrefix) {}

    private record DataEntries(Set<String> components, Set<String> attributes, Set<String> properties) {}

}
