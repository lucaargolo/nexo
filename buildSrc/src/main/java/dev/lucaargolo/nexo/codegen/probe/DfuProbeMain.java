package dev.lucaargolo.nexo.codegen.probe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

public final class DfuProbeMain {

    private static final String FILTER_ME = "%%FILTER_ME%%";

    private DfuProbeMain() {}

    public static void main(String[] args) throws Exception {
        switch (args[0]) {
            case "rename" -> runRenames(Integer.parseInt(args[1]), Path.of(args[2]), Path.of(args[3]));
            case "data" -> runData(Integer.parseInt(args[1]), Path.of(args[2]), Path.of(args[3]));
            case "metadata" -> runMetadata(Integer.parseInt(args[1]), Path.of(args[2]), Path.of(args[3]));
            case "fluids" -> runFluids(Path.of(args[1]));
            default -> throw new IllegalArgumentException("Unknown probe mode: " + args[0]);
        }
    }

    private static void runRenames(int toVersion, Path inputFile, Path outputFile) throws Exception {
        Fixer fixer = new Fixer();
        Map<String, Object> refCache = new LinkedHashMap<>();
        List<String> output = new ArrayList<>();
        for (String line : Files.readAllLines(inputFile, StandardCharsets.UTF_8)) {
            String[] parts = line.split("\t", -1);
            if (line.isEmpty() || parts.length < 3) {
                continue;
            }
            int sep = parts[0].lastIndexOf(':');
            String release = parts[0].substring(0, sep);
            int fromVersion = Integer.parseInt(parts[0].substring(sep + 1));
            Object ref = refCache.computeIfAbsent(parts[1], fixer::findReference);
            if (ref == null) {
                continue;
            }
            try {
                Object updated = fixer.updateJson(ref, new JsonPrimitive("minecraft:" + parts[2]), fromVersion, toVersion);
                String result = stripMinecraft(fixer.stringResult(updated).map(Object::toString).orElse("minecraft:" + parts[2]));
                if (!result.equals(parts[2])) {
                    output.add(release + "\t" + parts[1] + "\t" + parts[2] + "\t" + result);
                }
            } catch (InvocationTargetException e) {
                if (!(e.getCause() instanceof IllegalArgumentException)) {
                    throw e;
                }
            }
        }
        Files.write(outputFile, output, StandardCharsets.UTF_8);
    }

    private static void runData(int toVersion, Path inputFile, Path outputFile) throws Exception {
        Fixer fixer = new Fixer();
        Object componentRef = fixer.reference("DATA_COMPONENTS");
        Object entityRef = fixer.reference("ENTITY");
        List<String> output = new ArrayList<>();
        for (String line : Files.readAllLines(inputFile, StandardCharsets.UTF_8)) {
            String[] parts = line.split("\t", -1);
            if (line.isEmpty() || parts.length < 3) {
                continue;
            }
            int sep = parts[0].lastIndexOf(':');
            String release = parts[0].substring(0, sep);
            int fromVersion = Integer.parseInt(parts[0].substring(sep + 1));
            String row = release + "\t" + parts[1] + "\t" + parts[2] + "\t";
            try {
                if ("COMPONENT".equals(parts[1])) {
                    JsonObject components = new JsonObject();
                    components.add("minecraft:" + parts[2], new JsonObject());
                    List<String> keys = new ArrayList<>();
                    if (fixer.value(fixer.updateJson(componentRef, components, fromVersion, toVersion)) instanceof JsonObject res) {
                        res.keySet().forEach(k -> keys.add(stripMinecraft(k)));
                    }
                    Collections.sort(keys);
                    output.add(row + String.join(",", keys));
                } else if ("ATTRIBUTE".equals(parts[1])) {
                    JsonObject attr = new JsonObject();
                    attr.addProperty("id", "minecraft:" + parts[2]);
                    attr.addProperty("base", 0.0d);
                    JsonArray attrs = new JsonArray();
                    attrs.add(attr);
                    JsonObject entity = new JsonObject();
                    entity.addProperty("id", "minecraft:pig");
                    entity.add("attributes", attrs);
                    String mapped = "";
                    if (fixer.value(fixer.updateJson(entityRef, entity, fromVersion, toVersion)) instanceof JsonObject res
                            && res.get("attributes") instanceof JsonArray arr && !arr.isEmpty()
                            && arr.get(0) instanceof JsonObject obj && obj.has("id")) {
                        mapped = stripMinecraft(obj.get("id").getAsString());
                    }
                    output.add(row + mapped);
                }
            } catch (Exception ignored) {
                output.add(row);
            }
        }
        Files.write(outputFile, output, StandardCharsets.UTF_8);
    }

