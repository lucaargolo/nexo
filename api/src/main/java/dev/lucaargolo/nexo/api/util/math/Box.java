package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

public record Box(
        double minX,
        double minY,
        double minZ,
        double maxX,
        double maxY,
        double maxZ
) {

    private static final double EPSILON = 1.0e-7;

    public Box {
        if (minX > maxX || minY > maxY || minZ > maxZ) {
            throw new IllegalArgumentException(
                    "Invalid box bounds: (" + minX + ", " + minY + ", " + minZ + ") -> (" + maxX + ", " + maxY + ", " + maxZ + ")"
            );
        }
    }

    public @NotNull Vector3d min() {
        return new Vector3d(this.minX, this.minY, this.minZ);
    }

    public @NotNull Vector3d max() {
        return new Vector3d(this.maxX, this.maxY, this.maxZ);
    }

    public boolean isEmpty() {
        return this.maxX - this.minX <= EPSILON
                || this.maxY - this.minY <= EPSILON
                || this.maxZ - this.minZ <= EPSILON;
    }

    public @NotNull Box offset(double x, double y, double z) {
        if (x == 0.0 && y == 0.0 && z == 0.0) {
            return this;
        }
        return new Box(
                this.minX + x,
                this.minY + y,
                this.minZ + z,
                this.maxX + x,
                this.maxY + y,
                this.maxZ + z
        );
    }

}
