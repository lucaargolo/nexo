package dev.lucaargolo.nexo.codegen.source;

import dev.lucaargolo.nexo.codegen.catalog.ColorCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.ColorCatalogs.VersionedColorSpec;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs.VersionedKeySpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.FeatureSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.ResourceSpec;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.TagSpec;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings.VersionMappings;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Stream;

public final class PlatformGenerator {

    private final String currentVersion;
    private final String runtimeAccessor;
    private final Map<String, String> apiOwnerBySig = new HashMap<>();
    private final Map<String, PrevApi> prevApiByKey = new HashMap<>();
    private final Map<String, String> implOwnerBySig = new HashMap<>();
    private final Map<String, PrevImpl> prevImplByKey = new HashMap<>();
    private final Map<String, String> mapOwnerBySig = new HashMap<>();
    private final Map<String, PrevMap> prevMapByKey = new HashMap<>();

    private PlatformGenerator(String currentVersion) {
        this.currentVersion = currentVersion;
        this.runtimeAccessor = MinecraftNaming.versionMethodName(currentVersion);
    }

    private void emit(
            File apiRoot,
            File commonRoot,
            List<VersionSnapshot> snapshots,
            Map<String, VersionMappings> mappingsByVersion,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec
    ) throws IOException {
        File apiDir = new File(apiRoot, "dev/lucaargolo/nexo/api/platform");
        File apiMcDir = new File(apiDir, "minecraft");
        File commonDir = new File(commonRoot, "dev/lucaargolo/nexo/platform");
        File commonMcDir = new File(commonDir, "minecraft");
        Files.createDirectories(apiMcDir.toPath());
        Files.createDirectories(commonMcDir.toPath());
        for (VersionSnapshot snap : snapshots) {
            String verClass = MinecraftNaming.versionClassName(snap.version());
            String implClass = verClass + "Impl";
            List<ApiDecl> apiDecls = emitApi(new File(apiMcDir, verClass + ".java"), snap, verClass, keySpecs, colorSpec);
            emitImpl(new File(commonMcDir, implClass + ".java"), snap, verClass, implClass, mappingsByVersion.get(snap.version()), apiDecls, keySpecs, colorSpec);
        }
        emitRootApi(new File(apiDir, "MinecraftPlatform.java"), snapshots);
        emitRootImpl(new File(commonDir, "MinecraftPlatformImpl.java"), snapshots);
    }

