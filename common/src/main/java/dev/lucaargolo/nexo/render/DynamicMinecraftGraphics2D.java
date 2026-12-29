package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.Program;
import dev.lucaargolo.nexo.api.render.util.*;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.render.font.MinecraftText;
import dev.lucaargolo.nexo.render.shader.MinecraftShaderProgram;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SideExclusive(Side.CLIENT)
public class DynamicMinecraftGraphics2D implements MinecraftGraphics2D, AutoCloseable {

    protected final @NotNull PoseStack poses;

    private final ArrayDeque<State> states = new ArrayDeque<>();
    private final Map<RenderTypeKey, RenderType> renderTypeCache = new HashMap<>();
    private State state = new State();
    private @Nullable PrimitiveType primitive;
    private @Nullable VertexLayout format;
    private final @NotNull NexoMinecraft nexo;
    private final @NotNull MultiBufferSource buffers;
    private final int packedLight;
    private final int packedOverlay;
    private @Nullable VertexConsumer consumer;
    private @Nullable BufferBuilder deferredBuilder;
    private @Nullable ByteBufferBuilder deferredAllocation;
    private @Nullable RenderType activeRenderType;
    private float @Nullable [] firstVertex;
    private int vertexCount;
    private int matrixDepth;
    private boolean finished;
    private boolean drawn;
    private @Nullable Mode lastMode;
    private boolean lastTextured;
    private @Nullable Location lastTexture;
    private @Nullable BlendMode lastBlend;
    private @Nullable TextureFilter lastMinFilter;
    private @Nullable TextureFilter lastMagFilter;
    private @Nullable DepthMode lastDepth;
    private @Nullable CullMode lastCull;
    private @Nullable VertexLayout lastLayout;
    private float lastLineWidth;
    private @Nullable RenderType lastRenderType;

    public DynamicMinecraftGraphics2D(
            @NotNull NexoMinecraft nexo,
            @NotNull PoseStack poses,
            @NotNull MultiBufferSource buffers,
            int packedLight,
            int packedOverlay
    ) {
        this.nexo = nexo;
        this.poses = poses;
        this.buffers = buffers;
        this.packedLight = packedLight;
        this.packedOverlay = packedOverlay;
        poses.pushPose();
        state.depth = DepthMode.DISABLED;
    }

    @Override
    public State state() {
        return state;
    }

    @Override
    public @Nullable PrimitiveType primitive() {
        return primitive;
    }

    @Override
    public void close() {
        finish();
    }

    @Override
    public void pushMatrix() {
        requireOutsidePrimitive("change the matrix");
        poses.pushPose();
        matrixDepth++;
    }

    @Override
    public void popMatrix() {
        requireOutsidePrimitive("change the matrix");
        if (matrixDepth == 0) {
            throw new IllegalStateException("Cannot pop an empty matrix stack");
        }
        poses.popPose();
        matrixDepth--;
    }

    @Override
    public void pushState() {
        requireOutsidePrimitive("change render state");
        states.push(new State(state));
    }

    @Override
    public void popState() {
        requireOutsidePrimitive("change render state");
        if (states.isEmpty()) {
            throw new IllegalStateException("Cannot pop an empty render-state stack");
        }
        state = states.pop();
    }

    @Override
    public @NotNull Program createProgram(@NotNull Resource<Shader> resource) {
        return nexo.getRenderingHandler().shaderHandler().createProgram(resource);
    }

    @Override
    public void bindMaterial(@NotNull Material<?> material) {
        var program = material.program();
        if (program != null && !(program instanceof MinecraftShaderProgram)) {
            throw new IllegalArgumentException("Program was created by another rendering backend");
        }
        if (program instanceof MinecraftShaderProgram minecraftProgram && minecraftProgram.closed()) {
            throw new IllegalStateException("Cannot bind a material with a closed program");
        }
        requireOutsidePrimitive("bind a material");
        if (material.wrapS() != TextureWrap.CLAMP || material.wrapT() != TextureWrap.CLAMP) {
            throw MinecraftGraphics2D.unsupported("texture wrapping other than CLAMP");
        }
        state().material = material;
        state().color = material.color();
    }

    @Override
    public void begin(@NotNull PrimitiveType type, @NotNull VertexLayout format) {
        if (primitive != null) {
            throw new IllegalStateException("Cannot begin a primitive before ending " + primitive);
        }
        if (type == PrimitiveType.POINTS) {
            throw MinecraftGraphics2D.unsupported("point primitives");
        }
        primitive = type;
        this.format = format;
        this.drawn = true;
        activeRenderType = renderType(type);
        if (hasProgram() && nexo.getRenderingHandler().shaderHandler().deferred()) {
            deferredAllocation = new ByteBufferBuilder(262144);
            deferredBuilder = new BufferBuilder(deferredAllocation, mode(type), activeRenderType.format());
            consumer = deferredBuilder;
        } else {
            consumer = buffers.getBuffer(activeRenderType);
        }
        firstVertex = null;
        vertexCount = 0;
    }

