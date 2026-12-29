package dev.lucaargolo.nexo.codegen;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class DfuRenameProbe {

    private DfuRenameProbe() {}

    public static void main(String[] args) throws Exception {
        Class.forName("net.minecraft.SharedConstants")
                .getMethod("tryDetectVersion")
                .invoke(null);

        int fromVersion = Integer.parseInt(args[0]);
        int toVersion = Integer.parseInt(args[1]);
        Path inputFile = Path.of(args[2]);
        Path outputFile = Path.of(args[3]);

        Object fixer = Class.forName("net.minecraft.util.datafix.DataFixers")
                .getMethod("getDataFixer")
                .invoke(null);
        Class<?> referencesClass = Class.forName("net.minecraft.util.datafix.fixes.References");
        Class<?> typeRefClass = Class.forName("com.mojang.datafixers.DSL$TypeReference");
        Class<?> dynamicClass = Class.forName("com.mojang.serialization.Dynamic");
        Class<?> dynamicOpsClass = Class.forName("com.mojang.serialization.DynamicOps");
        Object jsonOps = Class.forName("com.mojang.serialization.JsonOps")
                .getField("INSTANCE")
                .get(null);
        Constructor<?> jsonPrimitiveCtor = Class.forName("com.google.gson.JsonPrimitive")
                .getConstructor(String.class);
        Constructor<?> dynamicCtor = dynamicClass.getConstructor(dynamicOpsClass, Object.class);
        Method updateMethod = fixer.getClass().getMethod("update", typeRefClass, dynamicClass, int.class, int.class);
        Method asStringMethod = dynamicClass.getMethod("asString");
        Method resultMethod = Class.forName("com.mojang.serialization.DataResult").getMethod("result");

        Map<String, List<String>> grouped = new LinkedHashMap<>();
        for (String line : Files.readAllLines(inputFile)) {
            int tab = line.indexOf('\t');
            if (tab > 0 && tab < line.length() - 1) {
                String refName = line.substring(0, tab);
                String oldId = line.substring(tab + 1);
                grouped.computeIfAbsent(refName, ignored -> new ArrayList<>()).add(oldId);
            }
        }

        List<String> outputLines = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : grouped.entrySet()) {
            String refName = entry.getKey();
            Object ref = referencesClass.getField(refName).get(null);
            for (String oldId : entry.getValue()) {
                try {
                    Object primitive = jsonPrimitiveCtor.newInstance("minecraft:" + oldId);
                    Object dyn = newInst(dynamicCtor, jsonOps, primitive);
                    Object updated = invoke(updateMethod, fixer, ref, dyn, fromVersion, toVersion);
                    Optional<?> opt = (Optional<?>) resultMethod.invoke(asStringMethod.invoke(updated));
                    String result = opt.map(Object::toString).orElse("minecraft:" + oldId);
                    if (result.startsWith("minecraft:")) {
                        result = result.substring("minecraft:".length());
                    }
                    if (!result.equals(oldId)) {
                        outputLines.add(refName + "\t" + oldId + "\t" + result);
                    }
                } catch (InvocationTargetException e) {
                    if (e.getCause() instanceof IllegalArgumentException) {
                        break;
                    }
                    throw e;
                }
            }
        }

        Files.write(outputFile, outputLines);
    }

    private static Object newInst(Constructor<?> constructor, Object... args) throws ReflectiveOperationException {
        return constructor.newInstance(args);
    }

    private static Object invoke(Method method, Object target, Object... args) throws ReflectiveOperationException {
        return method.invoke(target, args);
    }

}
