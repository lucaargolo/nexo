package dev.lucaargolo.nexo.api.util.math;

record SimplexNoise(long seed) implements Noise {

    private static final double SKEW = (Math.sqrt(3) - 1) / 2;
    private static final double UNSKEW = (3 - Math.sqrt(3)) / 6;

    @Override
    public double sample(double x, double z) {
        double skew = (x + z) * SKEW;
        long i = (long) Math.floor(x + skew), k = (long) Math.floor(z + skew);
        double offset = (i + k) * UNSKEW;
        double dx = x - i + offset, dz = z - k + offset;
        int u = dx > dz ? 1 : 0, v = 1 - u;
        double value = corner(i, 0, k, dx, 0, dz, 0.5)
                + corner(i + u, 0, k + v, dx - u + UNSKEW, 0, dz - v + UNSKEW, 0.5)
                + corner(i + 1, 0, k + 1, dx - 1 + 2 * UNSKEW, 0, dz - 1 + 2 * UNSKEW, 0.5);
        return Math.clamp(70 * value, -1, 1);
    }

    @Override
    public double sample(double x, double y, double z) {
        double skew = (x + y + z) / 3;
        long i = (long) Math.floor(x + skew), j = (long) Math.floor(y + skew), k = (long) Math.floor(z + skew);
        double offset = (i + j + k) / 6.0;
        double dx = x - i + offset, dy = y - j + offset, dz = z - k + offset;
        int xy = dx >= dy ? 1 : 0, xz = dx >= dz ? 1 : 0, yz = dy >= dz ? 1 : 0;
        int x1 = xy & xz, y1 = (1 - xy) & yz, z1 = (1 - xz) & (1 - yz);
        int x2 = xy | xz, y2 = (1 - xy) | yz, z2 = (1 - xz) | (1 - yz);
        double value = corner(i, j, k, dx, dy, dz, 0.6)
                + corner(i + x1, j + y1, k + z1, dx - x1 + 1.0 / 6, dy - y1 + 1.0 / 6, dz - z1 + 1.0 / 6, 0.6)
                + corner(i + x2, j + y2, k + z2, dx - x2 + 1.0 / 3, dy - y2 + 1.0 / 3, dz - z2 + 1.0 / 3, 0.6)
                + corner(i + 1, j + 1, k + 1, dx - 0.5, dy - 0.5, dz - 0.5, 0.6);
        return Math.clamp(32 * value, -1, 1);
    }

    private double corner(
            long i,
            long j,
            long k,
            double x,
            double y,
            double z,
            double radius
    ) {
        double weight = radius - x * x - y * y - z * z;
        if (weight <= 0) {
            return 0;
        }
        long hash = seed + i * 0x9E3779B97F4A7C15L + j * 0xC2B2AE3D27D4EB4FL + k * 0x165667B19E3779F9L;
        hash = (hash ^ (hash >>> 30)) * 0xBF58476D1CE4E5B9L;
        hash = (hash ^ (hash >>> 27)) * 0x94D049BB133111EBL;
        int gradient = (int) ((hash ^ (hash >>> 31)) & 0x7FFFFFFF) % 12;
        double a = gradient < 8 ? x : y;
        double b = gradient < 4 ? y : z;
        weight *= weight;
        return weight * weight * (((gradient & 1) == 0 ? a : -a) + ((gradient & 2) == 0 ? b : -b));
    }
}