    @Override
    public void vertex(float @NotNull ... data) {
        if (primitive == null || format == null || consumer == null) {
            throw new IllegalStateException("Cannot add a vertex outside begin/end");
        }
        if (data.length != format.stride()) {
            throw new IllegalArgumentException(format + " needs " + format.stride() + " values, received " + data.length);
        }
        if (primitive == PrimitiveType.LINE_LOOP && firstVertex == null) {
            firstVertex = data.clone();
        }
        emit(data);
        vertexCount++;
    }

    @Override
    public void end() {
        if (primitive == null) {
            throw new IllegalStateException("Cannot end without begin");
        }
        if (primitive == PrimitiveType.LINE_LOOP && firstVertex != null) {
            emit(firstVertex);
        }
        validateVertexCount(primitive, vertexCount);
        if (deferredBuilder != null && deferredAllocation != null && activeRenderType != null) {
            nexo.getRenderingHandler().shaderHandler().enqueue(
                    activeRenderType,
                    deferredBuilder.buildOrThrow(),
                    deferredAllocation,
                    new Matrix4f(RenderSystem.getModelViewMatrix()),
                    new Matrix4f(RenderSystem.getProjectionMatrix()),
                    RenderSystem.getVertexSorting()
            );
        }
        primitive = null;
        format = null;
        consumer = null;
        deferredBuilder = null;
        deferredAllocation = null;
        activeRenderType = null;
        firstVertex = null;
        vertexCount = 0;
    }

    @Override
    public void drawText(@NotNull Text text, float x, float y) {
        requireOutsidePrimitive("draw text");
        Font minecraftFont = Minecraft.getInstance().font;
        int color = state.color.argb();
        int light = state.light != NO_LIGHT_OVERRIDE ? state.light : packedLight;
        float cursorX = x;
        float cursorY = y;
        float lineHeight = 0.0F;
        for (Text.Run run : MinecraftText.runs(nexo, text)) {
            Text.Style style = run.style();
            float scale = style.size() / minecraftFont.lineHeight;
            String[] lines = run.text().split("\\n", -1);
            lineHeight = Math.max(lineHeight, style.size());
            for (int i = 0; i < lines.length; i++) {
                String line = lines[i];
                if (!line.isEmpty()) {
                    MutableComponent component = MinecraftText.component(line, style);
                    Matrix4f matrix = matrix();
                    matrix.scale(scale);
                    minecraftFont.drawInBatch(component, cursorX / scale, cursorY / scale, color, false, matrix, buffers, Font.DisplayMode.NORMAL, 0, light);
                    cursorX += minecraftFont.width(component) * scale;
                }
                if (i < lines.length - 1) {
                    cursorX = x;
                    cursorY += lineHeight;
                    lineHeight = 0.0F;
                }
            }
        }
    }

    @Override
    public float textWidth(@NotNull Text text) {
        Font minecraftFont = Minecraft.getInstance().font;
        float width = 0.0F;
        float lineWidth = 0.0F;
        for (Text.Run run : MinecraftText.runs(nexo, text)) {
            Text.Style style = run.style();
            float scale = style.size() / minecraftFont.lineHeight;
            String[] lines = run.text().split("\\n", -1);
            for (int i = 0; i < lines.length; i++) {
                if (!lines[i].isEmpty()) {
                    MutableComponent component = MinecraftText.component(lines[i], style);
                    lineWidth += minecraftFont.width(component) * scale;
                }
                if (i < lines.length - 1) {
                    width = Math.max(width, lineWidth);
                    lineWidth = 0.0F;
                }
            }
        }
        return Math.max(width, lineWidth);
    }

    @Override
    public void matrixTranslate(float x, float y, float z) {
        poses.translate(x, y, z);
    }

    @Override
    public void matrixRotate(float angle, float axisX, float axisY, float axisZ) {
        poses.mulPose(new Quaternionf().fromAxisAngleDeg(axisX, axisY, axisZ, angle));
    }

    @Override
    public void matrixScale(float x, float y, float z) {
        poses.scale(x, y, z);
    }

    @Override
    public void matrixMul(@NotNull Matrix4f matrix) {
        poses.mulPose(matrix);
    }

    @Override
    public @NotNull Matrix4f matrixGet() {
        return new Matrix4f(poses.last().pose());
    }

    @Override
    public @NotNull CullMode defaultCullMode() {
        return CullMode.DISABLED;
    }

    public boolean hasDrawn() {
        return this.drawn;
    }