    private void emitRootApi(File file, List<VersionSnapshot> snapshots) throws IOException {
        StringBuilder sb = new StringBuilder("""
                package dev.lucaargolo.nexo.api.platform;

                import dev.lucaargolo.nexo.api.Nexo;
                import dev.lucaargolo.nexo.api.feature.Feature;
                """);
        for (VersionSnapshot s : snapshots) {
            sb.append("import dev.lucaargolo.nexo.api.platform.minecraft.").append(MinecraftNaming.versionClassName(s.version())).append(";\n");
        }
        sb.append("""
                import dev.lucaargolo.nexo.api.unit.Unit;
                import dev.lucaargolo.nexo.api.util.Location;
                import org.jetbrains.annotations.ApiStatus;
                import org.jetbrains.annotations.NotNull;

                @ApiStatus.NonExtendable
                public interface MinecraftPlatform extends Nexo.Platform {

                    @NotNull String loader();

                    @NotNull String loaderVersion();

                    default boolean isLoader(@NotNull String loader) {
                        return loader().equalsIgnoreCase(loader);
                    }
                """);
        for (VersionSnapshot s : snapshots) {
            sb.append("\n    @NotNull ").append(MinecraftNaming.versionClassName(s.version())).append(" ")
                    .append(MinecraftNaming.versionMethodName(s.version())).append("();\n");
        }
        sb.append("""

                    @ApiStatus.NonExtendable
                    interface Versioned extends Nexo.Platform {

                        int dataVersion();

                        int assetVersion();

                        <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> feature(@NotNull Feature.Type<T, U> type, @NotNull Location location);

                        <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag tag(@NotNull Feature.Type<T, U> type, @NotNull Location location);

                    }

                }
                """);
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private void emitRootImpl(File file, List<VersionSnapshot> snapshots) throws IOException {
        StringBuilder sb = new StringBuilder("""
                package dev.lucaargolo.nexo.platform;

                import dev.lucaargolo.nexo.NexoMinecraft;
                import dev.lucaargolo.nexo.api.Nexo;
                import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
                """);
        for (VersionSnapshot s : snapshots) {
            sb.append("import dev.lucaargolo.nexo.api.platform.minecraft.").append(MinecraftNaming.versionClassName(s.version())).append(";\n");
        }
        for (VersionSnapshot s : snapshots) {
            sb.append("import dev.lucaargolo.nexo.platform.minecraft.").append(MinecraftNaming.versionClassName(s.version())).append("Impl;\n");
        }
        sb.append("""
                import net.minecraft.SharedConstants;
                import org.jetbrains.annotations.NotNull;
                import org.jetbrains.annotations.Nullable;

                import java.util.Objects;

                public abstract class MinecraftPlatformImpl implements MinecraftPlatform {

                    protected final @NotNull NexoMinecraft nexo;
                """);
        for (VersionSnapshot s : snapshots) {
            sb.append("    private @Nullable ").append(MinecraftNaming.versionClassName(s.version())).append("Impl ")
                    .append(MinecraftNaming.versionMethodName(s.version())).append(";\n");
        }
        sb.append("""

                    protected MinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
                        this.nexo = Objects.requireNonNull(nexo, "nexo");
                    }

                    @Override
                    public @NotNull Nexo nexo() {
                        return this.nexo;
                    }
                """);
        for (VersionSnapshot s : snapshots) {
            String vc = MinecraftNaming.versionClassName(s.version());
            String m = MinecraftNaming.versionMethodName(s.version());
            sb.append("\n    @Override\n    public @NotNull ").append(vc).append(" ").append(m).append("() {\n")
                    .append("        if (this.").append(m).append(" == null) {\n")
                    .append("            this.").append(m).append(" = new ").append(vc).append("Impl(this.nexo, this);\n")
                    .append("        }\n        return this.").append(m).append(";\n    }\n");
        }
        sb.append("""

                    @Override
                    public @NotNull String id() {
                        return "minecraft";
                    }

                    @Override
                    public @NotNull String name() {
                        return "Minecraft";
                    }

                    @Override
                    public @NotNull String version() {
                        return SharedConstants.getCurrentVersion().getName();
                    }

                    @Override
                    public @NotNull String toString() {
                        return name() + " " + version() + " (" + loader() + " " + loaderVersion() + ")";
                    }

                }
                """);
        Files.writeString(file.toPath(), sb.toString(), StandardCharsets.UTF_8);
    }

    private List<ApiDecl> emitApi(
            File file,
            VersionSnapshot snap,
            String verClass,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec
    ) throws IOException {
        List<ApiDecl> decls = new ArrayList<>();
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            Set<String> ids = snap.catalogs().features().get(spec.key());
            Map<String, String> idToMethod = "commands".equals(spec.key()) ? MinecraftNaming.assignCommandMethodNames(ids) : MinecraftNaming.assignMethodNames(ids);
            addApiDecl(decls, "feature:" + spec.key(), spec.key(), spec.nestedName(), "@NotNull Feature.Identity<" + spec.type() + ">",
                    idToMethod, List.of("dev.lucaargolo.nexo.api.feature.Feature", spec.imp()), verClass);
        }
        List<String> dataImps = List.of("dev.lucaargolo.nexo.api.feature.Feature", "dev.lucaargolo.nexo.api.feature.data.DataBase");
        addApiDecl(decls, "data:data", "data", "Data", "@NotNull Feature.Identity<DataBase<?>>",
                MinecraftNaming.assignMethodNames(snap.catalogs().data().components()), dataImps, verClass);
        addApiDecl(decls, "data:attributes", "attributes", "Attributes", "@NotNull Feature.Identity<DataBase<Double>>",
                MinecraftNaming.assignMethodNames(snap.catalogs().data().attributes()), dataImps, verClass);
        addApiDecl(decls, "data:properties", "properties", "Properties", "@NotNull Feature.Identity<DataBase.Constrained<?>>",
                MinecraftNaming.assignMethodNames(snap.catalogs().data().propertyIds()), dataImps, verClass);
        for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
            addApiDecl(decls, "resource:" + spec.key(), spec.key(), spec.nestedName(), "@Nullable " + spec.type(),
                    MinecraftNaming.assignMethodNames(snap.catalogs().resources().get(spec.key())),
                    List.of("dev.lucaargolo.nexo.api.resource.Resource", spec.imp(), "org.jetbrains.annotations.Nullable"), verClass);
        }
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            addApiDecl(decls, "tag:" + spec.key(), spec.key(), spec.nestedName(), "@NotNull Feature.Tag",
                    MinecraftNaming.assignMethodNames(snap.catalogs().tags().get(spec.key())), List.of("dev.lucaargolo.nexo.api.feature.Feature"), verClass);
        }
        for (VersionedKeySpec spec : keySpecs) {
            Map<String, String> idToMethod = new LinkedHashMap<>();
            spec.entries().getOrDefault(snap.version(), List.of()).forEach(e -> idToMethod.put(e.id(), e.method()));
            addApiDecl(decls, "key:" + spec.accessor(), spec.accessor(), spec.nestedName(), "@Nullable Key<" + spec.keyType() + ">",
                    idToMethod, List.of("dev.lucaargolo.nexo.api.util.Key", "org.jetbrains.annotations.Nullable"), verClass);
        }
        Map<String, String> colorIdToMethod = new LinkedHashMap<>();
        colorSpec.entries().getOrDefault(snap.version(), List.of()).forEach(e -> colorIdToMethod.put(e.id(), e.method()));
        addApiDecl(decls, "color:colors", "colors", "Colors", "@Nullable Color",
                colorIdToMethod, List.of("dev.lucaargolo.nexo.api.util.Color", "org.jetbrains.annotations.Nullable"), verClass);

        Set<String> imports = new TreeSet<>(List.of("dev.lucaargolo.nexo.api.platform.MinecraftPlatform", "org.jetbrains.annotations.ApiStatus", "org.jetbrains.annotations.NotNull"));
        decls.stream().filter(d -> d.defineHere() && !d.emitMethods().isEmpty()).forEach(d -> imports.addAll(d.imports()));
        StringBuilder sb = new StringBuilder("package dev.lucaargolo.nexo.api.platform.minecraft;\n\n");
        imports.forEach(imp -> sb.append("import ").append(imp).append(";\n"));
        sb.append("\n@ApiStatus.NonExtendable\npublic interface ").append(verClass).append(" extends MinecraftPlatform.Versioned {\n");
        for (ApiDecl d : decls) {
            sb.append("\n    @NotNull ").append(d.defineHere() ? d.nestedName() : d.ownerClass() + "." + d.nestedName()).append(" ").append(d.accessor()).append("();\n");
        }
        for (ApiDecl d : decls) {
            if (!d.defineHere()) {
                continue;
            }
            sb.append("\n    @ApiStatus.NonExtendable\n    interface ").append(d.nestedName());
            if (d.parentApiClass() != null) {
                sb.append(" extends ").append(d.parentApiClass()).append(".").append(d.nestedName());
            }
            if (d.emitMethods().isEmpty()) {
                sb.append(" {}\n");
            } else {
                sb.append(" {\n");
                d.emitMethods().forEach(m -> sb.append("\n        ").append(d.returnType()).append(" ").append(m).append("();\n"));
                sb.append("\n    }\n");
            }
        }
        Files.writeString(file.toPath(), sb.append("\n}\n").toString(), StandardCharsets.UTF_8);
        return decls;
    }

    private void addApiDecl(
            List<ApiDecl> decls,
            String catalogKey,
            String accessor,
            String nestedName,
            String returnType,
            Map<String, String> idToMethod,
            List<String> imports,
            String verClass
    ) {
        Set<String> all = new LinkedHashSet<>(idToMethod.values());
        String existing = this.apiOwnerBySig.putIfAbsent(catalogKey + ":" + String.join(",", idToMethod.keySet()), verClass);
        boolean defineHere = existing == null;
        String owner = defineHere ? verClass : existing;
        String parent = null;
        List<String> emit = List.of();
        if (defineHere) {
            PrevApi prev = this.prevApiByKey.get(catalogKey);
            if (prev != null && !prev.methods().isEmpty() && all.containsAll(prev.methods())) {
                parent = prev.ownerClass();
                emit = all.stream().filter(m -> !prev.methods().contains(m)).toList();
            } else {
                emit = new ArrayList<>(all);
            }
        }
        this.prevApiByKey.put(catalogKey, new PrevApi(owner, Set.copyOf(all)));
        decls.add(new ApiDecl(catalogKey, accessor, nestedName, owner, parent, defineHere, returnType, idToMethod, emit, imports));
    }

    private void emitImpl(
            File file,
            VersionSnapshot snap,
            String verClass,
            String implClass,
            VersionMappings mappings,
            List<ApiDecl> apiDecls,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec
    ) throws IOException {
        List<ImplDecl> decls = collectImplDecls(snap, implClass, mappings, apiDecls, keySpecs, colorSpec);
        List<MapDecl> mapDecls = collectMapDecls(implClass, mappings);
        Map<String, Map<String, String>> renamedTags = collectRenamedTags(mappings);

        Set<String> imports = new TreeSet<>(List.of(
                "dev.lucaargolo.nexo.NexoMinecraft", "dev.lucaargolo.nexo.api.Nexo", "dev.lucaargolo.nexo.api.feature.Feature",
                "dev.lucaargolo.nexo.api.platform.minecraft." + verClass, "dev.lucaargolo.nexo.api.util.Key", "dev.lucaargolo.nexo.api.util.Location",
                "dev.lucaargolo.nexo.platform.MinecraftPlatformImpl", "dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl",
                "org.jetbrains.annotations.NotNull", "org.jetbrains.annotations.Nullable", "java.util.HashMap", "java.util.Map"
        ));
        for (ImplDecl d : decls) {
            if (!d.apiOwner().equals(verClass)) {
                imports.add("dev.lucaargolo.nexo.api.platform.minecraft." + d.apiOwner());
            }
            if (d.defineHere()) {
                imports.addAll(d.imports());
            }
        }

        StringBuilder sb = new StringBuilder("package dev.lucaargolo.nexo.platform.minecraft;\n\n");
        imports.stream().filter(i -> !i.startsWith("java.")).forEach(i -> sb.append("import ").append(i).append(";\n"));
        sb.append("\n");
        imports.stream().filter(i -> i.startsWith("java.")).forEach(i -> sb.append("import ").append(i).append(";\n"));
        sb.append("\npublic final class ").append(implClass).append(" extends VersionedMinecraftPlatformImpl implements ").append(verClass).append(" {\n\n");
        if (!renamedTags.isEmpty()) {
            sb.append("    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();\n\n");
        }
        for (ImplDecl d : decls) {
            String apiType = d.apiOwner().equals(verClass) ? d.nestedName() : d.apiOwner() + "." + d.nestedName();
            sb.append("    private @Nullable ").append(apiType).append(" ").append(d.accessor()).append(";\n");
        }
        sb.append("\n    public ").append(implClass).append("(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {\n")
                .append("        super(nexo, root, ").append(renamedTags.isEmpty() ? "Map.of()" : "TAG_MAP").append(");\n    }\n")
                .append("\n    @Override\n    public @NotNull String version() {\n        return \"").append(snap.version()).append("\";\n    }\n")
                .append("\n    @Override\n    public int dataVersion() {\n        return ").append(snap.dataVersion()).append(";\n    }\n")
                .append("\n    @Override\n    public int assetVersion() {\n        return ").append(snap.assetVersion()).append(";\n    }\n");
        for (ImplDecl d : decls) {
            String apiType = d.apiOwner().equals(verClass) ? d.nestedName() : d.apiOwner() + "." + d.nestedName();
            String nestedImpl = d.defineHere() ? d.nestedName() + "Impl" : d.implOwner() + "." + d.nestedName() + "Impl";
            sb.append("\n    @Override\n    public @NotNull ").append(apiType).append(" ").append(d.accessor()).append("() {\n")
                    .append("        if (this.").append(d.accessor()).append(" == null) {\n")
                    .append("            this.").append(d.accessor()).append(" = new ").append(nestedImpl)
                    .append("tag".equals(d.kind()) || "color".equals(d.kind()) ? "();\n" : "(this.nexo);\n")
                    .append("        }\n        return this.").append(d.accessor()).append(";\n    }\n");
        }
        emitBuildFeatureMap(sb, mapDecls);
        if (!renamedTags.isEmpty()) {
            emitBuildTagMap(sb, renamedTags);
        }
        decls.stream().filter(ImplDecl::defineHere).forEach(d -> emitNestedImpl(sb, verClass, d));
        Files.writeString(file.toPath(), sb.append("\n}\n").toString(), StandardCharsets.UTF_8);
    }

    private List<MapDecl> collectMapDecls(String implClass, VersionMappings mappings) {
        List<MapDecl> decls = new ArrayList<>();
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            Map<String, String> merged = new TreeMap<>(mappings.legacyAliasMaps().getOrDefault(spec.key(), Map.of()));
            merged.putAll(mappings.featureMaps().getOrDefault(spec.key(), Map.of()));
            if (!merged.isEmpty()) {
                decls.add(buildMapDecl(spec.key(), spec.nestedName(), spec.ftype(), implClass, merged));
            }
        }
        if (!mappings.compToCur().isEmpty() || !mappings.attrToCur().isEmpty() || !mappings.propToCur().isEmpty()) {
            Map<String, String> combined = new TreeMap<>();
            for (Map<String, String> src : List.of(mappings.compToCur(), mappings.attrToCur(), mappings.propToCur())) {
                src.forEach((k, v) -> {
                    String prev = combined.putIfAbsent(k, v);
                    if (prev != null && !prev.equals(v)) {
                        throw new IllegalStateException("Data mapping collision for '" + k + "': " + prev + " vs " + v);
                    }
                });
            }
            decls.add(buildMapDecl("data", "Data", "Feature.Type.data()", implClass, combined));
        }
        return decls;
    }

    private MapDecl buildMapDecl(String key, String nestedName, String ftype, String implClass, Map<String, String> map) {
        String existing = this.mapOwnerBySig.putIfAbsent(key + ":" + mapSig(map), implClass);
        boolean defineHere = existing == null;
        String owner = defineHere ? implClass : existing;
        String parent = null;
        List<String> removed = List.of();
        List<String> addedSame = List.of();
        Map<String, String> addedRenamed = Map.of();
        if (defineHere) {
            PrevMap prev = this.prevMapByKey.get(key);
            List<String> dRem = prev == null ? List.of() : prev.entries().keySet().stream().filter(k -> !map.containsKey(k)).sorted().toList();
            List<String> dSame = new ArrayList<>();
            Map<String, String> dRen = new LinkedHashMap<>();
            if (prev != null) {
                map.forEach((k, v) -> {
                    if (!v.equals(prev.entries().get(k))) {
                        if (k.equals(v)) {
                            dSame.add(k);
                        } else {
                            dRen.put(k, v);
                        }
                    }
                });
            }
            if (prev != null && dRem.size() + dSame.size() + dRen.size() < map.size()) {
                parent = prev.ownerClass();
                removed = dRem;
                addedSame = dSame;
                addedRenamed = dRen;
            } else {
                List<String> fSame = new ArrayList<>();
                Map<String, String> fRen = new LinkedHashMap<>();
                map.forEach((k, v) -> {
                    if (k.equals(v)) {
                        fSame.add(k);
                    } else {
                        fRen.put(k, v);
                    }
                });
                addedSame = fSame;
                addedRenamed = fRen;
            }
        }
        this.prevMapByKey.put(key, new PrevMap(owner, Map.copyOf(map)));
        return new MapDecl(nestedName, ftype, owner, defineHere, map.size(), parent, removed, addedSame, addedRenamed);
    }

    private void emitBuildFeatureMap(StringBuilder sb, List<MapDecl> decls) {
        sb.append("\n    @Override\n    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {\n")
                .append("        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();\n");
        for (MapDecl d : decls) {
            sb.append("        result.put(").append(d.ftype()).append(", buildMap(").append(d.size()).append(", ")
                    .append(d.ownerClass()).append("::apply").append(d.nestedName()).append("Map));\n");
        }
        sb.append("        return Map.copyOf(result);\n    }\n");
        decls.stream().filter(MapDecl::defineHere).forEach(d -> emitApplyMap(sb, d));
    }

    private void emitApplyMap(StringBuilder sb, MapDecl decl) {
        String method = "apply" + decl.nestedName() + "Map";
        int totalOps = decl.removed().size() + decl.addedSame().size() + decl.addedRenamed().size();
        sb.append("\n    static void ").append(method).append("(@NotNull Map<@NotNull String, @NotNull String> map) {\n");
        if (decl.parentClass() != null) {
            sb.append("        ").append(decl.parentClass()).append(".").append(method).append("(map);\n");
        }
        if (totalOps <= 1200) {
            emitVarargs(sb, "removeAll", decl.removed());
            emitVarargs(sb, "putSame", decl.addedSame());
            decl.addedRenamed().forEach((k, v) -> sb.append("        map.put(").append(quote(k)).append(", ").append(quote(v)).append(");\n"));
            sb.append("    }\n");
            return;
        }
        StringBuilder helpers = new StringBuilder();
        int idx = emitChunkedVarargs(sb, helpers, method, "removeAll", decl.removed(), 0);
        idx = emitChunkedVarargs(sb, helpers, method, "putSame", decl.addedSame(), idx);
        List<Map.Entry<String, String>> renamed = new ArrayList<>(decl.addedRenamed().entrySet());
        for (int from = 0; from < renamed.size(); from += 400) {
            sb.append("        ").append(method).append("_").append(idx).append("(map);\n");
            helpers.append("\n    private static void ").append(method).append("_").append(idx++)
                    .append("(@NotNull Map<@NotNull String, @NotNull String> map) {\n");
            renamed.subList(from, Math.min(renamed.size(), from + 400))
                    .forEach(e -> helpers.append("        map.put(").append(quote(e.getKey())).append(", ").append(quote(e.getValue())).append(");\n"));
            helpers.append("    }\n");
        }
        sb.append("    }\n").append(helpers);
    }

    private int emitChunkedVarargs(StringBuilder sb, StringBuilder helpers, String method, String helper, List<String> items, int idx) {
        for (int from = 0; from < items.size(); from += 1200) {
            sb.append("        ").append(method).append("_").append(idx).append("(map);\n");
            helpers.append("\n    private static void ").append(method).append("_").append(idx++)
                    .append("(@NotNull Map<@NotNull String, @NotNull String> map) {\n");
            emitVarargs(helpers, helper, items.subList(from, Math.min(items.size(), from + 1200)));
            helpers.append("    }\n");
        }
        return idx;
    }

    private void emitVarargs(StringBuilder sb, String helper, List<String> keys) {
        for (int from = 0; from < keys.size(); from += 100) {
            int to = Math.min(keys.size(), from + 100);
            sb.append("        ").append(helper).append("(map");
            if (to - from <= 8) {
                keys.subList(from, to).forEach(k -> sb.append(", ").append(quote(k)));
                sb.append(");\n");
            } else {
                sb.append(",\n");
                for (int i = from; i < to; i++) {
                    sb.append((i - from) % 8 == 0 ? "                " : ", ").append(quote(keys.get(i)));
                    if (i + 1 < to && (i - from + 1) % 8 == 0) {
                        sb.append(",\n");
                    }
                }
                sb.append("\n        );\n");
            }
        }
    }

    private Map<String, Map<String, String>> collectRenamedTags(VersionMappings mappings) {
        Map<String, Map<String, String>> out = new LinkedHashMap<>();
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            Map<String, String> renamed = new TreeMap<>();
            mappings.tagMaps().getOrDefault(spec.key(), Map.of()).forEach((k, v) -> {
                if (!k.equals(v)) {
                    renamed.put(k, v);
                }
            });
            if (!renamed.isEmpty()) {
                out.put(spec.key(), renamed);
            }
        }
        return out;
    }

    private void emitBuildTagMap(StringBuilder sb, Map<String, Map<String, String>> renamedByKey) {
        sb.append("\n    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {\n")
                .append("        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();\n");
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            Map<String, String> renamed = renamedByKey.get(spec.key());
            if (renamed != null && !renamed.isEmpty()) {
                sb.append("        Map<String, String> ").append(spec.key()).append(" = new HashMap<>();\n");
                renamed.forEach((k, v) -> sb.append("        ").append(spec.key()).append(".put(\"").append(k).append("\", \"").append(v).append("\");\n"));
                sb.append("        result.put(").append(spec.ftype()).append(", Map.copyOf(").append(spec.key()).append("));\n");
            }
        }
        sb.append("        return Map.copyOf(result);\n    }\n");
    }

    private List<ImplDecl> collectImplDecls(
            VersionSnapshot snap,
            String implClass,
            VersionMappings mappings,
            List<ApiDecl> apiDecls,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec
    ) {
        Map<String, ApiDecl> apiByKey = new HashMap<>();
        apiDecls.forEach(d -> apiByKey.put(d.catalogKey(), d));
        List<ImplDecl> decls = new ArrayList<>();
        for (FeatureSpec spec : VersionSnapshot.FEATURE_SPECS) {
            ApiDecl api = Objects.requireNonNull(apiByKey.get("feature:" + spec.key()));
            Map<String, String> verToCur = mappings.featureMaps().get(spec.key());
            Map<String, String> resolved = new LinkedHashMap<>();
            api.idToMethod().forEach((id, m) -> resolved.put(m, verToCur.getOrDefault(id, "UNBOUND:" + id)));
            List<String> baseImps = new ArrayList<>(List.of("dev.lucaargolo.nexo.api.feature.Feature", spec.imp()));
            if ("loots".equals(spec.key())) {
                baseImps.addAll(List.of("dev.lucaargolo.nexo.feature.loot.MinecraftLoot", "net.minecraft.core.registries.Registries",
                        "net.minecraft.resources.ResourceKey", "net.minecraft.resources.ResourceLocation"));
            }
            addImplDecl(decls, "feature", api, implClass, spec.type(), spec.ftype(), "", "", "", verToCur, Map.of(),
                    resolved, baseImps, List.of("dev.lucaargolo.nexo.api.feature.Feature", spec.imp()));
        }
        addDataImpl(decls, "data:data", "DataBase<?>", "get", mappings.compToCur(), apiByKey, implClass);
        addDataImpl(decls, "data:attributes", "DataBase<Double>", "getDouble", mappings.attrToCur(), apiByKey, implClass);
        addDataImpl(decls, "data:properties", "DataBase.Constrained<?>", "getConstrained", mappings.propToCur(), apiByKey, implClass);
        for (ResourceSpec spec : VersionSnapshot.RESOURCE_SPECS) {
            ApiDecl api = Objects.requireNonNull(apiByKey.get("resource:" + spec.key()));
            Map<String, String> present = mappings.resourceMaps().get(spec.key());
            String prefix = mappings.resourceLocPrefixes().getOrDefault(spec.key(), spec.locPrefix());
            Map<String, String> resolved = new LinkedHashMap<>();
            api.idToMethod().forEach((id, m) -> resolved.put(m, present.containsKey(id) ? prefix + present.get(id) + spec.locSuffix() : "NULL"));
            List<String> imps = List.of("dev.lucaargolo.nexo.api.resource.Resource", spec.imp());
            addImplDecl(decls, "resource", api, implClass, spec.type(), spec.rtype(), "", prefix, spec.locSuffix(), Map.of(), present, resolved, imps, imps);
        }
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            ApiDecl api = Objects.requireNonNull(apiByKey.get("tag:" + spec.key()));
            Map<String, String> tagToCur = mappings.tagMaps().get(spec.key());
            Map<String, String> resolved = new LinkedHashMap<>();
            api.idToMethod().forEach((id, m) -> resolved.put(m, tagToCur.getOrDefault(id, id)));
            List<String> imps = List.of("dev.lucaargolo.nexo.api.feature.Feature");
            addImplDecl(decls, "tag", api, implClass, "Feature.Tag", spec.ftype(), "", "", "", tagToCur, Map.of(), resolved, imps, imps);
        }
        for (VersionedKeySpec spec : keySpecs) {
            ApiDecl api = Objects.requireNonNull(apiByKey.get("key:" + spec.accessor()));
            Map<String, String> active = KeyCatalogs.resolveActiveKeys(spec, snap.version(), this.currentVersion);
            Map<String, String> resolved = new LinkedHashMap<>();
            api.idToMethod().forEach((id, m) -> resolved.put(m, active.get(id) != null ? active.get(id) : "NULL"));
            List<String> imps = List.of("dev.lucaargolo.nexo.api.util.Key");
            addImplDecl(decls, "key", api, implClass, spec.keyType(), "", "", "", "", active, Map.of(), resolved, imps, imps);
        }
        ApiDecl colorApi = Objects.requireNonNull(apiByKey.get("color:colors"));
        Map<String, String> activeColors = ColorCatalogs.resolveActiveColors(colorSpec, snap.version(), this.currentVersion);
        Map<String, String> resolvedColors = new LinkedHashMap<>();
        colorApi.idToMethod().forEach((id, m) -> resolvedColors.put(m, activeColors.get(id) != null ? activeColors.get(id) : "NULL"));
        List<String> colorImps = List.of("dev.lucaargolo.nexo.api.util.Color", "dev.lucaargolo.nexo.platform.MinecraftColors");
        addImplDecl(decls, "color", colorApi, implClass, "Color", "", "", "", "", activeColors, Map.of(), resolvedColors, colorImps, colorImps);
        return decls;
    }

    private void addDataImpl(
            List<ImplDecl> decls,
            String catalogKey,
            String type,
            String helper,
            Map<String, String> mapToCur,
            Map<String, ApiDecl> apiByKey,
            String implClass
    ) {
        ApiDecl api = Objects.requireNonNull(apiByKey.get(catalogKey));
        Map<String, String> resolved = new LinkedHashMap<>();
        api.idToMethod().forEach((id, m) -> resolved.put(m, mapToCur.getOrDefault(id, "UNBOUND:" + id)));
        List<String> deltaImps = List.of("dev.lucaargolo.nexo.api.feature.Feature", "dev.lucaargolo.nexo.api.feature.data.DataBase");
        List<String> baseImps = new ArrayList<>(deltaImps);
        if (!"get".equals(helper)) {
            baseImps.add("dev.lucaargolo.nexo.feature.MinecraftFeature");
        }
        addImplDecl(decls, "data", api, implClass, type, "Feature.Type.data()", helper, "", "", mapToCur, Map.of(), resolved, baseImps, deltaImps);
    }

    private void addImplDecl(
            List<ImplDecl> decls,
            String kind,
            ApiDecl api,
            String implClass,
            String type,
            String typeExpr,
            String helper,
            String locPrefix,
            String locSuffix,
            Map<String, String> mapToCur,
            Map<String, String> resourceTargets,
            Map<String, String> resolved,
            List<String> baseImps,
            List<String> deltaImps
    ) {
        String apiOwner = api.ownerClass();
        String existing = this.implOwnerBySig.putIfAbsent(api.catalogKey() + ":" + apiOwner + "=>" + mapSig(resolved), implClass);
        boolean defineHere = existing == null;
        String implOwner = defineHere ? implClass : existing;
        String parentImpl = null;
        Map<String, String> emit = Map.of();
        List<String> reqImps = List.of();
        PrevImpl prev = this.prevImplByKey.get(api.catalogKey());
        if (defineHere) {
            boolean strictExtend = "key".equals(kind) || "color".equals(kind);
            boolean canExtend = prev != null && (!strictExtend || prev.apiOwner().equals(apiOwner)
                    || (api.parentApiClass() != null && prev.apiOwner().equals(api.parentApiClass())));
            if (canExtend) {
                parentImpl = prev.implOwner();
                Map<String, String> delta = new LinkedHashMap<>();
                api.idToMethod().forEach((id, m) -> {
                    if (!Objects.equals(prev.resolved().get(m), resolved.get(m))) {
                        delta.put(id, m);
                    }
                });
                emit = delta;
                reqImps = delta.isEmpty() ? List.of() : deltaImps;
            } else {
                emit = api.idToMethod();
                reqImps = baseImps;
            }
        }
        Map<String, String> effective;
        if (parentImpl != null && prev != null) {
            effective = new LinkedHashMap<>(prev.resolved());
            effective.putAll(resolved);
        } else {
            effective = !defineHere && prev != null && prev.implOwner().equals(implOwner) ? prev.resolved() : resolved;
        }
        this.prevImplByKey.put(api.catalogKey(), new PrevImpl(apiOwner, implOwner, Map.copyOf(effective)));
        decls.add(new ImplDecl(kind, api.accessor(), api.nestedName(), apiOwner, implOwner, parentImpl, defineHere,
                type, typeExpr, helper, locPrefix, locSuffix, emit, mapToCur, resourceTargets, reqImps));
    }

    private void emitNestedImpl(StringBuilder sb, String verClass, ImplDecl decl) {
        String apiType = decl.apiOwner().equals(verClass) ? decl.nestedName() : decl.apiOwner() + "." + decl.nestedName();
        String nestedImpl = decl.nestedName() + "Impl";
        sb.append("\n    static class ").append(nestedImpl);
        if (decl.parentImpl() != null) {
            sb.append(" extends ").append(decl.parentImpl()).append(".").append(nestedImpl);
        }
        sb.append(" implements ").append(apiType).append(" {\n");
        if (!"tag".equals(decl.kind()) && !"color".equals(decl.kind())) {
            if (decl.parentImpl() == null) {
                sb.append("\n        protected final @NotNull NexoMinecraft nexo;\n\n        public ")
                        .append(nestedImpl).append("(@NotNull NexoMinecraft nexo) {\n            this.nexo = nexo;\n        }\n");
            } else {
                sb.append("\n        public ").append(nestedImpl).append("(@NotNull NexoMinecraft nexo) {\n            super(nexo);\n        }\n");
            }
        }
        switch (decl.kind()) {
            case "feature" -> {
                decl.emit().forEach((id, m) -> {
                    String resolved = decl.mapToCur().get(id);
                    sb.append("\n        @Override\n        public @NotNull Feature.Identity<").append(decl.type()).append("> ").append(m).append("() {\n")
                            .append(resolved != null ? "            return get(" + quote(resolved) + ");\n"
                                    : "            return Feature.Identity.unbound(" + decl.typeExpr() + ", Location.of(\"minecraft\", " + quote(id) + "));\n")
                            .append("        }\n");
                });
                if (decl.parentImpl() == null) {
                    sb.append("\n        protected @NotNull Feature.Identity<").append(decl.type()).append("> get(@NotNull String id) {\n")
                            .append("loots".equals(decl.accessor())
                                    ? "            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();\n"
                                    : "            return this.nexo.features().get(" + decl.typeExpr() + ", Location.of(\"minecraft\", id));\n")
                            .append("        }\n");
                }
            }
            case "data" -> {
                decl.emit().forEach((id, m) -> {
                    String resolved = decl.mapToCur().get(id);
                    sb.append("\n        @Override\n        public @NotNull Feature.Identity<").append(decl.type()).append("> ").append(m).append("() {\n")
                            .append(resolved != null ? "            return " + decl.helper() + "(" + quote(resolved) + ");\n"
                                    : "            return Feature.Identity.unbound(Feature.Type.data(), Location.of(\"minecraft\", " + quote(id) + "));\n")
                            .append("        }\n");
                });
                if (decl.parentImpl() == null) {
                    sb.append(switch (decl.helper()) {
                        case "get" -> """

                                protected @NotNull Feature.Identity<DataBase<?>> get(@NotNull String id) {
                                    return this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id));
                                }
                        """;
                        case "getDouble" -> """

                                protected @NotNull Feature.Identity<DataBase<Double>> getDouble(@NotNull String id) {
                                    return MinecraftFeature.filter(
                                            this.nexo,
                                            this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id)),
                                            data -> data.initial() instanceof Double ? Nexo.<DataBase<Double>>type(DataBase.class).cast(data) : null
                                    );
                                }
                        """;
                        default -> """

                                protected @NotNull Feature.Identity<DataBase.Constrained<?>> getConstrained(@NotNull String id) {
                                    return MinecraftFeature.filter(
                                            this.nexo,
                                            this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id)),
                                            data -> data instanceof DataBase.Constrained<?> constrained ? constrained : null
                                    );
                                }
                        """;
                    });
                }
            }
            case "resource" -> {
                decl.emit().forEach((id, m) -> {
                    String target = decl.resourceTargets().get(id);
                    sb.append("\n        @Override\n        public @Nullable ").append(decl.type()).append(" ").append(m).append("() {\n")
                            .append(target != null ? "            return get(" + quote(decl.locPrefix() + target + decl.locSuffix()) + ");\n" : "            return null;\n")
                            .append("        }\n");
                });
                if (decl.parentImpl() == null) {
                    sb.append("\n        protected @Nullable ").append(decl.type()).append(" get(@NotNull String path) {\n")
                            .append("            return this.nexo.resources().get(").append(decl.typeExpr())
                            .append(", Location.of(\"minecraft\", path), this.nexo.minecraft().").append(this.runtimeAccessor).append("());\n        }\n");
                }
            }
            case "tag" -> decl.emit().forEach((id, m) -> sb.append("\n        @Override\n        public @NotNull Feature.Tag ").append(m).append("() {\n")
                    .append("            return Feature.Tag.of(\"minecraft\", ").append(quote(decl.mapToCur().getOrDefault(id, id))).append(");\n        }\n"));
            case "key" -> decl.emit().forEach((id, m) -> {
                String resolved = decl.mapToCur().get(id);
                sb.append("\n        @Override\n        public ").append(resolved != null ? "@NotNull" : "@Nullable").append(" Key<").append(decl.type()).append("> ")
                        .append(m).append("() {\n            return ")
                        .append(resolved != null ? "this.nexo.createKey(\"minecraft\", " + quote(resolved) + ")" : "null").append(";\n        }\n");
            });
            case "color" -> decl.emit().forEach((id, m) -> {
                String resolved = decl.mapToCur().get(id);
                sb.append("\n        @Override\n        public @Nullable Color ").append(m).append("() {\n            return ")
                        .append(resolved != null ? "MinecraftColors.resolve(" + quote(resolved) + ")" : "null").append(";\n        }\n");
            });
            default -> {}
        }
        sb.append("\n    }\n");
    }

    public static void write(
            File cache,
            File apiRoot,
            File commonRoot,
            List<VersionSnapshot> snapshots,
            Map<String, VersionMappings> mappings,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec,
            String currentVersion
    ) throws IOException {
        File staging = new File(cache, "generated-staging");
        deleteDir(staging);
        emitAll(new File(staging, "api"), new File(staging, "common"), snapshots, mappings, keySpecs, colorSpec, currentVersion);
        for (String sub : List.of("feature", "resource", "tag", "key")) {
            deleteDir(new File(apiRoot, "dev/lucaargolo/nexo/api/platform/minecraft/" + sub));
            deleteDir(new File(commonRoot, "dev/lucaargolo/nexo/platform/minecraft/" + sub));
        }
        deleteMatching(new File(apiRoot, "dev/lucaargolo/nexo/api/platform/minecraft"), "Minecraft", "Platform.java");
        deleteMatching(new File(commonRoot, "dev/lucaargolo/nexo/platform/minecraft"), "Minecraft", "PlatformImpl.java");
        copyTree(new File(staging, "api/dev"), new File(apiRoot, "dev"));
        copyTree(new File(staging, "common/dev"), new File(commonRoot, "dev"));
        deleteDir(staging);
    }

    public static void emitAll(
            File apiRoot,
            File commonRoot,
            List<VersionSnapshot> snapshots,
            Map<String, VersionMappings> mappingsByVersion,
            List<VersionedKeySpec> keySpecs,
            VersionedColorSpec colorSpec,
            String currentVersion
    ) throws IOException {
        new PlatformGenerator(currentVersion).emit(apiRoot, commonRoot, snapshots, mappingsByVersion, keySpecs, colorSpec);
    }

    private static String quote(String value) {
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\' -> sb.append("\\\\");
                case '"' -> sb.append("\\\"");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c < 0x20 || c == 0x7f ? String.format(Locale.ROOT, "\\u%04x", (int) c) : c);
            }
        }
        return sb.append('"').toString();
    }

    private static String mapSig(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        map.forEach((k, v) -> sb.append(k).append('=').append(v).append(';'));
        return sb.toString();
    }

    private static void copyTree(File src, File dst) throws IOException {
        if (!src.exists()) {
            return;
        }
        try (Stream<Path> walk = Files.walk(src.toPath())) {
            for (Path p : walk.sorted().toList()) {
                Path target = dst.toPath().resolve(src.toPath().relativize(p));
                Files.createDirectories(Files.isDirectory(p) ? target : target.getParent());
                if (!Files.isDirectory(p)) {
                    Files.copy(p, target, StandardCopyOption.REPLACE_EXISTING);
                }
            }
        }
    }

    private static void deleteDir(File dir) throws IOException {
        if (dir.exists()) {
            try (Stream<Path> walk = Files.walk(dir.toPath())) {
                for (Path p : walk.sorted(Comparator.reverseOrder()).toList()) {
                    Files.deleteIfExists(p);
                }
            }
        }
    }

    private static void deleteMatching(File dir, String prefix, String suffix) throws IOException {
        File[] files = dir.listFiles((d, n) -> n.startsWith(prefix) && n.endsWith(suffix));
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) {
                    Files.deleteIfExists(f.toPath());
                }
            }
        }
    }

    private record PrevApi(String ownerClass, Set<String> methods) {}

    private record ApiDecl(
            String catalogKey,
            String accessor,
            String nestedName,
            String ownerClass,
            String parentApiClass,
            boolean defineHere,
            String returnType,
            Map<String, String> idToMethod,
            List<String> emitMethods,
            List<String> imports
    ) {}

    private record PrevImpl(String apiOwner, String implOwner, Map<String, String> resolved) {}

    private record ImplDecl(
            String kind,
            String accessor,
            String nestedName,
            String apiOwner,
            String implOwner,
            String parentImpl,
            boolean defineHere,
            String type,
            String typeExpr,
            String helper,
            String locPrefix,
            String locSuffix,
            Map<String, String> emit,
            Map<String, String> mapToCur,
            Map<String, String> resourceTargets,
            List<String> imports
    ) {}

    private record PrevMap(String ownerClass, Map<String, String> entries) {}

    private record MapDecl(
            String nestedName,
            String ftype,
            String ownerClass,
            boolean defineHere,
            int size,
            String parentClass,
            List<String> removed,
            List<String> addedSame,
            Map<String, String> addedRenamed
    ) {}

}
