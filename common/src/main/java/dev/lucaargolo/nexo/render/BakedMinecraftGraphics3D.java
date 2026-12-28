package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.shader.Shader;
import dev.lucaargolo.nexo.api.render.util.*;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.util.*;
import java.util.function.Function;

@SideExclusive(Side.CLIENT)
public final class BakedMinecraftGraphics3D implements MinecraftGraphics3D {

    private static final Location WHITE_TEXTURE = Location.of("nexo", "white");

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Function<Material, TextureAtlasSprite> textureGetter;
    private final @Nullable Vector3f light;
    private final Deque<Matrix4f> matrices = new ArrayDeque<>();
    private final ArrayDeque<State> states = new ArrayDeque<>();
    private State state = new State();
    private final List<Vertex> vertices = new ArrayList<>();
    private final List<Quad> quads = new ArrayList<>();
    private final Map<Key<Key.RenderLayer>, List<BakedQuad>> quadsByLayer = new LinkedHashMap<>();
    private final Map<Key<Key.RenderLayer>, Map<Direction, List<BakedQuad>>> quadsByLayerAndDirection = new LinkedHashMap<>();
    private final Map<Direction, List<BakedQuad>> quadsByDirection = new HashMap<>();
    private @Nullable PrimitiveType primitive;
    private @Nullable VertexLayout format;
    private Matrix4f matrix = new Matrix4f();
    private @Nullable TextureAtlasSprite particle;

    private BakedMinecraftGraphics3D(
            @NotNull NexoMinecraft nexo,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @Nullable Vector3f light
    ) {
        this.nexo = nexo;
        this.textureGetter = textureGetter;
        if (light == null) {
            this.light = null;
        } else if (light.lengthSquared() > 1.0E-6F) {
            this.light = new Vector3f(light).normalize();
        } else {
            this.light = new Vector3f();
        }
    }

    public @NotNull List<BakedQuad> quads(@Nullable Direction direction) {
        return quadsByDirection.getOrDefault(direction, List.of());
    }

    @Override
    public State state() {
        return state;
    }

    @Override
    public PrimitiveType primitive() {
        return primitive;
    }

    @Override
    public void pushMatrix() {
        matrices.push(new Matrix4f(matrix));
    }

