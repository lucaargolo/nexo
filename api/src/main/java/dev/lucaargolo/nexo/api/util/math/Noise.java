package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;

public interface Noise {

    double sample(double x, double z);

    double sample(double x, double y, double z);

    static @NotNull Noise simplex(long seed) {
        return new SimplexNoise(seed);
    }

    static @NotNull Noise fbm(@NotNull Noise base, int octaves, double lacunarity, double gain) {
        if (octaves < 1 || !(lacunarity > 0) || !Double.isFinite(lacunarity) || !(gain >= 0 && gain <= 1)) {
            throw new IllegalArgumentException("Expected positive octaves and lacunarity, and gain in [0, 1]");
        }
        if (octaves == 1 || gain == 0) {
            return base;
        }
        double normalization = gain == 1 ? 1.0 / octaves : (1 - gain) / (1 - Math.pow(gain, octaves));
        return new Noise() {

            @Override
            public double sample(double x, double z) {
                double sum = 0;
                double amplitude = normalization;
                for (int i = 0; i < octaves; i++) {
                    sum += amplitude * base.sample(x, z);
                    x *= lacunarity;
                    z *= lacunarity;
                    amplitude *= gain;
                }
                return sum;
            }

            @Override
            public double sample(double x, double y, double z) {
                double sum = 0;
                double amplitude = normalization;
                for (int i = 0; i < octaves; i++) {
                    sum += amplitude * base.sample(x, y, z);
                    x *= lacunarity;
                    y *= lacunarity;
                    z *= lacunarity;
                    amplitude *= gain;
                }
                return sum;
            }

        };
    }

}
