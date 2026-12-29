package dev.lucaargolo.nexo.api.render;

import dev.lucaargolo.nexo.api.render.model.Mesh;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.render.util.DepthMode;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public interface Graphics3D extends Graphics2D {

    void translate(float x, float y, float z);

    void rotate(float angle, float axisX, float axisY, float axisZ);

    default void rotate(@NotNull Vector3f axis, float angle) {
        rotate(angle, axis.x(), axis.y(), axis.z());
    }

    void scale(float x, float y, float z);

    @NotNull Vector3f camera();

    void depthMode(@NotNull DepthMode mode);

    @NotNull DepthMode depthMode();

    void lightmap(float u, float v);

    void normal(float nx, float ny, float nz);

    default void normal(@NotNull Vector3f normal) {
        normal(normal.x(), normal.y(), normal.z());
    }

    void drawLine(float x1, float y1, float z1, float x2, float y2, float z2);

    default void drawBox(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        begin(PrimitiveType.LINES, VertexLayout.POSITION);
        vertex(minX, minY, minZ);
        vertex(maxX, minY, minZ);
        vertex(maxX, minY, minZ);
        vertex(maxX, minY, maxZ);
        vertex(maxX, minY, maxZ);
        vertex(minX, minY, maxZ);
        vertex(minX, minY, maxZ);
        vertex(minX, minY, minZ);

        vertex(minX, maxY, minZ);
        vertex(maxX, maxY, minZ);
        vertex(maxX, maxY, minZ);
        vertex(maxX, maxY, maxZ);
        vertex(maxX, maxY, maxZ);
        vertex(minX, maxY, maxZ);
        vertex(minX, maxY, maxZ);
        vertex(minX, maxY, minZ);

        vertex(minX, minY, minZ);
        vertex(minX, maxY, minZ);
        vertex(maxX, minY, minZ);
        vertex(maxX, maxY, minZ);
        vertex(maxX, minY, maxZ);
        vertex(maxX, maxY, maxZ);
        vertex(minX, minY, maxZ);
        vertex(minX, maxY, maxZ);
        end();
    }

    default void fillBox(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        begin(PrimitiveType.QUADS, VertexLayout.POSITION_TEX_NORMAL);
        // SOUTH (+Z)
        vertex(minX, maxY, maxZ, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
        vertex(minX, minY, maxZ, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F);
        vertex(maxX, minY, maxZ, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F);
        vertex(maxX, maxY, maxZ, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F);
        // NORTH (-Z)
        vertex(maxX, maxY, minZ, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F);
        vertex(maxX, minY, minZ, 0.0F, 1.0F, 0.0F, 0.0F, -1.0F);
        vertex(minX, minY, minZ, 1.0F, 1.0F, 0.0F, 0.0F, -1.0F);
        vertex(minX, maxY, minZ, 1.0F, 0.0F, 0.0F, 0.0F, -1.0F);
        // EAST (+X)
        vertex(maxX, maxY, maxZ, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
        vertex(maxX, minY, maxZ, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F);
        vertex(maxX, minY, minZ, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F);
        vertex(maxX, maxY, minZ, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F);
        // WEST (-X)
        vertex(minX, maxY, minZ, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F);
        vertex(minX, minY, minZ, 0.0F, 1.0F, -1.0F, 0.0F, 0.0F);
        vertex(minX, minY, maxZ, 1.0F, 1.0F, -1.0F, 0.0F, 0.0F);
        vertex(minX, maxY, maxZ, 1.0F, 0.0F, -1.0F, 0.0F, 0.0F);
        // DOWN (-Y)
        vertex(minX, minY, minZ, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F);
        vertex(maxX, minY, minZ, 1.0F, 0.0F, 0.0F, -1.0F, 0.0F);
        vertex(maxX, minY, maxZ, 1.0F, 1.0F, 0.0F, -1.0F, 0.0F);
        vertex(minX, minY, maxZ, 0.0F, 1.0F, 0.0F, -1.0F, 0.0F);
        // UP (+Y)
        vertex(minX, maxY, maxZ, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F);
        vertex(maxX, maxY, maxZ, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F);
        vertex(maxX, maxY, minZ, 1.0F, 1.0F, 0.0F, 1.0F, 0.0F);
        vertex(minX, maxY, minZ, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F);
        end();
    }

    default void drawCube(float x, float y, float z, float sizeX, float sizeY, float sizeZ) {
        fillBox(x, y, z, x + sizeX, y + sizeY, z + sizeZ);
    }

    default void drawQuad(@NotNull Vector3f v0, @NotNull Vector3f v1, @NotNull Vector3f v2, @NotNull Vector3f v3) {
        drawQuad(v0, v1, v2, v3, 0.0F, 0.0F, 1.0F, 1.0F);
    }

    default void drawQuad(@NotNull Vector3f v0, @NotNull Vector3f v1, @NotNull Vector3f v2, @NotNull Vector3f v3, float minU, float minV, float maxU, float maxV) {
        Vector3f computedNormal = new Vector3f(v1).sub(v0).cross(new Vector3f(v2).sub(v0)).normalize();
        begin(PrimitiveType.QUADS, VertexLayout.POSITION_TEX_NORMAL);
        vertex(v0.x(), v0.y(), v0.z(), minU, maxV, computedNormal.x(), computedNormal.y(), computedNormal.z());
        vertex(v1.x(), v1.y(), v1.z(), minU, minV, computedNormal.x(), computedNormal.y(), computedNormal.z());
        vertex(v2.x(), v2.y(), v2.z(), maxU, minV, computedNormal.x(), computedNormal.y(), computedNormal.z());
        vertex(v3.x(), v3.y(), v3.z(), maxU, maxV, computedNormal.x(), computedNormal.y(), computedNormal.z());
        end();
    }

    default void drawMesh(@NotNull Mesh mesh) {
        drawMesh(mesh, Color.WHITE);
    }

    default void drawMesh(@NotNull Mesh mesh, @NotNull Color tint) {
        PrimitiveType meshPrimitive = mesh.primitiveType();
        PrimitiveType primitive = meshPrimitive == PrimitiveType.POINTS ? PrimitiveType.LINES : meshPrimitive;
        begin(primitive, VertexLayout.POSITION_COLOR_TEX_NORMAL);
        float[] data = mesh.vertices();
        float tr = tint.r();
        float tg = tint.g();
        float tb = tint.b();
        float ta = tint.a();
        float pointRadius = 1.0F / 128.0F;
        for (int offset = 0; offset < data.length; offset += Mesh.VERTEX_STRIDE) {
            if (meshPrimitive == PrimitiveType.POINTS) {
                emitMeshVertex(data, offset, -pointRadius, 0.0F, 0.0F, tr, tg, tb, ta);
                emitMeshVertex(data, offset, pointRadius, 0.0F, 0.0F, tr, tg, tb, ta);
                emitMeshVertex(data, offset, 0.0F, -pointRadius, 0.0F, tr, tg, tb, ta);
                emitMeshVertex(data, offset, 0.0F, pointRadius, 0.0F, tr, tg, tb, ta);
                emitMeshVertex(data, offset, 0.0F, 0.0F, -pointRadius, tr, tg, tb, ta);
                emitMeshVertex(data, offset, 0.0F, 0.0F, pointRadius, tr, tg, tb, ta);
            } else {
                emitMeshVertex(data, offset, 0.0F, 0.0F, 0.0F, tr, tg, tb, ta);
            }
        }
        end();
    }

    default void drawModel(@NotNull Model model) {
        drawModel(model, Color.WHITE);
    }

    default void drawModel(@NotNull Model model, @NotNull Color tint) {
        for (Mesh mesh : model.meshes()) {
            Material<?> material = model.materials().get(mesh.material());
            if (material == null) {
                continue;
            }
            pushState();
            try {
                bindMaterial(material);
                drawMesh(mesh, tint);
            } finally {
                popState();
            }
        }
    }

    default void perspective(float fov, float aspect, float near, float far) {
        mulMatrix(new Matrix4f().perspective((float) Math.toRadians(fov), aspect, near, far));
    }

    default void ortho(float left, float right, float bottom, float top, float near, float far) {
        mulMatrix(new Matrix4f().ortho(left, right, bottom, top, near, far));
    }

    default void lookAt(@NotNull Vector3f eye, @NotNull Vector3f center, @NotNull Vector3f up) {
        mulMatrix(new Matrix4f().lookAt(eye, center, up));
    }

    private void emitMeshVertex(float @NotNull [] data, int offset, float dx, float dy, float dz, float tr, float tg, float tb, float ta) {
        vertex(
                data[offset] + dx, data[offset + 1] + dy, data[offset + 2] + dz,
                data[offset + 3] * tr, data[offset + 4] * tg, data[offset + 5] * tb, data[offset + 6] * ta,
                data[offset + 7], data[offset + 8],
                data[offset + 9], data[offset + 10], data[offset + 11]
        );
    }

}
