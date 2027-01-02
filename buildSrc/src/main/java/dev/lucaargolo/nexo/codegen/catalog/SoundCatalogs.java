package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.catalog.LegacyCatalogs.LegacyVersionSpec;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleBiFunction;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class SoundCatalogs {

    private static final String ENUM_PARTICLE_TYPES = "net/minecraft/util/EnumParticleTypes";
    private static final String PARTICLE_MANAGER = "net/minecraft/client/particle/ParticleManager";
    private static final String PARTICLES_1_13 = "net/minecraft/init/Particles";

    private static final Map<String, String> SOUND_OVERRIDES = Map.of(
            "ambient.weather.rain", "weather.rain",
            "music.nether", "music.nether.nether_wastes",
            "random.chestclosed", "block.chest.close",
            "random.chestopen", "block.chest.open",
            "random.click", "ui.button.click",
            "random.glass", "block.glass.break",
            "random.splash", "entity.generic.splash"
    );

    private static final Map<String, List<Use>> CONTINUITY = Map.of(
            "1.3.2/1.4.2", List.of(
                    new Use("net.minecraft.entity.passive.EntityCow", "mob.cow", "mob.cow.say"), new Use("net.minecraft.entity.passive.EntityCow", "mob.cowhurt", "mob.cow.hurt"),
                    new Use("net.minecraft.entity.passive.EntityPig", "mob.pig", "mob.pig.say"), new Use("net.minecraft.entity.passive.EntitySheep", "mob.sheep", "mob.sheep.say"),
                    new Use("net.minecraft.entity.passive.EntityChicken", "mob.chickenplop", "mob.chicken.plop"), new Use("net.minecraft.entity.monster.EntitySpider", "mob.spider", "mob.spider.say"),
                    new Use("net.minecraft.entity.monster.EntitySkeleton", "mob.skeletonhurt", "mob.skeleton.hurt"), new Use("net.minecraft.entity.EntityLivingBase", "damage.hurtflesh", "damage.hit")
            ),
            "1.6.4/1.7.2", List.of(
                    new Use("net.minecraft.entity.EntityLivingBase", "damage.fallbig", "game.neutral.hurt.fall.big"), new Use("net.minecraft.entity.EntityLivingBase", "damage.fallsmall", "game.neutral.hurt.fall.small"),
                    new Use("net.minecraft.entity.EntityLivingBase", "damage.hit", "game.neutral.hurt"), new Use("net.minecraft.entity.Entity", "liquid.splash", "game.neutral.swim.splash"),
                    new Use("net.minecraft.entity.Entity", "liquid.swim", "game.neutral.swim"), new Use("net.minecraft.entity.monster.EntityCreeper", "random.fuse", "creeper.primed"),
                    new Use("net.minecraft.client.renderer.RenderGlobal", "random.glass", "game.potion.smash", 2002, 2002)
            ),
            "1.8.9/1.9", List.of(
                    new Use("net.minecraft.item.ItemBow", "random.bow", "entity.arrow.shoot"), new Use("net.minecraft.entity.projectile.EntityArrow", "random.bowhit", "entity.arrow.hit"),
                    new Use("net.minecraft.world.Explosion", "random.explode", "entity.generic.explode"), new Use("net.minecraft.entity.EntityLivingBase", "random.break", "entity.item.break"),
                    new Use("net.minecraft.entity.item.EntityXPOrb", "random.orb", "entity.experience_orb.touch"), new Use("net.minecraft.block.BlockLiquid", "random.fizz", "block.lava.extinguish"),
                    new Use("net.minecraft.client.renderer.RenderGlobal", "random.click", "block.dispenser.dispense", 1000, 1000),
                    new Use("net.minecraft.client.renderer.RenderGlobal", "random.door_open", "block.wooden_door.open", 1003, 1006),
                    new Use("net.minecraft.client.renderer.RenderGlobal", "random.door_close", "block.wooden_door.close", 1006, 1012)
            ),
            "1.20.4/1.20.5", List.of(new Use("net.minecraft.world.entity.projectile.WindCharge",
                    "net.minecraft.world.entity.projectile.windcharge.BreezeWindCharge", "entity.generic.wind_burst", "entity.breeze.wind_burst", -1, -1))
    );

    private final Map<String, Map<String, String>> aliasesByVersion;

    private SoundCatalogs(Map<String, Map<String, String>> aliasesByVersion) {
        this.aliasesByVersion = aliasesByVersion;
    }

    public Map<String, String> aliasesFor(String version) {
        return this.aliasesByVersion.getOrDefault(version, Map.of());
    }

    // --- Sounds ---

    public static SoundCatalogs load(File cache, Map<String, String> versionUrls, List<VersionSnapshot> snapshots, String currentVersion) throws IOException {
        List<VersionSnapshot> ordered = new ArrayList<>(snapshots);
        ordered.sort(Comparator.comparingInt(VersionSnapshot::dataVersion).thenComparing(s -> MinecraftNaming.versionSortKey(s.version())));
        List<VersionEvidence> evidence = new ArrayList<>(ordered.size());
        Map<String, Map<String, Set<String>>> legacyAssets = new HashMap<>();
        Map<Set<String>, List<String>> runtimeAssets = new HashMap<>();
        int currentIdx = -1;
        for (int i = 0; i < ordered.size(); i++) {
            VersionSnapshot snap = ordered.get(i);
            JsonObject meta = MinecraftDownloads.versionMeta(cache, snap.version(), versionUrls);
            Map<String, Definition> defs = loadDefinitions(cache, snap.version(), meta);
            Set<String> ids = Collections.unmodifiableSet(new TreeSet<>(snap.catalogs().features().getOrDefault("sounds", Set.of())));
            evidence.add(new VersionEvidence(snap.version(), ids, defs));
            if (LegacyCatalogs.preRegistry(snap.version()) || snap.version().equals("1.7.2")) {
                legacyAssets.put(snap.version(), assetSignatures(cache, snap.version(), meta, ids, defs));
            }
            if (snap.version().equals(currentVersion)) {
                currentIdx = i;
                assetSignatures(cache, snap.version(), meta, ids, defs).forEach((id, h) -> runtimeAssets.computeIfAbsent(h, k -> new ArrayList<>()).add(id));
            }
        }
        Set<String> currentSounds = evidence.get(currentIdx).soundIds();
        Map<String, Boundary> byFrom = new HashMap<>();
        Map<String, Boundary> byTo = new HashMap<>();
        Map<String, Map<String, String>> continuous = new HashMap<>();
        for (int i = 0; i + 1 < evidence.size(); i++) {
            Boundary b = new BoundaryMatcher(evidence.get(i), evidence.get(i + 1)).match();
            byFrom.put(b.from().version(), b);
            byTo.put(b.to().version(), b);
            Map<String, String> uses = readContinuity(cache, versionUrls, b.from().version(), b.to().version());
            if (!uses.isEmpty()) {
                continuous.put(b.from().version(), uses);
            }
        }
        Map<String, Map<String, String>> aliasesByVersion = new LinkedHashMap<>();
        for (int i = 0; i < evidence.size(); i++) {
            VersionEvidence ve = evidence.get(i);
            Map<String, String> aliases = new TreeMap<>();
            for (String id : ve.soundIds()) {
                if (!currentSounds.contains(id)) {
                    String override = SOUND_OVERRIDES.get(id);
                    String resolved = override != null && currentSounds.contains(override)
                            ? override
                            : resolveSoundId(i, currentIdx, id, evidence, byFrom, byTo, legacyAssets, runtimeAssets, continuous);
                    if (resolved != null && currentSounds.contains(resolved) && !resolved.equals(id)) {
                        aliases.put(id, resolved);
                    }
                }
            }
            aliasesByVersion.put(ve.version(), Collections.unmodifiableMap(aliases));
        }
        return new SoundCatalogs(Collections.unmodifiableMap(aliasesByVersion));
    }

    // --- Particles ---

    public static Map<String, Map<String, String>> loadLegacyParticleAliases(
            File cache,
            Map<String, String> versionUrls,
            Set<String> currentParticleIds,
            List<VersionSnapshot> snapshots
    ) throws IOException {
        List<VersionSnapshot> history = snapshots.stream()
                .filter(s -> MinecraftNaming.versionSortKey(s.version()).compareTo(MinecraftNaming.versionSortKey("1.14")) < 0)
                .sorted(Comparator.comparingInt(VersionSnapshot::dataVersion).thenComparing(s -> MinecraftNaming.versionSortKey(s.version())))
                .toList();
        Map<String, ParticleVersionDefs> byVer = new LinkedHashMap<>();
        for (VersionSnapshot s : history) {
            File jar = MinecraftDownloads.legacyClientJar(cache, s.version(), MinecraftDownloads.versionMeta(cache, s.version(), versionUrls));
            byVer.put(s.version(), loadParticleDefs(cache, s.version(), s.dataVersion(), jar));
        }
        int last = history.size() - 1;
        Map<String, Map<String, String>> canonical = new LinkedHashMap<>();
        Map<String, String> lastMap = new TreeMap<>();
        byVer.get(history.get(last).version()).defs().forEach(d -> lastMap.put(d.name(), d.name()));
        canonical.put(history.get(last).version(), lastMap);
        for (int i = last - 1; i >= 0; i--) {
            ParticleVersionDefs cur = byVer.get(history.get(i).version());
            ParticleVersionDefs next = byVer.get(history.get(i + 1).version());
            boolean factoryBoundary = !LegacyCatalogs.preFlattening(next.dataVersion()) && LegacyCatalogs.preFlattening(cur.dataVersion());
            Map<String, String> nextTargets = canonical.get(next.version());
            Map<String, String> curTargets = new TreeMap<>();
            for (ParticleDef def : cur.defs()) {
                String step = factoryBoundary ? resolveParticleFactory(cur, def, next) : resolveParticleField(def, next);
                if (step != null && nextTargets.containsKey(step)) {
                    curTargets.put(def.name(), nextTargets.get(step));
                }
            }
            canonical.put(cur.version(), curTargets);
        }
        Map<String, Map<String, String>> out = new LinkedHashMap<>();
        for (VersionSnapshot s : history) {
            Map<String, String> aliases = new TreeMap<>();
            canonical.get(s.version()).forEach((k, v) -> {
                if (currentParticleIds.contains(v)) {
                    aliases.put(k, v);
                }
            });
            out.put(s.version(), aliases);
        }
        return out;
    }

    static void collectLegacySounds(File cache, String version, JsonObject meta, Set<String> target) throws IOException {
        target.addAll(loadDefinitions(cache, version, meta).keySet());
    }

    static Set<String> readLegacyParticleIds(File cache, LegacyVersionSpec legacy, File clientJar) throws IOException {
        Set<String> names = new TreeSet<>();
        loadParticleDefs(cache, legacy.version(), legacy.dataVersion(), clientJar).defs().forEach(d -> names.add(d.name()));
        return names;
    }

    // --- Sound Helpers ---

    private static String resolveSoundId(
            int idx,
            int currentIdx,
            String id,
            List<VersionEvidence> evidence,
            Map<String, Boundary> byFrom,
            Map<String, Boundary> byTo,
            Map<String, Map<String, Set<String>>> legacyAssets,
            Map<Set<String>, List<String>> runtimeAssets,
            Map<String, Map<String, String>> continuous
    ) {
        String cur = id;
        boolean missingDef = false;
        if (idx < currentIdx) {
            for (int step = idx; step < currentIdx; step++) {
                VersionEvidence from = evidence.get(step);
                VersionEvidence to = evidence.get(step + 1);
                if (to.soundIds().contains(cur)) {
                    continue;
                }
                String next = byFrom.get(from.version()).forward().get(cur);
                if (next == null && legacyAssets.containsKey(from.version()) && legacyAssets.containsKey(to.version())) {
                    next = matchEarlySamples(cur, legacyAssets.get(from.version()), legacyAssets.get(to.version()));
                }
                if (next == null) {
                    String succ = continuous.getOrDefault(from.version(), Map.of()).get(cur);
                    next = succ != null && to.soundIds().contains(succ) ? succ : null;
                }
                if (next == null) {
                    missingDef = !from.definitions().containsKey(cur);
                    cur = null;
                    break;
                }
                cur = next;
            }
        } else if (idx > currentIdx) {
            for (int step = idx; step > currentIdx; step--) {
                if (!evidence.get(step - 1).soundIds().contains(cur)) {
                    cur = byTo.get(evidence.get(step).version()).reverse().get(cur);
                    if (cur == null) {
                        break;
                    }
                }
            }
        }
        if (cur == null && missingDef) {
            Set<String> sig = legacyAssets.getOrDefault(evidence.get(idx).version(), Map.of()).get(id);
            List<String> matches = sig == null ? List.of() : runtimeAssets.getOrDefault(sig, List.of());
            if (matches.size() > 1 && id.startsWith("mob.")) {
                String leg = id.substring(4).replace(".", "");
                matches = matches.stream().filter(m -> m.startsWith("entity.") && m.substring(7).replace(".", "").equals(leg)).toList();
            }
            if (matches.size() == 1) {
                return matches.get(0);
            }
        }
        return cur;
    }

    private static Map<String, Definition> loadDefinitions(File cache, String version, JsonObject meta) throws IOException {
        JsonObject objects = MinecraftDownloads.cachedAssetIndex(cache, version, meta).getAsJsonObject("objects");
        JsonElement entry = objects.get(objects.has("minecraft/sounds.json") ? "minecraft/sounds.json" : "sounds.json");
        if (entry == null && LegacyCatalogs.preRegistry(version)) {
            return Map.of();
        }
        String hash = entry.getAsJsonObject().get("hash").getAsString();
        String sub = hash.substring(0, 2).toLowerCase(Locale.ROOT) + "/" + hash;
        File file = MinecraftDownloads.cachedDownloadVerified(cache, "objects/" + sub, "https://resources.download.minecraft.net/" + sub, hash);
        Map<String, Definition> out = new LinkedHashMap<>();
        for (var e : MinecraftDownloads.readJson(file).entrySet()) {
            JsonObject obj = e.getValue().getAsJsonObject();
            String subTitle = obj.has("subtitle") ? obj.get("subtitle").getAsString() : null;
            JsonArray arr = obj.getAsJsonArray("sounds");
            List<Reference> refs = new ArrayList<>(arr.size());
            for (JsonElement r : arr) {
                refs.add(r.isJsonPrimitive()
                        ? new Reference(MinecraftNaming.stripMinecraft(r.getAsString()), "file")
                        : new Reference(MinecraftNaming.stripMinecraft(r.getAsJsonObject().get("name").getAsString()),
                                r.getAsJsonObject().has("type") ? r.getAsJsonObject().get("type").getAsString() : "file"));
            }
            Collections.sort(refs);
            out.put(MinecraftNaming.stripMinecraft(e.getKey()), new Definition(subTitle, List.copyOf(refs)));
        }
        return out;
    }

    private static Map<String, Set<String>> assetSignatures(
            File cache,
            String version,
            JsonObject meta,
            Set<String> soundIds,
            Map<String, Definition> defs
    ) throws IOException {
        Map<String, String> files = new HashMap<>();
        Map<String, Set<String>> legacy = new HashMap<>();
        for (var e : MinecraftDownloads.cachedAssetIndex(cache, version, meta).getAsJsonObject("objects").entrySet()) {
            String path = e.getKey();
            if (!path.endsWith(".ogg")) {
                continue;
            }
            String hash = e.getValue().getAsJsonObject().get("hash").getAsString();
            if (path.startsWith("minecraft/sounds/")) {
                files.put(path.substring(17, path.length() - 4), hash);
            } else if (path.startsWith("sounds/")) {
                files.put(path.substring(7, path.length() - 4), hash);
            } else if (path.startsWith("sound/") || path.startsWith("newsound/") || path.startsWith("sound3/")) {
                String id = path.substring(path.indexOf('/') + 1, path.length() - 4).replace('/', '.');
                legacy.computeIfAbsent(id.replaceFirst("[0-9]+$", ""), k -> new HashSet<>()).add(hash);
            }
        }
        Map<String, Set<String>> sigs = new HashMap<>();
        for (String id : soundIds) {
            Set<String> sig = defs.containsKey(id) ? fileHashes(defs.get(id), files) : legacy.getOrDefault(id, Set.of());
            if (!sig.isEmpty()) {
                sigs.put(id, Set.copyOf(sig));
            }
        }
        return sigs;
    }

    private static Set<String> fileHashes(Definition def, Map<String, String> files) {
        Set<String> hashes = new HashSet<>();
        for (Reference r : def.references()) {
            String h = files.get(r.name());
            if (!"file".equals(r.type()) || h == null) {
                return Set.of();
            }
            hashes.add(h);
        }
        return hashes;
    }

    private static Map<String, String> readContinuity(File cache, Map<String, String> urls, String from, String to) throws IOException {
        List<Use> uses = CONTINUITY.get(from + "/" + to);
        if (uses == null) {
            return Map.of();
        }
        ReleaseMappings before = ReleaseMappings.load(cache, urls, from);
        ReleaseMappings after = ReleaseMappings.load(cache, urls, to);
        ClassNode srcReg = readSoundRegistry(before);
        ClassNode dstReg = readSoundRegistry(after);
        Map<String, String> srcFields = srcReg == null ? Map.of() : soundFields(srcReg);
        Map<String, String> dstFields = dstReg == null ? Map.of() : soundFields(dstReg);
        Map<String, String> out = new HashMap<>();
        for (Use use : uses) {
            ClassNode src = readAsm(before, use.oldOwner());
            ClassNode dst = readAsm(after, use.newOwner());
            if (src != null && dst != null
                    && usesSound(src, use.oldEvent(), soundPred(srcReg, srcFields, use.oldId()))
                    && usesSound(dst, use.newEvent(), soundPred(dstReg, dstFields, use.newId()))) {
                out.put(use.oldId(), use.newId());
            }
        }
        return out;
    }

    private static ClassNode readSoundRegistry(ReleaseMappings m) throws IOException {
        ClassNode r = readAsm(m, "net.minecraft.init.SoundEvents");
        return r != null ? r : readAsm(m, "net.minecraft.sounds.SoundEvents");
    }

    private static ClassNode readAsm(ReleaseMappings m, String name) throws IOException {
        return m.classEntryName(name) == null ? null : ReleaseMappings.parseClass(m.readClassBytes(name));
    }

    private static Map<String, String> soundFields(ClassNode reg) {
        Map<String, String> fields = new HashMap<>();
        for (var m : reg.methods) {
            for (var insn : m.instructions) {
                if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String id
                        && ReleaseMappings.nextInsn(insn) instanceof MethodInsnNode call && call.owner.equals(reg.name)
                        && ReleaseMappings.nextInsn(call) instanceof FieldInsnNode put && put.getOpcode() == Opcodes.PUTSTATIC && put.owner.equals(reg.name)) {
                    fields.put(id, put.name);
                }
            }
        }
        return fields;
    }

    private static Predicate<AbstractInsnNode> soundPred(ClassNode reg, Map<String, String> fields, String id) {
        Predicate<AbstractInsnNode> lit = i -> i instanceof LdcInsnNode l && id.equals(l.cst);
        return reg == null ? lit : lit.or(i -> i instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC
                && f.owner.equals(reg.name) && f.name.equals(fields.get(id)));
    }

    private static boolean usesSound(ClassNode node, int event, Predicate<AbstractInsnNode> pred) {
        for (var m : node.methods) {
            for (var insn : m.instructions) {
                if (event < 0 && pred.test(insn)) {
                    return true;
                }
                if (insn instanceof LookupSwitchInsnNode sw && sw.keys.contains(event)) {
                    LabelNode start = sw.labels.get(sw.keys.indexOf(event));
                    for (var b = start.getNext(); b != null && b != sw.dflt && !sw.labels.contains(b); b = b.getNext()) {
                        if (pred.test(b)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private static String matchEarlySamples(String id, Map<String, Set<String>> from, Map<String, Set<String>> to) {
        Set<String> sig = from.get(id);
        if (sig == null) {
            return null;
        }
        int sep = id.indexOf('.');
        String family = sep < 0 ? id : id.substring(0, sep + 1);
        List<String> cands = to.entrySet().stream().filter(e -> e.getKey().startsWith(family) && sig.equals(e.getValue())).map(Map.Entry::getKey).toList();
        return cands.size() == 1 ? cands.get(0) : null;
    }

    private static <K> Map<K, List<String>> groupBy(Iterable<String> ids, VersionEvidence ev, Function<Definition, K> fn) {
        Map<K, List<String>> out = new LinkedHashMap<>();
        for (String id : ids) {
            Definition d = ev.definitions().get(id);
            K k = d == null ? null : fn.apply(d);
            if (k != null) {
                out.computeIfAbsent(k, x -> new ArrayList<>()).add(id);
            }
        }
        return out;
    }

    private static Map<String, BestMatch> bestMatches(List<String> left, List<String> right, ToDoubleBiFunction<String, String> scorer) {
        Map<String, BestMatch> out = new HashMap<>();
        for (String l : left) {
            double b = Double.NEGATIVE_INFINITY;
            double s = Double.NEGATIVE_INFINITY;
            String bid = null;
            for (String r : right) {
                double sc = scorer.applyAsDouble(l, r);
                if (sc > b) {
                    s = b;
                    b = sc;
                    bid = r;
                } else if (sc > s) {
                    s = sc;
                }
            }
            if (bid != null && b >= 0.0D) {
                out.put(l, new BestMatch(bid, b, s));
            }
        }
        return out;
    }

    private static boolean skipSim(String id) {
        List<String> t = idTokens(id, true);
        return !t.isEmpty() && ("big".equals(t.get(t.size() - 1)) || "small".equals(t.get(t.size() - 1)));
    }

    private static List<String> groupKey(Definition def, boolean byBase) {
        if (def.references().isEmpty()) {
            return byBase ? null : List.of();
        }
        List<String> names = new ArrayList<>(def.references().size());
        for (Reference r : def.references()) {
            int slash = byBase ? r.name().lastIndexOf('/') : -1;
            names.add(r.type() + ":" + (slash >= 0 ? r.name().substring(slash + 1) : r.name()));
        }
        Collections.sort(names);
        return List.copyOf(names);
    }

    private static double idSim(String o, String n) {
        return tokenSim(idTokens(o, true), idTokens(n, false));
    }

    private static double tokenSim(List<String> lt, List<String> rt) {
        String lc = String.join("", lt);
        String rc = String.join("", rt);
        int max = Math.max(lc.length(), rc.length());
        double comp = max == 0 ? 0.0D : 1.0D - (double) levenshtein(lc, rc) / max;
        Set<String> ls = new TreeSet<>(lt);
        Set<String> rs = new TreeSet<>(rt);
        Set<String> inter = new TreeSet<>(ls);
        inter.retainAll(rs);
        Set<String> union = new TreeSet<>(ls);
        union.addAll(rs);
        return 0.75D * comp + 0.25D * (union.isEmpty() ? 0.0D : (double) inter.size() / union.size());
    }

    private static int levenshtein(String a, String b) {
        int[] prev = new int[b.length() + 1];
        int[] cur = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) {
            prev[j] = j;
        }
        for (int i = 1; i <= a.length(); i++) {
            cur[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                cur[j] = Math.min(Math.min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + (a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1));
            }
            int[] tmp = prev;
            prev = cur;
            cur = tmp;
        }
        return prev[b.length()];
    }

    private static List<String> idTokens(String id, boolean legacy) {
        String norm = id.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase(Locale.ROOT).replaceAll("[./-]+", "_");
        List<String> tokens = new ArrayList<>();
        for (String p : norm.split("_+")) {
            if (!p.isEmpty()) {
                tokens.add(p);
            }
        }
        if (!legacy || tokens.isEmpty()) {
            return tokens;
        }
        if (tokens.size() == 2 && ("dig".equals(tokens.get(0)) || "step".equals(tokens.get(0)))) {
            return new ArrayList<>(List.of("block", tokens.get(1), "dig".equals(tokens.get(0)) ? "break" : "step"));
        }
        if ("mob".equals(tokens.get(0))) {
            tokens.set(0, "entity");
        } else if (tokens.size() >= 3 && "game".equals(tokens.get(0))) {
            tokens.set(0, "entity");
            if ("neutral".equals(tokens.get(1))) {
                tokens.set(1, "generic");
            }
        }
        if (tokens.size() >= 3 && "entity".equals(tokens.get(0))) {
            int sz = tokens.size();
            if ("hurt".equals(tokens.get(sz - 3)) && "fall".equals(tokens.get(sz - 2)) && ("big".equals(tokens.get(sz - 1)) || "small".equals(tokens.get(sz - 1)))) {
                String sizeTok = tokens.get(sz - 1);
                tokens.subList(sz - 3, sz).clear();
                tokens.addAll(List.of(sizeTok, "fall"));
            } else if ("swim".equals(tokens.get(sz - 2)) && "splash".equals(tokens.get(sz - 1))) {
                tokens.subList(sz - 2, sz).clear();
                tokens.add("splash");
            }
            int last = tokens.size() - 1;
            String rep = switch (tokens.get(last)) {
                case "die", "kill" -> "death";
                case "hitt", "hit" -> "hurt";
                case "say", "idle" -> "ambient";
                default -> null;
            };
            if (rep != null) {
                tokens.set(last, rep);
            }
        }
        return tokens;
    }

    // --- Particle Helpers ---

    private static String resolveParticleField(ParticleDef def, ParticleVersionDefs next) {
        if (def.mappedField() != null) {
            List<ParticleDef> byF = next.defs().stream().filter(c -> def.mappedField().equals(c.mappedField())).toList();
            if (!byF.isEmpty()) {
                return byF.size() == 1 ? byF.get(0).name() : null;
            }
        }
        List<ParticleDef> byN = next.defs().stream().filter(c -> def.name().equals(c.name())).toList();
        return byN.size() == 1 ? byN.get(0).name() : null;
    }

    private static String resolveParticleFactory(ParticleVersionDefs cur, ParticleDef def, ParticleVersionDefs next) throws IOException {
        if (def.factoryClass() == null) {
            return null;
        }
        List<ParticleDef> exact = next.defs().stream().filter(c -> def.factoryClass().equals(c.factoryClass())).toList();
        if (!exact.isEmpty() || def.particleClass() == null) {
            return exact.size() == 1 ? exact.get(0).name() : null;
        }
        List<ParticleDef> sub = new ArrayList<>();
        for (ParticleDef c : next.defs()) {
            if (c.particleClass() != null && isParticleSubtype(cur, def.particleClass(), c.particleClass())) {
                sub.add(c);
            }
        }
        return sub.size() == 1 ? sub.get(0).name() : null;
    }

    private static boolean isParticleSubtype(ParticleVersionDefs cur, String oldCls, String targetCls) throws IOException {
        if (oldCls.equals(targetCls)) {
            return true;
        }
        String obf = cur.mappings().mappedToObf().get(oldCls);
        if (obf == null) {
            return false;
        }
        try (ZipFile zip = new ZipFile(cur.clientJar())) {
            Set<String> visited = new TreeSet<>();
            for (String c = obf; c != null && !c.startsWith("java/") && visited.add(c);) {
                ClassNode n = readZipClass(zip, c, true);
                if (n == null || n.superName == null) {
                    return false;
                }
                if (targetCls.equals(cur.mappings().obfToMapped().get(n.superName))) {
                    return true;
                }
                c = n.superName;
            }
        }
        return false;
    }

    private static ParticleVersionDefs loadParticleDefs(File cache, String version, int dv, File jar) throws IOException {
        ParticleMappings m = loadParticleMappings(cache, version, dv);
        try (ZipFile zip = new ZipFile(jar)) {
            List<ParticleDef> defs = dv < 100
                    ? readRenderGlobalParticles(zip, m)
                    : (LegacyCatalogs.preFlattening(dv) ? readEnumParticles(zip, dv, m) : read113Particles(zip, m));
            return new ParticleVersionDefs(version, dv, jar, m, defs);
        }
    }

    private static List<ParticleDef> readRenderGlobalParticles(ZipFile zip, ParticleMappings m) throws IOException {
        ClassNode node = readZipClass(zip, m.mappedToObf().get("net/minecraft/client/renderer/RenderGlobal"), false);
        String desc = "(Ljava/lang/String;DDDDDD)L" + m.mappedToObf().get("net/minecraft/client/particle/EntityFX") + ";";
        MethodNode spawn = node.methods.stream().filter(x -> desc.equals(x.desc)).findFirst().orElseThrow();
        Set<String> names = new TreeSet<>();
        for (AbstractInsnNode insn : spawn.instructions) {
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String val
                    && ReleaseMappings.nextInsn(insn) instanceof MethodInsnNode c && "java/lang/String".equals(c.owner)
                    && ("equals".equals(c.name) || "equalsIgnoreCase".equals(c.name) || ("startsWith".equals(c.name) && !"_".equals(val)))) {
                names.add(val);
            }
        }
        return names.stream().map(n -> new ParticleDef(n, null, null, null)).toList();
    }

    private static List<ParticleDef> readEnumParticles(ZipFile zip, int dv, ParticleMappings m) throws IOException {
        String obf = m.mappedToObf().get(ENUM_PARTICLE_TYPES);
        ClassNode node = readZipClass(zip, obf, false);
        Map<String, String> fieldToName = new LinkedHashMap<>();
        List<String> pending = new ArrayList<>();
        for (AbstractInsnNode insn : node.methods.stream().filter(x -> "<clinit>".equals(x.name)).findFirst().orElseThrow().instructions) {
            if (insn instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && obf.equals(t.desc)) {
                pending.clear();
            } else if (insn instanceof LdcInsnNode l && l.cst instanceof String s) {
                pending.add(s);
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && obf.equals(f.owner)) {
                if (("L" + obf + ";").equals(f.desc) && pending.size() >= 2) {
                    fieldToName.put(f.name, pending.get(1));
                }
                pending.clear();
            }
        }
        Map<String, String> factories = dv >= 184 ? readParticleFactories(zip, m, obf) : Map.of();
        return node.fields.stream().filter(f -> (f.access & Opcodes.ACC_STATIC) != 0 && ("L" + obf + ";").equals(f.desc) && fieldToName.containsKey(f.name))
                .map(f -> new ParticleDef(fieldToName.get(f.name), m.fieldName(ENUM_PARTICLE_TYPES, f.name), factories.get(f.name), outerClass(factories.get(f.name)))).toList();
    }

    private static List<ParticleDef> read113Particles(ZipFile zip, ParticleMappings m) throws IOException {
        String pObf = m.mappedToObf().get(PARTICLES_1_13);
        Set<String> descs = Set.of("L" + m.mappedToObf().get("net/minecraft/particles/ParticleType") + ";",
                "L" + m.mappedToObf().get("net/minecraft/particles/BasicParticleType") + ";");
        ClassNode node = readZipClass(zip, pObf, false);
        Map<String, String> fieldToName = new LinkedHashMap<>();
        String pending = null;
        for (AbstractInsnNode insn : node.methods.stream().filter(x -> "<clinit>".equals(x.name)).findFirst().orElseThrow().instructions) {
            if (insn instanceof LdcInsnNode l && l.cst instanceof String s) {
                pending = s;
            } else if (insn instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC && pObf.equals(f.owner) && pending != null) {
                fieldToName.put(f.name, pending);
                pending = null;
            }
        }
        Map<String, String> factories = readParticleFactories(zip, m, pObf);
        return node.fields.stream().filter(f -> (f.access & Opcodes.ACC_STATIC) != 0 && descs.contains(f.desc) && fieldToName.containsKey(f.name))
                .map(f -> new ParticleDef(fieldToName.get(f.name), null, factories.get(f.name), outerClass(factories.get(f.name)))).toList();
    }

    private static Map<String, String> readParticleFactories(ZipFile zip, ParticleMappings m, String ownerObf) throws IOException {
        ClassNode mgr = readZipClass(zip, m.mappedToObf().get(PARTICLE_MANAGER), false);
        MethodNode best = mgr.methods.stream().max(Comparator.comparingInt(method -> {
            int c = 0;
            for (AbstractInsnNode i : method.instructions) {
                if (i instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && ownerObf.equals(f.owner)) {
                    c++;
                }
            }
            return c;
        })).orElseThrow();
        Map<String, String> out = new LinkedHashMap<>();
        String lastField = null;
        for (AbstractInsnNode i : best.instructions) {
            if (i instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC && ownerObf.equals(f.owner)) {
                lastField = f.name;
            } else if (i instanceof TypeInsnNode t && t.getOpcode() == Opcodes.NEW && lastField != null) {
                out.put(lastField, m.obfToMapped().get(t.desc));
                lastField = null;
            }
        }
        return out;
    }

    private static ParticleMappings loadParticleMappings(File cache, String version, int dv) throws IOException {
        boolean tsrg = dv >= 1139 && !ReleaseMappings.usesCalamus(version);
        File zip = tsrg ? MinecraftDownloads.mcpConfigZip(cache, version) : ReleaseMappings.srgArchive(cache, version);
        Map<String, String> mappedToObf = ReleaseMappings.parseClassMap(zip);
        Map<String, String> obfToMapped = new HashMap<>();
        mappedToObf.forEach((m, o) -> obfToMapped.put(o, m));
        Map<String, Map<String, String>> fields = new HashMap<>();
        String text = new String(MinecraftDownloads.readZipBytes(zip, tsrg ? "config/joined.tsrg" : "joined.srg"), StandardCharsets.UTF_8);
        String curMapped = null;
        for (String line : text.split("\\r?\\n")) {
            if (tsrg && !line.isEmpty()) {
                String[] t = line.trim().split("\\s+");
                if (!Character.isWhitespace(line.charAt(0)) && t.length >= 2 && !"tsrg2".equals(t[0])) {
                    curMapped = t[1];
                } else if (Character.isWhitespace(line.charAt(0)) && curMapped != null && !line.contains("(") && t.length >= 2) {
                    fields.computeIfAbsent(curMapped, k -> new HashMap<>()).put(t[0], t[1]);
                }
            } else if (!tsrg && line.startsWith("FD: ")) {
                String[] t = line.substring(4).split("\\s+");
                int os = t.length >= 2 ? t[0].lastIndexOf('/') : -1;
                int ms = t.length >= 2 ? t[1].lastIndexOf('/') : -1;
                if (os > 0 && ms > 0) {
                    fields.computeIfAbsent(t[1].substring(0, ms), k -> new HashMap<>()).put(t[0].substring(os + 1), t[1].substring(ms + 1));
                }
            }
        }
        return new ParticleMappings(obfToMapped, mappedToObf, fields);
    }

    private static ClassNode readZipClass(ZipFile zip, String obf, boolean skipCode) throws IOException {
        ZipEntry e = zip.getEntry(obf + ".class");
        return e == null ? null : ReleaseMappings.parseClass(MinecraftDownloads.readEntry(zip, e), skipCode);
    }

    private static String outerClass(String cls) {
        int d = cls == null ? -1 : cls.indexOf('$');
        return d > 0 ? cls.substring(0, d) : cls;
    }

    private record Definition(String subtitle, List<Reference> references) {}

    private record Reference(String name, String type) implements Comparable<Reference> {

        @Override
        public int compareTo(Reference o) {
            int c = this.name.compareTo(o.name);
            return c != 0 ? c : this.type.compareTo(o.type);
        }

    }

    private record VersionEvidence(String version, Set<String> soundIds, Map<String, Definition> definitions) {}

    private record Boundary(VersionEvidence from, VersionEvidence to, Map<String, String> forward, Map<String, String> reverse) {}

    private record BestMatch(String id, double best, double second) {}

    private record Use(String oldOwner, String newOwner, String oldId, String newId, int oldEvent, int newEvent) {

        private Use(String owner, String oldId, String newId) {
            this(owner, owner, oldId, newId, -1, -1);
        }

        private Use(String owner, String oldId, String newId, int oldEvent, int newEvent) {
            this(owner, owner, oldId, newId, oldEvent, newEvent);
        }

    }

    private record ParticleDef(String name, String mappedField, String factoryClass, String particleClass) {}

    private record ParticleVersionDefs(String version, int dataVersion, File clientJar, ParticleMappings mappings, List<ParticleDef> defs) {}

    private record ParticleMappings(Map<String, String> obfToMapped, Map<String, String> mappedToObf, Map<String, Map<String, String>> fields) {

        private String fieldName(String cls, String obfField) {
            String n = this.fields.getOrDefault(cls, Map.of()).get(obfField);
            return n == null || n.startsWith("field_") ? null : n;
        }

    }

    private static final class BoundaryMatcher {

        private final VersionEvidence from;
        private final VersionEvidence to;
        private final Set<String> uOld;
        private final Set<String> uNew;
        private final Map<String, String> fwd = new TreeMap<>();
        private final Map<String, String> rev = new TreeMap<>();

        private BoundaryMatcher(VersionEvidence from, VersionEvidence to) {
            this.from = from;
            this.to = to;
            this.uOld = new TreeSet<>(from.soundIds());
            this.uOld.removeAll(to.soundIds());
            this.uNew = new TreeSet<>(to.soundIds());
            this.uNew.removeAll(from.soundIds());
        }

        private Boundary match() {
            Map<List<Reference>, List<String>> remByRefs = groupBy(this.uOld, this.from, d -> d.references().isEmpty() ? null : d.references());
            Map<List<Reference>, List<String>> addByRefs = groupBy(this.uNew, this.to, d -> d.references().isEmpty() ? null : d.references());
            for (List<Reference> sig : new LinkedHashSet<>(remByRefs.keySet())) {
                List<String> olds = remByRefs.get(sig);
                List<String> news = addByRefs.get(sig);
                if (news == null) {
                    continue;
                }
                if (olds.size() == 1 && news.size() == 1) {
                    record(olds.get(0), news.get(0));
                } else {
                    Map<String, List<String>> outE = new LinkedHashMap<>();
                    Map<String, List<String>> inE = new LinkedHashMap<>();
                    for (String o : olds) {
                        String os = this.from.definitions().get(o).subtitle();
                        for (String n : news) {
                            if (os != null && os.equals(this.to.definitions().get(n).subtitle())) {
                                outE.computeIfAbsent(o, k -> new ArrayList<>()).add(n);
                                inE.computeIfAbsent(n, k -> new ArrayList<>()).add(o);
                            }
                        }
                    }
                    outE.forEach((o, ns) -> {
                        if (ns.size() == 1 && inE.getOrDefault(ns.get(0), List.of()).size() == 1) {
                            record(o, ns.get(0));
                        }
                    });
                }
            }
            Map<String, List<String>> oSub = groupBy(this.uOld, this.from, Definition::subtitle);
            Map<String, List<String>> nSub = groupBy(this.uNew, this.to, Definition::subtitle);
            oSub.forEach((s, os) -> {
                List<String> ns = nSub.getOrDefault(s, List.of());
                if (os.size() == 1 && ns.size() == 1) {
                    this.fwd.put(os.get(0), ns.get(0));
                    this.rev.put(ns.get(0), os.get(0));
                }
            });
            matchNormalizedIds();
            for (boolean byBase : new boolean[]{false, true}) {
                Map<List<String>, List<String>> og = new TreeMap<>(Comparator.comparing(List::toString));
                Map<List<String>, List<String>> ng = new TreeMap<>(Comparator.comparing(List::toString));
                og.putAll(groupBy(this.uOld.stream().filter(o -> !skipSim(o)).toList(), this.from, d -> groupKey(d, byBase)));
                ng.putAll(groupBy(this.uNew, this.to, d -> groupKey(d, byBase)));
                og.forEach((k, os) -> {
                    if (!ng.getOrDefault(k, List.of()).isEmpty()) {
                        matchMutualBest(os, ng.get(k), 0.45D, SoundCatalogs::idSim);
                    }
                });
            }
            List<String> subOs = this.uOld.stream().filter(o -> this.from.definitions().get(o) != null
                    && this.from.definitions().get(o).subtitle() != null && !skipSim(o)).toList();
            List<String> subNs = this.uNew.stream().filter(n -> this.to.definitions().get(n) != null && this.to.definitions().get(n).subtitle() != null).toList();
            if (!subOs.isEmpty() && !subNs.isEmpty()) {
                matchMutualBest(subOs, subNs, 0.6D, (o, n) -> {
                    double idS = idSim(o, n);
                    double subS = idS < 0.6D ? -1.0D : tokenSim(idTokens(this.from.definitions().get(o).subtitle(), false), idTokens(this.to.definitions().get(n).subtitle(), false));
                    return subS < 0.65D ? -1.0D : 0.5D * idS + 0.5D * subS;
                });
            }
            matchRemaining();
            return new Boundary(this.from, this.to, this.fwd, this.rev);
        }

        private void matchNormalizedIds() {
            Map<String, List<String>> byCompact = new TreeMap<>();
            Map<String, List<String>> bySorted = new TreeMap<>();
            this.uNew.stream().filter(this.to.definitions()::containsKey).forEach(n -> {
                List<String> t = idTokens(n, false);
                byCompact.computeIfAbsent(String.join("", t), k -> new ArrayList<>()).add(n);
                List<String> s = new ArrayList<>(t);
                Collections.sort(s);
                bySorted.computeIfAbsent(String.join(".", s), k -> new ArrayList<>()).add(n);
            });
            for (boolean progress = true; progress;) {
                progress = false;
                Map<String, List<String>> candsByOld = new TreeMap<>();
                Map<String, Integer> inCount = new HashMap<>();
                for (String o : this.uOld) {
                    if (!this.from.definitions().containsKey(o)) {
                        continue;
                    }
                    List<String> t = idTokens(o, true);
                    Set<String> cs = new TreeSet<>(byCompact.getOrDefault(String.join("", t), List.of()));
                    List<String> s = new ArrayList<>(t);
                    Collections.sort(s);
                    cs.addAll(bySorted.getOrDefault(String.join(".", s), List.of()));
                    cs.retainAll(this.uNew);
                    if (!cs.isEmpty()) {
                        candsByOld.put(o, new ArrayList<>(cs));
                        cs.forEach(c -> inCount.merge(c, 1, Integer::sum));
                    }
                }
                for (var e : candsByOld.entrySet()) {
                    if (e.getValue().size() == 1 && inCount.getOrDefault(e.getValue().get(0), 0) == 1) {
                        record(e.getKey(), e.getValue().get(0));
                        progress = true;
                    }
                }
            }
        }

        private void matchMutualBest(List<String> oldPool, List<String> newPool, double threshold, ToDoubleBiFunction<String, String> scorer) {
            for (boolean progress = true; progress;) {
                progress = false;
                List<String> ao = oldPool.stream().filter(this.uOld::contains).toList();
                List<String> an = newPool.stream().filter(this.uNew::contains).toList();
                if (ao.isEmpty() || an.isEmpty()) {
                    return;
                }
                Map<String, BestMatch> bestN = bestMatches(ao, an, scorer);
                Map<String, BestMatch> bestO = bestMatches(an, ao, (n, o) -> scorer.applyAsDouble(o, n));
                for (String o : ao) {
                    BestMatch bn = bestN.get(o);
                    BestMatch bo = bn == null ? null : bestO.get(bn.id());
                    if (bo != null && o.equals(bo.id()) && bn.best() >= threshold && bn.best() - bn.second() >= 0.05D && bn.best() - bo.second() >= 0.05D) {
                        record(o, bn.id());
                        progress = true;
                    }
                }
            }
        }

        private void matchRemaining() {
            for (String o : new ArrayList<>(this.uOld)) {
                Definition d = this.from.definitions().get(o);
                if (!this.fwd.containsKey(o) && d != null && d.references().size() == 1 && "event".equals(d.references().get(0).type())) {
                    String t = d.references().get(0).name();
                    if (!o.equals(t) && this.to.soundIds().contains(t)) {
                        record(o, t);
                    }
                }
            }
            for (String o : new ArrayList<>(this.uOld)) {
                Definition od = this.from.definitions().get(o);
                if (!this.fwd.containsKey(o) && od != null) {
                    recordUnique(o, this.to.soundIds().stream().filter(n -> this.from.soundIds().contains(n) && !this.rev.containsKey(n)
                            && this.to.definitions().get(n) != null && this.to.definitions().get(n).references().equals(od.references())
                            && Objects.equals(this.to.definitions().get(n).subtitle(), od.subtitle()) && idSim(o, n) >= 0.6D).toList());
                }
            }
            for (String o : new ArrayList<>(this.uOld)) {
                Definition od = this.from.definitions().get(o);
                if (!this.fwd.containsKey(o) && od != null && !od.references().isEmpty()) {
                    recordUnique(o, this.uNew.stream().filter(n -> !this.rev.containsKey(n) && this.to.definitions().get(n) != null
                            && this.to.definitions().get(n).references().size() > od.references().size()
                            && this.to.definitions().get(n).references().containsAll(od.references())).toList());
                }
            }
            for (boolean sameRefs : new boolean[]{true, false}) {
                for (String o : new ArrayList<>(this.uOld)) {
                    Definition od = this.from.definitions().get(o);
                    Set<String> ot = this.fwd.containsKey(o) || od == null || skipSim(o) ? Set.of() : new TreeSet<>(idTokens(o, true));
                    if (!ot.isEmpty()) {
                        recordUnique(o, this.uNew.stream().filter(n -> {
                            Definition nd = this.to.definitions().get(n);
                            Set<String> nt = nd == null || (sameRefs && !od.references().equals(nd.references())) ? Set.of() : new TreeSet<>(idTokens(n, false));
                            return nt.size() > ot.size() && nt.containsAll(ot);
                        }).toList());
                    }
                }
            }
            for (String o : new ArrayList<>(this.uOld)) {
                if (!this.fwd.containsKey(o) && !this.from.definitions().containsKey(o) && this.uNew.contains(o + ".generic")
                        && !this.rev.containsKey(o + ".generic") && this.to.definitions().containsKey(o + ".generic")) {
                    record(o, o + ".generic");
                }
            }
            List<String> missingOld = this.uOld.stream().filter(o -> !this.fwd.containsKey(o) && !this.from.definitions().containsKey(o)).toList();
            List<String> availNew = this.uNew.stream().filter(n -> !this.rev.containsKey(n) && this.to.definitions().containsKey(n)).toList();
            if (!missingOld.isEmpty() && !availNew.isEmpty()) {
                Map<String, BestMatch> bestN = bestMatches(missingOld, availNew, SoundCatalogs::idSim);
                Map<String, BestMatch> bestO = bestMatches(availNew, missingOld, (n, o) -> idSim(o, n));
                missingOld.forEach(o -> {
                    BestMatch bn = bestN.get(o);
                    if (bn != null && bn.best() >= 0.7D && bn.best() - bn.second() >= 0.05D && bestO.containsKey(bn.id()) && o.equals(bestO.get(bn.id()).id())) {
                        record(o, bn.id());
                    }
                });
            }
            Map<String, Map<String, Integer>> counts = new HashMap<>();
            this.fwd.forEach((o, n) -> {
                int od = o.lastIndexOf('.');
                int nd = n.lastIndexOf('.');
                if (od > 0 && nd > 0 && o.substring(od + 1).equals(n.substring(nd + 1))) {
                    counts.computeIfAbsent(o.substring(0, od), k -> new HashMap<>()).merge(n.substring(0, nd), 1, Integer::sum);
                }
            });
            Map<String, String> nsRenames = new HashMap<>();
            counts.forEach((op, m) -> {
                int max = m.values().stream().mapToInt(Integer::intValue).max().orElse(0);
                List<String> tops = max >= 2 ? m.entrySet().stream().filter(c -> c.getValue() == max).map(Map.Entry::getKey).toList() : List.of();
                if (tops.size() == 1) {
                    nsRenames.put(op, tops.get(0));
                }
            });
            for (String o : new ArrayList<>(this.uOld)) {
                int dot = o.lastIndexOf('.');
                String np = !this.fwd.containsKey(o) && dot > 0 ? nsRenames.get(o.substring(0, dot)) : null;
                String cand = np == null ? null : np + "." + o.substring(dot + 1);
                if (cand != null && !o.equals(cand) && this.to.soundIds().contains(cand)) {
                    record(o, cand);
                }
            }
        }

        private void recordUnique(String o, List<String> cands) {
            if (cands.size() == 1) {
                record(o, cands.get(0));
            }
        }

        private void record(String o, String n) {
            this.uOld.remove(o);
            this.fwd.put(o, n);
            if (this.uNew.remove(n) && !this.rev.containsKey(n)) {
                this.rev.put(n, o);
            }
        }

    }

}
