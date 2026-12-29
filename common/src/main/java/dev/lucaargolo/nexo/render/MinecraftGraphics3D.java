package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.util.DepthMode;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public interface MinecraftGraphics3D extends MinecraftGraphics2D, Graphics3D {

    @Override
    default void translate(float x, float y, float z) {
        requireOutsidePrimitive("change the matrix");
        matrixTranslate(x, y, z);
    }

    @Override
    default void rotate(float angle, float axisX, float axisY, float axisZ) {
        requireOutsidePrimitive("change the matrix");
        matrixRotate(angle, axisX, axisY, axisZ);
    }

    @Override
    default void scale(float x, float y, float z) {
        requireOutsidePrimitive("change the matrix");
        matrixScale(x, y, z);
    }

    @Override
    default void depthMode(@NotNull DepthMode mode) {
        requireOutsidePrimitive("change render state");
        state().depth = mode;
    }

    @Override
    default @NotNull DepthMode depthMode() {
        return state().depth;
    }

    @Override
    default void lightmap(float u, float v) {
        requireOutsidePrimitive("change render state");
        state().light = ((int) u) | (((int) v) << 16);
    }

    @Override
    default void normal(float nx, float ny, float nz) {
        requireOutsidePrimitive("change render state");
        state().normal.set(nx, ny, nz);
    }

}
