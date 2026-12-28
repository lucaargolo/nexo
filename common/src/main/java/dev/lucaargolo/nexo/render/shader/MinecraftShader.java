package dev.lucaargolo.nexo.render.shader;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.lucaargolo.nexo.api.NexoException;
import dev.lucaargolo.nexo.api.render.shader.ShaderBuiltins;
import dev.lucaargolo.nexo.api.render.shader.ShaderSource;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.mixin.render.RenderSystemAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix2f;
import org.joml.Matrix2fc;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SideExclusive(Side.CLIENT)
public final class MinecraftShader implements MinecraftShaderProgram {

    private static final AtomicLong NEXT_ID = new AtomicLong();
    private static final Pattern BLOCK_COMMENT = Pattern.compile("/\\*.*?\\*/", Pattern.DOTALL);
    private static final Pattern LINE_COMMENT = Pattern.compile("//.*?$", Pattern.MULTILINE);

    private static final Pattern VERSION = Pattern.compile(
            "(?s)^(?:\\s|//[^\\r\\n]*(?:\\R|$)|/\\*.*?\\*/)*#version\\b"
    );

    private static final Pattern UNIFORM = Pattern.compile(
            "(?m)(?:layout\\s*\\([^)]*\\)\\s*)?uniform\\s+(?:(?:lowp|mediump|highp)\\s+)?" +
                    "([A-Za-z_]\\w*)\\s+([A-Za-z_]\\w*)\\s*(\\[[^]]*])?\\s*;"
    );

    private static final Map<String, String> ATTRIBUTE_NAMES = Map.of(
            ShaderBuiltins.POSITION, "Position",
            ShaderBuiltins.COLOR, "Color",
            ShaderBuiltins.TEX_COORD_0, "UV0",
            ShaderBuiltins.TEX_COORD_1, "UV1",
            ShaderBuiltins.TEX_COORD_2, "UV2",
            ShaderBuiltins.NORMAL, "Normal"
    );

    private final @NotNull String name = "nexo/runtime_" + NEXT_ID.incrementAndGet();
    private final byte @NotNull [] vertexSource;
    private final byte @NotNull [] fragmentSource;
    private final @NotNull Map<String, String> uniformTypes;
    private final @NotNull Map<String, ShaderSource.UniformDefault> defaults;
    private final boolean usesOverlayOrLightmap;
    private final @NotNull MinecraftShaderHandler handler;
    private final @NotNull ConcurrentHashMap<VertexFormat, ShaderInstance> variants = new ConcurrentHashMap<>();
    private final @NotNull ConcurrentHashMap<String, UniformValue> values = new ConcurrentHashMap<>();
    private boolean closed;

    public MinecraftShader(@NotNull ShaderSource source, @NotNull MinecraftShaderHandler handler) {
        Objects.requireNonNull(source, "source");
        this.handler = handler;
        this.uniformTypes = discoverUniforms(source);
        this.defaults = source.defaults();
        this.usesOverlayOrLightmap = source.vertexSource().contains(ShaderBuiltins.TEX_COORD_1)
                || source.vertexSource().contains(ShaderBuiltins.TEX_COORD_2);
        requireBuiltinType(ShaderBuiltins.MODEL_VIEW, "mat4");
        requireBuiltinType(ShaderBuiltins.PROJECTION, "mat4");
        requireBuiltinType(ShaderBuiltins.TEXTURE_MATRIX, "mat4");
        requireBuiltinType(ShaderBuiltins.COLOR_MODULATOR, "vec4");
        requireBuiltinType(ShaderBuiltins.MODEL_OFFSET, "vec3");
        requireBuiltinType(ShaderBuiltins.RESOLUTION, "vec3");
        requireBuiltinType(ShaderBuiltins.TIME, "float");
        requireBuiltinType(ShaderBuiltins.TIME_DELTA, "float");
        requireBuiltinType(ShaderBuiltins.FRAME, "int");
        requireBuiltinType(ShaderBuiltins.FOG_COLOR, "vec4");
        requireBuiltinType(ShaderBuiltins.FOG_START, "float");
        requireBuiltinType(ShaderBuiltins.FOG_END, "float");
        requireBuiltinType(ShaderBuiltins.FOG_SHAPE, "int");
        requireBuiltinType(ShaderBuiltins.LIGHT_0_DIRECTION, "vec3");
        requireBuiltinType(ShaderBuiltins.LIGHT_1_DIRECTION, "vec3");
        requireBuiltinType(ShaderBuiltins.LINE_WIDTH, "float");
        requireBuiltinType(ShaderBuiltins.EFFECT_ALPHA, "float");
        requireBuiltinType(ShaderBuiltins.CAMERA_BLOCK_POS, "ivec3");
        requireBuiltinType(ShaderBuiltins.CAMERA_OFFSET, "vec3");
        this.vertexSource = minecraftSource(mapVertexAttributes(source.vertexSource()));
        this.fragmentSource = minecraftSource(source.fragmentSource());
    }