    public void finish() {
        if (finished) {
            return;
        }
        if (primitive != null) {
            throw new IllegalStateException("Renderer ended with an open " + primitive + " primitive");
        }
        if (matrixDepth != 0) {
            throw new IllegalStateException("Renderer ended with " + matrixDepth + " unclosed matrix states");
        }
        if (!states.isEmpty()) {
            throw new IllegalStateException("Renderer ended with " + states.size() + " unclosed render states");
        }
        poses.popPose();
        finished = true;
    }

    private @Nullable Location stitchedAtlas(@NotNull Location texture) {
        Location atlas = nexo.getRenderingHandler().atlasHandler().findAtlas(texture);
        if (atlas == null) {
            return null;
        }
        return Minecraft.getInstance().getTextureManager().getTexture(NexoMinecraft.rl(atlas), MissingTextureAtlasSprite.getTexture()) instanceof TextureAtlas
                ? atlas
                : null;
    }

    private @Nullable TextureAtlasSprite sprite(@NotNull Location texture) {
        Location atlas = stitchedAtlas(texture);
        if (atlas == null) {
            return null;
        }
        AbstractTexture atlasTexture = Minecraft.getInstance().getTextureManager().getTexture(NexoMinecraft.rl(atlas), MissingTextureAtlasSprite.getTexture());
        if (!(atlasTexture instanceof TextureAtlas textureAtlas)) {
            return null;
        }
        return textureAtlas.getSprite(NexoMinecraft.rl(texture.withoutExtension()));
    }

    private void emit(float @NotNull [] data) {
        VertexLayout format = this.format;
        if (format == null) {
            throw new IllegalStateException("Cannot add a vertex outside begin/end");
        }
        int colorOffset = -1;
        int textureOffset = -1;
        int normalOffset = -1;
        switch (format) {
            case POSITION -> {}
            case POSITION_COLOR -> colorOffset = 3;
            case POSITION_TEX -> textureOffset = 3;
            case POSITION_COLOR_TEX -> {
                colorOffset = 3;
                textureOffset = 7;
            }
            case POSITION_TEX_NORMAL -> {
                textureOffset = 3;
                normalOffset = 5;
            }
            case POSITION_COLOR_TEX_NORMAL -> {
                colorOffset = 3;
                textureOffset = 7;
                normalOffset = 9;
            }
        }

        float r = state.color.r();
        float g = state.color.g();
        float b = state.color.b();
        float a = state.color.a();
        if (colorOffset >= 0) {
            r *= data[colorOffset];
            g *= data[colorOffset + 1];
            b *= data[colorOffset + 2];
            a *= data[colorOffset + 3];
        }

        VertexConsumer actualConsumer = consumer;
        if (actualConsumer == null) {
            throw new IllegalStateException("Cannot add a vertex outside begin/end");
        }
        Location texture = texture();
        TextureAtlasSprite sprite = texture == null ? null : sprite(texture);
        boolean textured = texture != null;
        boolean hasShader = hasProgram();
        if (hasShader && activeRenderType != null) {
            VertexFormat vertexFormat = activeRenderType.format();
            actualConsumer.addVertex(poses.last(), data[0], data[1], data[2]);
            if (vertexFormat.contains(VertexFormatElement.COLOR)) {
                actualConsumer.setColor(r, g, b, a);
            }
            if (vertexFormat.contains(VertexFormatElement.UV0)) {
                float u = textureOffset >= 0 ? data[textureOffset] : 0.0F;
                float v = textureOffset >= 0 ? data[textureOffset + 1] : 0.0F;
                if (textured && sprite != null) {
                    u = sprite.getU(u);
                    v = sprite.getV(v);
                }
                actualConsumer.setUv(u, v);
            }
            if (vertexFormat.contains(VertexFormatElement.UV1)) {
                actualConsumer.setOverlay(packedOverlay);
            }
            if (vertexFormat.contains(VertexFormatElement.UV2)) {
                int light = state.light != NO_LIGHT_OVERRIDE ? state.light : packedLight;
                actualConsumer.setLight(light);
            }
            if (vertexFormat.contains(VertexFormatElement.NORMAL)) {
                Vector3f normal = normalOffset >= 0
                        ? new Vector3f(data[normalOffset], data[normalOffset + 1], data[normalOffset + 2])
                        : state.normal;
                actualConsumer.setNormal(poses.last(), normal.x(), normal.y(), normal.z());
            }
            return;
        }
        boolean defaultTexturedShader = !hasShader && textured;
        actualConsumer.addVertex(poses.last(), data[0], data[1], data[2]).setColor(r, g, b, a);
        if (textureOffset >= 0) {
            float u = data[textureOffset];
            float v = data[textureOffset + 1];
            if (textured && sprite != null) {
                u = sprite.getU(u);
                v = sprite.getV(v);
            }
            actualConsumer.setUv(u, v);
        }
        if (defaultTexturedShader) {
            int light = state.light != NO_LIGHT_OVERRIDE ? state.light : packedLight;
            actualConsumer.setOverlay(packedOverlay).setLight(light);
        }
        if (normalOffset >= 0 || defaultTexturedShader) {
            Vector3f normal = normalOffset >= 0 ? new Vector3f(data[normalOffset], data[normalOffset + 1], data[normalOffset + 2]) : state.normal;
            actualConsumer.setNormal(poses.last(), normal.x(), normal.y(), normal.z());
        }
    }

