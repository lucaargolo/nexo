package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.LegacyReleaseArtifacts;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.MinecraftProcess;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.gradle.api.GradleException;
import org.gradle.api.logging.Logger;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.Frame;
import org.objectweb.asm.tree.analysis.SourceInterpreter;
import org.objectweb.asm.tree.analysis.SourceValue;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

public final class CommandCatalogs {

    private static final String REPORT = "generated/reports/commands.json";
    private static final String BUILDER_PKG = "com/mojang/brigadier/builder/";
    private static final String LITERAL = "L" + BUILDER_PKG + "LiteralArgumentBuilder;";
    private static final String DISPATCHER = "com/mojang/brigadier/CommandDispatcher";

    private static final Map<String, String[]> ARCHIVED_SERVERS = Map.of(
            "1.0", new String[]{"1.0/1.0.0.jar", "38cafa1bf1e927c5cdb4cfb8cc6a34dfdcfab2b8"},
            "1.1", new String[]{"1.1/1.1.jar", "3dbadea4e8a0923ac5fde9f4b9e98a244ea2589a"},
            "1.2.1", new String[]{"1.2/1.2.1.jar", "50bbca507680a248c4d8e965c800593dc5853026"},
            "1.2.4", new String[]{"1.2/1.2.4.jar", "ab5203296605bdb3a020b8b4ea6c8d03fd3a3e66"}
    );

    private final File cache;
    private final MinecraftProcess process;
    private final Logger logger;
    private final Map<String, String> versionUrls;

    public CommandCatalogs(File cache, MinecraftProcess process, Logger logger, Map<String, String> versionUrls) {
        this.cache = cache;
        this.process = process;
        this.logger = logger;
        this.versionUrls = versionUrls;
    }

    public Set<String> load(String version, String currentVersion, String latestVersion) throws IOException {
        if (version.equals(currentVersion) || version.equals(latestVersion)) {
            Path existing = this.cache.toPath().resolve((version.equals(currentVersion) ? "current-" : "run-") + version).resolve(REPORT);
            if (Files.isRegularFile(existing)) {
                return readReport(existing);
            }
        }
        LegacyReleaseArtifacts artifacts = LegacyReleaseArtifacts.load(this.cache, this.versionUrls, version);
        boolean brigadier = MinecraftNaming.versionSortKey(version).compareTo(MinecraftNaming.versionSortKey("1.13")) >= 0;
        File jar = artifacts.server();
        if (jar == null) {
            String[] archived = ARCHIVED_SERVERS.get(version);
            jar = archived == null
                    ? artifacts.client()
                    : MinecraftDownloads.cachedDownloadVerified(this.cache, "archived-servers/" + version + ".jar",
                            "https://files.betacraft.uk/server-archive/release/" + archived[0], archived[1]);
        }
        if (brigadier && artifacts.server() != null) {
            String sha1 = artifacts.metadata().getAsJsonObject("downloads").getAsJsonObject("server").get("sha1").getAsString();
            Path cached = this.cache.toPath().resolve("command-reports").resolve(version).resolve(sha1).resolve("commands.json");
            if (!Files.isRegularFile(cached)) {
                generateReport(artifacts, cached);
            }
            if (Files.isRegularFile(cached)) {
                return readReport(cached);
            }
        }
        List<ClassNode> classes = readClasses(jar);
        return brigadier ? extractBrigadier(classes) : extractLegacy(classes);
    }

