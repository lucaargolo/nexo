package dev.lucaargolo.nexo.api.render;

import dev.lucaargolo.nexo.api.render.shader.Shader;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public interface Graphics2D {

    @NotNull Location DEFAULT_FONT = Location.of("nexo", "fonts/inter");

    void pushMatrix();

    void popMatrix();

    void pushState();

    void popState();

    @NotNull Shader createShader(@NotNull ShaderResource resource);

    void translate(float x, float y);

    void rotate(float angle);

    void scale(float x, float y);

    void mulMatrix(@NotNull Matrix4f matrix);

    @NotNull Matrix4f matrix();

    default void color(float r, float g, float b, float a) {
        color(Color.of(r, g, b, a));
    }

    void color(@NotNull Color color);

    @NotNull Color color();

    void bindMaterial(@NotNull Material<?> material);

    @Nullable Material<?> material();

    void lineWidth(float width);

    float lineWidth();

    void clip(float x, float y, float width, float height);

    void disableClip();

    void scissor(int x, int y, int width, int height);

    void disableScissor();

    default void drawLine(float x1, float y1, float x2, float y2) {
        strokePolyline(new float[][]{{x1, y1}, {x2, y2}}, false);
    }

    default void drawRect(float x, float y, float width, float height) {
        strokePolyline(new float[][]{{x, y}, {x + width, y}, {x + width, y + height}, {x, y + height}}, true);
    }

    default void fillRect(float x, float y, float width, float height) {
        beginShape(PrimitiveType.QUADS);
        shapeVertex(x, y + height, x, y, x + width, y + height);
        shapeVertex(x + width, y + height, x, y, x + width, y + height);
        shapeVertex(x + width, y, x, y, x + width, y + height);
        shapeVertex(x, y, x, y, x + width, y + height);
        end();
    }

    default void drawCircle(float x, float y, float radius) {
        drawEllipse(x, y, radius * 2.0F, radius * 2.0F);
    }

    default void fillCircle(float x, float y, float radius) {
        fillEllipse(x, y, radius * 2.0F, radius * 2.0F);
    }

    default void drawEllipse(float x, float y, float width, float height) {
        strokePolyline(ellipsePoints(x, y, width, height, 32), true);
    }

    default void fillEllipse(float x, float y, float width, float height) {
        beginShape(PrimitiveType.TRIANGLE_FAN);
        shapeVertex(x, y, x - width * 0.5F, y - height * 0.5F, x + width * 0.5F, y + height * 0.5F);
        ellipseVertices(x, y, width, height, 32);
        end();
    }

    default void drawRoundedRect(float x, float y, float width, float height, float radius) {
        float actualRadius = clampRadius(radius, width, height);
        strokePolyline(roundedRectPoints(x, y, width, height, actualRadius), true);
    }

    default void fillRoundedRect(float x, float y, float width, float height, float radius) {
        roundedRect(x, y, width, height, radius, PrimitiveType.TRIANGLE_FAN);
    }

    default void drawPolygon(float @NotNull [] x, float @NotNull [] y) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("A polygon needs matching x/y arrays with at least three points");
        }
        float @NotNull [] @NotNull [] points = new float[x.length][2];
        for (int i = 0; i < x.length; i++) {
            points[i][0] = x[i];
            points[i][1] = y[i];
        }
        strokePolyline(points, true);
    }

    default void fillPolygon(float @NotNull [] x, float @NotNull [] y) {
        polygon(x, y, PrimitiveType.TRIANGLE_FAN);
    }

    default void drawArc(float x, float y, float radius, float startAngle, float endAngle) {
        strokePolyline(arcPoints(x, y, radius, startAngle, endAngle, 32), false);
    }

    default void fillArc(float x, float y, float radius, float startAngle, float endAngle) {
        beginShape(PrimitiveType.TRIANGLE_FAN);
        shapeVertex(x, y, x - radius, y - radius, x + radius, y + radius);
        arcVertices(x, y, radius, startAngle, endAngle, 32, x - radius, y - radius, x + radius, y + radius);
        end();
    }

    void begin(@NotNull PrimitiveType type, @NotNull VertexLayout format);

    void vertex(float @NotNull ... data);

    void end();

    void drawText(@NotNull Text text, float x, float y);

    float textWidth(@NotNull Text text);

    private boolean hasTexture() {
        Material<?> mat = material();
        return mat != null && mat.location() != null;
    }

    private void beginShape(@NotNull PrimitiveType type) {
        begin(type, hasTexture() ? VertexLayout.POSITION_TEX : VertexLayout.POSITION);
    }

    private void shapeVertex(float x, float y, float minX, float minY, float maxX, float maxY) {
        if (!hasTexture()) {
            vertex(x, y, 0.0F);
            return;
        }
        float u = maxX > minX ? (x - minX) / (maxX - minX) : 0.0F;
        float v = maxY > minY ? (y - minY) / (maxY - minY) : 0.0F;
        vertex(x, y, 0.0F, u, v);
    }

    private void strokePolyline(float @NotNull [] @NotNull [] points, boolean closed) {
        int count = points.length;
        if (count < 2) {
            return;
        }
        float half = lineWidth() * 0.5F;
        int segmentCount = closed ? count : count - 1;

        float[] nx = new float[segmentCount];
        float[] ny = new float[segmentCount];
        for (int i = 0; i < segmentCount; i++) {
            float[] a = points[i];
            float[] b = points[(i + 1) % count];
            float dx = b[0] - a[0];
            float dy = b[1] - a[1];
            float length = (float) Math.sqrt(dx * dx + dy * dy);
            if (length > 1.0E-5F) {
                nx[i] = -dy / length;
                ny[i] = dx / length;
            }
        }

        float[] ox = new float[count];
        float[] oy = new float[count];
        for (int j = 0; j < count; j++) {
            int prev = closed ? (j - 1 + count) % count : j - 1;
            boolean hasPrev = prev >= 0;
            boolean hasNext = closed || j < segmentCount;
            if (!hasPrev && !hasNext) {
                continue;
            }
            float pxn = hasPrev ? nx[prev] : 0.0F;
            float pyn = hasPrev ? ny[prev] : 0.0F;
            float qxn = hasNext ? nx[j] : 0.0F;
            float qyn = hasNext ? ny[j] : 0.0F;
            float sx = pxn + qxn;
            float sy = pyn + qyn;
            float slen = (float) Math.sqrt(sx * sx + sy * sy);
            if (slen > 1.0E-5F) {
                float bx = sx / slen;
                float by = sy / slen;
                float dot = Math.max(bx * (hasPrev ? pxn : qxn) + by * (hasPrev ? pyn : qyn), 0.25F);
                float scale = half / dot;
                ox[j] = bx * scale;
                oy[j] = by * scale;
            } else {
                float n = hasPrev ? pxn : qxn;
                float m = hasPrev ? pyn : qyn;
                ox[j] = n * half;
                oy[j] = m * half;
            }
        }

        begin(PrimitiveType.QUADS, VertexLayout.POSITION);
        for (int i = 0; i < segmentCount; i++) {
            float[] a = points[i];
            float[] b = points[(i + 1) % count];
            float ax = a[0] + ox[i];
            float ay = a[1] + oy[i];
            float bx0 = a[0] - ox[i];
            float by0 = a[1] - oy[i];
            float cx = b[0] + ox[(i + 1) % count];
            float cy = b[1] + oy[(i + 1) % count];
            float dx0 = b[0] - ox[(i + 1) % count];
            float dy0 = b[1] - oy[(i + 1) % count];
            vertex(ax, ay, 0.0F);
            vertex(bx0, by0, 0.0F);
            vertex(dx0, dy0, 0.0F);
            vertex(cx, cy, 0.0F);
        }
        end();
    }

    private void ellipseVertices(float x, float y, float width, float height, int segments) {
        float radiusX = width * 0.5F;
        float radiusY = height * 0.5F;
        float minX = x - radiusX;
        float minY = y - radiusY;
        float maxX = x + radiusX;
        float maxY = y + radiusY;
        for (int i = 0; i <= segments; i++) {
            double angle = Math.PI * 2.0 * i / segments;
            shapeVertex(x + (float) Math.cos(angle) * radiusX, y + (float) Math.sin(angle) * radiusY, minX, minY, maxX, maxY);
        }
    }

    private void roundedRect(float x, float y, float width, float height, float radius, @NotNull PrimitiveType type) {
        float actualRadius = clampRadius(radius, width, height);
        beginShape(type);
        if (type == PrimitiveType.TRIANGLE_FAN) {
            shapeVertex(x + width * 0.5F, y + height * 0.5F, x, y, x + width, y + height);
        }
        arcVertices(x + width - actualRadius, y + actualRadius, actualRadius, -90.0F, 0.0F, 8, x, y, x + width, y + height);
        arcVertices(x + width - actualRadius, y + height - actualRadius, actualRadius, 0.0F, 90.0F, 8, x, y, x + width, y + height);
        arcVertices(x + actualRadius, y + height - actualRadius, actualRadius, 90.0F, 180.0F, 8, x, y, x + width, y + height);
        arcVertices(x + actualRadius, y + actualRadius, actualRadius, 180.0F, 270.0F, 8, x, y, x + width, y + height);
        if (type == PrimitiveType.TRIANGLE_FAN) {
            shapeVertex(x + width - actualRadius, y, x, y, x + width, y + height);
        }
        end();
    }

    private void polygon(float @NotNull [] x, float @NotNull [] y, @NotNull PrimitiveType type) {
        if (x.length != y.length || x.length < 3) {
            throw new IllegalArgumentException("A polygon needs matching x/y arrays with at least three points");
        }
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        for (int i = 0; i < x.length; i++) {
            minX = Math.min(minX, x[i]);
            minY = Math.min(minY, y[i]);
            maxX = Math.max(maxX, x[i]);
            maxY = Math.max(maxY, y[i]);
        }
        beginShape(type);
        for (int i = 0; i < x.length; i++) {
            shapeVertex(x[i], y[i], minX, minY, maxX, maxY);
        }
        if (type == PrimitiveType.TRIANGLE_FAN) {
            shapeVertex(x[0], y[0], minX, minY, maxX, maxY);
        }
        end();
    }

    private void arcVertices(float x, float y, float radius, float startAngle, float endAngle, int segments, float minX, float minY, float maxX, float maxY) {
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(startAngle + (endAngle - startAngle) * i / segments);
            shapeVertex(x + (float) Math.cos(angle) * radius, y + (float) Math.sin(angle) * radius, minX, minY, maxX, maxY);
        }
    }

    private static float @NotNull [] @NotNull [] ellipsePoints(float x, float y, float width, float height, int segments) {
        float radiusX = width * 0.5F;
        float radiusY = height * 0.5F;
        float @NotNull [] @NotNull [] points = new float[segments][2];
        for (int i = 0; i < segments; i++) {
            double angle = Math.PI * 2.0 * i / segments;
            points[i][0] = x + (float) Math.cos(angle) * radiusX;
            points[i][1] = y + (float) Math.sin(angle) * radiusY;
        }
        return points;
    }

    private static float @NotNull [] @NotNull [] roundedRectPoints(float x, float y, float width, float height, float radius) {
        int cornerSegments = 8;
        float @NotNull [] @NotNull [] points = new float[cornerSegments * 4 + 4][2];
        int index = 0;
        index = arcPoints(points, index, x + width - radius, y + radius, radius, -90.0F, 0.0F, cornerSegments);
        index = arcPoints(points, index, x + width - radius, y + height - radius, radius, 0.0F, 90.0F, cornerSegments);
        index = arcPoints(points, index, x + radius, y + height - radius, radius, 90.0F, 180.0F, cornerSegments);
        arcPoints(points, index, x + radius, y + radius, radius, 180.0F, 270.0F, cornerSegments);
        return points;
    }

    private static float @NotNull [] @NotNull [] arcPoints(float x, float y, float radius, float startAngle, float endAngle, int segments) {
        float @NotNull [] @NotNull [] points = new float[segments + 1][2];
        arcPoints(points, 0, x, y, radius, startAngle, endAngle, segments);
        return points;
    }

    private static int arcPoints(float @NotNull [] @NotNull [] points, int index, float x, float y, float radius, float startAngle, float endAngle, int segments) {
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(startAngle + (endAngle - startAngle) * i / segments);
            points[index][0] = x + (float) Math.cos(angle) * radius;
            points[index][1] = y + (float) Math.sin(angle) * radius;
            index++;
        }
        return index;
    }

    private static float clampRadius(float radius, float width, float height) {
        return Math.max(0.0F, Math.min(radius, Math.min(Math.abs(width), Math.abs(height)) * 0.5F));
    }

}
