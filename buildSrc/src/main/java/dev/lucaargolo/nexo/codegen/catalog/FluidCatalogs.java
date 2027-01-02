package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.VersionCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class FluidCatalogs {

    private FluidCatalogs() {}

    public static List<VersionSnapshot> addHistoricalProperties(File cache, Map<String, String> versionUrls, List<VersionSnapshot> snapshots) throws IOException {
        List<VersionSnapshot> result = new ArrayList<>(snapshots.size());
        for (VersionSnapshot snap : snapshots) {
            DataEntries data = snap.catalogs().data();
            if (!data.fluidPropertyShapes().isEmpty()) {
                result.add(snap);
                continue;
            }
            Map<String, String> derived = extractShapes(cache, versionUrls, snap.version());
            if (derived.isEmpty()) {
                result.add(snap);
                continue;
            }
            DataEntries withFluids = new DataEntries(data.components(), data.attributes(), data.properties(), data.propertyShapes(), Map.copyOf(derived));
            VersionCatalogs c = snap.catalogs();
            result.add(new VersionSnapshot(snap.version(), snap.dataVersion(), snap.assetVersion(),
                    new VersionCatalogs(c.features(), withFluids, c.resources(), c.tags(), c.legacyMetadata(), c.resourceLocPrefixes())));
        }
        return result;
    }

    public static FluidData extractLegacyFluidData(File jarFile, File mappingZip) throws IOException {
        Map<String, String> mappings = ReleaseMappings.parseClassMap(mappingZip);
        Result reg = extract(jarFile, mappings, false);
        return reg.registryPresent() ? new FluidData(reg.fluidIds(), reg.propertyShapes()) : new FluidData(extractBlockBackedFluids(jarFile, mappings), Map.of());
    }

    private static Map<String, String> extractShapes(File cache, Map<String, String> versionUrls, String version) throws IOException {
        JsonObject meta = MinecraftDownloads.versionMeta(cache, version, versionUrls);
        JsonObject dl = meta.getAsJsonObject("downloads");
        File jar = MinecraftDownloads.legacyClientJar(cache, version, meta);
        if (dl.has("client_mappings") && dl.get("client_mappings").isJsonObject()) {
            JsonObject m = dl.getAsJsonObject("client_mappings");
            File mf = MinecraftDownloads.cachedDownloadVerified(cache, "mappings/official-" + version + ".txt", m.get("url").getAsString(), m.get("sha1").getAsString());
            return extract(jar, ReleaseMappings.parseClassMap(mf), false).propertyShapes();
        }
        try (ZipFile z = new ZipFile(jar)) {
            if (z.getEntry("net/minecraft/world/level/material/Fluid.class") != null || z.getEntry("net/minecraft/fluid/Fluid.class") != null) {
                return extract(jar, null, true).propertyShapes();
            }
        }
        File fallbackMap = ReleaseMappings.usesCalamus(version) ? ReleaseMappings.srgArchive(cache, version) : null;
        if (fallbackMap == null) {
            for (String dir : List.of("mcp_config", "mcp_srg")) {
                File local = new File(cache, "mappings/" + dir + "/" + version + ".zip");
                if (local.isFile()) {
                    fallbackMap = local;
                    break;
                }
            }
        }
        if (fallbackMap != null) {
            try {
                return extract(jar, ReleaseMappings.parseClassMap(fallbackMap), false).propertyShapes();
            } catch (IOException ignored) {}
        }
        return extractStructural(jar).propertyShapes();
    }

    private static Result extract(File jarFile, Map<String, String> mappings, boolean named) throws IOException {
        try (JarReader reader = new JarReader(jarFile)) {
            String fluidCls = resolveClass(reader, mappings, named, "net/minecraft/world/level/material/Fluid", "net/minecraft/fluid/Fluid");
            if (fluidCls == null) {
                return new Result(Set.of(), Map.of(), false);
            }
            String fluidsCls = resolveClass(reader, mappings, named, "net/minecraft/world/level/material/Fluids", "net/minecraft/fluid/Fluids");
            LinkedHashMap<String, String> fluidClasses = fluidsCls != null && reader.hasClass(fluidsCls)
                    ? parseRegistrations(reader, fluidsCls, fluidCls, true)
                    : parseRegistrations(reader, fluidCls, fluidCls, false);
            if (fluidClasses.size() < 2) {
                throw new IOException("No fluid registrations in " + jarFile);
            }
            return new Result(Collections.unmodifiableSet(new TreeSet<>(fluidClasses.keySet())),
                    Collections.unmodifiableMap(extractShapes(reader, fluidCls, fluidClasses)), true);
        }
    }

    private static Result extractStructural(File jarFile) throws IOException {
        try (JarReader reader = new JarReader(jarFile)) {
            LinkedHashMap<String, String> best = null;
            for (String cls : reader.classNames()) {
                ClassNode node = reader.read(cls);
                MethodNode clinit = node == null ? null : findMethod(node, "<clinit>", "()V");
                if (clinit == null) {
                    continue;
                }
                List<MethodInsnNode> calls = registerCalls(clinit, null, null, true);
                if (calls.isEmpty()) {
                    continue;
                }
                try {
                    LinkedHashMap<String, String> regs = readRegistrations(reader, clinit, calls, null);
                    String base = regs.size() < 2 ? null : commonSuperclass(reader, new LinkedHashSet<>(regs.values()));
                    if (base != null && !"java/lang/Object".equals(base) && findStateDefMethod(reader, base) != null
                            && (best == null || regs.size() < best.size())) {
                        best = regs;
                    }
                } catch (IOException ignored) {}
            }
            if (best == null) {
                throw new IOException("Could not locate fluid registrations in " + jarFile);
            }
            return new Result(Collections.unmodifiableSet(new TreeSet<>(best.keySet())),
                    Collections.unmodifiableMap(extractShapes(reader, commonSuperclass(reader, new LinkedHashSet<>(best.values())), best)), true);
        }
    }

    private static Set<String> extractBlockBackedFluids(File jarFile, Map<String, String> mappings) throws IOException {
        try (JarReader reader = new JarReader(jarFile)) {
            String blockCls = mappings.get("net/minecraft/block/Block");
            String liquidCls = mappings.get("net/minecraft/block/BlockLiquid");
            MethodNode regMethod = reader.read(blockCls).methods.stream().max(Comparator.comparingInt(m -> {
                int c = 0;
                for (AbstractInsnNode i : m.instructions) {
                    if (i instanceof MethodInsnNode call && isBlockRegCall(call, blockCls)) {
                        c++;
                    }
                }
                return c;
            })).orElseThrow();
            Set<String> result = new TreeSet<>();
            AbstractInsnNode[] insns = regMethod.instructions.toArray();
            for (int idx = 0, start = 0; idx < insns.length; idx++) {
                if (!(insns[idx] instanceof MethodInsnNode call) || !isBlockRegCall(call, blockCls)) {
                    continue;
                }
                String name = null;
                boolean liquid = false;
                for (int j = start; j < idx; j++) {
                    liquid |= insns[j] instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && reader.isAssignable(t.desc, liquidCls);
                    if (name == null && insns[j] instanceof LdcInsnNode l && l.cst instanceof String s) {
                        name = s;
                    }
                }
                if (liquid && name != null) {
                    result.add(MinecraftNaming.stripMinecraft(name));
                }
                start = idx + 1;
            }
            return Collections.unmodifiableSet(result);
        }
    }

    private static boolean isBlockRegCall(MethodInsnNode c, String blockCls) {
        return (c.getOpcode() == Opcodes.INVOKESTATIC && c.owner.equals(blockCls) && c.desc.equals("(ILjava/lang/String;L" + blockCls + ";)V"))
                || (c.getOpcode() == Opcodes.INVOKEVIRTUAL && c.desc.equals("(ILjava/lang/String;Ljava/lang/Object;)V"));
    }

    private static LinkedHashMap<String, String> parseRegistrations(JarReader reader, String ownerCls, String fluidCls, boolean modern) throws IOException {
        ClassNode node = reader.read(ownerCls);
        MethodNode method = modern ? findMethod(node, "<clinit>", "()V") : null;
        if (!modern) {
            int best = 0;
            for (MethodNode m : node.methods) {
                int c = registerCalls(m, fluidCls, fluidCls, false).size();
                if (c > best) {
                    best = c;
                    method = m;
                }
            }
        }
        return readRegistrations(reader, method, registerCalls(method, ownerCls, fluidCls, modern), fluidCls);
    }

    private static List<MethodInsnNode> registerCalls(MethodNode m, String owner, String fluidCls, boolean modern) {
        List<MethodInsnNode> out = new ArrayList<>();
        for (AbstractInsnNode insn : m.instructions) {
            if (!(insn instanceof MethodInsnNode c) || c.getOpcode() != Opcodes.INVOKESTATIC || (owner != null && !owner.equals(c.owner))) {
                continue;
            }
            Type[] args = Type.getArgumentTypes(c.desc);
            Type ret = Type.getReturnType(c.desc);
            if (args.length == 2 && args[1].getSort() == Type.OBJECT && (modern ? ret.equals(args[1]) : ret.getSort() == Type.VOID)
                    && (fluidCls == null || args[1].equals(Type.getObjectType(fluidCls)))) {
                out.add(c);
            }
        }
        return out;
    }

    private static LinkedHashMap<String, String> readRegistrations(JarReader reader, MethodNode m, List<MethodInsnNode> calls, String fluidCls) throws IOException {
        LinkedHashMap<String, String> result = new LinkedHashMap<>();
        String lastStr = null;
        FieldInsnNode lastField = null;
        String pendCls = null;
        String pendStr = null;
        FieldInsnNode pendField = null;
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String s) {
                lastStr = s;
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC) {
                lastField = f;
            } else if (insn instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && (fluidCls == null || reader.isAssignable(t.desc, fluidCls))) {
                pendCls = t.desc;
                pendStr = lastStr;
                pendField = lastField;
            } else if (insn instanceof MethodInsnNode c && calls.contains(c)) {
                if (pendCls == null) {
                    throw new IOException("Missing fluid class");
                }
                String id = pendStr != null ? MinecraftNaming.stripMinecraft(pendStr) : resolveStringField(reader, pendField);
                if (id.isEmpty() || result.put(id, pendCls) != null) {
                    throw new IOException("Invalid fluid id " + id);
                }
                lastStr = null;
                lastField = null;
                pendCls = null;
                pendStr = null;
                pendField = null;
            }
        }
        return result;
    }

    private static Map<String, String> extractShapes(JarReader reader, String fluidCls, LinkedHashMap<String, String> fluidClasses) throws IOException {
        MethodNode stateDef = findStateDefMethod(reader, fluidCls);
        Map<String, String[]> propCache = new HashMap<>();
        Map<String, String> result = new TreeMap<>();
        for (var entry : fluidClasses.entrySet()) {
            Set<String> visited = new HashSet<>();
            for (String cur = entry.getValue(); cur != null && visited.add(cur);) {
                ClassNode node = reader.read(cur);
                for (MethodNode m : node.methods) {
                    if (m.name.equals(stateDef.name) && m.desc.equals(stateDef.desc)) {
                        for (AbstractInsnNode insn : m.instructions) {
                            if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC) {
                                String[] prop = resolveProperty(reader, f.owner, f.name, f.desc, propCache, new HashSet<>());
                                result.put(entry.getKey() + "/" + prop[0], prop[1]);
                            }
                        }
                    }
                }
                cur = cur.equals(fluidCls) ? null : node.superName;
            }
        }
        return result;
    }

    private static MethodNode findStateDefMethod(JarReader reader, String fluidCls) throws IOException {
        ClassNode node = reader.read(fluidCls);
        if (node == null) {
            return null;
        }
        for (MethodNode m : node.methods) {
            if (!"<init>".equals(m.name)) {
                continue;
            }
            Set<String> constructed = new HashSet<>();
            for (AbstractInsnNode i : m.instructions) {
                if (i instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW) {
                    constructed.add(t.desc);
                }
            }
            for (AbstractInsnNode i : m.instructions) {
                if (i instanceof MethodInsnNode c && c.getOpcode() == Opcodes.INVOKEVIRTUAL && c.owner.equals(fluidCls)) {
                    Type[] args = Type.getArgumentTypes(c.desc);
                    if (args.length == 1 && args[0].getSort() == Type.OBJECT && Type.getReturnType(c.desc).getSort() == Type.VOID
                            && constructed.contains(args[0].getInternalName())) {
                        return new MethodNode(0, c.name, c.desc, null, null);
                    }
                }
            }
        }
        return null;
    }

    private static String[] resolveProperty(
            JarReader reader,
            String owner,
            String name,
            String desc,
            Map<String, String[]> cache,
            Set<String> visiting
    ) throws IOException {
        String key = owner + "." + name + ":" + desc;
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        if (!visiting.add(key)) {
            throw new IOException("Cyclic property " + key);
        }
        String declOwner = findFieldOwner(reader, owner, name, desc);
        if (declOwner != null && !declOwner.equals(owner)) {
            String[] res = resolveProperty(reader, declOwner, name, desc, cache, visiting);
            cache.put(key, res);
            return res;
        }
        AbstractInsnNode[] insns = findMethod(reader.read(owner), "<clinit>", "()V").instructions.toArray();
        int put = -1;
        for (int i = 0; i < insns.length; i++) {
            if (insns[i] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && f.owner.equals(owner) && f.name.equals(name) && f.desc.equals(desc)) {
                put = i;
            }
        }
        int prod = put - 1;
        while (prod >= 0 && insns[prod] instanceof TypeInsnNode t && t.getOpcode() == Opcodes.CHECKCAST) {
            prod--;
        }
        if (insns[prod] instanceof FieldInsnNode alias && alias.getOpcode() == Opcodes.GETSTATIC) {
            String[] res = resolveProperty(reader, alias.owner, alias.name, alias.desc, cache, visiting);
            cache.put(key, res);
            return res;
        }
        MethodInsnNode creator = (MethodInsnNode) insns[prod];
        int start = prod;
        while (start > 0 && !(insns[start - 1] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC)) {
            start--;
        }
        List<String> strs = new ArrayList<>();
        List<Integer> ints = new ArrayList<>();
        for (int i = start; i < prod; i++) {
            if (insns[i] instanceof LdcInsnNode l && l.cst instanceof String s) {
                strs.add(s);
            } else {
                Integer n = ReleaseMappings.intConst(insns[i]);
                if (n != null) {
                    ints.add(n);
                }
            }
        }
        String vals;
        if (Type.getArgumentTypes(creator.desc).length == 1) {
            vals = "false,true";
        } else {
            Set<String> set = new TreeSet<>();
            for (int v = ints.get(0); v <= ints.get(1); v++) {
                set.add(Integer.toString(v));
            }
            vals = String.join(",", set);
        }
        String[] res = new String[]{strs.get(0), vals};
        cache.put(key, res);
        return res;
    }

    private static String resolveStringField(JarReader reader, FieldInsnNode field) throws IOException {
        String owner = findFieldOwner(reader, field.owner, field.name, field.desc);
        if (owner == null) {
            owner = field.owner;
        }
        AbstractInsnNode[] insns = findMethod(reader.read(owner), "<clinit>", "()V").instructions.toArray();
        int put = -1;
        for (int i = 0; i < insns.length; i++) {
            if (insns[i] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC
                    && f.owner.equals(owner) && f.name.equals(field.name) && f.desc.equals(field.desc)) {
                put = i;
            }
        }
        for (int i = put - 1; i >= 0 && !(insns[i] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC); i--) {
            if (insns[i] instanceof LdcInsnNode l && l.cst instanceof String s) {
                return MinecraftNaming.stripMinecraft(s);
            }
        }
        throw new IOException("Could not resolve string field " + owner + "." + field.name);
    }

    private static String findFieldOwner(JarReader reader, String owner, String name, String desc) throws IOException {
        Set<String> visited = new HashSet<>();
        for (String cur = owner; cur != null && visited.add(cur);) {
            ClassNode node = reader.read(cur);
            if (node == null) {
                return null;
            }
            for (FieldNode f : node.fields) {
                if (f.name.equals(name) && f.desc.equals(desc)) {
                    return cur;
                }
            }
            cur = node.superName;
        }
        return null;
    }

    private static String resolveClass(JarReader reader, Map<String, String> mappings, boolean named, String... names) {
        for (String n : names) {
            String r = named ? n : mappings.get(n);
            if (r != null && reader.hasClass(r)) {
                return r;
            }
        }
        return null;
    }

    private static String commonSuperclass(JarReader reader, Set<String> classes) throws IOException {
        List<String> common = null;
        for (String cls : classes) {
            List<String> anc = new ArrayList<>();
            Set<String> visited = new HashSet<>();
            for (String cur = cls; cur != null && visited.add(cur);) {
                anc.add(cur);
                ClassNode n = reader.read(cur);
                cur = n == null ? null : n.superName;
            }
            if (common == null) {
                common = anc;
            } else {
                common.retainAll(anc);
            }
        }
        return common == null || common.isEmpty() ? null : common.get(0);
    }

    private static MethodNode findMethod(ClassNode node, String name, String desc) {
        return node.methods.stream().filter(m -> m.name.equals(name) && m.desc.equals(desc)).findFirst().orElse(null);
    }

    public record FluidData(Set<String> ids, Map<String, String> propertyShapes) {}

    private record Result(Set<String> fluidIds, Map<String, String> propertyShapes, boolean registryPresent) {}

    private static final class JarReader implements AutoCloseable {

        private final ZipFile zip;
        private final Map<String, ClassNode> cache = new HashMap<>();
        private final Map<String, Boolean> assignCache = new HashMap<>();

        private JarReader(File file) throws IOException {
            this.zip = new ZipFile(file);
        }

        @Override
        public void close() throws IOException {
            this.zip.close();
        }

        private boolean hasClass(String name) {
            return this.zip.getEntry(name + ".class") != null;
        }

        private ClassNode read(String name) throws IOException {
            if (this.cache.containsKey(name)) {
                return this.cache.get(name);
            }
            ZipEntry e = this.zip.getEntry(name + ".class");
            ClassNode node = e == null ? null : ReleaseMappings.parseClass(MinecraftDownloads.readEntry(this.zip, e));
            this.cache.put(name, node);
            return node;
        }

        private List<String> classNames() {
            return this.zip.stream().map(ZipEntry::getName).filter(n -> n.endsWith(".class")).map(n -> n.substring(0, n.length() - 6)).sorted().toList();
        }

        private boolean isAssignable(String cls, String target) throws IOException {
            if (cls.equals(target)) {
                return true;
            }
            String key = cls + "->" + target;
            if (!this.assignCache.containsKey(key)) {
                this.assignCache.put(key, checkAssign(cls, target, new HashSet<>()));
            }
            return this.assignCache.get(key);
        }

        private boolean checkAssign(String cls, String target, Set<String> visited) throws IOException {
            if (cls == null || !visited.add(cls)) {
                return false;
            }
            ClassNode n = cls.equals(target) ? null : read(cls);
            if (cls.equals(target)) {
                return true;
            }
            if (n == null || (!checkAssign(n.superName, target, visited) && n.interfaces.stream().noneMatch(i -> {
                try {
                    return checkAssign(i, target, visited);
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            }))) {
                return false;
            }
            return true;
        }

    }

}
