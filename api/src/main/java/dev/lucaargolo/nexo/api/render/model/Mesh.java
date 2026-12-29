package dev.lucaargolo.nexo.api.render.model;

import dev.lucaargolo.nexo.api.render.util.FloatBuilder;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class Mesh {

    public static final int VERTEX_STRIDE = 12;

    private final @NotNull PrimitiveType primitiveType;
    private final @NotNull String material;
    private final float @NotNull [] vertices;

    public Mesh(@NotNull PrimitiveType primitiveType, @NotNull String material, float @NotNull [] vertices) {
        this.primitiveType = Objects.requireNonNull(primitiveType, "primitiveType");
        this.material = Objects.requireNonNull(material, "material");
        Objects.requireNonNull(vertices, "vertices");
        if (vertices.length == 0 || vertices.length % VERTEX_STRIDE != 0) {
            throw new IllegalArgumentException(
                    "Mesh data must contain a non-empty multiple of " + VERTEX_STRIDE + " floats"
            );
        }
        int count = vertices.length / VERTEX_STRIDE;
        switch (primitiveType) {
            case QUADS -> requireMultiple(primitiveType, count, 4);
            case TRIANGLES -> requireMultiple(primitiveType, count, 3);
            case LINES -> requireMultiple(primitiveType, count, 2);
            case TRIANGLE_STRIP, TRIANGLE_FAN -> requireMinimum(primitiveType, count, 3);
            case LINE_STRIP, LINE_LOOP -> requireMinimum(primitiveType, count, 2);
            case POINTS -> requireMinimum(primitiveType, count, 1);
        }
        this.vertices = vertices.clone();
    }

    public @NotNull PrimitiveType primitiveType() {
        return primitiveType;
    }

    public @NotNull String material() {
        return material;
    }

    public float @NotNull [] vertices() {
        return vertices.clone();
    }

    public int vertexCount() {
        return vertices.length / VERTEX_STRIDE;
    }

    public static @NotNull Builder builder(@NotNull String material) {
        return new Builder(PrimitiveType.QUADS, material);
    }

    public static @NotNull Builder builder(@NotNull PrimitiveType primitiveType, @NotNull String material) {
        return new Builder(primitiveType, material);
    }

    private static void requireMultiple(@NotNull PrimitiveType type, int count, int multiple) {
        if (count % multiple != 0) {
            throw new IllegalArgumentException(type + " needs a multiple of " + multiple + " vertices");
        }
    }

    private static void requireMinimum(@NotNull PrimitiveType type, int count, int minimum) {
        if (count < minimum) {
            throw new IllegalArgumentException(type + " needs at least " + minimum + " vertices");
        }
    }

    public static final class Builder {

        private final @NotNull PrimitiveType primitiveType;
        private final @NotNull String material;
        private final @NotNull FloatBuilder vertices = new FloatBuilder();
        private float scale = 1.0F;
        private @NotNull Color color = Color.WHITE;

        private Builder(@NotNull PrimitiveType primitiveType, @NotNull String material) {
            this.primitiveType = Objects.requireNonNull(primitiveType, "primitiveType");
            this.material = Objects.requireNonNull(material, "material");
        }

        public @NotNull Builder scale(float scale) {
            this.scale = scale;
            return this;
        }

        public @NotNull Builder color(@NotNull Color color) {
            this.color = Objects.requireNonNull(color, "color");
            return this;
        }

        public @NotNull Builder vertex(float x, float y, float z, float u, float v, float nx, float ny, float nz) {
            vertices.add(
                    x * scale, y * scale, z * scale,
                    color.r(), color.g(), color.b(), color.a(),
                    u, v,
                    nx, ny, nz
            );
            return this;
        }

        public @NotNull Builder quad(
                float nx, float ny, float nz,
                float x0, float y0, float z0, float u0, float v0,
                float x1, float y1, float z1, float u1, float v1,
                float x2, float y2, float z2, float u2, float v2,
                float x3, float y3, float z3, float u3, float v3
        ) {
            vertex(x0, y0, z0, u0, v0, nx, ny, nz);
            vertex(x1, y1, z1, u1, v1, nx, ny, nz);
            vertex(x2, y2, z2, u2, v2, nx, ny, nz);
            vertex(x3, y3, z3, u3, v3, nx, ny, nz);
            return this;
        }

        public @NotNull Builder cuboid(float x, float y, float z, float sizeX, float sizeY, float sizeZ) {
            float x1 = x + sizeX;
            float y1 = y + sizeY;
            float z1 = z + sizeZ;

            quad(0, -1, 0, x, y, z, 0, 0, x1, y, z, 1, 0, x1, y, z1, 1, 1, x, y, z1, 0, 1); // DOWN (-Y)
            quad(0, 1, 0, x, y1, z1, 0, 0, x1, y1, z1, 1, 0, x1, y1, z, 1, 1, x, y1, z, 0, 1); // UP (+Y)
            quad(0, 0, -1, x1, y1, z, 0, 0, x1, y, z, 0, 1, x, y, z, 1, 1, x, y1, z, 1, 0); // NORTH (-Z)
            quad(0, 0, 1, x, y1, z1, 0, 0, x, y, z1, 0, 1, x1, y, z1, 1, 1, x1, y1, z1, 1, 0); // SOUTH (+Z)
            quad(-1, 0, 0, x, y1, z, 0, 0, x, y, z, 0, 1, x, y, z1, 1, 1, x, y1, z1, 1, 0); // WEST (-X)
            quad(1, 0, 0, x1, y1, z1, 0, 0, x1, y, z1, 0, 1, x1, y, z, 1, 1, x1, y1, z, 1, 0); // EAST (+X)
            return this;
        }

        public @NotNull Builder cuboid(float x, float y, float z, float sizeX, float sizeY, float sizeZ, float u, float v, float texWidth, float texHeight) {
            float x1 = x + sizeX;
            float y1 = y + sizeY;
            float z1 = z + sizeZ;

            float u0 = u / texWidth;
            float u1 = (u + sizeZ) / texWidth;
            float u2 = (u + sizeZ + sizeX) / texWidth;
            float u3 = (u + sizeZ + sizeX + sizeX) / texWidth;
            float u4 = (u + sizeZ + sizeX + sizeZ) / texWidth;
            float u5 = (u + sizeZ + sizeX + sizeZ + sizeX) / texWidth;

            float v0 = v / texHeight;
            float v1 = (v + sizeZ) / texHeight;
            float v2 = (v + sizeZ + sizeY) / texHeight;

            quad(0, -1, 0, x, y, z, u1, v0, x1, y, z, u2, v0, x1, y, z1, u2, v1, x, y, z1, u1, v1); // DOWN (-Y)
            quad(0, 1, 0, x, y1, z1, u2, v0, x1, y1, z1, u3, v0, x1, y1, z, u3, v1, x, y1, z, u2, v1); // UP (+Y)
            quad(0, 0, -1, x1, y1, z, u1, v1, x1, y, z, u1, v2, x, y, z, u2, v2, x, y1, z, u2, v1); // NORTH (-Z)
            quad(0, 0, 1, x, y1, z1, u4, v1, x, y, z1, u4, v2, x1, y, z1, u5, v2, x1, y1, z1, u5, v1); // SOUTH (+Z)
            quad(-1, 0, 0, x, y1, z, u0, v1, x, y, z, u0, v2, x, y, z1, u1, v2, x, y1, z1, u1, v1); // WEST (-X)
            quad(1, 0, 0, x1, y1, z1, u2, v1, x1, y, z1, u2, v2, x1, y, z, u4, v2, x1, y1, z, u4, v1); // EAST (+X)
            return this;
        }

        public @NotNull Mesh build() {
            return new Mesh(primitiveType, material, vertices.toArray());
        }

    }

}