    private boolean hasProgram() {
        return state.material != null && state.material.hasProgram();
    }

    private @NotNull RenderType renderType(@NotNull PrimitiveType type) {
        VertexLayout layout = Objects.requireNonNull(format);
        Location texture = texture();
        Location stitchedLocation = texture == null ? null : stitchedAtlas(texture);
        Location textureLocation = stitchedLocation != null ? stitchedLocation : texture;
        boolean textured = texture != null && layout.hasTextureCoordinates();
        Mode mcMode = mode(type);
        CullMode cull = cullMode();
        float width = lineWidth();
        if (hasProgram()) {
            return NexoRenderType.create(mcMode, textured, textureLocation, state.material, state.depth, cull, layout, width);
        }
        BlendMode blend = state.material == null ? BlendMode.DISABLED : state.material.blendMode();
        TextureFilter minFilter = state.material == null ? TextureFilter.NEAREST : state.material.minFilter();
        TextureFilter magFilter = state.material == null ? TextureFilter.NEAREST : state.material.magFilter();
        if (this.lastRenderType != null
                && this.lastMode == mcMode
                && this.lastTextured == textured
                && Objects.equals(this.lastTexture, textureLocation)
                && this.lastBlend == blend
                && this.lastMinFilter == minFilter
                && this.lastMagFilter == magFilter
                && this.lastDepth == state.depth
                && this.lastCull == cull
                && this.lastLayout == layout
                && this.lastLineWidth == width) {
            return this.lastRenderType;
        }
        RenderTypeKey key = new RenderTypeKey(mcMode, textured, textureLocation, blend, minFilter, magFilter, state.depth, cull, layout, width);
        RenderType resolved = renderTypeCache.computeIfAbsent(key, ignored -> NexoRenderType.create(
                mcMode,
                textured,
                textureLocation,
                state.material,
                state.depth,
                cull,
                layout,
                width
        ));
        this.lastMode = mcMode;
        this.lastTextured = textured;
        this.lastTexture = textureLocation;
        this.lastBlend = blend;
        this.lastMinFilter = minFilter;
        this.lastMagFilter = magFilter;
        this.lastDepth = state.depth;
        this.lastCull = cull;
        this.lastLayout = layout;
        this.lastLineWidth = width;
        this.lastRenderType = resolved;
        return resolved;
    }

    private static void requireMultiple(@NotNull PrimitiveType type, int count, int multiple) {
        if (count == 0 || count % multiple != 0) {
            throw new IllegalStateException(type + " needs a non-empty multiple of " + multiple + " vertices");
        }
    }

    private static void requireMinimum(@NotNull PrimitiveType type, int count, int minimum) {
        if (count < minimum) {
            throw new IllegalStateException(type + " needs at least " + minimum + " vertices");
        }
    }

    private static void validateVertexCount(@NotNull PrimitiveType type, int count) {
        switch (type) {
            case QUADS -> requireMultiple(type, count, 4);
            case TRIANGLES -> requireMultiple(type, count, 3);
            case LINES -> requireMultiple(type, count, 2);
            case TRIANGLE_STRIP, TRIANGLE_FAN -> requireMinimum(type, count, 3);
            case LINE_STRIP, LINE_LOOP -> requireMinimum(type, count, 2);
            case POINTS -> throw MinecraftGraphics2D.unsupported("point primitives");
        }
    }

    private static @NotNull Mode mode(@NotNull PrimitiveType type) {
        return switch (type) {
            case TRIANGLES -> Mode.TRIANGLES;
            case TRIANGLE_STRIP -> Mode.TRIANGLE_STRIP;
            case TRIANGLE_FAN -> Mode.TRIANGLE_FAN;
            case LINES -> Mode.DEBUG_LINES;
            case LINE_STRIP, LINE_LOOP -> Mode.DEBUG_LINE_STRIP;
            case QUADS -> Mode.QUADS;
            case POINTS -> throw MinecraftGraphics2D.unsupported("point primitives");
        };
    }

    private record RenderTypeKey(
            @NotNull Mode mode,
            boolean textured,
            @Nullable Location texture,
            @NotNull BlendMode blendMode,
            @NotNull TextureFilter minFilter,
            @NotNull TextureFilter magFilter,
            @NotNull DepthMode depthMode,
            @NotNull CullMode cullMode,
            @NotNull VertexLayout layout,
            float lineWidth
    ) {}

}
