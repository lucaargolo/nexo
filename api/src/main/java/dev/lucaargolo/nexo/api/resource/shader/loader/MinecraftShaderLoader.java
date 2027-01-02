package dev.lucaargolo.nexo.api.resource.shader.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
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
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class MinecraftShaderLoader implements ResourceLoader.Platform<Shader, MinecraftPlatform.Versioned> {

    private static final @NotNull Pattern LEGACY_VERSION_HINT = Pattern.compile("(?m)^[ \\t]*#[ \\t]*version[ \\t]+1[012]0\\b");
    private static final @NotNull Pattern LEGACY_SYNTAX_HINT = Pattern.compile(
            "\\b(?:attribute|varying)[ \\t]+" +
                    "|\\b(?:texture2DProjLod|texture2DProjGrad|texture2DProj|texture2DLod|texture2DGrad|texture2D)[ \\t]*\\(" +
                    "|\\bgl_Frag(?:Color|Data)\\b"
    );
    private static final @NotNull Pattern LEGACY_UNIFORM_HINT = Pattern.compile(
            "\\b(?:DiffuseSampler|InSize|OutSize|Time|ProjMat|ModelViewMat|ColorModulator|FogColor|FogShape)\\b"
    );
    private static final @NotNull Pattern VERSION_HINT = Pattern.compile("(?m)^[ \\t]*#[ \\t]*version\\b");
    private static final @NotNull Pattern SIZE_SWIZZLE = Pattern.compile("\\b(?:ScreenSize|InSize|OutSize)[ \\t]*\\.[ \\t]*([xy]{1,4}|[rg]{1,4}|[st]{1,4})\\b");
    private static final @NotNull Pattern CONDITIONAL_DIRECTIVE = Pattern.compile("(?m)^[ \\t]*#[ \\t]*(ifdef|ifndef|if|endif)\\b");

    protected static final @NotNull Pattern VERSION_LINE = Pattern.compile("(?m)^[ \\t]*#[ \\t]*version\\b[^\\r\\n]*(?:\\R|$)");
    protected static final @NotNull Pattern VERSION_DIRECTIVE = Pattern.compile("(?m)#[ \\t]*version\\b(?:[ \\t]+[0-9]+(?:[ \\t]+(?:core|compatibility|es))?)?");
    protected static final @NotNull Pattern EXTENSION_LINE = Pattern.compile("(?m)^[ \\t]*#[ \\t]*extension\\b[^\\r\\n]*(?:\\R|$)");
    protected static final @NotNull Pattern EXTENSION_DIRECTIVE = Pattern.compile(
            "(?m)#[ \\t]*extension\\b[ \\t]+[A-Za-z_]\\w*[ \\t]*(?::[ \\t]*(?:require|enable|warn|disable))?"
    );
    protected static final @NotNull Pattern SEPARATE_SHADER_EXTENSION = Pattern.compile(
            "(?m)#[ \\t]*extension[ \\t]+GL_ARB_separate_shader_objects\\b(?:[ \\t]*:[ \\t]*(?:require|enable|warn|disable))?"
    );
    protected static final @NotNull Pattern MOJ_IMPORT_DIRECTIVE = Pattern.compile(
            "(?m)^[ \\t]*#[ \\t]*moj_import[ \\t]+(?:<([^>]+)>|\"([^\"]+)\")[ \\t]*(?://[^\\r\\n]*)?(?:\\R|$)"
    );
    protected static final @NotNull Pattern INCLUDE_DIRECTIVE = Pattern.compile(
            "(?m)^[ \\t]*#[ \\t]*(?:moj_import|include)[ \\t]+(?:<([^>]+)>|\"([^\"]+)\")[ \\t]*(?://[^\\r\\n]*)?(?:\\R|$)"
    );
    protected static final @NotNull Pattern HASH_INCLUDE_HINT = Pattern.compile("(?m)^[ \\t]*#[ \\t]*include\\b");
    protected static final @NotNull Pattern MOJ_IMPORT_HINT = Pattern.compile("(?m)^[ \\t]*#[ \\t]*moj_import\\b");
    protected static final @NotNull Pattern NAMESPACED_MOJ_IMPORT = Pattern.compile("(?m)^[ \\t]*#[ \\t]*moj_import[ \\t]+(?:<[^>]*:[^>]*>|\"[^\"]*:[^\"]*\")");
    protected static final @NotNull Pattern FULLSCREEN_TRIANGLE_HINT = Pattern.compile("\\bfullscreen_triangle\\.glsl\\b|\\bfullscreen_triangle_position\\b");
    protected static final @NotNull Pattern STD140_UBO = Pattern.compile(
            "layout\\s*\\([^)]*\\bstd140\\b[^)]*\\)\\s*uniform\\s+[A-Za-z_]\\w*\\s*\\{([^}]*)\\}\\s*(?:([A-Za-z_]\\w*)\\s*)?;",
            Pattern.DOTALL
    );
    protected static final @NotNull Pattern UBO_FIELD = Pattern.compile("([A-Za-z_]\\w*)\\s+([A-Za-z_]\\w*(?:\\s*\\[[^\\]]*])?)\\s*;");
    protected static final @NotNull Pattern LAYOUT_LOCATION_IO = Pattern.compile(
            "(?m)layout\\s*\\(\\s*location\\s*=\\s*(\\d+)\\s*\\)\\s*" +
                    "((?:(?:flat|smooth|noperspective|centroid|sample|invariant)[ \\t]+)*)" +
                    "(in|out)[ \\t]+((?:(?:lowp|mediump|highp)[ \\t]+)?)([A-Za-z_]\\w*)[ \\t]+" +
                    "([A-Za-z_]\\w*)[ \\t]*(\\[[^\\]]*])?[ \\t]*;"
    );
    protected static final @NotNull Pattern LAYOUT_LOCATION_ANY = Pattern.compile("layout\\s*\\(\\s*location\\s*=\\s*\\d+\\s*\\)\\s*");
    protected static final @NotNull Pattern VERTEX_INPUT_DECL = Pattern.compile(
            "(?m)^[ \\t]*(?:(?:flat|smooth|noperspective|centroid|sample|invariant)[ \\t]+)*in[ \\t]+" +
                    "(?:(?:lowp|mediump|highp)[ \\t]+)?[A-Za-z_]\\w*[ \\t]+([A-Za-z_]\\w*)(?:[ \\t]*\\[[^\\]]*])?[ \\t]*;"
    );
    protected static final @NotNull Pattern UNIFORM_DECL = Pattern.compile(
            "(?m)(uniform\\s+(?:(?:lowp|mediump|highp)\\s+)?)([A-Za-z_]\\w*)(\\s+)([A-Za-z_]\\w*)(\\s*(?:\\[[^\\]]*])?\\s*;)"
    );
    protected static final @NotNull Pattern MC_SYNTAX_HINT = Pattern.compile(
            "#moj_import\\b|#include\\b|layout\\s*\\([^)]*\\bstd140\\b|layout\\s*\\(\\s*location\\s*=" +
                    "|GL_ARB_separate_shader_objects|\\bgl_Vertex(?:ID|Index)\\b|\\bfullscreen_triangle_position\\b" +
                    "|\\b(?:ModelViewMat|ProjMat|TextureMat|ColorModulator|ChunkOffset|ModelOffset|GameTime|ScreenSize" +
                    "|FogColor|FogStart|FogEnd|FogEnvironmentalStart|FogData|FogShape|FogSkyEnd|FogCloudsEnd" +
                    "|Light0_Direction|Sampler0|DiffuseSampler|InSampler|OutlineSampler|OverlaySampler" +
                    "|PrevSampler|BlurSampler|DitherSampler|BaseSampler|InDepthSampler|ColorModulate" +
                    "|InSize|OutSize|CameraBlockPos|CameraOffset|GlintAlpha)\\b" +
                    "|\\bin\\s+(?:vec[234]|ivec[234])\\s+(?:Position|Color|UV0|UV1|UV2|Normal)\\b"
    );

    protected static final @NotNull Map<@NotNull String, @NotNull String> VERTEX_ATTRIBUTES = Map.of(
            "Position", Shader.POSITION,
            "Color", Shader.COLOR,
            "UV0", Shader.TEX_COORD_0,
            "UV1", Shader.TEX_COORD_1,
            "UV2", Shader.TEX_COORD_2,
            "Normal", Shader.NORMAL
    );

    protected static final @NotNull Map<@NotNull String, @NotNull String> UNIFORM_REWRITES = createUniformRewrites();

    protected static final @NotNull Map<@NotNull String, @NotNull String> VULKAN_BUILTIN_REWRITES = Map.of(
            "gl_VertexIndex", "gl_VertexID",
            "gl_InstanceIndex", "gl_InstanceID"
    );

    @Override
    public @NotNull Class<MinecraftPlatform.Versioned> platform() {
        return MinecraftPlatform.Versioned.class;
    }

    @Override
    public abstract @Nullable Shader load(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location path, byte @NotNull [] data);

    protected static @Nullable JsonShaderDescriptor parseJsonDescriptor(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        JsonElement parsed;
        try {
            parsed = JsonParser.parseString(new String(data, StandardCharsets.UTF_8));
        } catch (JsonParseException exception) {
            return null;
        }
        if (!parsed.isJsonObject()) {
            return null;
        }
        JsonObject root = parsed.getAsJsonObject();
        JsonElement vertexElement = root.get("vertex");
        JsonElement fragmentElement = root.get("fragment");
        if (vertexElement == null || fragmentElement == null
                || !vertexElement.isJsonPrimitive() || !vertexElement.getAsJsonPrimitive().isString()
                || !fragmentElement.isJsonPrimitive() || !fragmentElement.getAsJsonPrimitive().isString()) {
            return null;
        }
        Location vertexPath = resolveStageLocation(nexo, path, vertexElement.getAsString(), ".vsh");
        Location fragmentPath = resolveStageLocation(nexo, path, fragmentElement.getAsString(), ".fsh");

        byte[] vertexData = nexo.resources().read(vertexPath);
        if (vertexData == null) {
            throw new IllegalArgumentException("Missing vertex shader " + vertexPath + " referenced by " + path);
        }
        byte[] fragmentData = nexo.resources().read(fragmentPath);
        if (fragmentData == null) {
            throw new IllegalArgumentException("Missing fragment shader " + fragmentPath + " referenced by " + path);
        }
        return new JsonShaderDescriptor(
                root,
                vertexPath,
                new String(vertexData, StandardCharsets.UTF_8),
                fragmentPath,
                new String(fragmentData, StandardCharsets.UTF_8),
                parseDefines(root),
                parseSamplers(root),
                parseDefaults(root)
        );
    }

    protected static @Nullable StagePair loadStagePair(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return loadStagePair(nexo, path, data, List.of());
    }

    protected static @Nullable StagePair loadStagePair(
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull List<@NotNull String> vertexFallbacks
    ) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        if (!lower.endsWith(".vsh") && !lower.endsWith(".fsh")) {
            return null;
        }
        boolean isVertex = lower.endsWith(".vsh");
        Location base = path.withoutExtension();
        Location siblingPath = base.withPathSuffix(isVertex ? ".fsh" : ".vsh");
        byte[] siblingData = nexo.resources().read(siblingPath);

        Location vertexPath;
        Location fragmentPath;
        String vertex;
        String fragment;
        if (siblingData != null) {
            String primary = new String(data, StandardCharsets.UTF_8);
            String sibling = new String(siblingData, StandardCharsets.UTF_8);
            vertexPath = isVertex ? path : siblingPath;
            fragmentPath = isVertex ? siblingPath : path;
            vertex = isVertex ? primary : sibling;
            fragment = isVertex ? sibling : primary;
        } else if (!isVertex) {
            Location resolvedVertex = resolveStrippedVertexSibling(nexo, path);
            byte[] resolvedData = resolvedVertex != null ? nexo.resources().read(resolvedVertex) : null;
            if (resolvedData == null) {
                resolvedVertex = resolveVertexFallback(nexo, path.namespace(), vertexFallbacks);
                resolvedData = resolvedVertex != null ? nexo.resources().read(resolvedVertex) : null;
            }
            if (resolvedVertex == null || resolvedData == null) {
                return null;
            }
            vertexPath = resolvedVertex;
            vertex = new String(resolvedData, StandardCharsets.UTF_8);
            fragmentPath = path;
            fragment = new String(data, StandardCharsets.UTF_8);
        } else {
            return null;
        }

        if (!matchesCode(MC_SYNTAX_HINT, vertex) && !matchesCode(MC_SYNTAX_HINT, fragment)) {
            return null;
        }
        return new StagePair(vertexPath, vertex, fragmentPath, fragment);
    }

    protected static @NotNull String injectDefines(@NotNull String source, @NotNull List<@NotNull String> defines) {
        if (defines.isEmpty()) {
            return source;
        }
        StringBuilder block = new StringBuilder();
        for (String define : defines) {
            block.append(define).append('\n');
        }
        return insertAfterVersion(source, block.toString());
    }

    protected static @NotNull String insertAfterVersion(@NotNull String source, @NotNull String insertion) {
        String block = insertion.endsWith("\n") ? insertion : insertion + "\n";
        String masked = maskSource(source, true);
        Matcher matcher = VERSION_LINE.matcher(masked);
        if (!matcher.find()) {
            return block + source;
        }
        int end = findPrologueEnd(masked, matcher.end());
        StringBuilder out = new StringBuilder(source.length() + block.length() + 1);
        out.append(source, 0, end);
        if (end > 0) {
            char last = source.charAt(end - 1);
            if (last != '\n' && last != '\r') {
                out.append('\n');
            }
        }
        out.append(block);
        out.append(source, end, source.length());
        return out.toString();
    }

    protected static @NotNull String resolveIncludes(@NotNull Nexo nexo, @NotNull Location currentPath, @NotNull String source, boolean allowHashInclude) {
        return resolveIncludes(nexo, currentPath, source, allowHashInclude ? INCLUDE_DIRECTIVE : MOJ_IMPORT_DIRECTIVE, new HashSet<>(), new ArrayDeque<>());
    }

    protected static @NotNull String flattenUbos(@NotNull String source) {
        String masked = maskSource(source, true);
        Matcher matcher = STD140_UBO.matcher(masked);
        StringBuilder out = new StringBuilder(source.length());
        Map<String, Set<String>> instanceFields = new LinkedHashMap<>();
        int lastEnd = 0;
        while (matcher.find()) {
            out.append(source, lastEnd, matcher.start());
            lastEnd = matcher.end();

            String body = matcher.group(1);
            String instance = matcher.group(2);
            Set<String> fields = new LinkedHashSet<>();
            Matcher fieldMatcher = UBO_FIELD.matcher(body);
            while (fieldMatcher.find()) {
                String type = fieldMatcher.group(1);
                String nameSpec = fieldMatcher.group(2);
                int bracket = nameSpec.indexOf('[');
                fields.add(bracket >= 0 ? nameSpec.substring(0, bracket).trim() : nameSpec);
                out.append("uniform ").append(type).append(' ').append(nameSpec).append(";\n");
            }
            if (instance != null && !instance.isEmpty()) {
                instanceFields.computeIfAbsent(instance, key -> new LinkedHashSet<>()).addAll(fields);
            }
        }
        out.append(source, lastEnd, source.length());
        String flattened = out.toString();
        for (Map.Entry<String, Set<String>> entry : instanceFields.entrySet()) {
            Set<String> fields = entry.getValue();
            if (fields.isEmpty()) {
                continue;
            }
            StringBuilder alternatives = new StringBuilder();
            for (String field : fields) {
                if (alternatives.length() > 0) {
                    alternatives.append('|');
                }
                alternatives.append(Pattern.quote(field));
            }
            Pattern access = Pattern.compile("\\b" + Pattern.quote(entry.getKey()) + "\\s*\\.\\s*(" + alternatives + ")\\b");
            flattened = replaceCode(flattened, access, matched -> {
                String field = matched.group(1);
                return field != null ? field : matched.group();
            });
        }
        return flattened;
    }

    protected static @NotNull String normalizeLocations(
            @NotNull String source,
            boolean isVertex,
            @NotNull Map<@NotNull Integer, @NotNull String> collected,
            @NotNull Map<@NotNull Integer, @NotNull String> vertexOutputs
    ) {
        String masked = maskSource(source, true);
        boolean preserveFragmentOutputs = !isVertex && countLocatedFragmentOutputs(masked) > 1;
        Matcher matcher = LAYOUT_LOCATION_IO.matcher(masked);
        StringBuilder out = new StringBuilder(source.length());
        Map<String, String> renames = new LinkedHashMap<>();
        Map<Integer, Set<String>> seenVertexOutputs = new LinkedHashMap<>();
        int lastEnd = 0;
        while (matcher.find()) {
            out.append(source, lastEnd, matcher.start());
            lastEnd = matcher.end();

            int location = Integer.parseInt(matcher.group(1));
            String qualifiers = matcher.group(2);
            String direction = matcher.group(3);
            String precision = matcher.group(4);
            String type = matcher.group(5);
            String name = matcher.group(6);
            String array = matcher.group(7);
            if (array == null) {
                array = "";
            }

            if (isVertex && direction.equals("out")) {
                seenVertexOutputs.computeIfAbsent(location, key -> new LinkedHashSet<>()).add(name);
            } else if (!isVertex && direction.equals("in")) {
                collected.put(location, name);
                String targetName = vertexOutputs.get(location);
                if (targetName != null && !targetName.equals(name)) {
                    renames.put(name, targetName);
                }
            }

            boolean preserveLayout = preserveFragmentOutputs && direction.equals("out");
            if (preserveLayout) {
                out.append(source, matcher.start(), matcher.end());
            } else {
                out.append(qualifiers)
                        .append(direction)
                        .append(' ')
                        .append(precision)
                        .append(type)
                        .append(' ')
                        .append(name)
                        .append(array)
                        .append(';');
            }
        }
        out.append(source, lastEnd, source.length());

        if (isVertex) {
            for (Map.Entry<Integer, Set<String>> entry : seenVertexOutputs.entrySet()) {
                if (entry.getValue().size() == 1) {
                    collected.put(entry.getKey(), entry.getValue().iterator().next());
                } else {
                    collected.remove(entry.getKey());
                }
            }
        }

        return replaceCodeTokens(out.toString(), renames);
    }

    protected static @NotNull String rewriteVertexAttributes(@NotNull String vertexSource) {
        Map<String, String> replacements = new LinkedHashMap<>();
        Matcher matcher = VERTEX_INPUT_DECL.matcher(maskSource(vertexSource, true));
        while (matcher.find()) {
            String name = matcher.group(1);
            String mapped = VERTEX_ATTRIBUTES.get(name);
            if (mapped != null) {
                replacements.put(name, mapped);
            }
        }
        return replaceCodeTokens(vertexSource, replacements);
    }

    protected static @NotNull String rewriteUniforms(@NotNull String source) {
        Matcher declMatcher = UNIFORM_DECL.matcher(maskSource(source, true));
        Set<String> declaredUniforms = new HashSet<>();
        StringBuilder out = new StringBuilder(source.length());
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
                mappedName = Shader.TIME;
            } else if (name.equals("ScreenSize") || name.equals("InSize") || name.equals("OutSize")) {
                mappedType = "vec3";
                mappedName = Shader.RESOLUTION;
            } else if (UNIFORM_REWRITES.containsKey(name)) {
                mappedName = UNIFORM_REWRITES.get(name);
            }

            if (declaredUniforms.add(mappedName)) {
                if (mappedType.equals(type) && mappedName.equals(name)) {
                    out.append(source, declMatcher.start(), declMatcher.end());
                } else {
                    out.append(prefix).append(mappedType).append(space).append(mappedName).append(suffix);
                }
            }
        }
        out.append(source, lastEnd, source.length());

        String swizzled = replaceCode(out.toString(), SIZE_SWIZZLE, matcher -> {
            String swizzle = matcher.group(1);
            return swizzle != null ? Shader.RESOLUTION + "." + swizzle : matcher.group();
        });
        Map<String, String> replacements = new LinkedHashMap<>(UNIFORM_REWRITES);
        replacements.put("GameTime", "(" + Shader.TIME + " / 1200.0)");
        replacements.put("ScreenSize", Shader.RESOLUTION + ".xy");
        replacements.put("InSize", Shader.RESOLUTION + ".xy");
        replacements.put("OutSize", Shader.RESOLUTION + ".xy");
        return replaceCodeTokens(swizzled, replacements);
    }

    protected static @NotNull List<@NotNull String> mergeSamplers(
            @NotNull List<@NotNull String> declared,
            @NotNull String vertexSource,
            @NotNull String fragmentSource
    ) {
        Set<String> result = new LinkedHashSet<>(declared);
        collectSamplers(vertexSource, result);
        collectSamplers(fragmentSource, result);
        return List.copyOf(result);
    }

    protected static @NotNull String directoryOf(@NotNull String path) {
        int slash = path.lastIndexOf('/');
        return slash >= 0 ? path.substring(0, slash + 1) : "";
    }

    protected static @NotNull String maskComments(@NotNull String source) {
        return maskSource(source, false);
    }

    protected static @NotNull String maskCode(@NotNull String source) {
        return maskSource(source, true);
    }

    protected static boolean matchesCode(@NotNull Pattern pattern, @NotNull String source) {
        return pattern.matcher(maskComments(source)).find();
    }

    protected static @NotNull String replaceCode(
            @NotNull String source,
            @NotNull Pattern pattern,
            @NotNull Function<@NotNull Matcher, @NotNull String> replacement
    ) {
        String masked = maskSource(source, true);
        Matcher matcher = pattern.matcher(masked);
        StringBuilder out = new StringBuilder(source.length());
        int lastEnd = 0;
        while (matcher.find()) {
            out.append(source, lastEnd, matcher.start());
            out.append(replacement.apply(matcher));
            lastEnd = matcher.end();
        }
        out.append(source, lastEnd, source.length());
        return out.toString();
    }

    protected static @NotNull String replaceCodeTokens(@NotNull String source, @NotNull Map<@NotNull String, @NotNull String> replacements) {
        if (replacements.isEmpty()) {
            return source;
        }
        List<String> keys = new ArrayList<>(replacements.keySet());
        keys.sort((left, right) -> Integer.compare(right.length(), left.length()));
        StringBuilder alternation = new StringBuilder();
        for (String key : keys) {
            if (alternation.length() > 0) {
                alternation.append('|');
            }
            alternation.append(Pattern.quote(key));
        }
        Pattern pattern = Pattern.compile("\\b(?:" + alternation + ")\\b");
        return replaceCode(source, pattern, matcher -> {
            String key = matcher.group();
            String value = replacements.get(key);
            return value != null ? value : key;
        });
    }

    protected static @NotNull String stripSeparateShaderExtension(@NotNull String source) {
        return replaceCode(source, SEPARATE_SHADER_EXTENSION, matcher -> "");
    }

    protected static @NotNull String stripIncludeDirectives(@NotNull String source) {
        String stripped = replaceCode(source, VERSION_DIRECTIVE, matcher -> "");
        return replaceCode(stripped, EXTENSION_DIRECTIVE, matcher -> "");
    }

    protected static boolean isLegacyGlsl(@NotNull String vertexSource, @NotNull String fragmentSource) {
        String masked = maskCode(vertexSource + "\n" + fragmentSource);
        if (LEGACY_SYNTAX_HINT.matcher(masked).find()) {
            return true;
        }
        if (LEGACY_VERSION_HINT.matcher(masked).find()) {
            return true;
        }
        return !VERSION_HINT.matcher(masked).find() && LEGACY_UNIFORM_HINT.matcher(masked).find();
    }

    private static @NotNull String resolveIncludes(
            @NotNull Nexo nexo,
            @NotNull Location currentPath,
            @NotNull String source,
            @NotNull Pattern directivePattern,
            @NotNull Set<@NotNull Location> included,
            @NotNull Deque<@NotNull Location> stack
    ) {
        stack.push(currentPath);
        try {
            String masked = maskComments(source);
            String codeMasked = maskSource(source, true);
            Matcher matcher = directivePattern.matcher(masked);
            StringBuilder out = new StringBuilder(source.length());
            int lastEnd = 0;
            int conditionalDepth = 0;
            int cursor = 0;
            while (matcher.find()) {
                conditionalDepth = updateConditionalDepth(codeMasked, cursor, matcher.start(), conditionalDepth);
                cursor = matcher.end();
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
                if (included.contains(target)) {
                    continue;
                }
                if (conditionalDepth == 0) {
                    included.add(target);
                }

                byte[] includeBytes = nexo.resources().read(target);
                if (includeBytes == null) {
                    throw new IllegalArgumentException("Missing shader include " + target + " referenced by " + currentPath);
                }
                String includeSource = new String(includeBytes, StandardCharsets.UTF_8);
                includeSource = stripIncludeDirectives(includeSource);
                includeSource = resolveIncludes(nexo, target, includeSource, directivePattern, included, stack);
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

    private static @NotNull Location resolveQuotedInclude(@NotNull Nexo nexo, @NotNull Location currentPath, @NotNull String ref) {
        String trimmed = ref.trim();
        if (trimmed.contains(":")) {
            Location parsed = Location.parse(trimmed);
            if (!parsed.path().startsWith("shaders/")) {
                return parsed.withPathPrefix("shaders/include/");
            }
            return parsed;
        }

        Location minecraftInclude = Location.of("minecraft", "shaders/include/" + trimmed);
        if (nexo.resources().read(minecraftInclude) != null) {
            return minecraftInclude;
        }

        Location nsInclude = Location.of(currentPath.namespace(), "shaders/include/" + trimmed);
        if (!nsInclude.equals(minecraftInclude) && nexo.resources().read(nsInclude) != null) {
            return nsInclude;
        }

        String dir = directoryOf(currentPath.path());
        Location relative = Location.of(currentPath.namespace(), normalizePath(dir + trimmed));
        if (nexo.resources().read(relative) != null) {
            return relative;
        }

        return minecraftInclude;
    }

    private static @NotNull String normalizePath(@NotNull String path) {
        String normalized = path.replace('\\', '/');
        Deque<String> segments = new ArrayDeque<>();
        int start = 0;
        while (start <= normalized.length()) {
            int slash = normalized.indexOf('/', start);
            String segment = slash < 0 ? normalized.substring(start) : normalized.substring(start, slash);
            if (!segment.isEmpty() && !segment.equals(".")) {
                if (segment.equals("..")) {
                    if (!segments.isEmpty()) {
                        segments.removeLast();
                    }
                } else {
                    segments.addLast(segment);
                }
            }
            if (slash < 0) {
                break;
            }
            start = slash + 1;
        }
        return String.join("/", segments);
    }

    private static int updateConditionalDepth(@NotNull String source, int start, int end, int depth) {
        Matcher matcher = CONDITIONAL_DIRECTIVE.matcher(source).region(start, end);
        int updated = depth;
        while (matcher.find()) {
            if (matcher.group(1).equals("endif")) {
                updated = Math.max(0, updated - 1);
            } else {
                updated++;
            }
        }
        return updated;
    }

    private static @NotNull Location resolveStageLocation(@NotNull Nexo nexo, @NotNull Location jsonPath, @NotNull String ref, @NotNull String extension) {
        List<Location> candidates = stageCandidates(jsonPath, ref, extension);
        for (Location candidate : candidates) {
            if (nexo.resources().read(candidate) != null) {
                return candidate;
            }
        }
        return candidates.getFirst();
    }

    private static @NotNull List<@NotNull Location> stageCandidates(@NotNull Location jsonPath, @NotNull String ref, @NotNull String extension) {
        String trimmed = ref.trim().replace('\\', '/');
        Set<Location> candidates = new LinkedHashSet<>();
        if (trimmed.contains(":")) {
            Location parsed = Location.parse(trimmed);
            String path = parsed.path();
            if (path.startsWith("shaders/")) {
                candidates.add(withStageExtension(parsed, extension));
            } else {
                candidates.add(withStageExtension(Location.of(parsed.namespace(), "shaders/" + path), extension));
                candidates.add(withStageExtension(Location.of(parsed.namespace(), "shaders/core/" + path), extension));
                candidates.add(withStageExtension(Location.of(parsed.namespace(), "shaders/program/" + path), extension));
            }
        } else if (trimmed.startsWith("shaders/")) {
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), trimmed), extension));
        } else if (trimmed.contains("/")) {
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), "shaders/" + trimmed), extension));
            String dir = directoryOf(jsonPath.path());
            if (!dir.isEmpty() && !dir.equals("shaders/")) {
                candidates.add(withStageExtension(Location.of(jsonPath.namespace(), dir + trimmed), extension));
            }
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), "shaders/core/" + trimmed), extension));
        } else {
            String dir = directoryOf(jsonPath.path());
            if (!dir.isEmpty()) {
                candidates.add(withStageExtension(Location.of(jsonPath.namespace(), dir + trimmed), extension));
            }
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), "shaders/" + trimmed), extension));
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), "shaders/core/" + trimmed), extension));
            candidates.add(withStageExtension(Location.of(jsonPath.namespace(), "shaders/program/" + trimmed), extension));
        }
        return List.copyOf(candidates);
    }

    private static @NotNull Location withStageExtension(@NotNull Location location, @NotNull String extension) {
        String path = location.path();
        if (!path.toLowerCase(Locale.ROOT).endsWith(extension.toLowerCase(Locale.ROOT))) {
            path = path + extension;
        }
        return Location.of(location.namespace(), path);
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
            } else if (element.isJsonPrimitive()) {
                String name = element.getAsString();
                samplers.add(UNIFORM_REWRITES.getOrDefault(name, name));
            }
        }
        return samplers;
    }

    private static @NotNull Map<@NotNull String, Shader.@NotNull UniformDefault> parseDefaults(@NotNull JsonObject root) {
        if (!root.has("uniforms") || !root.get("uniforms").isJsonArray()) {
            return Map.of();
        }
        Map<String, Shader.UniformDefault> defaults = new LinkedHashMap<>();
        for (JsonElement element : root.getAsJsonArray("uniforms")) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            if (!entry.has("name") || !entry.has("type") || !entry.has("values") || !entry.get("values").isJsonArray()) {
                continue;
            }
            String rawName = entry.get("name").getAsString();
            if (rawName.equals("GameTime") || rawName.equals("ScreenSize") || rawName.equals("InSize") || rawName.equals("OutSize")) {
                continue;
            }
            String mappedName = UNIFORM_REWRITES.getOrDefault(rawName, rawName);
            String type = entry.get("type").getAsString();
            if (isSamplerType(type)) {
                continue;
            }
            JsonArray values = entry.getAsJsonArray("values");
            if (values.isEmpty()) {
                continue;
            }
            if (type.equals("int") || type.equals("bool") || type.startsWith("ivec")) {
                int[] ints = new int[values.size()];
                for (int i = 0; i < values.size(); i++) {
                    ints[i] = values.get(i).getAsInt();
                }
                defaults.put(mappedName, new Shader.Ints(ints));
            } else {
                float[] floats = new float[values.size()];
                for (int i = 0; i < values.size(); i++) {
                    floats[i] = values.get(i).getAsFloat();
                }
                defaults.put(mappedName, new Shader.Floats(floats));
            }
        }
        return defaults;
    }

    private static void collectSamplers(@NotNull String source, @NotNull Set<@NotNull String> result) {
        Matcher matcher = UNIFORM_DECL.matcher(maskSource(source, true));
        while (matcher.find()) {
            if (isSamplerType(matcher.group(2))) {
                result.add(matcher.group(4));
            }
        }
    }

    private static boolean isSamplerType(@NotNull String type) {
        return type.startsWith("sampler") || type.startsWith("isampler") || type.startsWith("usampler");
    }

    private static @NotNull Map<@NotNull String, @NotNull String> createUniformRewrites() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("ModelViewMat", Shader.MODEL_VIEW);
        map.put("ProjMat", Shader.PROJECTION);
        map.put("TextureMat", Shader.TEXTURE_MATRIX);
        map.put("ColorModulator", Shader.COLOR_MODULATOR);
        map.put("ColorModulate", Shader.COLOR_MODULATOR);
        map.put("ChunkOffset", Shader.MODEL_OFFSET);
        map.put("ModelOffset", Shader.MODEL_OFFSET);
        map.put("Time", Shader.TIME);
        map.put("FogColor", Shader.FOG_COLOR);
        map.put("FogStart", Shader.FOG_START);
        map.put("FogEnvironmentalStart", Shader.FOG_START);
        map.put("FogRenderDistanceStart", Shader.FOG_START);
        map.put("FogEnd", Shader.FOG_END);
        map.put("FogEnvironmentalEnd", Shader.FOG_END);
        map.put("FogRenderDistanceEnd", Shader.FOG_END);
        map.put("FogSkyEnd", Shader.FOG_END);
        map.put("FogCloudsEnd", Shader.FOG_END);
        map.put("FogShape", Shader.FOG_SHAPE);
        map.put("Light0_Direction", Shader.LIGHT_0_DIRECTION);
        map.put("Light1_Direction", Shader.LIGHT_1_DIRECTION);
        map.put("LineWidth", Shader.LINE_WIDTH);
        map.put("GlintAlpha", Shader.EFFECT_ALPHA);
        map.put("CameraBlockPos", Shader.CAMERA_BLOCK_POS);
        map.put("CameraOffset", Shader.CAMERA_OFFSET);
        map.put("DiffuseSampler", Shader.CHANNEL_0);
        map.put("InSampler", Shader.CHANNEL_0);
        map.put("Sampler0", Shader.CHANNEL_0);
        map.put("Sampler1", Shader.CHANNEL_1);
        map.put("Sampler2", Shader.CHANNEL_2);
        map.put("Sampler3", Shader.CHANNEL_3);
        map.put("OutlineSampler", Shader.CHANNEL_1);
        map.put("OverlaySampler", Shader.CHANNEL_2);
        map.put("PrevSampler", Shader.CHANNEL_1);
        map.put("BlurSampler", Shader.CHANNEL_1);
        map.put("DitherSampler", Shader.CHANNEL_1);
        map.put("BaseSampler", Shader.CHANNEL_2);
        map.put("InDepthSampler", Shader.CHANNEL_1);
        return Map.copyOf(map);
    }

    private static @NotNull String maskSource(@NotNull String source, boolean maskStrings) {
        StringBuilder masked = new StringBuilder(source.length());
        int length = source.length();
        boolean lineComment = false;
        boolean blockComment = false;
        boolean string = false;
        for (int i = 0; i < length; i++) {
            char current = source.charAt(i);
            char next = i + 1 < length ? source.charAt(i + 1) : '\0';
            if (lineComment) {
                if (current == '\n' || current == '\r') {
                    lineComment = false;
                    masked.append(current);
                } else {
                    masked.append(' ');
                }
            } else if (blockComment) {
                if (current == '*' && next == '/') {
                    masked.append("  ");
                    i++;
                    blockComment = false;
                } else if (current == '\n' || current == '\r') {
                    masked.append(current);
                } else {
                    masked.append(' ');
                }
            } else if (string) {
                if (maskStrings) {
                    masked.append(current == '\n' || current == '\r' ? current : ' ');
                } else {
                    masked.append(current);
                }
                if (current == '\\' && i + 1 < length) {
                    char escaped = source.charAt(i + 1);
                    if (maskStrings) {
                        masked.append(escaped == '\n' || escaped == '\r' ? escaped : ' ');
                    } else {
                        masked.append(escaped);
                    }
                    i++;
                } else if (current == '"') {
                    string = false;
                }
            } else if (current == '/' && next == '/') {
                masked.append("  ");
                i++;
                lineComment = true;
            } else if (current == '/' && next == '*') {
                masked.append("  ");
                i++;
                blockComment = true;
            } else if (current == '"') {
                masked.append(maskStrings ? ' ' : current);
                string = true;
            } else {
                masked.append(current);
            }
        }
        return masked.toString();
    }

    private static int findPrologueEnd(@NotNull String masked, int start) {
        int insert = start;
        int index = start;
        int length = masked.length();
        while (index < length) {
            int contentEnd = index;
            while (contentEnd < length && masked.charAt(contentEnd) != '\n' && masked.charAt(contentEnd) != '\r') {
                contentEnd++;
            }
            int lineEnd = contentEnd;
            if (lineEnd < length) {
                if (masked.charAt(lineEnd) == '\r' && lineEnd + 1 < length && masked.charAt(lineEnd + 1) == '\n') {
                    lineEnd += 2;
                } else {
                    lineEnd++;
                }
            }
            String line = masked.substring(index, contentEnd).strip();
            if (line.isEmpty()) {
                index = lineEnd;
                continue;
            }
            if (!isPrologueDirective(line)) {
                break;
            }
            insert = lineEnd;
            index = lineEnd;
        }
        return insert;
    }

    private static boolean isPrologueDirective(@NotNull String line) {
        if (line.isEmpty() || line.charAt(0) != '#') {
            return false;
        }
        int index = 1;
        while (index < line.length() && Character.isWhitespace(line.charAt(index))) {
            index++;
        }
        int start = index;
        while (index < line.length() && (Character.isLetterOrDigit(line.charAt(index)) || line.charAt(index) == '_')) {
            index++;
        }
        String directive = line.substring(start, index);
        return directive.equals("extension") || directive.equals("pragma");
    }

    private static int countLocatedFragmentOutputs(@NotNull String masked) {
        Matcher matcher = LAYOUT_LOCATION_IO.matcher(masked);
        int count = 0;
        while (matcher.find()) {
            if (matcher.group(3).equals("out")) {
                count++;
            }
        }
        return count;
    }

    private static @Nullable Location resolveStrippedVertexSibling(@NotNull Nexo nexo, @NotNull Location fragmentPath) {
        String path = fragmentPath.path();
        String filename = path.substring(path.lastIndexOf('/') + 1);
        String extension = ".fsh";
        if (!filename.toLowerCase(Locale.ROOT).endsWith(extension)) {
            return null;
        }
        String dir = directoryOf(path);
        String stem = filename.substring(0, filename.length() - extension.length());
        while (true) {
            int underscore = stem.lastIndexOf('_');
            if (underscore <= 0) {
                return null;
            }
            stem = stem.substring(0, underscore);
            Location candidate = Location.of(fragmentPath.namespace(), dir + stem + ".vsh");
            if (nexo.resources().read(candidate) != null) {
                return candidate;
            }
        }
    }

    private static @Nullable Location resolveVertexFallback(@NotNull Nexo nexo, @NotNull String namespace, @NotNull List<@NotNull String> fallbackPaths) {
        for (String fallback : fallbackPaths) {
            Location namespaced = Location.of(namespace, fallback);
            if (nexo.resources().read(namespaced) != null) {
                return namespaced;
            }
            if (!namespace.equals("minecraft")) {
                Location vanilla = Location.of("minecraft", fallback);
                if (nexo.resources().read(vanilla) != null) {
                    return vanilla;
                }
            }
        }
        return null;
    }

    protected record JsonShaderDescriptor(
            @NotNull JsonObject root,
            @NotNull Location vertexPath,
            @NotNull String vertexRaw,
            @NotNull Location fragmentPath,
            @NotNull String fragmentRaw,
            @NotNull List<@NotNull String> defines,
            @NotNull List<@NotNull String> samplers,
            @NotNull Map<@NotNull String, Shader.@NotNull UniformDefault> defaults
    ) {}

    protected record StagePair(@NotNull Location vertexPath, @NotNull String vertexRaw, @NotNull Location fragmentPath, @NotNull String fragmentRaw) {}

}