    private void generateReport(LegacyReleaseArtifacts artifacts, Path cached) throws IOException {
        Files.createDirectories(cached.getParent());
        Path run = Files.createTempDirectory(cached.getParent(), "run-");
        try {
            File server = artifacts.server();
            boolean bundled;
            try (ZipFile zip = new ZipFile(server)) {
                bundled = zip.getEntry("META-INF/versions.list") != null;
            }
            int javaVersion = artifacts.javaVersion() == 16 ? 17 : artifacts.javaVersion();
            this.logger.lifecycle("Generating Minecraft {} command report with Java {}...", artifacts.version(), javaVersion);
            try {
                if (bundled) {
                    this.process.run(run.toFile(), javaVersion, "-DbundlerMainClass=net.minecraft.data.Main", "-jar", server.getAbsolutePath(), "--reports");
                } else {
                    this.process.run(run.toFile(), javaVersion, "-cp", server.getAbsolutePath(), "net.minecraft.data.Main", "--reports");
                }
            } catch (GradleException e) {
                this.logger.warn("Minecraft {} command data generator failed: {}", artifacts.version(), e.getMessage());
                return;
            }
            Path output = run.resolve(REPORT);
            if (Files.isRegularFile(output)) {
                readReport(output);
                Files.move(output, cached, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            try (var walk = Files.walk(run)) {
                for (Path p : walk.sorted(Comparator.reverseOrder()).toList()) {
                    Files.deleteIfExists(p);
                }
            }
        }
    }

    public static Set<String> readReport(Path report) throws IOException {
        try (Reader reader = Files.newBufferedReader(report)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            JsonObject children = root.getAsJsonObject("children");
            Set<String> roots = new TreeSet<>();
            if (children != null) {
                for (Map.Entry<String, JsonElement> entry : children.entrySet()) {
                    if (MinecraftNaming.isValidLocationPath(entry.getKey())) {
                        roots.add(entry.getKey());
                    }
                }
            }
            return Set.copyOf(roots);
        }
    }

    private static Set<String> extractBrigadier(List<ClassNode> classes) {
        Set<String> roots = new TreeSet<>();
        SourceInterpreter interpreter = new SourceInterpreter(Opcodes.ASM9) {

            @Override
            public SourceValue copyOperation(AbstractInsnNode insn, SourceValue value) {
                return value;
            }

            @Override
            public SourceValue unaryOperation(AbstractInsnNode insn, SourceValue value) {
                return insn.getOpcode() == Opcodes.CHECKCAST ? value : super.unaryOperation(insn, value);
            }

        };
        for (ClassNode owner : classes) {
            for (MethodNode method : owner.methods) {
                List<MethodInsnNode> regs = new ArrayList<>();
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof MethodInsnNode call && DISPATCHER.equals(call.owner) && "register".equals(call.name)) {
                        regs.add(call);
                    }
                }
                if (regs.isEmpty()) {
                    continue;
                }
                try {
                    Frame<SourceValue>[] frames = new Analyzer<>(interpreter).analyze(owner.name, method);
                    for (MethodInsnNode call : regs) {
                        Frame<SourceValue> frame = frames[method.instructions.indexOf(call)];
                        String name = frame == null ? null : traceLiteralRoot(method, frames, stackSource(frame, 1), 0);
                        if (name != null && MinecraftNaming.isValidLocationPath(name)) {
                            roots.add(name);
                        }
                    }
                } catch (AnalyzerException ignored) {}
            }
        }
        return Set.copyOf(roots);
    }

    private static String traceLiteralRoot(MethodNode method, Frame<SourceValue>[] frames, AbstractInsnNode source, int depth) {
        if (!(source instanceof MethodInsnNode call) || depth > 128) {
            return null;
        }
        Frame<SourceValue> frame = frames[method.instructions.indexOf(call)];
        if (frame == null) {
            return null;
        }
        int args = Type.getArgumentTypes(call.desc).length;
        if (call.getOpcode() == Opcodes.INVOKESTATIC && LITERAL.equals(Type.getReturnType(call.desc).getDescriptor())
                && args > 0 && stackSource(frame, args) instanceof LdcInsnNode ldc && ldc.cst instanceof String name) {
            return name;
        }
        if (call.getOpcode() != Opcodes.INVOKESTATIC && call.owner.startsWith(BUILDER_PKG)) {
            return traceLiteralRoot(method, frames, stackSource(frame, args + 1), depth + 1);
        }
        return null;
    }

    private static AbstractInsnNode stackSource(Frame<SourceValue> frame, int fromTop) {
        if (fromTop > frame.getStackSize()) {
            return null;
        }
        SourceValue value = frame.getStack(frame.getStackSize() - fromTop);
        return value.insns.size() == 1 ? value.insns.iterator().next() : null;
    }

