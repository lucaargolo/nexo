package dev.lucaargolo.nexo.api.render.shader.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.shader.ShaderBuiltins;
import dev.lucaargolo.nexo.api.render.shader.ShaderSource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MinecraftShaderLoader implements ShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json", ".vsh");

    private static final @NotNull Pattern VERSION_LINE = Pattern.compile("(?m)^\\s*#version\\b[^\\r\\n]*(?:\\R|$)");
    private static final @NotNull Pattern EXTENSION_LINE = Pattern.compile("(?m)^\\s*#extension\\b[^\\r\\n]*(?:\\R|$)");
    private static final @NotNull Pattern SEPARATE_SHADER_EXTENSION = Pattern.compile(
            "(?m)^\\s*#extension\\s+GL_ARB_separate_shader_objects\\b[^\\r\\n]*(?:\\R|$)"
    );
    private static final @NotNull Pattern INCLUDE_DIRECTIVE = Pattern.compile(
            "(?m)^\\s*#(?:moj_import|include)\\s+(?:<([^>]+)>|\"([^\"]+)\")\\s*$"
    );
    private static final @NotNull Pattern STD140_UBO = Pattern.compile(
            "layout\\s*\\([^)]*\\bstd140\\b[^)]*\\)\\s*uniform\\s+[A-Za-z_]\\w*\\s*\\{([^}]*)}\\s*;",
            Pattern.DOTALL
    );
    private static final @NotNull Pattern UBO_FIELD = Pattern.compile(
            "([A-Za-z_]\\w*)\\s+([A-Za-z_]\\w*(?:\\s*\\[[^]]*])?)\\s*;"
    );
    private static final @NotNull Pattern LAYOUT_LOCATION_IO = Pattern.compile(
            "(?m)^([ \\t]*)layout\\s*\\(\\s*location\\s*=\\s*(\\d+)\\s*\\)\\s*" +
                    "((?:(?:flat|smooth|noperspective|centroid|sample|invariant)\\s+)*)" +
                    "(in|out)\\s+([A-Za-z_]\\w*)\\s+([A-Za-z_]\\w*)\\s*;"
    );
    private static final @NotNull Pattern LAYOUT_LOCATION_ANY = Pattern.compile(
            "layout\\s*\\(\\s*location\\s*=\\s*\\d+\\s*\\)\\s*"
    );
    private static final @NotNull Pattern VERTEX_INPUT_DECL = Pattern.compile(
            "(?m)^\\s*(?:(?:flat|smooth|noperspective|centroid)\\s+)*in\\s+[A-Za-z_]\\w*\\s+([A-Za-z_]\\w*)\\s*;"
    );
    private static final @NotNull Pattern UNIFORM_DECL = Pattern.compile(
            "(?m)^([ \\t]*uniform\\s+(?:(?:lowp|mediump|highp)\\s+)?)([A-Za-z_]\\w*)(\\s+)([A-Za-z_]\\w*)(\\s*(?:\\[[^]]*])?\\s*;)"
    );
    private static final @NotNull Pattern MC_SYNTAX_HINT = Pattern.compile(
            "#moj_import\\b|#include\\b|layout\\s*\\([^)]*\\bstd140\\b|GL_ARB_separate_shader_objects" +
                    "|\\b(?:ModelViewMat|ProjMat|TextureMat|ColorModulator|ChunkOffset|ModelOffset|GameTime|ScreenSize" +
                    "|FogColor|FogStart|FogEnd|FogEnvironmentalStart|Light0_Direction|Sampler0)\\b" +
                    "|\\bin\\s+(?:vec[234]|ivec2)\\s+(?:Position|Color|UV0|UV1|UV2|Normal)\\b"
    );

    private static final @NotNull Map<@NotNull String, @NotNull String> VERTEX_ATTRIBUTES = Map.of(
            "Position", ShaderBuiltins.POSITION,
            "Color", ShaderBuiltins.COLOR,
            "UV0", ShaderBuiltins.TEX_COORD_0,
            "UV1", ShaderBuiltins.TEX_COORD_1,
            "UV2", ShaderBuiltins.TEX_COORD_2,
            "Normal", ShaderBuiltins.NORMAL
    );

    private static final @NotNull Map<@NotNull String, @NotNull String> UNIFORM_REWRITES = createUniformRewrites();

    @Override
    public boolean supports(@NotNull Location path) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        return lower.endsWith(".json") || lower.endsWith(".vsh") || lower.endsWith(".fsh");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @Nullable ShaderSource load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        if (lower.endsWith(".json")) {
            return loadJson(nexo, path, data);
        }
        if (lower.endsWith(".vsh") || lower.endsWith(".fsh")) {
            return loadStagePair(nexo, path, data, lower.endsWith(".vsh"));
        }
        return null;
    }

    private static @Nullable ShaderSource loadJson(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        JsonElement parsed = JsonParser.parseString(new String(data, StandardCharsets.UTF_8));
        if (!parsed.isJsonObject()) {
            return null;
        }
        JsonObject root = parsed.getAsJsonObject();
        if (!root.has("vertex") || !root.has("fragment")
                || !root.get("vertex").isJsonPrimitive()
                || !root.get("fragment").isJsonPrimitive()) {
            return null;
        }

        Location vertexPath = resolveStageLocation(path, root.get("vertex").getAsString(), ".vsh");
        Location fragmentPath = resolveStageLocation(path, root.get("fragment").getAsString(), ".fsh");

        byte[] vertexData = nexo.loadResource(vertexPath);
        if (vertexData == null) {
            throw new IllegalArgumentException("Missing vertex shader " + vertexPath + " referenced by " + path);
        }
        byte[] fragmentData = nexo.loadResource(fragmentPath);
        if (fragmentData == null) {
            throw new IllegalArgumentException("Missing fragment shader " + fragmentPath + " referenced by " + path);
        }

        List<String> defines = parseDefines(root);
        List<String> samplers = parseSamplers(root);
        Map<String, ShaderSource.UniformDefault> defaults = parseDefaults(root);

        String vertexRaw = new String(vertexData, StandardCharsets.UTF_8);
        String fragmentRaw = new String(fragmentData, StandardCharsets.UTF_8);
        TranslatedPair translated = translatePair(nexo, vertexPath, vertexRaw, fragmentPath, fragmentRaw, defines);
        List<String> allSamplers = mergeSamplers(samplers, translated.vertex(), translated.fragment());
        return new ShaderSource(data, translated.vertex(), translated.fragment(), defaults, allSamplers);
    }

    private static @Nullable ShaderSource loadStagePair(
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data,
            boolean isVertex
    ) {
        Location base = path.withoutExtension();
        Location siblingPath = base.withPathSuffix(isVertex ? ".fsh" : ".vsh");
        byte[] siblingData = nexo.loadResource(siblingPath);
        if (siblingData == null) {
            return null;
        }

        String primary = new String(data, StandardCharsets.UTF_8);
        String sibling = new String(siblingData, StandardCharsets.UTF_8);
        Location vertexPath = isVertex ? path : siblingPath;
        Location fragmentPath = isVertex ? siblingPath : path;
        String vertexRaw = isVertex ? primary : sibling;
        String fragmentRaw = isVertex ? sibling : primary;

        if (!isMinecraftShader(vertexRaw, fragmentRaw)) {
            return null;
        }

        TranslatedPair translated = translatePair(nexo, vertexPath, vertexRaw, fragmentPath, fragmentRaw, List.of());
        List<String> samplers = mergeSamplers(List.of(), translated.vertex(), translated.fragment());
        return new ShaderSource(data, translated.vertex(), translated.fragment(), Map.of(), samplers);
    }

    private static boolean isMinecraftShader(@NotNull String vertexSource, @NotNull String fragmentSource) {
        return MC_SYNTAX_HINT.matcher(vertexSource).find() || MC_SYNTAX_HINT.matcher(fragmentSource).find();
    }

    private static @NotNull TranslatedPair translatePair(
            @NotNull Nexo nexo,
            @NotNull Location vertexPath,
            @NotNull String vertexRaw,
            @NotNull Location fragmentPath,
            @NotNull String fragmentRaw,
            @NotNull List<@NotNull String> defines
    ) {
        String vertex = injectDefines(vertexRaw, defines);
        String fragment = injectDefines(fragmentRaw, defines);

        vertex = resolveIncludes(nexo, vertexPath, vertex, new HashSet<>(), new ArrayDeque<>());
        fragment = resolveIncludes(nexo, fragmentPath, fragment, new HashSet<>(), new ArrayDeque<>());

        vertex = SEPARATE_SHADER_EXTENSION.matcher(vertex).replaceAll("");
        fragment = SEPARATE_SHADER_EXTENSION.matcher(fragment).replaceAll("");

        vertex = flattenUbos(vertex);
        fragment = flattenUbos(fragment);

        Map<Integer, String> vertexOutputs = new LinkedHashMap<>();
        vertex = normalizeLocations(vertex, true, vertexOutputs, Map.of());
        Map<Integer, String> fragmentInputs = new LinkedHashMap<>();
        fragment = normalizeLocations(fragment, false, fragmentInputs, vertexOutputs);

        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        return new TranslatedPair(vertex, fragment);
    }

    private static @NotNull String injectDefines(@NotNull String source, @NotNull List<@NotNull String> defines) {
        if (defines.isEmpty()) {
            return source;
        }
        StringBuilder block = new StringBuilder();
        for (String define : defines) {
            block.append(define).append('\n');
        }
        Matcher version = VERSION_LINE.matcher(source);
        if (version.find()) {
            return source.substring(0, version.end()) + block + source.substring(version.end());
        }
        return block + source;
    }

    private static @NotNull String resolveIncludes(
            @NotNull Nexo nexo,
            @NotNull Location currentPath,
            @NotNull String source,
            @NotNull Set<@NotNull Location> included,
            @NotNull Deque<@NotNull Location> stack
    ) {
        stack.push(currentPath);
        try {
            Matcher matcher = INCLUDE_DIRECTIVE.matcher(source);
            StringBuilder out = new StringBuilder();
            int lastEnd = 0;
            while (matcher.find()) {
                out.append(source, lastEnd, matcher.start());
                lastEnd = matcher.end();

                String angle = matcher.group(1);
                String quoted = matcher.group(2);
                Location target = angle != null
                        ? resolveAngleInclude(angle)
                        : resolveQuotedInclude(nexo, currentPath, quoted);

                if (stack.contains(target)) {
                    throw new IllegalArgumentException("Circular shader include detected: " + target);
                }
                if (!included.add(target)) {
                    continue;
                }

                byte[] includeBytes = nexo.loadResource(target);
                if (includeBytes == null) {
                    throw new IllegalArgumentException("Missing shader include " + target + " referenced by " + currentPath);
                }
                String includeSource = new String(includeBytes, StandardCharsets.UTF_8);
                includeSource = VERSION_LINE.matcher(includeSource).replaceAll("");
                includeSource = EXTENSION_LINE.matcher(includeSource).replaceAll("");
                includeSource = resolveIncludes(nexo, target, includeSource, included, stack);
                out.append(includeSource);
                if (!includeSource.endsWith("\n")) {
                    out.append('\n');
                }
            }
            out.append(source, lastEnd, source.length());
            return out.toString();
        } finally {
            stack.pop();
        }
    }

    private static @NotNull Location resolveAngleInclude(@NotNull String ref) {
        String trimmed = ref.trim();
        if (trimmed.contains(":")) {
            Location parsed = Location.parse(trimmed);
            if (!parsed.path().startsWith("shaders/")) {
                return parsed.withPathPrefix("shaders/include/");
            }
            return parsed;
        }
        String path = trimmed.startsWith("shaders/") ? trimmed : "shaders/include/" + trimmed;
        return Location.of("minecraft", path);
    }

    private static @NotNull Location resolveQuotedInclude(
            @NotNull Nexo nexo,
            @NotNull Location currentPath,
            @NotNull String ref
    ) {
        String trimmed = ref.trim();
        if (trimmed.contains(":")) {
            Location parsed = Location.parse(trimmed);
            if (!parsed.path().startsWith("shaders/")) {
                return parsed.withPathPrefix("shaders/include/");
            }
            return parsed;
        }

        String dir = directoryOf(currentPath.path());
        Location relative = Location.of(currentPath.namespace(), dir + trimmed);
        if (nexo.loadResource(relative) != null) {
            return relative;
        }

        Location nsInclude = Location.of(currentPath.namespace(), "shaders/include/" + trimmed);
        if (nexo.loadResource(nsInclude) != null) {
            return nsInclude;
        }

        return Location.of("minecraft", "shaders/include/" + trimmed);
    }

    private static @NotNull String flattenUbos(@NotNull String source) {
        Matcher matcher = STD140_UBO.matcher(source);
        StringBuilder out = new StringBuilder();
        int lastEnd = 0;
        while (matcher.find()) {
            out.append(source, lastEnd, matcher.start());
            lastEnd = matcher.end();

            String body = matcher.group(1);
            Matcher fieldMatcher = UBO_FIELD.matcher(body);
            while (fieldMatcher.find()) {
                out.append("uniform ")
                        .append(fieldMatcher.group(1))
                        .append(' ')
                        .append(fieldMatcher.group(2))
                        .append(";\n");
            }
        }
        out.append(source, lastEnd, source.length());
        return out.toString();
    }

    private static @NotNull String normalizeLocations(
            @NotNull String source,
            boolean isVertex,
            @NotNull Map<@NotNull Integer, @NotNull String> collected,
            @NotNull Map<@NotNull Integer, @NotNull String> vertexOutputs
    ) {
        Matcher matcher = LAYOUT_LOCATION_IO.matcher(source);
        StringBuilder out = new StringBuilder();
        Map<String, String> renames = new LinkedHashMap<>();
        int lastEnd = 0;
        while (matcher.find()) {
            out.append(source, lastEnd, matcher.start());
            lastEnd = matcher.end();

            String indent = matcher.group(1);
            int location = Integer.parseInt(matcher.group(2));
            String qualifiers = matcher.group(3);
            String direction = matcher.group(4);
            String type = matcher.group(5);
            String name = matcher.group(6);

            if (isVertex && direction.equals("out")) {
                collected.put(location, name);
            } else if (!isVertex && direction.equals("in")) {
                collected.put(location, name);
                String targetName = vertexOutputs.get(location);
                if (targetName != null && !targetName.equals(name)) {
                    renames.put(name, targetName);
                }
            }

            out.append(indent)
                    .append(qualifiers)
                    .append(direction)
                    .append(' ')
                    .append(type)
                    .append(' ')
                    .append(name)
                    .append(';');
        }
        out.append(source, lastEnd, source.length());

        String normalized = LAYOUT_LOCATION_ANY.matcher(out.toString()).replaceAll("");
        for (Map.Entry<String, String> rename : renames.entrySet()) {
            normalized = normalized.replaceAll(
                    "\\b" + Pattern.quote(rename.getKey()) + "\\b",
                    Matcher.quoteReplacement(rename.getValue())
            );
        }
        return normalized;
    }

    private static @NotNull String rewriteVertexAttributes(@NotNull String vertexSource) {
        Set<String> declared = new LinkedHashSet<>();
        Matcher matcher = VERTEX_INPUT_DECL.matcher(vertexSource);
        while (matcher.find()) {
            String name = matcher.group(1);
            if (VERTEX_ATTRIBUTES.containsKey(name)) {
                declared.add(name);
            }
        }
        String result = vertexSource;
        for (String name : declared) {
            result = result.replaceAll(
                    "\\b" + Pattern.quote(name) + "\\b",
                    Matcher.quoteReplacement(VERTEX_ATTRIBUTES.get(name))
            );
        }
        return result;
    }

    private static @NotNull String rewriteUniforms(@NotNull String source) {
        Set<String> declaredUniforms = new HashSet<>();
        boolean hasGameTime = false;
        boolean hasScreenSize = false;

        Matcher declMatcher = UNIFORM_DECL.matcher(source);
        StringBuilder out = new StringBuilder();
        int lastEnd = 0;
        while (declMatcher.find()) {
            out.append(source, lastEnd, declMatcher.start());
            lastEnd = declMatcher.end();

            String prefix = declMatcher.group(1);
            String type = declMatcher.group(2);
            String space = declMatcher.group(3);
            String name = declMatcher.group(4);
            String suffix = declMatcher.group(5);

            String mappedType = type;
            String mappedName = name;
            if (name.equals("GameTime")) {
                hasGameTime = true;
                mappedName = ShaderBuiltins.TIME;
            } else if (name.equals("ScreenSize")) {
                hasScreenSize = true;
                mappedType = "vec3";
                mappedName = ShaderBuiltins.RESOLUTION;
            } else if (UNIFORM_REWRITES.containsKey(name)) {
                mappedName = UNIFORM_REWRITES.get(name);
            }

            if (declaredUniforms.add(mappedName)) {
                out.append(prefix).append(mappedType).append(space).append(mappedName).append(suffix);
            }
        }
        out.append(source, lastEnd, source.length());

        String rewritten = out.toString();
        for (Map.Entry<String, String> entry : UNIFORM_REWRITES.entrySet()) {
            if (rewritten.contains(entry.getKey())) {
                rewritten = rewritten.replaceAll(
                        "\\b" + Pattern.quote(entry.getKey()) + "\\b",
                        Matcher.quoteReplacement(entry.getValue())
                );
            }
        }
        if (hasGameTime || rewritten.contains("GameTime")) {
            rewritten = rewritten.replaceAll("\\bGameTime\\b", "(" + ShaderBuiltins.TIME + " / 1200.0)");
        }
        if (hasScreenSize || rewritten.contains("ScreenSize")) {
            rewritten = rewritten.replaceAll("\\bScreenSize\\b", ShaderBuiltins.RESOLUTION + ".xy");
        }
        return rewritten;
    }

    private static @NotNull Location resolveStageLocation(
            @NotNull Location jsonPath,
            @NotNull String ref,
            @NotNull String extension
    ) {
        String trimmed = ref.trim();
        if (trimmed.contains(":")) {
            Location parsed = Location.parse(trimmed);
            String p = parsed.path();
            if (!p.startsWith("shaders/")) {
                p = "shaders/" + p;
            }
            if (!p.endsWith(extension)) {
                p = p + extension;
            }
            return Location.of(parsed.namespace(), p);
        }
        if (trimmed.contains("/")) {
            String p = trimmed.startsWith("shaders/") ? trimmed : "shaders/" + trimmed;
            if (!p.endsWith(extension)) {
                p = p + extension;
            }
            return Location.of(jsonPath.namespace(), p);
        }
        String dir = directoryOf(jsonPath.path());
        String p = dir + trimmed + (trimmed.endsWith(extension) ? "" : extension);
        return Location.of(jsonPath.namespace(), p);
    }

    private static @NotNull String directoryOf(@NotNull String path) {
        int slash = path.lastIndexOf('/');
        return slash >= 0 ? path.substring(0, slash + 1) : "";
    }

    private static @NotNull List<@NotNull String> parseDefines(@NotNull JsonObject root) {
        if (!root.has("defines") || !root.get("defines").isJsonObject()) {
            return List.of();
        }
        JsonObject definesObj = root.getAsJsonObject("defines");
        List<String> defines = new ArrayList<>();
        if (definesObj.has("flags") && definesObj.get("flags").isJsonArray()) {
            for (JsonElement flag : definesObj.getAsJsonArray("flags")) {
                if (flag.isJsonPrimitive()) {
                    defines.add("#define " + flag.getAsString());
                }
            }
        }
        if (definesObj.has("values") && definesObj.get("values").isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : definesObj.getAsJsonObject("values").entrySet()) {
                if (entry.getValue().isJsonPrimitive()) {
                    defines.add("#define " + entry.getKey() + " " + entry.getValue().getAsString());
                }
            }
        }
        return defines;
    }

    private static @NotNull List<@NotNull String> parseSamplers(@NotNull JsonObject root) {
        if (!root.has("samplers") || !root.get("samplers").isJsonArray()) {
            return List.of();
        }
        List<String> samplers = new ArrayList<>();
        for (JsonElement element : root.getAsJsonArray("samplers")) {
            if (element.isJsonObject() && element.getAsJsonObject().has("name")) {
                String name = element.getAsJsonObject().get("name").getAsString();
                samplers.add(UNIFORM_REWRITES.getOrDefault(name, name));
            }
        }
        return samplers;
    }

    private static @NotNull Map<@NotNull String, ShaderSource.@NotNull UniformDefault> parseDefaults(@NotNull JsonObject root) {
        if (!root.has("uniforms") || !root.get("uniforms").isJsonArray()) {
            return Map.of();
        }
        Map<String, ShaderSource.UniformDefault> defaults = new LinkedHashMap<>();
        for (JsonElement element : root.getAsJsonArray("uniforms")) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            if (!entry.has("name") || !entry.has("type") || !entry.has("values") || !entry.get("values").isJsonArray()) {
                continue;
            }
            String rawName = entry.get("name").getAsString();
            if (rawName.equals("GameTime") || rawName.equals("ScreenSize")) {
                continue;
            }
            String mappedName = UNIFORM_REWRITES.getOrDefault(rawName, rawName);
            String type = entry.get("type").getAsString();
            JsonArray values = entry.getAsJsonArray("values");
            if (values.isEmpty()) {
                continue;
            }
            if (type.equals("int")) {
                int[] ints = new int[values.size()];
                for (int i = 0; i < values.size(); i++) {
                    ints[i] = values.get(i).getAsInt();
                }
                defaults.put(mappedName, new ShaderSource.Ints(ints));
            } else {
                float[] floats = new float[values.size()];
                for (int i = 0; i < values.size(); i++) {
                    floats[i] = values.get(i).getAsFloat();
                }
                defaults.put(mappedName, new ShaderSource.Floats(floats));
            }
        }
        return defaults;
    }

    private static @NotNull List<@NotNull String> mergeSamplers(
            @NotNull List<@NotNull String> declared,
            @NotNull String vertexSource,
            @NotNull String fragmentSource
    ) {
        Set<String> result = new LinkedHashSet<>(declared);
        collectSamplers(vertexSource, result);
        collectSamplers(fragmentSource, result);
        return List.copyOf(result);
    }

    private static void collectSamplers(@NotNull String source, @NotNull Set<@NotNull String> result) {
        Matcher matcher = UNIFORM_DECL.matcher(source);
        while (matcher.find()) {
            if (matcher.group(2).equals("sampler2D")) {
                result.add(matcher.group(4));
            }
        }
    }

    private static @NotNull Map<@NotNull String, @NotNull String> createUniformRewrites() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("ModelViewMat", ShaderBuiltins.MODEL_VIEW);
        map.put("ProjMat", ShaderBuiltins.PROJECTION);
        map.put("TextureMat", ShaderBuiltins.TEXTURE_MATRIX);
        map.put("ColorModulator", ShaderBuiltins.COLOR_MODULATOR);
        map.put("ChunkOffset", ShaderBuiltins.MODEL_OFFSET);
        map.put("ModelOffset", ShaderBuiltins.MODEL_OFFSET);
        map.put("FogColor", ShaderBuiltins.FOG_COLOR);
        map.put("FogStart", ShaderBuiltins.FOG_START);
        map.put("FogEnvironmentalStart", ShaderBuiltins.FOG_START);
        map.put("FogRenderDistanceStart", ShaderBuiltins.FOG_START);
        map.put("FogEnd", ShaderBuiltins.FOG_END);
        map.put("FogEnvironmentalEnd", ShaderBuiltins.FOG_END);
        map.put("FogRenderDistanceEnd", ShaderBuiltins.FOG_END);
        map.put("FogSkyEnd", ShaderBuiltins.FOG_END);
        map.put("FogCloudsEnd", ShaderBuiltins.FOG_END);
        map.put("FogShape", ShaderBuiltins.FOG_SHAPE);
        map.put("Light0_Direction", ShaderBuiltins.LIGHT_0_DIRECTION);
        map.put("Light1_Direction", ShaderBuiltins.LIGHT_1_DIRECTION);
        map.put("LineWidth", ShaderBuiltins.LINE_WIDTH);
        map.put("GlintAlpha", ShaderBuiltins.EFFECT_ALPHA);
        map.put("CameraBlockPos", ShaderBuiltins.CAMERA_BLOCK_POS);
        map.put("CameraOffset", ShaderBuiltins.CAMERA_OFFSET);
        map.put("Sampler0", ShaderBuiltins.CHANNEL_0);
        map.put("Sampler1", ShaderBuiltins.CHANNEL_1);
        map.put("Sampler2", ShaderBuiltins.CHANNEL_2);
        map.put("Sampler3", ShaderBuiltins.CHANNEL_3);
        return Map.copyOf(map);
    }

    private record TranslatedPair(@NotNull String vertex, @NotNull String fragment) {

    }

}
