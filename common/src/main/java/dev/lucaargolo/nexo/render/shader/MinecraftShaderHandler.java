package dev.lucaargolo.nexo.render.shader;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.GlConst;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexSorting;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.Program;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public final class MinecraftShaderHandler {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Deque<Draw> draws = new ArrayDeque<>();
    private final long startNanos = System.nanoTime();
    private @Nullable TextureTarget sceneTexture;
    private long previousFrameNanos;
    private float time;
    private float timeDelta;
    private int frame = -1;
    private boolean worldRendering;

    public MinecraftShaderHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @NotNull RenderTarget sceneTexture() {
        TextureTarget texture = sceneTexture;
        if (texture == null) {
            throw new IllegalStateException("Scene texture is unavailable outside deferred world rendering");
        }
        return texture;
    }

    public float time() {
        return time;
    }

    public float timeDelta() {
        return timeDelta;
    }

    public int frame() {
        return frame;
    }

    public void beginFrame() {
        long now = System.nanoTime();
        time = (now - startNanos) / 1_000_000_000.0F;
        timeDelta = previousFrameNanos == 0L ? 0.0F : (now - previousFrameNanos) / 1_000_000_000.0F;
        previousFrameNanos = now;
        frame++;
        worldRendering = true;
    }

    public boolean deferred() {
        return worldRendering;
    }

    public void enqueue(
            @NotNull RenderType renderType,
            @NotNull MeshData mesh,
            @NotNull ByteBufferBuilder allocation,
            @NotNull Matrix4f modelView,
            @NotNull Matrix4f projection,
            @NotNull VertexSorting sorting
    ) {
        draws.addLast(new Draw(renderType, mesh, allocation, modelView, projection, sorting));
    }

    public void endFrame() {
        worldRendering = false;
        if (draws.isEmpty()) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        RenderTarget main = minecraft.getMainRenderTarget();
        TextureTarget scene = prepareSceneTexture(main);
        copyColor(main, scene);
        main.bindWrite(true);

        while (true) {
            Draw draw = draws.pollFirst();
            if (draw == null) {
                break;
            }
            try (draw) {
                Matrix4f previousModelView = new Matrix4f(RenderSystem.getModelViewMatrix());
                Matrix4f previousProjection = new Matrix4f(RenderSystem.getProjectionMatrix());
                VertexSorting previousSorting = RenderSystem.getVertexSorting();
                RenderSystem.getModelViewStack().set(draw.modelView);
                RenderSystem.applyModelViewMatrix();
                RenderSystem.setProjectionMatrix(draw.projection, draw.sorting);
                draw.renderType.setupRenderState();
                try {
                    BufferUploader.drawWithShader(draw.mesh);
                } finally {
                    draw.renderType.clearRenderState();
                    RenderSystem.getModelViewStack().set(previousModelView);
                    RenderSystem.applyModelViewMatrix();
                    RenderSystem.setProjectionMatrix(previousProjection, previousSorting);
                }
            }
        }
        main.bindWrite(true);
    }

    public void close() {
        worldRendering = false;
        Draw draw;
        while ((draw = draws.pollFirst()) != null) {
            draw.close();
        }
        TextureTarget texture = sceneTexture;
        if (texture != null) {
            texture.destroyBuffers();
            sceneTexture = null;
        }
    }

    public @NotNull Program createProgram(@NotNull Resource<Shader> resource) {
        Objects.requireNonNull(resource, "resource");
        if (builtinVanilla(resource)) {
            Supplier<@Nullable ShaderInstance> builtin = builtinSupplier(coreShaderName(resource.location().path()));
            if (builtin != null) {
                return new MinecraftBuiltinProgram(builtin, this);
            }
        }
        return new MinecraftProgram(resource.value(), this);
    }

    private boolean builtinVanilla(@NotNull Resource<Shader> resource) {
        if (this.nexo.getResources(Resource.Type.SHADER).containsKey(resource.location())
                || !"minecraft".equals(resource.location().namespace())
                || this.nexo.getSide() != Side.CLIENT) {
            return false;
        }
        ResourceManager manager = Minecraft.getInstance().getResourceManager();
        String path = resource.location().path();
        if (!path.startsWith("shaders/")) {
            path = "shaders/" + path;
        }
        boolean foundAny = false;
        for (String candidate : candidatePaths(path)) {
            var mcResource = manager.getResource(ResourceLocation.fromNamespaceAndPath("minecraft", candidate));
            if (mcResource.isPresent()) {
                foundAny = true;
                if (!"vanilla".equals(mcResource.get().sourcePackId())) {
                    return false;
                }
            }
        }
        return foundAny;
    }

    private @NotNull TextureTarget prepareSceneTexture(@NotNull RenderTarget main) {
        TextureTarget texture = sceneTexture;
        if (texture == null) {
            texture = new TextureTarget(main.width, main.height, false, Minecraft.ON_OSX);
            texture.setFilterMode(GlConst.GL_LINEAR);
            sceneTexture = texture;
        } else if (texture.width != main.width || texture.height != main.height) {
            texture.resize(main.width, main.height, Minecraft.ON_OSX);
            texture.setFilterMode(GlConst.GL_LINEAR);
        }
        return texture;
    }

    private static @NotNull List<@NotNull String> candidatePaths(@NotNull String path) {
        if (path.endsWith(".json") || path.endsWith(".vsh") || path.endsWith(".fsh")) {
            String base = path.substring(0, path.lastIndexOf('.'));
            return List.of(base + ".json", base + ".vsh", base + ".fsh");
        }
        return List.of(path + ".json", path + ".vsh", path + ".fsh");
    }

    private static @NotNull String coreShaderName(@NotNull String path) {
        String name = path;
        if (name.startsWith("shaders/core/")) {
            name = name.substring("shaders/core/".length());
        } else if (name.startsWith("core/")) {
            name = name.substring("core/".length());
        } else if (name.startsWith("shaders/")) {
            name = name.substring("shaders/".length());
        }
        int dot = name.lastIndexOf('.');
        if (dot >= 0) {
            name = name.substring(0, dot);
        }
        return name;
    }

    private static @Nullable Supplier<@Nullable ShaderInstance> builtinSupplier(@NotNull String name) {
        return switch (name) {
            case "rendertype_end_portal" -> GameRenderer::getRendertypeEndPortalShader;
            case "rendertype_end_gateway" -> GameRenderer::getRendertypeEndGatewayShader;
            case "rendertype_solid" -> GameRenderer::getRendertypeSolidShader;
            case "rendertype_cutout" -> GameRenderer::getRendertypeCutoutShader;
            case "rendertype_cutout_mipped" -> GameRenderer::getRendertypeCutoutMippedShader;
            case "rendertype_translucent" -> GameRenderer::getRendertypeTranslucentShader;
            case "rendertype_entity_solid" -> GameRenderer::getRendertypeEntitySolidShader;
            case "rendertype_entity_cutout" -> GameRenderer::getRendertypeEntityCutoutShader;
            case "rendertype_entity_translucent" -> GameRenderer::getRendertypeEntityTranslucentShader;
            case "rendertype_eyes" -> GameRenderer::getRendertypeEyesShader;
            case "rendertype_energy_swirl" -> GameRenderer::getRendertypeEnergySwirlShader;
            case "rendertype_beacon_beam" -> GameRenderer::getRendertypeBeaconBeamShader;
            case "rendertype_glint" -> GameRenderer::getRendertypeGlintShader;
            case "rendertype_entity_glint" -> GameRenderer::getRendertypeEntityGlintShader;
            case "rendertype_lightning" -> GameRenderer::getRendertypeLightningShader;
            case "rendertype_lines" -> GameRenderer::getRendertypeLinesShader;
            case "position" -> GameRenderer::getPositionShader;
            case "position_color" -> GameRenderer::getPositionColorShader;
            case "position_tex" -> GameRenderer::getPositionTexShader;
            case "position_tex_color" -> GameRenderer::getPositionTexColorShader;
            default -> null;
        };
    }

    private static void copyColor(@NotNull RenderTarget source, @NotNull RenderTarget destination) {
        GlStateManager._glBindFramebuffer(GlConst.GL_READ_FRAMEBUFFER, source.frameBufferId);
        GlStateManager._glBindFramebuffer(GlConst.GL_DRAW_FRAMEBUFFER, destination.frameBufferId);
        GlStateManager._glBlitFrameBuffer(
                0, 0, source.width, source.height,
                0, 0, destination.width, destination.height,
                GlConst.GL_COLOR_BUFFER_BIT,
                GlConst.GL_NEAREST
        );
        GlStateManager._glBindFramebuffer(GlConst.GL_FRAMEBUFFER, source.frameBufferId);
    }

    private record Draw(
            @NotNull RenderType renderType,
            @NotNull MeshData mesh,
            @NotNull ByteBufferBuilder allocation,
            @NotNull Matrix4f modelView,
            @NotNull Matrix4f projection,
            @NotNull VertexSorting sorting
    ) implements AutoCloseable {

        @Override
        public void close() {
            mesh.close();
            allocation.close();
        }

    }

}
