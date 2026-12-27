package dev.lucaargolo.nexo.api.render;

import dev.lucaargolo.nexo.api.render.util.DepthMode;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public interface Graphics3D extends Graphics2D {

    void translate(float x, float y, float z);
    void rotate(float angle, float axisX, float axisY, float axisZ);
    void rotate(@NotNull Vector3f axis, float angle);
    void scale(float x, float y, float z);

    @NotNull Vector3f camera();

    void depthMode(@NotNull DepthMode mode);
    @NotNull DepthMode depthMode();

    void lightmap(float u, float v);
    void normal(float nx, float ny, float nz);
    void normal(@NotNull Vector3f normal);

    void drawLine(
            float x1,
            float y1,
            float z1,
            float x2,
            float y2,
            float z2
    );
    void drawBox(
            float minX,
            float minY,
            float minZ,
            float maxX,
            float maxY,
            float maxZ
    );
    void drawCube(
            float x,
            float y,
            float z,
            float sizeX,
            float sizeY,
            float sizeZ
    );
    void drawQuad(@NotNull Vector3f v0, @NotNull Vector3f v1, @NotNull Vector3f v2, @NotNull Vector3f v3);

    void perspective(float fov, float aspect, float near, float far);
    void ortho(
            float left,
            float right,
            float bottom,
            float top,
            float near,
            float far
    );
    void lookAt(@NotNull Vector3f eye, @NotNull Vector3f center, @NotNull Vector3f up);

}
