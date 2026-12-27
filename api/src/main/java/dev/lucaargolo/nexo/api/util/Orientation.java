package dev.lucaargolo.nexo.api.util;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

public enum Orientation {
    UP(0, 1, 0),
    DOWN(0, -1, 0),
    NORTH(0, 0, -1),
    SOUTH(0, 0, 1),
    EAST(1, 0, 0),
    WEST(-1, 0, 0);

    private final int dx;
    private final int dy;
    private final int dz;

    Orientation(int dx, int dy, int dz) {
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }

    public int dx() {
        return this.dx;
    }

    public int dy() {
        return this.dy;
    }

    public int dz() {
        return this.dz;
    }

    public @NotNull Vector3i normal() {
        return new Vector3i(this.dx, this.dy, this.dz);
    }

    public @NotNull Vector3i offset(@NotNull Vector3i pos) {
        return new Vector3i(pos.x + this.dx, pos.y + this.dy, pos.z + this.dz);
    }

}
