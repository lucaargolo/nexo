package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3i;

public enum Interaction {
    PASS,
    SUCCESS,
    FAIL;

    public static @NotNull Orientation face(@NotNull BlockUnit block, @NotNull Vector3d location) {
        Vector3i pos = block.position();
        if (pos == null) {
            throw new IllegalArgumentException("BlockUnit has no world position");
        }
        return face(pos, location);
    }

    public static @NotNull Orientation face(@NotNull Vector3i pos, @NotNull Vector3d location) {
        double dx = location.x() - (pos.x() + 0.5);
        double dy = location.y() - (pos.y() + 0.5);
        double dz = location.z() - (pos.z() + 0.5);
        double ax = Math.abs(dx);
        double ay = Math.abs(dy);
        double az = Math.abs(dz);
        if (ay >= ax && ay >= az) {
            return dy >= 0.0 ? Orientation.UP : Orientation.DOWN;
        }
        if (ax >= az) {
            return dx >= 0.0 ? Orientation.EAST : Orientation.WEST;
        }
        return dz >= 0.0 ? Orientation.SOUTH : Orientation.NORTH;
    }

}