    @Override
    public boolean closed() {
        return closed;
    }

    @Override
    public @NotNull VertexFormat vertexFormat(@NotNull VertexLayout layout) {
        if (usesOverlayOrLightmap) {
            return DefaultVertexFormat.NEW_ENTITY;
        }
        return switch (layout) {
            case POSITION, POSITION_COLOR -> DefaultVertexFormat.POSITION_COLOR;
            case POSITION_TEX, POSITION_COLOR_TEX -> DefaultVertexFormat.POSITION_TEX_COLOR;
            case POSITION_TEX_NORMAL, POSITION_COLOR_TEX_NORMAL -> DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL;
        };
    }

    @Override
    public void uniform(@NotNull String name, boolean value) {
        integers(name, "bool", value ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y) {
        integers(name, "bvec2", x ? 1 : 0, y ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y, boolean z) {
        integers(name, "bvec3", x ? 1 : 0, y ? 1 : 0, z ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y, boolean z, boolean w) {
        integers(name, "bvec4", x ? 1 : 0, y ? 1 : 0, z ? 1 : 0, w ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, int value) {
        integers(name, "int", value);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y) {
        integers(name, "ivec2", x, y);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y, int z) {
        integers(name, "ivec3", x, y, z);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y, int z, int w) {
        integers(name, "ivec4", x, y, z, w);
    }

    @Override
    public void uniform(@NotNull String name, float value) {
        floats(name, "float", value);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y) {
        floats(name, "vec2", x, y);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y, float z) {
        floats(name, "vec3", x, y, z);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y, float z, float w) {
        floats(name, "vec4", x, y, z, w);
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix2fc value) {
        Matrix2f copy = new Matrix2f(value);
        put(name, "mat2", (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform != null) {
                uniform.setMat2x2(copy.m00(), copy.m01(), copy.m10(), copy.m11());
            }
        });
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix3fc value) {
        Matrix3f copy = new Matrix3f(value);
        put(name, "mat3", (shader, uniformName) -> set(shader, uniformName, copy));
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix4fc value) {
        Matrix4f copy = new Matrix4f(value);
        put(name, "mat4", (shader, uniformName) -> set(shader, uniformName, copy));
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Location texture) {
        put(name, "sampler2D", (shader, uniformName) -> {
            if (texture.equals(SCENE_TEXTURE)) {
                shader.setSampler(uniformName, handler.sceneTexture());
                return;
            }
            ResourceLocation resource = ResourceLocation.fromNamespaceAndPath(texture.namespace(), texture.path());
            AbstractTexture minecraftTexture = Minecraft.getInstance().getTextureManager().getTexture(resource);
            shader.setSampler(uniformName, minecraftTexture);
        });
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        variants.values().forEach(ShaderInstance::close);
        variants.clear();
        values.clear();
    }

    @Override
    public @NotNull Map<String, UniformValue> uniforms() {
        requireOpen();
        return Map.copyOf(values);
    }

    @Override
    public @NotNull ShaderInstance instance(@NotNull VertexFormat format) {
        requireOpen();
        return variants.computeIfAbsent(format, this::compile);
    }

    @Override
    public void apply(@NotNull ShaderInstance instance, @NotNull Map<String, UniformValue> uniforms) {
        set(instance, ShaderBuiltins.MODEL_VIEW, RenderSystem.getModelViewMatrix());
        set(instance, ShaderBuiltins.PROJECTION, RenderSystem.getProjectionMatrix());
        set(instance, ShaderBuiltins.TEXTURE_MATRIX, RenderSystem.getTextureMatrix());
        set(instance, ShaderBuiltins.COLOR_MODULATOR, RenderSystem.getShaderColor());
        set(instance, ShaderBuiltins.MODEL_OFFSET, 0.0F, 0.0F, 0.0F);

        Uniform resolution = instance.getUniform(ShaderBuiltins.RESOLUTION);
        if (resolution != null) {
            var target = Minecraft.getInstance().getMainRenderTarget();
            resolution.set((float) target.viewWidth, (float) target.viewHeight, 1.0F);
        }
        set(instance, ShaderBuiltins.TIME, handler.time());
        set(instance, ShaderBuiltins.TIME_DELTA, handler.timeDelta());
        set(instance, ShaderBuiltins.FRAME, handler.frame());

        set(instance, ShaderBuiltins.FOG_COLOR, RenderSystem.getShaderFogColor());
        set(instance, ShaderBuiltins.FOG_START, RenderSystem.getShaderFogStart());
        set(instance, ShaderBuiltins.FOG_END, RenderSystem.getShaderFogEnd());
        set(instance, ShaderBuiltins.FOG_SHAPE, RenderSystem.getShaderFogShape().getIndex());

        Vector3f[] lights = RenderSystemAccessor.nexo$getShaderLightDirections();
        if (lights.length >= 2) {
            if (lights[0] != null) {
                set(instance, ShaderBuiltins.LIGHT_0_DIRECTION, lights[0]);
            }
            if (lights[1] != null) {
                set(instance, ShaderBuiltins.LIGHT_1_DIRECTION, lights[1]);
            }
        }
        set(instance, ShaderBuiltins.LINE_WIDTH, RenderSystem.getShaderLineWidth());
        set(instance, ShaderBuiltins.EFFECT_ALPHA, RenderSystem.getShaderGlintAlpha());

        Uniform cameraBlock = instance.getUniform(ShaderBuiltins.CAMERA_BLOCK_POS);
        Uniform cameraOffset = instance.getUniform(ShaderBuiltins.CAMERA_OFFSET);
        if (cameraBlock != null || cameraOffset != null) {
            Vec3 pos = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
            int bx = (int) Math.floor(pos.x);
            int by = (int) Math.floor(pos.y);
            int bz = (int) Math.floor(pos.z);
            if (cameraBlock != null) {
                cameraBlock.set(bx, by, bz);
            }
            if (cameraOffset != null) {
                cameraOffset.set((float) (pos.x - bx), (float) (pos.y - by), (float) (pos.z - bz));
            }
        }

        uniforms.forEach((uniformName, value) -> value.apply(instance, uniformName));
    }

    private @NotNull ShaderInstance compile(@NotNull VertexFormat format) {
        String variant = name + "_" + Integer.toUnsignedString(format.hashCode(), 36);
        String vertex = variant + "_vertex";
        String fragment = variant + "_fragment";
        Map<ResourceLocation, byte[]> resources = Map.of(
                shaderResource(variant, ".json"), metadata(vertex, fragment),
                shaderResource(vertex, ".vsh"), vertexSource,
                shaderResource(fragment, ".fsh"), fragmentSource
        );
        ResourceProvider fallback = Minecraft.getInstance().getResourceManager();
        ResourceProvider provider = location -> {
            byte[] data = resources.get(location);
            if (data == null) {
                return fallback.getResource(location);
            }
            Resource coreShader = fallback.getResource(ResourceLocation.withDefaultNamespace("shaders/core/position.json"))
                    .orElseThrow(() -> new IllegalStateException("Minecraft core shaders are unavailable"));
            return Optional.of(new Resource(coreShader.source(), () -> new ByteArrayInputStream(data)));
        };
        try {
            return new ShaderInstance(provider, variant, format);
        } catch (IOException | RuntimeException exception) {
            throw new NexoException("Failed to compile shader " + name, exception);
        }
    }

    private byte @NotNull [] metadata(@NotNull String vertex, @NotNull String fragment) {
        JsonObject root = new JsonObject();
        root.addProperty("vertex", vertex);
        root.addProperty("fragment", fragment);
        JsonArray samplers = new JsonArray();
        JsonArray uniforms = new JsonArray();
        uniformTypes.forEach((uniformName, type) -> {
            JsonObject entry = new JsonObject();
            entry.addProperty("name", uniformName);
            if (type.equals("sampler2D")) {
                samplers.add(entry);
                return;
            }
            int count = componentCount(type);
            entry.addProperty("type", minecraftType(type));
            entry.addProperty("count", count);
            JsonArray defaultArray = new JsonArray();
            ShaderSource.UniformDefault configured = defaults.get(uniformName);
            if (configured instanceof ShaderSource.Ints ints) {
                for (int value : ints.values()) {
                    defaultArray.add(value);
                }
            } else if (configured instanceof ShaderSource.Floats floats) {
                for (float value : floats.values()) {
                    defaultArray.add(value);
                }
            } else {
                for (int i = 0; i < count; i++) {
                    defaultArray.add(0.0F);
                }
            }
            entry.add("values", defaultArray);
            uniforms.add(entry);
        });
        root.add("samplers", samplers);
        root.add("uniforms", uniforms);
        return root.toString().getBytes(StandardCharsets.UTF_8);
    }

    private void integers(@NotNull String name, @NotNull String type, int @NotNull ... data) {
        put(name, type, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform == null) {
                return;
            }
            switch (data.length) {
                case 1 -> uniform.set(data[0]);
                case 2 -> uniform.set(data[0], data[1]);
                case 3 -> uniform.set(data[0], data[1], data[2]);
                case 4 -> uniform.set(data[0], data[1], data[2], data[3]);
                default -> throw new IllegalStateException("Invalid integer uniform size");
            }
        });
    }

    private void floats(@NotNull String name, @NotNull String type, float @NotNull ... data) {
        put(name, type, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform == null) {
                return;
            }
            switch (data.length) {
                case 1 -> uniform.set(data[0]);
                case 2 -> uniform.set(data[0], data[1]);
                case 3 -> uniform.set(data[0], data[1], data[2]);
                case 4 -> uniform.set(data[0], data[1], data[2], data[3]);
                default -> throw new IllegalStateException("Invalid float uniform size");
            }
        });
    }

    private void put(@NotNull String uniformName, @NotNull String suppliedType, @NotNull UniformValue value) {
        requireOpen();
        String declaredType = uniformTypes.get(uniformName);
        if (declaredType == null) {
            throw new IllegalArgumentException("Shader has no uniform named " + uniformName);
        }
        if (!declaredType.equals(suppliedType)) {
            throw new IllegalArgumentException(
                    "Uniform " + uniformName + " is " + declaredType + ", not " + suppliedType
            );
        }
        values.put(uniformName, value);
    }

    private void requireBuiltinType(@NotNull String name, @NotNull String expectedType) {
        String declaredType = uniformTypes.get(name);
        if (declaredType != null && !declaredType.equals(expectedType)) {
            throw new IllegalArgumentException("Builtin uniform " + name + " must be declared as " + expectedType);
        }
    }

    private void requireOpen() {
        if (closed) {
            throw new IllegalStateException("Shader is closed");
        }
    }

    private static @NotNull Map<String, String> discoverUniforms(@NotNull ShaderSource source) {
        Map<String, String> result = new LinkedHashMap<>();
        discoverUniforms(source.vertexSource(), result);
        discoverUniforms(source.fragmentSource(), result);
        return Map.copyOf(result);
    }

    private static void discoverUniforms(@NotNull String source, @NotNull Map<String, String> result) {
        String uncommented = LINE_COMMENT.matcher(BLOCK_COMMENT.matcher(source).replaceAll("")).replaceAll("");
        Matcher matcher = UNIFORM.matcher(uncommented);
        while (matcher.find()) {
            String type = matcher.group(1);
            String name = matcher.group(2);
            if (matcher.group(3) != null) {
                throw new IllegalArgumentException("Uniform arrays are not supported yet: " + name);
            }
            String previous = result.putIfAbsent(name, type);
            if (previous != null && !previous.equals(type)) {
                throw new IllegalArgumentException("Uniform " + name + " has conflicting shader-stage types");
            }
        }
    }

    private static @NotNull String minecraftType(@NotNull String type) {
        return switch (type) {
            case "bool", "bvec2", "bvec3", "bvec4", "int", "ivec2", "ivec3", "ivec4" -> "int";
            case "float", "vec2", "vec3", "vec4" -> "float";
            case "mat2" -> "matrix2x2";
            case "mat3" -> "matrix3x3";
            case "mat4" -> "matrix4x4";
            case "sampler2D" -> "sampler";
            default -> throw new IllegalArgumentException("Unsupported GLSL uniform type: " + type);
        };
    }

    private static int componentCount(@NotNull String type) {
        return switch (type) {
            case "bool", "int", "float" -> 1;
            case "bvec2", "ivec2", "vec2" -> 2;
            case "bvec3", "ivec3", "vec3" -> 3;
            case "bvec4", "ivec4", "vec4", "mat2" -> 4;
            case "mat3" -> 9;
            case "mat4" -> 16;
            default -> throw new IllegalArgumentException("Unsupported non-sampler GLSL uniform type: " + type);
        };
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, float value) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, float x, float y, float z) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(x, y, z);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, float @NotNull [] values) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(values);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, @NotNull Vector3f value) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, int value) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, @NotNull Matrix3f value) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static void set(@NotNull ShaderInstance shader, @NotNull String name, @NotNull Matrix4f value) {
        Uniform uniform = shader.getUniform(name);
        if (uniform != null) {
            uniform.set(value);
        }
    }

    private static @NotNull ResourceLocation shaderResource(@NotNull String name, @NotNull String extension) {
        return ResourceLocation.withDefaultNamespace("shaders/core/" + name + extension);
    }

    private static byte @NotNull [] minecraftSource(@NotNull String source) {
        String resolved = VERSION.matcher(source).find() ? source : "#version 150\n\n" + source;
        return resolved.getBytes(StandardCharsets.UTF_8);
    }

    private static @NotNull String mapVertexAttributes(@NotNull String source) {
        String mapped = source;
        for (Map.Entry<String, String> attribute : ATTRIBUTE_NAMES.entrySet()) {
            mapped = mapped.replaceAll("\\b" + Pattern.quote(attribute.getKey()) + "\\b", attribute.getValue());
        }
        return mapped;
    }

}
