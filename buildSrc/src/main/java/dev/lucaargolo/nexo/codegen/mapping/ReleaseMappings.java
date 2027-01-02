package dev.lucaargolo.nexo.codegen.mapping;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public final class ReleaseMappings {

    private static final String CALAMUS_REVISION = "5927044ea7871e2eb8532b04654433b6520c6ea5";
    private static final Map<String, String> CALAMUS_ANCHORS = Map.of(
            "8", "1.8.8", "9", "1.9.4", "10", "1.10.2", "11", "1.11.2", "12", "1.12.2", "13", "1.13.2"
    );
    private static final Set<String> NATIVE_SRG_RELEASES = Set.of("1.7.10", "1.8.8", "1.9.4", "1.10.2", "1.11.2", "1.12.2", "1.13.2");
    private static final Pattern DESCRIPTOR_CLASS = Pattern.compile("L([^;]+);");

    private static final Map<String, PinnedLegacy> PINNED_LEGACY = Map.ofEntries(
            Map.entry("1.7.10", new PinnedLegacy(false, "1.7.10", "20140925-1.7.10")), Map.entry("1.8.8", new PinnedLegacy(false, "1.8.8", "20151229-1.8.8")),
            Map.entry("1.9.4", new PinnedLegacy(false, "1.9.4", "20160627-1.9.4")), Map.entry("1.10.2", new PinnedLegacy(false, "1.10.2", "20161117-1.10.2")),
            Map.entry("1.11.2", new PinnedLegacy(false, "1.11.2", "20170612-1.11")), Map.entry("1.12.2", new PinnedLegacy(true, "1.12.2", "20180814-1.12")),
            Map.entry("1.13.2", new PinnedLegacy(true, "1.13.2", "20190530-1.13.2")), Map.entry("1.14", new PinnedLegacy(true, "1.14", "20200119-1.14.3")),
            Map.entry("1.14.1", new PinnedLegacy(true, "1.14.1", "20200119-1.14.3")), Map.entry("1.14.2", new PinnedLegacy(true, "1.14.2", "20200119-1.14.3")),
            Map.entry("1.14.3", new PinnedLegacy(true, "1.14.3", "20200119-1.14.3"))
    );

    private final File cache;
    private final JsonObject versionMeta;
    private final String version;
    private final Format format;
    private final GameIndex index;
    private final Map<String, String> jarInternalByMapped;
    private final Map<String, String> mappedByJarInternal;
    private final Map<String, Map<String, String>> sourceFieldNames;
    private final Map<String, Map<String, Set<String>>> sourceMethodNames;
    private File clientJar;

    private ReleaseMappings(
            File cache,
            JsonObject versionMeta,
            String version,
            Format format,
            GameIndex index,
            Map<String, String> jarInternalByMapped,
            Map<String, String> mappedByJarInternal,
            Map<String, Map<String, String>> sourceFieldNames,
            Map<String, Map<String, Set<String>>> sourceMethodNames,
            File clientJar
    ) {
        this.cache = cache;
        this.versionMeta = versionMeta;
        this.version = version;
        this.format = format;
        this.index = index;
        this.jarInternalByMapped = jarInternalByMapped;
        this.mappedByJarInternal = mappedByJarInternal;
        this.sourceFieldNames = sourceFieldNames;
        this.sourceMethodNames = sourceMethodNames;
        this.clientJar = clientJar;
    }

    public String version() {
        return this.version;
    }

    public Format format() {
        return this.format;
    }

    public GameIndex index() {
        return this.index;
    }

    public File clientJar() throws IOException {
        if (this.clientJar == null) {
            this.clientJar = MinecraftDownloads.legacyClientJar(this.cache, this.version, this.versionMeta);
        }
        return this.clientJar;
    }

    public String internalName(String mappedClassName) {
        return this.jarInternalByMapped.get(mappedClassName);
    }

    public String classEntryName(String mappedClassName) {
        String internal = this.jarInternalByMapped.get(mappedClassName);
        return internal == null ? null : internal + ".class";
    }

    public String mappedClassName(String jarInternalName) {
        String internal = jarInternalName.endsWith(".class") ? jarInternalName.substring(0, jarInternalName.length() - 6) : jarInternalName;
        return this.mappedByJarInternal.get(internal);
    }

    public String sourceFieldName(String mappedClassName, String mappedFieldName) {
        if (this.format == Format.NAMED_JAR) {
            GameClassInfo info = this.index.classes().get(mappedClassName);
            return info != null && info.fields().contains(mappedFieldName) ? mappedFieldName : null;
        }
        Map<String, String> fields = this.sourceFieldNames.get(mappedClassName);
        return fields == null ? null : fields.get(mappedFieldName);
    }

    public Set<String> sourceMethodNames(String mappedClassName, String mappedMethodName) {
        if (this.format == Format.NAMED_JAR) {
            GameClassInfo info = this.index.classes().get(mappedClassName);
            return info != null && info.methods().contains(mappedMethodName) ? Set.of(mappedMethodName) : Set.of();
        }
        Map<String, Set<String>> methods = this.sourceMethodNames.get(mappedClassName);
        return methods == null ? Set.of() : methods.getOrDefault(mappedMethodName, Set.of());
    }

    public byte[] readClassBytes(String mappedClassName) throws IOException {
        String entryName = classEntryName(mappedClassName);
        if (entryName == null) {
            throw new IOException("Unknown mapped class " + mappedClassName + " for " + this.version);
        }
        try (ZipFile zip = new ZipFile(clientJar())) {
            ZipEntry entry = zip.getEntry(entryName);
            if (entry == null) {
                throw new IOException("Missing class entry " + entryName + " for " + mappedClassName + " in " + this.version);
            }
            try (InputStream in = zip.getInputStream(entry)) {
                return in.readAllBytes();
            }
        }
    }

    public String mapDescriptor(String jarDescriptor) {
        return DESCRIPTOR_CLASS.matcher(jarDescriptor).replaceAll(m -> {
            String mapped = this.mappedByJarInternal.get(m.group(1));
            return Matcher.quoteReplacement("L" + (mapped != null ? mapped.replace('.', '/') : m.group(1)) + ";");
        });
    }

    public static Map<String, GameIndex> loadGameIndexes(File cache, Map<String, String> versionUrls, List<VersionSnapshot> snapshots) throws IOException {
        Map<String, GameIndex> result = new HashMap<>();
        for (VersionSnapshot snap : snapshots) {
            ReleaseMappings m = load(cache, versionUrls, snap.version());
            result.put(snap.version(), new GameIndex(m.index().classes(), KeyCatalogs.readLegacySoundChannels(m), KeyCatalogs.readLegacyBlockKeys(m)));
        }
        return result;
    }

    public static ReleaseMappings load(File cache, Map<String, String> versionUrls, String version) throws IOException {
        JsonObject meta = MinecraftDownloads.versionMeta(cache, version, versionUrls);
        JsonObject downloads = meta.getAsJsonObject("downloads");
        if (downloads.has("client_mappings")) {
            JsonObject m = downloads.getAsJsonObject("client_mappings");
            File file = MinecraftDownloads.cachedDownloadVerified(
                    cache, "mappings/official-" + version + ".txt", m.get("url").getAsString(), m.get("sha1").getAsString()
            );
            return loadOfficial(cache, meta, version, file);
        }
        PinnedLegacy pinned = usesCalamus(version)
                ? new PinnedLegacy(false, version, PINNED_LEGACY.get(calamusAnchor(version)).mcpSnapshot())
                : PINNED_LEGACY.get(version);
        if (pinned != null) {
            return loadLegacy(cache, meta, version, pinned);
        }
        File clientJar = MinecraftDownloads.legacyClientJar(cache, version, meta);
        if (isNamedJar(clientJar)) {
            return loadNamed(cache, meta, version, clientJar);
        }
        throw new IllegalStateException("No mapping source available for Minecraft " + version);
    }

    public static boolean usesCalamus(String version) {
        String[] parts = version.split("\\.");
        return parts.length >= 2 && "1".equals(parts[0]) && !NATIVE_SRG_RELEASES.contains(version)
                && (parts[1].matches("[0-7]") || CALAMUS_ANCHORS.containsKey(parts[1]));
    }

    public static File srgArchive(File cache, String version) throws IOException {
        if (!usesCalamus(version)) {
            return forgeSrgArchive(cache, version);
        }
        String dir = "mappings/calamus-" + CALAMUS_REVISION + "/";
        File archive = new File(cache, dir + version + "-srg-v1.zip");
        if (archive.isFile()) {
            return archive;
        }
        String src = "https://raw.githubusercontent.com/OrnitheMC/calamus/" + CALAMUS_REVISION + "/mappings/";
        String anchorVer = calamusAnchor(version);
        File anchor = MinecraftDownloads.cachedDownload(cache, dir + anchorVer + ".tiny", src + anchorVer + ".tiny");
        File target = MinecraftDownloads.cachedDownload(cache, dir + version + ".tiny", src + version + ".tiny");
        String srg = anchorVer.startsWith("1.12.") || anchorVer.startsWith("1.13.")
                ? tsrgToSrg(new String(MinecraftDownloads.readZipBytes(MinecraftDownloads.mcpConfigZip(cache, anchorVer), "config/joined.tsrg"), StandardCharsets.UTF_8))
                : new String(MinecraftDownloads.readZipBytes(forgeSrgArchive(cache, anchorVer), "joined.srg"), StandardCharsets.UTF_8);
        String projected = projectCalamus(srg, Files.readString(anchor.toPath()), Files.readString(target.toPath()));
        Path temp = Files.createTempFile(archive.toPath().getParent(), version + "-", ".zip");
        try {
            try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(temp))) {
                ZipEntry entry = new ZipEntry("joined.srg");
                entry.setTime(0);
                zip.putNextEntry(entry);
                zip.write(projected.getBytes(StandardCharsets.UTF_8));
            }
            Files.move(temp, archive.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
        return archive;
    }

    public static Set<String> readStringConstants(File jarFile, String context) throws IOException {
        Set<String> strings = new TreeSet<>();
        try (ZipFile zip = new ZipFile(jarFile)) {
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry entry = en.nextElement();
                String name = entry.getName();
                if (entry.isDirectory() || !name.endsWith(".class") || name.startsWith("META-INF/") || "module-info.class".equals(name)) {
                    continue;
                }
                try (InputStream raw = zip.getInputStream(entry)) {
                    strings.addAll(readUtf8Constants(raw.readAllBytes()));
                }
            }
        }
        return strings;
    }

    public static List<String> readUtf8Constants(byte[] classBytes) throws IOException {
        List<String> out = new ArrayList<>();
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(classBytes))) {
            if (in.readInt() != 0xCAFEBABE) {
                throw new IOException("Invalid class magic");
            }
            in.skipNBytes(4);
            int count = in.readUnsignedShort();
            for (int i = 1; i < count; i++) {
                int tag = in.readUnsignedByte();
                switch (tag) {
                    case 1 -> out.add(in.readUTF());
                    case 3, 4, 9, 10, 11, 12, 17, 18 -> in.skipNBytes(4);
                    case 5, 6 -> {
                        in.skipNBytes(8);
                        i++;
                    }
                    case 7, 8, 16, 19, 20 -> in.readUnsignedShort();
                    case 15 -> in.skipNBytes(3);
                    default -> throw new IOException("Unsupported constant pool tag " + tag);
                }
            }
        }
        return out;
    }

    public static boolean isSubclass(ZipFile zip, String internal, String target) throws IOException {
        Set<String> seen = new HashSet<>();
        for (String cur = internal; cur != null && seen.add(cur);) {
            if (cur.equals(target)) {
                return true;
            }
            ZipEntry entry = cur.startsWith("java/") || cur.startsWith("javax/") ? null : zip.getEntry(cur + ".class");
            cur = entry == null ? null : new ClassReader(MinecraftDownloads.readEntry(zip, entry)).getSuperName();
        }
        return false;
    }

    public static ClassNode parseClass(byte[] bytes) {
        return parseClass(bytes, false);
    }

    public static ClassNode parseClass(byte[] bytes, boolean skipCode) {
        if (bytes.length > 7 && (((bytes[6] & 0xFF) << 8) | (bytes[7] & 0xFF)) > Opcodes.V21) {
            bytes[6] = (byte) (Opcodes.V21 >>> 8);
            bytes[7] = (byte) Opcodes.V21;
        }
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES | (skipCode ? ClassReader.SKIP_CODE : 0));
        return node;
    }

    public static AbstractInsnNode nextInsn(AbstractInsnNode insn) {
        AbstractInsnNode n = insn == null ? null : insn.getNext();
        while (n != null && n.getOpcode() < 0) {
            n = n.getNext();
        }
        return n;
    }

    public static AbstractInsnNode prevInsn(AbstractInsnNode insn) {
        AbstractInsnNode p = insn == null ? null : insn.getPrevious();
        while (p != null && p.getOpcode() < 0) {
            p = p.getPrevious();
        }
        return p;
    }

    public static Integer intConst(AbstractInsnNode insn) {
        if (insn instanceof IntInsnNode n && (n.getOpcode() == Opcodes.BIPUSH || n.getOpcode() == Opcodes.SIPUSH)) {
            return n.operand;
        }
        if (insn instanceof LdcInsnNode l && l.cst instanceof Integer v) {
            return v;
        }
        int op = insn == null ? -1 : insn.getOpcode();
        return op >= Opcodes.ICONST_M1 && op <= Opcodes.ICONST_5 ? op - Opcodes.ICONST_0 : null;
    }

    public static Map<String, String> parseClassMap(File file) throws IOException {
        String text;
        if (file.getName().endsWith(".zip")) {
            try (ZipFile zip = new ZipFile(file)) {
                ZipEntry e = zip.getEntry("config/joined.tsrg");
                text = new String(MinecraftDownloads.readEntry(zip, e != null ? e : zip.getEntry("joined.srg")), StandardCharsets.UTF_8);
            }
        } else {
            text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        }
        Map<String, String> map = new HashMap<>();
        for (String line : text.split("\\r?\\n")) {
            if (line.isEmpty() || line.startsWith("#") || Character.isWhitespace(line.charAt(0))) {
                continue;
            }
            if (line.startsWith("CL: ")) {
                String[] t = line.substring(4).split("\\s+");
                if (t.length >= 2) {
                    map.put(t[1], t[0]);
                }
            } else if (line.contains(" -> ")) {
                int arrow = line.indexOf(" -> ");
                String mapped = line.substring(0, arrow).trim().replace('.', '/');
                String target = line.substring(arrow + 4).trim();
                int colon = target.indexOf(':');
                map.put(mapped, (colon >= 0 ? target.substring(0, colon) : target).trim().replace('.', '/'));
            } else {
                String[] t = line.trim().split("\\s+");
                if (t.length >= 2 && !"tsrg2".equals(t[0])) {
                    map.put(t[1], t[0]);
                }
            }
        }
        return map;
    }

    // --- Official / Named / Legacy Loading ---

    private static ReleaseMappings loadOfficial(File cache, JsonObject meta, String version, File mappingsFile) throws IOException {
        IndexBuilder builder = new IndexBuilder();
        Map<String, String> jarByMapped = new LinkedHashMap<>();
        Map<String, String> mappedByJar = new LinkedHashMap<>();
        Map<String, Map<String, String>> srcFields = new TreeMap<>();
        Map<String, Map<String, Set<String>>> srcMethods = new TreeMap<>();
        String curClass = null;
        for (String line : Files.readAllLines(mappingsFile.toPath(), StandardCharsets.UTF_8)) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            if (!Character.isWhitespace(line.charAt(0))) {
                int arrow = line.lastIndexOf(" -> ");
                String mapped = line.substring(0, arrow).trim();
                String obf = line.substring(arrow + 4).trim();
                obf = (obf.endsWith(":") ? obf.substring(0, obf.length() - 1) : obf).replace('.', '/');
                curClass = mapped;
                builder.addClass(mapped, obf + ".class");
                jarByMapped.put(mapped, obf);
                mappedByJar.put(obf, mapped);
                continue;
            }
            String trimmed = line.trim();
            int arrow = trimmed.lastIndexOf(" -> ");
            String left = trimmed.substring(0, arrow).trim().replaceFirst("^\\d+:\\d+:", "").trim();
            String right = trimmed.substring(arrow + 4).trim();
            int paren = left.indexOf('(');
            if (paren >= 0) {
                String method = left.substring(left.lastIndexOf(' ', paren) + 1, paren).trim();
                builder.addMethod(curClass, method);
                srcMethods.computeIfAbsent(curClass, ignored -> new TreeMap<>()).computeIfAbsent(method, ignored -> new TreeSet<>()).add(right);
            } else {
                int space = left.lastIndexOf(' ');
                String type = left.substring(0, space).trim();
                String field = left.substring(space + 1).trim();
                builder.addField(curClass, field, type);
                srcFields.computeIfAbsent(curClass, ignored -> new TreeMap<>()).put(field, right);
            }
        }
        return new ReleaseMappings(
                cache, meta, version, Format.OFFICIAL_MAPPINGS, builder.build(),
                Collections.unmodifiableMap(jarByMapped), Collections.unmodifiableMap(mappedByJar),
                freezeFields(srcFields), freezeMethods(srcMethods), null
        );
    }

    private static ReleaseMappings loadNamed(File cache, JsonObject meta, String version, File clientJar) throws IOException {
        IndexBuilder builder = new IndexBuilder();
        Map<String, String> jarByMapped = new LinkedHashMap<>();
        Map<String, String> mappedByJar = new LinkedHashMap<>();
        for (ClassInfo info : readAllClasses(clientJar).values()) {
            String mapped = info.internalName().replace('/', '.');
            builder.addClass(mapped, info.internalName() + ".class");
            info.fields().forEach((n, d) -> builder.addField(mapped, n, descriptorType(d, Map.of())));
            info.methods().forEach(m -> builder.addMethod(mapped, m));
            jarByMapped.put(mapped, info.internalName());
            mappedByJar.put(info.internalName(), mapped);
        }
        return new ReleaseMappings(
                cache, meta, version, Format.NAMED_JAR, builder.build(),
                Collections.unmodifiableMap(jarByMapped), Collections.unmodifiableMap(mappedByJar), Map.of(), Map.of(), clientJar
        );
    }

    private static ReleaseMappings loadLegacy(File cache, JsonObject meta, String version, PinnedLegacy pinned) throws IOException {
        File mcpZip = MinecraftDownloads.cachedDownload(
                cache, "mappings/mcp_snapshot/" + pinned.mcpSnapshot() + ".zip",
                MinecraftDownloads.MCP_MAVEN_BASE + "mcp_snapshot/" + pinned.mcpSnapshot() + "/mcp_snapshot-" + pinned.mcpSnapshot() + ".zip"
        );
        Map<String, String> fieldCsv = readCsvNames(MinecraftDownloads.readZipBytes(mcpZip, "fields.csv"));
        Map<String, String> methodCsv = readCsvNames(MinecraftDownloads.readZipBytes(mcpZip, "methods.csv"));
        byte[] data = pinned.tsrg()
                ? MinecraftDownloads.readZipBytes(MinecraftDownloads.mcpConfigZip(cache, pinned.mappingVersion()), "config/joined.tsrg")
                : MinecraftDownloads.readZipBytes(srgArchive(cache, pinned.mappingVersion()), "joined.srg");

        Map<String, ParsedClass> byObf = new LinkedHashMap<>();
        Map<String, ParsedClass> byMapped = new LinkedHashMap<>();
        ParsedClass cur = null;
        for (String raw : new String(data, StandardCharsets.UTF_8).split("\\r?\\n")) {
            if (raw.isBlank() || raw.trim().startsWith("#")) {
                continue;
            }
            if (pinned.tsrg()) {
                String[] tok = raw.trim().split("\\s+");
                if (!Character.isWhitespace(raw.charAt(0))) {
                    cur = getOrCreate(byObf, byMapped, tok[0], tok[1].replace('/', '.'));
                } else if (cur != null && tok.length == 3 && tok[1].startsWith("(")) {
                    cur.addMethod(tok[0], methodCsv.getOrDefault(tok[2], tok[2]));
                } else if (cur != null && tok.length == 2) {
                    cur.addField(tok[0], fieldCsv.getOrDefault(tok[1], tok[1]));
                }
            } else if (raw.startsWith("CL: ") || raw.startsWith("FD: ") || raw.startsWith("MD: ")) {
                String[] tok = raw.substring(4).trim().split("\\s+");
                if (raw.startsWith("CL: ")) {
                    getOrCreate(byObf, byMapped, tok[0], tok[1].replace('/', '.'));
                } else {
                    boolean isMethod = raw.startsWith("MD: ");
                    String mappedSpec = tok[isMethod ? 2 : 1];
                    int s0 = tok[0].lastIndexOf('/');
                    int s1 = mappedSpec.lastIndexOf('/');
                    String leaf = mappedSpec.substring(s1 + 1);
                    ParsedClass pc = getOrCreate(byObf, byMapped, tok[0].substring(0, s0), mappedSpec.substring(0, s1).replace('/', '.'));
                    if (isMethod) {
                        pc.addMethod(tok[0].substring(s0 + 1), methodCsv.getOrDefault(leaf, leaf));
                    } else {
                        pc.addField(tok[0].substring(s0 + 1), fieldCsv.getOrDefault(leaf, leaf));
                    }
                }
            }
        }

        File clientJar = MinecraftDownloads.legacyClientJar(cache, version, meta);
        Map<String, ClassInfo> bytecode = readAllClasses(clientJar);
        Map<String, String> jarByMapped = new LinkedHashMap<>();
        Map<String, String> mappedByJar = new LinkedHashMap<>();
        byObf.values().forEach(pc -> {
            jarByMapped.put(pc.mappedName, pc.obfInternal);
            mappedByJar.put(pc.obfInternal, pc.mappedName);
        });
        IndexBuilder builder = new IndexBuilder();
        Map<String, Map<String, String>> srcFields = new TreeMap<>();
        Map<String, Map<String, Set<String>>> srcMethods = new TreeMap<>();
        for (ParsedClass pc : byObf.values()) {
            builder.addClass(pc.mappedName, pc.obfInternal + ".class");
            ClassInfo info = bytecode.get(pc.obfInternal);
            pc.obfToMappedFields.forEach((obf, mapped) -> {
                String desc = info == null ? null : info.fields().get(obf);
                builder.addField(pc.mappedName, mapped, desc == null ? null : descriptorType(desc, mappedByJar));
            });
            pc.mappedMethods.forEach(m -> builder.addMethod(pc.mappedName, m));
            if (!pc.mappedToObfFields.isEmpty()) {
                srcFields.put(pc.mappedName, Map.copyOf(pc.mappedToObfFields));
            }
            if (!pc.mappedToObfMethods.isEmpty()) {
                srcMethods.put(pc.mappedName, freezeMethods(Map.of(pc.mappedName, pc.mappedToObfMethods)).get(pc.mappedName));
            }
        }
        return new ReleaseMappings(
                cache, meta, version, pinned.tsrg() ? Format.MCP_CONFIG_TSRG : Format.MCP_SRG, builder.build(),
                Collections.unmodifiableMap(jarByMapped), Collections.unmodifiableMap(mappedByJar),
                Collections.unmodifiableMap(srcFields), Collections.unmodifiableMap(srcMethods), clientJar
        );
    }

    // --- Calamus SRG Projection ---

    private static String calamusAnchor(String version) {
        return CALAMUS_ANCHORS.getOrDefault(version.split("\\.")[1], "1.7.10");
    }

    private static File forgeSrgArchive(File cache, String version) throws IOException {
        return MinecraftDownloads.cachedDownload(
                cache, "mappings/mcp_srg/" + version + ".zip",
                MinecraftDownloads.MCP_MAVEN_BASE + "mcp/" + version + "/mcp-" + version + "-srg.zip"
        );
    }

    private static String tsrgToSrg(String text) {
        StringBuilder sb = new StringBuilder();
        String src = "";
        String dst = "";
        for (String line : text.split("\\R")) {
            if (line.isBlank()) {
                continue;
            }
            String[] p = line.strip().split(" ");
            if (!Character.isWhitespace(line.charAt(0))) {
                src = p[0];
                dst = p[1];
                sb.append("CL: ").append(src).append(' ').append(dst).append('\n');
            } else if (p.length == 2) {
                sb.append("FD: ").append(src).append('/').append(p[0]).append(' ').append(dst).append('/').append(p[1]).append('\n');
            } else {
                sb.append("MD: ").append(src).append('/').append(p[0]).append(' ').append(p[1]).append(' ')
                        .append(dst).append('/').append(p[2]).append(' ').append(p[1]).append('\n');
            }
        }
        return sb.toString();
    }

    private static String projectCalamus(String srg, String anchorTiny, String targetTiny) {
        Map<String, String> anchorClasses = new HashMap<>();
        Map<Member, String> anchorMembers = new HashMap<>();
        readTiny(anchorTiny, anchorClasses, anchorMembers);
        Map<String, String> targetIntermediaries = new HashMap<>();
        Map<Member, String> targetSymbols = new HashMap<>();
        readTiny(targetTiny, targetIntermediaries, targetSymbols);

        Map<String, String> targetClasses = new HashMap<>();
        targetIntermediaries.forEach((off, inter) -> targetClasses.put(inter, off));
        Map<Member, Member> targetMembers = new HashMap<>();
        Set<Member> ambiguous = new HashSet<>();
        targetSymbols.forEach((m, inter) -> {
            Member key = new Member(m.kind(), targetIntermediaries.get(m.owner()), inter, "");
            if (targetMembers.putIfAbsent(key, m) != null) {
                ambiguous.add(key);
            }
        });
        ambiguous.forEach(targetMembers::remove);

        StringBuilder out = new StringBuilder();
        for (String line : srg.split("\\R")) {
            String[] p = line.split(" ");
            if ("CL:".equals(p[0])) {
                String off = targetClasses.get(anchorClasses.get(p[1]));
                if (off != null) {
                    out.append("CL: ").append(off).append(' ').append(p[2]).append('\n');
                }
            } else if ("FD:".equals(p[0]) || "MD:".equals(p[0])) {
                boolean method = "MD:".equals(p[0]);
                int split = p[1].lastIndexOf('/');
                String owner = p[1].substring(0, split);
                String kind = method ? "METHOD" : "FIELD";
                Member anchor = new Member(kind, owner, p[1].substring(split + 1), method ? p[2] : "");
                Member target = targetMembers.get(new Member(kind, anchorClasses.get(owner), anchorMembers.get(anchor), ""));
                if (target != null) {
                    out.append(p[0]).append(' ').append(target.owner()).append('/').append(target.name()).append(' ');
                    out.append(method ? target.descriptor() + " " + p[3] + " " + p[4] : p[2]).append('\n');
                }
            }
        }
        return out.toString();
    }

    private static void readTiny(String text, Map<String, String> classes, Map<Member, String> members) {
        String[] lines = text.split("\\R");
        boolean split = "v1\tintermediary\tclientOfficial\tserverOfficial".equals(lines[0]);
        Map<String, String> clientNames = new HashMap<>();
        if (split) {
            for (String line : lines) {
                String[] p = line.split("\t", -1);
                if ("CLASS".equals(p[0]) && !p[2].isEmpty()) {
                    clientNames.put(p[1], p[2]);
                }
            }
        }
        for (int i = 1; i < lines.length; i++) {
            String[] p = lines[i].split("\t", -1);
            if ("CLASS".equals(p[0])) {
                String off = split ? p[2] : p[1];
                if (!off.isEmpty()) {
                    classes.put(off, split ? p[1] : p[2]);
                }
            } else if ("METHOD".equals(p[0]) || "FIELD".equals(p[0])) {
                String owner = split ? clientNames.get(p[1]) : p[1];
                String name = split ? p[4] : p[3];
                if (owner != null && !name.isEmpty()) {
                    String desc = "METHOD".equals(p[0])
                            ? (split ? DESCRIPTOR_CLASS.matcher(p[2]).replaceAll(m -> Matcher.quoteReplacement("L" + clientNames.getOrDefault(m.group(1), m.group(1)) + ";")) : p[2])
                            : "";
                    members.put(new Member(p[0], owner, name, desc), split ? p[3] : p[4]);
                }
            }
        }
    }

    // --- Class File Parser & Helpers ---

    private static Map<String, ClassInfo> readAllClasses(File jarFile) throws IOException {
        Map<String, ClassInfo> classes = new LinkedHashMap<>();
        try (ZipFile zip = new ZipFile(jarFile)) {
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                String name = e.getName();
                if (e.isDirectory() || !name.endsWith(".class") || name.startsWith("META-INF/") || "module-info.class".equals(name)) {
                    continue;
                }
                ClassNode node = parseClass(MinecraftDownloads.readEntry(zip, e), true);
                Map<String, String> fields = new LinkedHashMap<>();
                node.fields.forEach(f -> fields.put(f.name, f.desc));
                Set<String> methods = new TreeSet<>();
                node.methods.forEach(m -> methods.add(m.name));
                classes.put(node.name, new ClassInfo(node.name, Map.copyOf(fields), Set.copyOf(methods)));
            }
        }
        return classes;
    }

    private static boolean isNamedJar(File clientJar) throws IOException {
        int named = 0;
        int defPkg = 0;
        for (String e : MinecraftDownloads.readZipEntryNames(clientJar)) {
            if (!e.endsWith(".class") || e.startsWith("META-INF/") || "module-info.class".equals(e)) {
                continue;
            }
            if (e.startsWith("net/minecraft/")) {
                named++;
            }
            if (e.indexOf('/') < 0) {
                defPkg++;
            }
        }
        return named > 0 && defPkg == 0;
    }

    private static Map<String, String> readCsvNames(byte[] data) {
        Map<String, String> names = new LinkedHashMap<>();
        for (String line : new String(data, StandardCharsets.UTF_8).split("\\r?\\n")) {
            String[] p = line.split(",", 3);
            if (p.length >= 2) {
                String key = p[0].trim();
                key = key.substring(key.lastIndexOf('.') + 1);
                if ((key.startsWith("field_") || key.startsWith("func_")) && !p[1].trim().isEmpty()) {
                    names.put(key, p[1].trim());
                }
            }
        }
        return names;
    }

    private static ParsedClass getOrCreate(Map<String, ParsedClass> byObf, Map<String, ParsedClass> byMapped, String obf, String mapped) {
        ParsedClass pc = byObf.getOrDefault(obf, byMapped.get(mapped));
        if (pc == null) {
            pc = new ParsedClass(obf, mapped);
            byObf.put(obf, pc);
            byMapped.put(mapped, pc);
        }
        return pc;
    }

    private static String descriptorType(String desc, Map<String, String> mappedByInternal) {
        if (desc.startsWith("L") && desc.endsWith(";")) {
            String internal = desc.substring(1, desc.length() - 1);
            String mapped = mappedByInternal.get(internal);
            return mapped != null ? mapped : internal.replace('/', '.');
        }
        return desc;
    }

    private static Map<String, Map<String, String>> freezeFields(Map<String, Map<String, String>> src) {
        Map<String, Map<String, String>> out = new TreeMap<>();
        src.forEach((k, v) -> out.put(k, Map.copyOf(v)));
        return Collections.unmodifiableMap(out);
    }

    private static Map<String, Map<String, Set<String>>> freezeMethods(Map<String, Map<String, Set<String>>> src) {
        Map<String, Map<String, Set<String>>> out = new TreeMap<>();
        src.forEach((k, v) -> {
            Map<String, Set<String>> ms = new TreeMap<>();
            v.forEach((mk, mv) -> ms.put(mk, Set.copyOf(mv)));
            out.put(k, Collections.unmodifiableMap(ms));
        });
        return Collections.unmodifiableMap(out);
    }

    public enum Format {
        NAMED_JAR, OFFICIAL_MAPPINGS, MCP_CONFIG_TSRG, MCP_SRG
    }

    public record GameClassInfo(String name, String classEntry, Set<String> fields, Map<String, String> fieldTypes, Set<String> methods) {}

    public record GameIndex(Map<String, GameClassInfo> classes, Set<String> legacySoundChannels, Set<String> legacyBlockKeys) {

        public GameIndex {
            legacySoundChannels = Set.copyOf(legacySoundChannels);
            legacyBlockKeys = Set.copyOf(legacyBlockKeys);
        }

        public GameIndex(Map<String, GameClassInfo> classes) {
            this(classes, Set.of(), Set.of());
        }

    }

    private record PinnedLegacy(boolean tsrg, String mappingVersion, String mcpSnapshot) {}

    private record Member(String kind, String owner, String name, String descriptor) {}

    private record ClassInfo(String internalName, Map<String, String> fields, Set<String> methods) {}

    private static final class IndexBuilder {

        private final Map<String, Set<String>> fields = new HashMap<>();
        private final Map<String, Map<String, String>> fieldTypes = new HashMap<>();
        private final Map<String, Set<String>> methods = new HashMap<>();
        private final Map<String, String> classEntries = new HashMap<>();

        private void addClass(String name, String entry) {
            this.fields.computeIfAbsent(name, ignored -> new TreeSet<>());
            this.fieldTypes.computeIfAbsent(name, ignored -> new TreeMap<>());
            this.methods.computeIfAbsent(name, ignored -> new TreeSet<>());
            if (entry != null && !entry.isEmpty()) {
                this.classEntries.put(name, entry);
            }
        }

        private void addField(String cls, String name, String type) {
            addClass(cls, "");
            this.fields.get(cls).add(name);
            if (type != null && !type.isEmpty()) {
                this.fieldTypes.get(cls).put(name, type);
            }
        }

        private void addMethod(String cls, String name) {
            addClass(cls, "");
            this.methods.get(cls).add(name);
        }

        private GameIndex build() {
            Map<String, GameClassInfo> classes = new TreeMap<>();
            this.fields.keySet().forEach(n -> classes.put(n, new GameClassInfo(
                    n, this.classEntries.getOrDefault(n, ""), Set.copyOf(this.fields.get(n)), Map.copyOf(this.fieldTypes.get(n)), Set.copyOf(this.methods.get(n))
            )));
            return new GameIndex(Map.copyOf(classes));
        }

    }

    private static final class ParsedClass {

        private final String obfInternal;
        private final String mappedName;
        private final Map<String, String> obfToMappedFields = new LinkedHashMap<>();
        private final Map<String, String> mappedToObfFields = new LinkedHashMap<>();
        private final Map<String, Set<String>> mappedToObfMethods = new LinkedHashMap<>();
        private final Set<String> mappedMethods = new TreeSet<>();

        private ParsedClass(String obfInternal, String mappedName) {
            this.obfInternal = obfInternal;
            this.mappedName = mappedName;
        }

        private void addField(String obf, String mapped) {
            this.obfToMappedFields.put(obf, mapped);
            this.mappedToObfFields.putIfAbsent(mapped, obf);
        }

        private void addMethod(String obf, String mapped) {
            this.mappedMethods.add(mapped);
            this.mappedToObfMethods.computeIfAbsent(mapped, ignored -> new TreeSet<>()).add(obf);
        }

    }

}