    private static void runMetadata(int toVersion, Path inputFile, Path outputFile) throws Exception {
        Fixer fixer = new Fixer();
        Object blockStateRef = fixer.reference("BLOCK_STATE");
        Object itemStackRef = fixer.reference("ITEM_STACK");
        BlockStateAccess blocks = new BlockStateAccess();
        ItemMetaAccess items = new ItemMetaAccess();
        List<String> output = new ArrayList<>();
        Map<String, List<String>> answersByQuery = new HashMap<>();
        for (String line : Files.readAllLines(inputFile, StandardCharsets.UTF_8)) {
            String[] parts = line.split("\t", -1);
            if (line.isEmpty() || parts.length < 4) {
                continue;
            }
            int sep = parts[0].lastIndexOf(':');
            String release = parts[0].substring(0, sep);
            int fromVersion = Integer.parseInt(parts[0].substring(sep + 1));
            String kind = parts[1];
            String oldId = parts[2];
            String query = line.substring(sep + 1);
            List<String> answers = answersByQuery.get(query);
            if (answers == null) {
                answers = new ArrayList<>();
                if ("BLOCK".equals(kind)) {
                    int blockId = Integer.parseInt(parts[3]);
                    for (int meta : blocks.validMetas(blockId)) {
                        String target = probeBlockState(fixer, blockStateRef, blocks, blockId, meta, fromVersion, toVersion);
                        if (target != null) {
                            answers.add(meta + "\t" + target);
                        }
                    }
                } else if ("ITEM".equals(kind)) {
                    for (int meta : items.candidates(oldId, parts[3])) {
                        String target = probeItem(fixer, itemStackRef, oldId, meta, fromVersion, toVersion);
                        if (target != null) {
                            String fallback = fromVersion == 0 ? "" : probeItem(fixer, itemStackRef, oldId, meta, 0, toVersion);
                            answers.add(meta + "\t" + target + "\t" + (fallback == null ? "" : fallback));
                        }
                    }
                }
                answersByQuery.put(query, answers);
            }
            String prefix = release + "\t" + kind + "\t" + oldId + "\t";
            for (String answer : answers) {
                output.add(prefix + answer);
            }
            if ("ITEM".equals(kind) && items.damageItems.contains(oldId)) {
                output.add(release + "\tDAMAGE_ITEM\t" + oldId + "\t0\t" + oldId);
            }
        }
        Files.write(outputFile, output, StandardCharsets.UTF_8);
    }

    private static void runFluids(Path outputFile) throws Exception {
        detectVersion();
        Class.forName("net.minecraft.server.Bootstrap").getMethod("bootStrap").invoke(null);
        Object registry = Class.forName("net.minecraft.core.registries.BuiltInRegistries").getField("FLUID").get(null);
        Method getKey = registry.getClass().getMethod("getKey", Object.class);
        List<String> lines = new ArrayList<>();
        for (Object fluid : (Iterable<?>) registry) {
            String fluidId = stripMinecraft(String.valueOf(getKey.invoke(registry, fluid)));
            Object def = fluid.getClass().getMethod("getStateDefinition").invoke(fluid);
            for (Object prop : (Iterable<?>) def.getClass().getMethod("getProperties").invoke(def)) {
                String name = String.valueOf(prop.getClass().getMethod("getName").invoke(prop));
                List<String> values = new ArrayList<>();
                for (Object value : (Iterable<?>) prop.getClass().getMethod("getPossibleValues").invoke(prop)) {
                    values.add(String.valueOf(value));
                }
                values.sort(Comparator.naturalOrder());
                lines.add("FLUID\t" + fluidId + "\t" + name + "\t" + String.join(",", values));
            }
        }
        lines.sort(Comparator.naturalOrder());
        Files.write(outputFile, lines, StandardCharsets.UTF_8);
    }