    @Override
    public void popMatrix() {
        if (matrices.isEmpty()) {
            throw new IllegalStateException("Cannot pop an empty matrix stack");
        }
        matrix = matrices.pop();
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
    public @NotNull Shader createShader(@NotNull ShaderResource resource) {
        throw unsupported("shaders while baking a model");
    }

    @Override
    @SuppressWarnings("checkstyle:NoFullyQualifiedClassName")
    public void bindMaterial(@NotNull dev.lucaargolo.nexo.api.render.Material<?> material) {
        if (material.shader() != null) {
            throw unsupported("shaders while baking a model");
        }
        if (material.minFilter() != TextureFilter.NEAREST || material.magFilter() != TextureFilter.NEAREST) {
            throw unsupported("texture filtering");
        }
        if (material.blendMode() != BlendMode.DISABLED && material.blendMode() != BlendMode.ALPHA) {
            throw unsupported("blend mode " + material.blendMode());
        }
        if (material.cullMode() == CullMode.FRONT) {
            throw unsupported("front-face culling");
        }
        requireOutsidePrimitive("bind a material");
        if (material.wrapS() != TextureWrap.CLAMP || material.wrapT() != TextureWrap.CLAMP) {
            throw MinecraftGraphics2D.unsupported("texture wrapping other than CLAMP");
        }
        state().material = material;
        state().color = material.color();
    }

    @Override
    public void lineWidth(float width) {
        if (width != 1.0F) {
            throw unsupported("line width");
        }
    }

    @Override
    public void drawRect(float x, float y, float width, float height) {
        throw unsupported("outlined rectangles");
    }

    @Override
    public void fillRect(float x, float y, float width, float height) {
        beginShape(PrimitiveType.QUADS);
        shapeVertex(x, y + height, x, y, x + width, y + height);
        shapeVertex(x + width, y + height, x, y, x + width, y + height);
        shapeVertex(x + width, y, x, y, x + width, y + height);
        shapeVertex(x, y, x, y, x + width, y + height);
        end();
    }

    @Override
    public void drawEllipse(float x, float y, float width, float height) {
        throw unsupported("outlined ellipses");
    }

    @Override
    public void fillEllipse(float x, float y, float width, float height) {
        throw unsupported("ellipses");
    }

    @Override
    public void drawRoundedRect(float x, float y, float width, float height, float radius) {
        throw unsupported("outlined rounded rectangles");
    }

    @Override
    public void fillRoundedRect(float x, float y, float width, float height, float radius) {
        throw unsupported("rounded rectangles");
    }

    @Override
    public void drawPolygon(float @NotNull [] x, float @NotNull [] y) {
        throw unsupported("outlined polygons");
    }

    @Override
    public void fillPolygon(float @NotNull [] x, float @NotNull [] y) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("A polygon needs matching x/y arrays with at least three points");
        }
        begin(PrimitiveType.TRIANGLE_FAN, VertexLayout.POSITION_TEX);
        for (int i = 0; i < x.length; i++) {
            vertex(x[i], y[i], 0.0F, 0.0F, 0.0F);
        }
        vertex(x[0], y[0], 0.0F, 0.0F, 0.0F);
        end();
    }

    @Override
    public void drawArc(float x, float y, float radius, float startAngle, float endAngle) {
        throw unsupported("arcs");
    }

    @Override
    public void fillArc(float x, float y, float radius, float startAngle, float endAngle) {
        throw unsupported("arcs");
    }

    @Override
    public void begin(@NotNull PrimitiveType type, @NotNull VertexLayout format) {
        if (primitive != null) {
            throw new IllegalStateException("Cannot begin a primitive before ending " + primitive);
        }
        if (type != PrimitiveType.QUADS
                && type != PrimitiveType.TRIANGLES
                && type != PrimitiveType.TRIANGLE_STRIP
                && type != PrimitiveType.TRIANGLE_FAN) {
            throw unsupported(type.name().toLowerCase());
        }
        primitive = type;
        this.format = format;
        vertices.clear();
    }

    @Override
    public void vertex(float @NotNull ... data) {
        if (primitive == null || format == null) {
            throw new IllegalStateException("Cannot add a vertex outside begin/end");
        }
        if (data.length != format.stride()) {
            throw new IllegalArgumentException(format + " needs " + format.stride() + " values, received " + data.length);
        }

        int colorOffset = -1;
        int textureOffset = -1;
        int normalOffset = -1;
        switch (format) {
            case POSITION -> {
            }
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

        Vector4f position = matrix.transform(new Vector4f(data[0], data[1], data[2], 1.0F));
        if (position.w() != 0.0F && position.w() != 1.0F) {
            position.div(position.w());
        }

        float[] color = colorOffset >= 0
                ? new float[]{
                        data[colorOffset] * state.color.r(),
                        data[colorOffset + 1] * state.color.g(),
                        data[colorOffset + 2] * state.color.b(),
                        data[colorOffset + 3] * state.color.a()
                }
                : state.color.toArray();
        float u = texture() == null ? 0.5F : (textureOffset >= 0 ? data[textureOffset] : 0.0F);
        float v = texture() == null ? 0.5F : (textureOffset >= 0 ? data[textureOffset + 1] : 0.0F);
        Vector3f normal = normalOffset >= 0
                ? new Vector3f(data[normalOffset], data[normalOffset + 1], data[normalOffset + 2])
                : new Vector3f(state.normal);
        if (normal.lengthSquared() > 0.0F) {
            new Matrix3f(matrix).invert().transpose().transform(normal).normalize();
        }
        vertices.add(new Vertex(new Vector3f(position.x(), position.y(), position.z()), color, u, v, normal));
    }

    @Override
    public void end() {
        if (primitive == null) {
            throw new IllegalStateException("Cannot end without begin");
        }
        PrimitiveType completed = primitive;
        primitive = null;
        format = null;

        TextureAtlasSprite sprite = sprite(texture());
        if (particle == null) {
            particle = sprite;
        }
        Key<Key.RenderLayer> layer = MinecraftRenderLayer.resolve(nexo, state.material);
        switch (completed) {
            case QUADS -> {
                requireVertexMultiple(completed, 4);
                for (int i = 0; i < vertices.size(); i += 4) {
                    addQuad(layer, sprite, vertices.get(i), vertices.get(i + 1), vertices.get(i + 2), vertices.get(i + 3));
                }
            }
            case TRIANGLES -> {
                requireVertexMultiple(completed, 3);
                for (int i = 0; i < vertices.size(); i += 3) {
                    addQuad(layer, sprite, vertices.get(i), vertices.get(i + 1), vertices.get(i + 2), vertices.get(i + 2));
                }
            }
            case TRIANGLE_STRIP -> {
                if (vertices.size() < 3) {
                    throw new IllegalStateException("TRIANGLE_STRIP needs at least three vertices");
                }
                for (int i = 0; i < vertices.size() - 2; i++) {
                    Vertex a = vertices.get(i);
                    Vertex b = vertices.get(i + 1);
                    Vertex c = vertices.get(i + 2);
                    if ((i & 1) == 0) {
                        addQuad(layer, sprite, a, b, c, c);
                    } else {
                        addQuad(layer, sprite, b, a, c, c);
                    }
                }
            }
            case TRIANGLE_FAN -> {
                if (vertices.size() < 3) {
                    throw new IllegalStateException("TRIANGLE_FAN needs at least three vertices");
                }
                Vertex center = vertices.getFirst();
                for (int i = 1; i < vertices.size() - 1; i++) {
                    addQuad(layer, sprite, center, vertices.get(i), vertices.get(i + 1), vertices.get(i + 1));
                }
            }
            default -> throw unsupported(completed.name().toLowerCase());
        }
        vertices.clear();
    }

    @Override
    public void drawText(@NotNull Text text, float x, float y) {
        throw unsupported("text");
    }

    @Override
    public float textWidth(@NotNull Text text) {
        throw unsupported("text");
    }

    @Override
    public void matrixTranslate(float x, float y, float z) {
        matrix.translate(x, y, z);
    }

    @Override
    public void matrixRotate(float angle, float axisX, float axisY, float axisZ) {
        matrix.rotate((float) Math.toRadians(angle), axisX, axisY, axisZ);
    }

    @Override
    public void matrixScale(float x, float y, float z) {
        matrix.scale(x, y, z);
    }

    @Override
    public void matrixMul(@NotNull Matrix4f m) {
        matrix.mul(m);
    }

    @Override
    public @NotNull Matrix4f matrixGet() {
        return new Matrix4f(matrix);
    }

    @Override
    public @NotNull Vector3f camera() {
        throw unsupported("camera coordinates while baking a model");
    }

    @Override
    public void depthMode(@NotNull DepthMode mode) {
        if (mode != DepthMode.ENABLED) {
            throw unsupported("depth mode " + mode);
        }
    }

    @Override
    public void lightmap(float u, float v) {
        if (u != 0.0F || v != 0.0F) {
            throw unsupported("custom lightmap coordinates");
        }
    }

    @Override
    public void drawLine(
            float x1,
            float y1,
            float z1,
            float x2,
            float y2,
            float z2
    ) {
        throw unsupported("lines");
    }

    public @NotNull Set<@NotNull Key<Key.RenderLayer>> layers() {
        return Collections.unmodifiableSet(quadsByLayer.keySet());
    }

    public @NotNull List<BakedQuad> allQuads(@NotNull Key<Key.RenderLayer> layer) {
        return quadsByLayer.getOrDefault(layer, List.of());
    }

    public @NotNull List<BakedQuad> quads(@NotNull Key<Key.RenderLayer> layer, @Nullable Direction direction) {
        Map<Direction, List<BakedQuad>> byDirection = quadsByLayerAndDirection.get(layer);
        if (byDirection == null) {
            return List.of();
        }
        return byDirection.getOrDefault(direction, List.of());
    }

    private void requireVertexMultiple(@NotNull PrimitiveType type, int multiple) {
        if (vertices.isEmpty() || vertices.size() % multiple != 0) {
            throw new IllegalStateException(type + " needs a non-empty multiple of " + multiple + " vertices");
        }
    }

    private @NotNull TextureAtlasSprite sprite(@Nullable Location texture) {
        Location actual = texture != null ? texture.withoutExtension() : WHITE_TEXTURE;
        ResourceLocation location = NexoMinecraft.rl(actual);
        Material material = new Material(InventoryMenu.BLOCK_ATLAS, location);
        return Objects.requireNonNull(textureGetter.apply(material), "Texture getter returned null for " + location);
    }

    private void addQuad(
            @NotNull Key<Key.RenderLayer> layer,
            @NotNull TextureAtlasSprite sprite,
            @NotNull Vertex v0,
            @NotNull Vertex v1,
            @NotNull Vertex v2,
            @NotNull Vertex v3
    ) {
        Vertex[] face = {v0, v1, v2, v3};
        Vector3f normal = averageNormal(face);
        Direction direction = Direction.getNearest(normal.x(), normal.y(), normal.z());
        int[] packed = new int[32];
        for (int i = 0; i < face.length; i++) {
            packVertex(packed, i * 8, face[i], sprite, normal, light);
        }
        BakedQuad quad = new BakedQuad(packed, -1, direction, sprite, light == null);
        quads.add(new Quad(quad, layer, isFaceCullable(face, direction) ? direction : null));
    }

    public static <U> @NotNull BakedMinecraftGraphics3D bake(
            @NotNull NexoMinecraft nexo,
            @NotNull StaticRenderer<Graphics3D, U> renderer,
            @NotNull U unit,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @NotNull Matrix4f modelTransform
    ) {
        return bake(nexo, renderer, unit, textureGetter, modelTransform, null);
    }

    public static <U> @NotNull BakedMinecraftGraphics3D bake(
            @NotNull NexoMinecraft nexo,
            @NotNull StaticRenderer<Graphics3D, U> renderer,
            @NotNull U unit,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @NotNull Matrix4f modelTransform,
            @Nullable Vector3f light
    ) {
        BakedMinecraftGraphics3D graphics = new BakedMinecraftGraphics3D(nexo, textureGetter, light);
        graphics.matrix.translate(0.5F, 0.5F, 0.5F)
                .mul(modelTransform)
                .translate(-0.5F, -0.5F, -0.5F);
        renderer.render(unit, graphics);
        if (graphics.primitive != null) {
            throw new IllegalStateException("Renderer ended with an open " + graphics.primitive + " primitive");
        }
        if (!graphics.matrices.isEmpty()) {
            throw new IllegalStateException("Renderer ended with " + graphics.matrices.size() + " unclosed matrix states");
        }
        if (!graphics.states.isEmpty()) {
            throw new IllegalStateException("Renderer ended with " + graphics.states.size() + " unclosed render states");
        }
        for (Quad quad : graphics.quads) {
            Key<Key.RenderLayer> layer = quad.layer;
            Direction direction = quad.direction;
            graphics.quadsByLayer.computeIfAbsent(layer, ignored -> new ArrayList<>()).add(quad.quad());
            graphics.quadsByDirection.computeIfAbsent(direction, ignored -> new ArrayList<>()).add(quad.quad());
            graphics.quadsByLayerAndDirection.computeIfAbsent(layer, ignored -> new HashMap<>()).computeIfAbsent(direction, ignored -> new ArrayList<>()).add(quad.quad());
        }
        return graphics;
    }

    private static boolean isFaceCullable(@NotNull Vertex @NotNull [] face, @NotNull Direction direction) {
        float boundary = direction.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1.0F : 0.0F;
        for (Vertex vertex : face) {
            float coordinate = switch (direction.getAxis()) {
                case X -> vertex.position().x();
                case Y -> vertex.position().y();
                case Z -> vertex.position().z();
            };
            if (coordinate != boundary) {
                return false;
            }
        }
        return true;
    }

    private static @NotNull Vector3f averageNormal(Vertex @NotNull [] vertices) {
        Vector3f normal = new Vector3f();
        for (Vertex vertex : vertices) {
            normal.add(vertex.normal());
        }
        if (normal.lengthSquared() <= 1.0E-8F) {
            normal.set(vertices[1].position()).sub(vertices[0].position()).cross(new Vector3f(vertices[2].position()).sub(vertices[0].position()));
        }
        if (normal.lengthSquared() <= 1.0E-8F) {
            normal.set(0.0F, 1.0F, 0.0F);
        }
        return normal.normalize();
    }

    private static void packVertex(
            int @NotNull [] target,
            int offset,
            @NotNull Vertex vertex,
            @NotNull TextureAtlasSprite sprite,
            @NotNull Vector3f fallbackNormal,
            @Nullable Vector3f light
    ) {
        target[offset] = Float.floatToRawIntBits(vertex.position().x());
        target[offset + 1] = Float.floatToRawIntBits(vertex.position().y());
        target[offset + 2] = Float.floatToRawIntBits(vertex.position().z());
        Vector3f normal = vertex.normal().lengthSquared() > 0.0F ? vertex.normal() : fallbackNormal;
        float[] color = vertex.color();
        if (light != null) {
            float factor = light.lengthSquared() > 1.0E-6F
                    ? 0.4F + 0.6F * Math.max(0.0F, normal.dot(light))
                    : 0.4F;
            color = new float[]{color[0] * factor, color[1] * factor, color[2] * factor, color[3]};
        }
        target[offset + 3] = packColor(color);
        target[offset + 4] = Float.floatToRawIntBits(sprite.getU(vertex.u()));
        target[offset + 5] = Float.floatToRawIntBits(sprite.getV(vertex.v()));
        // Lightmap (UV2) is zero here, matching vanilla model quads; the chunk and item pipelines supply per-position light.
        target[offset + 6] = 0;
        target[offset + 7] = packNormal(normal);
    }

    private static int packNormal(@NotNull Vector3f normal) {
        int x = Math.round(Math.clamp(normal.x(), -1.0F, 1.0F) * 127.0F) & 0xFF;
        int y = Math.round(Math.clamp(normal.y(), -1.0F, 1.0F) * 127.0F) & 0xFF;
        int z = Math.round(Math.clamp(normal.z(), -1.0F, 1.0F) * 127.0F) & 0xFF;
        return x | y << 8 | z << 16;
    }

    private static int packColor(float @NotNull [] color) {
        int red = channel(color[0]);
        int green = channel(color[1]);
        int blue = channel(color[2]);
        int alpha = channel(color[3]);
        return red | green << 8 | blue << 16 | alpha << 24;
    }

    private static int channel(float value) {
        return Math.round(Math.clamp(value, 0.0F, 1.0F) * 255.0F);
    }

    private static @NotNull UnsupportedOperationException unsupported(@NotNull String operation) {
        return new UnsupportedOperationException("Minecraft baked rendering does not support " + operation);
    }

    private record Vertex(
            @NotNull Vector3f position,
            float @NotNull [] color,
            float u,
            float v,
            @NotNull Vector3f normal
    ) {
    }

    private record Quad(
            @NotNull BakedQuad quad,
            @NotNull Key<Key.RenderLayer> layer,
            @Nullable Direction direction
    ) {

    }
}