    private static Set<String> extractLegacy(List<ClassNode> classes) {
        Map<String, ClassNode> byName = new TreeMap<>();
        classes.forEach(node -> byName.put(node.name, node));
        Set<String> roots = new TreeSet<>();
        for (ClassNode contract : classes) {
            if ((contract.access & Opcodes.ACC_INTERFACE) == 0 || !contract.interfaces.contains("java/lang/Comparable")) {
                continue;
            }
            String nameMethod = uniqueMethod(contract, "()Ljava/lang/String;");
            String aliasMethod = uniqueMethod(contract, "()Ljava/util/List;");
            if (nameMethod == null || aliasMethod == null) {
                continue;
            }
            String type = Type.getObjectType(contract.name).getDescriptor();
            String regDesc = "(" + type + ")" + type;
            Map<String, List<String>> registrations = new TreeMap<>();
            for (ClassNode owner : classes) {
                for (MethodNode method : owner.methods) {
                    for (AbstractInsnNode insn : method.instructions) {
                        if (insn instanceof MethodInsnNode call && call.desc.equals(regDesc)
                                && ReleaseMappings.prevInsn(call) instanceof MethodInsnNode ctor && "<init>".equals(ctor.name)) {
                            ClassNode cmd = byName.get(ctor.owner);
                            String root = constantName(cmd, nameMethod, byName);
                            if (root != null) {
                                roots.add(root);
                                registrations.put(root, constantAliases(cmd, aliasMethod, byName));
                            }
                        }
                    }
                }
            }
            Map<String, Set<String>> targets = new TreeMap<>();
            registrations.forEach((root, aliases) -> aliases.forEach(a -> targets.computeIfAbsent(a, k -> new HashSet<>()).add(root)));
            targets.forEach((alias, names) -> {
                if (names.size() == 1 && !roots.contains(alias)) {
                    roots.add(alias);
                }
            });
        }
        if (!roots.isEmpty()) {
            return Set.copyOf(roots);
        }
        for (ClassNode owner : classes) {
            for (MethodNode method : owner.methods) {
                Set<String> names = new TreeSet<>();
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof MethodInsnNode call && "java/lang/String".equals(call.owner)
                            && ("equalsIgnoreCase".equals(call.name) || "startsWith".equals(call.name))
                            && ReleaseMappings.prevInsn(call) instanceof LdcInsnNode ldc && ldc.cst instanceof String token
                            && ReleaseMappings.nextInsn(call) instanceof JumpInsnNode && validName(token.stripTrailing())) {
                        names.add(token.stripTrailing());
                    }
                }
                if (names.containsAll(Set.of("stop", "save-all", "help"))) {
                    roots.addAll(names);
                }
            }
        }
        return Set.copyOf(roots);
    }

    private static String uniqueMethod(ClassNode owner, String desc) {
        List<MethodNode> methods = owner.methods.stream().filter(m -> desc.equals(m.desc)).toList();
        return methods.size() == 1 ? methods.get(0).name : null;
    }

    private static MethodNode findImpl(ClassNode node, String name, String desc, Map<String, ClassNode> byName) {
        for (ClassNode cur = node; cur != null; cur = cur.superName == null ? null : byName.get(cur.superName)) {
            for (MethodNode m : cur.methods) {
                if (m.name.equals(name) && m.desc.equals(desc)) {
                    return m;
                }
            }
        }
        return null;
    }

    private static String constantName(ClassNode cmd, String name, Map<String, ClassNode> byName) {
        MethodNode m = findImpl(cmd, name, "()Ljava/lang/String;", byName);
        if (m != null && m.instructions.getFirst() != null) {
            AbstractInsnNode first = m.instructions.getFirst();
            AbstractInsnNode insn = first.getOpcode() < 0 ? ReleaseMappings.nextInsn(first) : first;
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String val && validName(val)
                    && ReleaseMappings.nextInsn(insn) != null && ReleaseMappings.nextInsn(insn).getOpcode() == Opcodes.ARETURN) {
                return val;
            }
        }
        return null;
    }

    private static List<String> constantAliases(ClassNode cmd, String name, Map<String, ClassNode> byName) {
        MethodNode m = findImpl(cmd, name, "()Ljava/util/List;", byName);
        if (m == null) {
            return List.of();
        }
        List<String> aliases = new ArrayList<>();
        boolean constantList = false;
        for (AbstractInsnNode insn : m.instructions) {
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String val && validName(val)) {
                aliases.add(val);
            } else if (insn instanceof MethodInsnNode call) {
                if (("java/util/Arrays".equals(call.owner) && "asList".equals(call.name))
                        || ("java/util/Collections".equals(call.owner) && "singletonList".equals(call.name))) {
                    constantList = true;
                } else {
                    return List.of();
                }
            }
        }
        return constantList ? aliases : List.of();
    }

    private static List<ClassNode> readClasses(File jar) throws IOException {
        List<ClassNode> classes = new ArrayList<>();
        try (ZipFile zip = new ZipFile(jar)) {
            ZipEntry nested = zip.stream().filter(e -> e.getName().startsWith("META-INF/versions/") && e.getName().endsWith(".jar"))
                    .findFirst().orElse(null);
            if (nested == null) {
                for (ZipEntry e : zip.stream().filter(e -> isGameClass(e.getName())).toList()) {
                    try (InputStream in = zip.getInputStream(e)) {
                        classes.add(ReleaseMappings.parseClass(in.readAllBytes()));
                    }
                }
            } else {
                try (ZipInputStream in = new ZipInputStream(zip.getInputStream(nested))) {
                    for (ZipEntry e; (e = in.getNextEntry()) != null;) {
                        if (isGameClass(e.getName())) {
                            classes.add(ReleaseMappings.parseClass(in.readAllBytes()));
                        }
                    }
                }
            }
        }
        classes.sort(Comparator.comparing(n -> n.name));
        return classes;
    }

    private static boolean isGameClass(String name) {
        return name.endsWith(".class") && (!name.contains("/") || name.startsWith("net/minecraft/") || name.startsWith("com/mojang/minecraft/"));
    }

    private static boolean validName(String value) {
        return MinecraftNaming.isValidLocationPath(value) && value.matches("[a-z0-9_][a-z0-9_\\-]*");
    }

}