    private static String probeBlockState(Fixer fixer, Object ref, BlockStateAccess blocks, int blockId, int meta, int from, int to) throws Exception {
        Object state = blocks.getTag.invoke(null, (blockId << 4) | (meta & 15));
        if (state == null) {
            return null;
        }
        Object value = fixer.value(fixer.updateDynamic(ref, state, from, to));
        if (value == null) {
            return null;
        }
        String id = blocks.string(value, "id");
        if (id == null || id.isEmpty() || FILTER_ME.equals(id)) {
            return null;
        }
        String target = stripMinecraft(id);
        Object props = blocks.compound(value, "properties");
        if (props == null) {
            return target + "\t";
        }
        StringBuilder encoded = new StringBuilder();
        for (String key : blocks.keys(props)) {
            String val = blocks.string(props, key);
            if (val != null) {
                if (encoded.length() > 0) {
                    encoded.append(';');
                }
                encoded.append(key).append('=').append(val);
            }
        }
        return target + "\t" + encoded;
    }

    private static String probeItem(Fixer fixer, Object ref, String oldId, int meta, int from, int to) {
        JsonObject stack = new JsonObject();
        stack.addProperty("id", "minecraft:" + oldId);
        stack.addProperty("Damage", meta);
        stack.addProperty("Count", 1);
        try {
            Object value = fixer.value(fixer.updateJson(ref, stack, from, to));
            if (value instanceof JsonObject result && result.has("id")) {
                return stripMinecraft(result.get("id").getAsString());
            }
        } catch (Exception ignored) {
            // DFU rejects some metadata combinations.
        }
        return null;
    }

    private static void detectVersion() throws ReflectiveOperationException {
        Class.forName("net.minecraft.SharedConstants").getMethod("tryDetectVersion").invoke(null);
    }

    private static Object staticField(Class<?> cls, String name) throws ReflectiveOperationException {
        Field f = cls.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(null);
    }

    private static String stripMinecraft(String id) {
        return id.startsWith("minecraft:") ? id.substring("minecraft:".length()) : id;
    }

    private static final class Fixer {

        private final Object fixer;
        private final Class<?> references;
        private final Object jsonOps;
        private final Constructor<?> dynamicCtor;
        private final Method update;
        private final Method getValue;
        private final Method asString;
        private final Method result;

        private Fixer() throws ReflectiveOperationException {
            detectVersion();
            this.fixer = Class.forName("net.minecraft.util.datafix.DataFixers").getMethod("getDataFixer").invoke(null);
            this.references = Class.forName("net.minecraft.util.datafix.fixes.References");
            Class<?> dynamicType = Class.forName("com.mojang.serialization.Dynamic");
            this.jsonOps = Class.forName("com.mojang.serialization.JsonOps").getField("INSTANCE").get(null);
            this.dynamicCtor = dynamicType.getConstructor(Class.forName("com.mojang.serialization.DynamicOps"), Object.class);
            this.update = this.fixer.getClass().getMethod("update", Class.forName("com.mojang.datafixers.DSL$TypeReference"), dynamicType, int.class, int.class);
            this.getValue = dynamicType.getMethod("getValue");
            this.asString = dynamicType.getMethod("asString");
            this.result = Class.forName("com.mojang.serialization.DataResult").getMethod("result");
        }

        private Object reference(String name) throws ReflectiveOperationException {
            return this.references.getField(name).get(null);
        }

        private Object findReference(String name) {
            try {
                return reference(name);
            } catch (ReflectiveOperationException ignored) {
                return null;
            }
        }

        private Object updateJson(Object ref, JsonElement value, int from, int to) throws ReflectiveOperationException {
            return updateDynamic(ref, this.dynamicCtor.newInstance(this.jsonOps, value), from, to);
        }

        private Object updateDynamic(Object ref, Object value, int from, int to) throws ReflectiveOperationException {
            return this.update.invoke(this.fixer, ref, value, from, to);
        }

        private Object value(Object dynamic) throws ReflectiveOperationException {
            return this.getValue.invoke(dynamic);
        }

