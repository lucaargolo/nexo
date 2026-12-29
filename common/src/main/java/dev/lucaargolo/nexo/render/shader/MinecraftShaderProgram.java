package dev.lucaargolo.nexo.render.shader;

import com.mojang.blaze3d.vertex.VertexFormat;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.renderer.ShaderInstance;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

@SideExclusive(Side.CLIENT)
public interface MinecraftShaderProgram extends Shader {

    boolean closed();

    @NotNull VertexFormat vertexFormat(@NotNull VertexLayout layout);

    @NotNull ShaderInstance instance(@NotNull VertexFormat format);

    @NotNull Map<String, UniformValue> uniforms();

    void apply(@NotNull ShaderInstance instance, @NotNull Map<String, UniformValue> uniforms);

    @FunctionalInterface
    interface UniformValue {

        void apply(@NotNull ShaderInstance shader, @NotNull String name);

    }

}
