package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.render.util.*;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@SideExclusive(Side.CLIENT)
public interface MinecraftGraphics2D extends Graphics2D {

    int NO_LIGHT_OVERRIDE = Integer.MIN_VALUE;

    @Override
    default void translate(float x, float y) {
        requireOutsidePrimitive("change the matrix");
        matrixTranslate(x, y, 0.0F);
    }

    @Override
    default void rotate(float angle) {
        requireOutsidePrimitive("change the matrix");
        matrixRotate(angle, 0.0F, 0.0F, 1.0F);
    }

    @Override
    default void scale(float x, float y) {
        requireOutsidePrimitive("change the matrix");
        matrixScale(x, y, 1.0F);
    }

    @Override
    default void mulMatrix(@NotNull Matrix4f matrix) {
        requireOutsidePrimitive("change the matrix");
        matrixMul(matrix);
    }

    @Override
    default @NotNull Matrix4f matrix() {
        return matrixGet();
    }

    @Override
    default void color(@NotNull Color color) {
        requireOutsidePrimitive("change render state");
        state().color = color;
    }

    @Override
    default @NotNull Color color() {
        return state().color;
    }

    @Override
    default @Nullable Material<?> material() {
        return state().material;
    }

    @Override
    default void lineWidth(float width) {
        requireOutsidePrimitive("change render state");
        if (width <= 0.0F) {
            throw new IllegalArgumentException("Line width must be positive");
        }
        state().width = width;
    }

    @Override
    default float lineWidth() {
        return state().width;
    }

    @Override
    default void clip(float x, float y, float width, float height) {
        throw unsupported("clip regions");
    }

    @Override
    default void disableClip() {}

    @Override
    default void scissor(int x, int y, int width, int height) {
        throw unsupported("scissor regions");
    }

    @Override
    default void disableScissor() {}

    State state();

    PrimitiveType primitive();

    void matrixTranslate(float x, float y, float z);

    void matrixRotate(float angle, float axisX, float axisY, float axisZ);

    void matrixScale(float x, float y, float z);

    void matrixMul(@NotNull Matrix4f matrix);

    @NotNull Matrix4f matrixGet();

    void begin(@NotNull PrimitiveType type, @NotNull VertexLayout format);

    void vertex(float @NotNull ... data);

    void end();

    default @Nullable Location texture() {
        Material<?> material = state().material;
        return material != null ? material.location() : null;
    }

    default @Nullable Shader shader() {
        Material<?> material = state().material;
        return material != null ? material.shader() : null;
    }

    default @NotNull BlendMode blendMode() {
        Material<?> material = state().material;
        return material != null ? material.blendMode() : BlendMode.DISABLED;
    }

    default @NotNull CullMode cullMode() {
        Material<?> material = state().material;
        return material != null ? material.cullMode() : defaultCullMode();
    }

    default @NotNull CullMode defaultCullMode() {
        return CullMode.BACK;
    }

    default void requireOutsidePrimitive(@NotNull String operation) {
        if (primitive() != null) {
            throw new IllegalStateException("Cannot " + operation + " inside begin/end");
        }
    }

    static @NotNull UnsupportedOperationException unsupported(@NotNull String operation) {
        return new UnsupportedOperationException("Minecraft rendering does not support " + operation);
    }

    final class State {

        @Nullable Material<?> material;
        @NotNull Color color = Color.WHITE;
        float width = 1.0F;

        DepthMode depth = DepthMode.ENABLED;
        int light = NO_LIGHT_OVERRIDE;

        Vector3f normal = new Vector3f(0.0F, 1.0F, 0.0F);

        State() {}

        State(@NotNull State other) {
            material = other.material;
            color = other.color;
            width = other.width;
            depth = other.depth;
            light = other.light;
            normal = new Vector3f(other.normal);
        }

    }
}