        private Optional<?> stringResult(Object dynamic) throws ReflectiveOperationException {
            return (Optional<?>) this.result.invoke(this.asString.invoke(dynamic));
        }

    }

    private static final class BlockStateAccess {

        private final Method getTag;
        private final Object map;
        private final Object defaults;
        private final Class<?> compoundClass;
        private final Method getString;
        private final Method keySet;
        private final Method getCompound;

        private BlockStateAccess() throws Exception {
            Class<?> cls = Class.forName("net.minecraft.util.datafix.fixes.BlockStateData");
            this.getTag = cls.getMethod("getTag", int.class);
            this.map = staticField(cls, "MAP");
            this.defaults = staticField(cls, "BLOCK_DEFAULTS");
            this.compoundClass = Class.forName("net.minecraft.nbt.CompoundTag");
            this.getString = this.compoundClass.getMethod("getString", String.class);
            this.keySet = this.compoundClass.getMethod("keySet");
            this.getCompound = this.compoundClass.getMethod("getCompound", String.class);
        }

        private Set<Integer> validMetas(int blockId) {
            if (blockId < 0 || blockId >= 256 || Array.get(this.defaults, blockId) == null) {
                return Set.of();
            }
            Object def = Array.get(this.defaults, blockId);
            Set<Integer> metas = new TreeSet<>();
            metas.add(0);
            for (int meta = 1; meta < 16; meta++) {
                Object entry = Array.get(this.map, (blockId << 4) | meta);
                if (entry != null && entry != def) {
                    metas.add(meta);
                }
            }
            return Collections.unmodifiableSet(metas);
        }

        private String string(Object tag, String key) throws Exception {
            Object val = this.getString.invoke(tag, key);
            if (val instanceof Optional<?> opt) {
                val = opt.orElse(null);
            }
            return val == null ? null : String.valueOf(val);
        }

        private Object compound(Object tag, String key) throws Exception {
            Object val = this.getCompound.invoke(tag, key);
            return val instanceof Optional<?> opt ? opt.orElse(null) : val;
        }

        private Set<String> keys(Object compound) throws Exception {
            if (!this.compoundClass.isInstance(compound)) {
                return Set.of();
            }
            Set<String> keys = new TreeSet<>();
            if (this.keySet.invoke(compound) instanceof Iterable<?> it) {
                it.forEach(k -> keys.add(String.valueOf(k)));
            }
            return keys;
        }

    }

    private static final class ItemMetaAccess {

        private final Map<String, Set<Integer>> explicitMetas = new HashMap<>();
        private final Set<String> damageItems = new TreeSet<>();

        private ItemMetaAccess() throws Exception {
            Class<?> cls = Class.forName("net.minecraft.util.datafix.fixes.ItemStackTheFlatteningFix");
            if (staticField(cls, "MAP") instanceof Map<?, ?> entries) {
                for (Object key : entries.keySet()) {
                    String raw = String.valueOf(key);
                    int dot = raw.lastIndexOf('.');
                    if (dot > 0 && dot < raw.length() - 1 && raw.substring(dot + 1).matches("\\d+")) {
                        this.explicitMetas.computeIfAbsent(stripMinecraft(raw.substring(0, dot)), k -> new TreeSet<>())
                                .add(Integer.parseInt(raw.substring(dot + 1)));
                    }
                }
            }
            if (staticField(cls, "DAMAGE_IDS") instanceof Set<?> ids) {
                ids.forEach(id -> this.damageItems.add(stripMinecraft(String.valueOf(id))));
            }
        }

        private Set<Integer> candidates(String itemName, String sourceVariations) {
            if (this.damageItems.contains(itemName)) {
                return Set.of(0);
            }
            Set<Integer> metas = new TreeSet<>();
            metas.add(0);
            if (sourceVariations == null || sourceVariations.isEmpty() || "-".equals(sourceVariations)) {
                metas.addAll(this.explicitMetas.getOrDefault(itemName, Set.of()));
            } else {
                for (String token : sourceVariations.split(",")) {
                    if (!token.isEmpty()) {
                        metas.add(Integer.parseInt(token));
                    }
                }
            }
            return Collections.unmodifiableSet(metas);
        }

    }

}
