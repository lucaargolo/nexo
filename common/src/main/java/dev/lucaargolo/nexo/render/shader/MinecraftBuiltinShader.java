package dev.lucaargolo.nexo.render.shader;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.shader.Shader;
import dev.lucaargolo.nexo.api.render.shader.ShaderBuiltins;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix2fc;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public final class MinecraftBuiltinShader implements MinecraftShaderProgram {

    private final @NotNull Supplier<@Nullable ShaderInstance> supplier;
    private final @NotNull MinecraftShaderHandler handler;
    private final @NotNull ConcurrentHashMap<String, UniformValue> values = new ConcurrentHashMap<>();

    public MinecraftBuiltinShader(
            @NotNull Supplier<@Nullable ShaderInstance> supplier,
            @NotNull MinecraftShaderHandler handler
    ) {
        this.supplier = Objects.requireNonNull(supplier, "supplier");
        this.handler = Objects.requireNonNull(handler, "handler");
    }

    @Override
    public boolean closed() {
        return false;
    }

    @Override
    public void close() {

    }

    @Override
    public @NotNull VertexFormat vertexFormat(@NotNull VertexLayout layout) {
        ShaderInstance instance = this.supplier.get();
        return instance != null ? instance.getVertexFormat() : DefaultVertexFormat.POSITION;
    }

    @Override
    public @NotNull ShaderInstance instance(@NotNull VertexFormat format) {
        ShaderInstance instance = this.supplier.get();
        if (instance == null) {
            throw new IllegalStateException("Built-in Minecraft shader is not loaded yet");
        }
        return instance;
    }

    @Override
    public @NotNull Map<String, UniformValue> uniforms() {
        return new LinkedHashMap<>(this.values);
    }

    @Override
    public void apply(@NotNull ShaderInstance instance, @NotNull Map<String, UniformValue> uniforms) {
        uniforms.forEach((name, value) -> value.apply(instance, name));
    }

    @Override
    public void uniform(@NotNull String name, boolean value) {
        this.integers(name, value ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y) {
        this.integers(name, x ? 1 : 0, y ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y, boolean z) {
        this.integers(name, x ? 1 : 0, y ? 1 : 0, z ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, boolean x, boolean y, boolean z, boolean w) {
        this.integers(name, x ? 1 : 0, y ? 1 : 0, z ? 1 : 0, w ? 1 : 0);
    }

    @Override
    public void uniform(@NotNull String name, int value) {
        this.integers(name, value);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y) {
        this.integers(name, x, y);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y, int z) {
        this.integers(name, x, y, z);
    }

    @Override
    public void uniform(@NotNull String name, int x, int y, int z, int w) {
        this.integers(name, x, y, z, w);
    }

    @Override
    public void uniform(@NotNull String name, float value) {
        this.floats(name, value);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y) {
        this.floats(name, x, y);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y, float z) {
        this.floats(name, x, y, z);
    }

    @Override
    public void uniform(@NotNull String name, float x, float y, float z, float w) {
        this.floats(name, x, y, z, w);
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix2fc value) {
        float[] values = new float[4];
        value.get(values);
        this.values.put(name, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform != null) {
                uniform.set(values);
            }
        });
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix3fc value) {
        Matrix3f copy = new Matrix3f(value);
        this.values.put(name, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform != null) {
                uniform.set(copy);
            }
        });
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Matrix4fc value) {
        Matrix4f copy = new Matrix4f(value);
        this.values.put(name, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform != null) {
                uniform.set(copy);
            }
        });
    }

    @Override
    public void uniform(@NotNull String name, @NotNull Location texture) {
        Objects.requireNonNull(texture, "texture");
        String samplerName = mapSamplerName(name);
        int samplerUnit = samplerUnit(samplerName);
        this.values.put(samplerName, (shader, uniformName) -> {
            if (Shader.SCENE_TEXTURE.equals(texture)) {
                int textureId = this.handler.sceneTexture().getColorTextureId();
                if (samplerUnit >= 0) {
                    RenderSystem.setShaderTexture(samplerUnit, textureId);
                }
                shader.setSampler(uniformName, textureId);
            } else {
                ResourceLocation rl = NexoMinecraft.rl(texture);
                AbstractTexture loaded = Minecraft.getInstance().getTextureManager().getTexture(rl);
                if (samplerUnit >= 0) {
                    RenderSystem.setShaderTexture(samplerUnit, rl);
                }
                shader.setSampler(uniformName, loaded.getId());
            }
        });
    }

    private void integers(@NotNull String name, int... ints) {
        int[] copy = ints.clone();
        this.values.put(name, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform == null) {
                return;
            }
            switch (copy.length) {
                case 1 -> uniform.set(copy[0]);
                case 2 -> uniform.set(copy[0], copy[1]);
                case 3 -> uniform.set(copy[0], copy[1], copy[2]);
                case 4 -> uniform.set(copy[0], copy[1], copy[2], copy[3]);
                default -> {
                }
            }
        });
    }

    private void floats(@NotNull String name, float... floats) {
        float[] copy = floats.clone();
        this.values.put(name, (shader, uniformName) -> {
            Uniform uniform = shader.getUniform(uniformName);
            if (uniform != null) {
                uniform.set(copy);
            }
        });
    }

    private static @NotNull String mapSamplerName(@NotNull String name) {
        return switch (name) {
            case ShaderBuiltins.CHANNEL_0 -> "Sampler0";
            case ShaderBuiltins.CHANNEL_1 -> "Sampler1";
            case ShaderBuiltins.CHANNEL_2 -> "Sampler2";
            case ShaderBuiltins.CHANNEL_3 -> "Sampler3";
            default -> name;
        };
    }

    private static int samplerUnit(@NotNull String samplerName) {
        return switch (samplerName) {
            case "Sampler0" -> 0;
            case "Sampler1" -> 1;
            case "Sampler2" -> 2;
            case "Sampler3" -> 3;
            default -> -1;
        };
    }

}
