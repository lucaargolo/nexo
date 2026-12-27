package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import net.minecraft.world.level.LightLayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftLight {

    private static final @NotNull FloatCurve LINEAR_FALLOFF = FloatCurve.linear(1.0F, 0.0F);

    //TODO: Replace these with proper api provided keys when those are available
    public static final @NotNull Key<Key.LightLayer> BLOCK = Key.create("minecraft", "block");
    public static final @NotNull Key<Key.LightLayer> SKY = Key.create("minecraft", "sky");

    private MinecraftLight() {

    }

    public static int toIntensityEmission(@NotNull Light light) {
        if (light.isEmpty()) {
            return 0;
        }
        int color = light.color();
        float r = ((color >> 16) & 0xFF) / 255.0F;
        float g = ((color >> 8) & 0xFF) / 255.0F;
        float b = (color & 0xFF) / 255.0F;
        float maxChannel = Math.max(r, Math.max(g, b));
        float effective = Math.clamp(light.intensity() * maxChannel, 0.0F, 1.0F);
        return Math.clamp(Math.round(effective * 15.0F), 0, 15);
    }

    public static int toEmission(@NotNull Light light) {
        if (light.isEmpty()) {
            return 0;
        }
        int byIntensity = toIntensityEmission(light);
        int byRadius = Float.isFinite(light.radius()) ? Math.min(15, (int) Math.ceil(light.radius())) : 15;
        return Math.clamp(Math.min(byIntensity, byRadius), 0, 15);
    }

    public static int toBlockEmission(@NotNull Light light) {
        if (light.isEmpty()) {
            return 0;
        }
        if (light.cone() != null && light.cone().outerAngle() < (float) (Math.PI * 0.5)) {
            return 0;
        }
        return toEmission(light);
    }

    public static boolean needsExtendedLight(@NotNull Light light) {
        if (light.isEmpty()) {
            return false;
        }
        if (light.cone() != null || light.area() != null || !light.shadows()) {
            return true;
        }
        int emission = toEmission(light);
        if (light.radius() > emission + 0.5F) {
            return true;
        }
        return !light.falloff().equals(LINEAR_FALLOFF) && light.radius() > 1.5F;
    }

    public static @NotNull Light fromEmission(int level) {
        return Light.minecraft(level);
    }

    public static @Nullable LightLayer toLightLayer(@NotNull Key<Key.LightLayer> key) {
        if (key.equals(BLOCK)) {
            return LightLayer.BLOCK;
        }
        if (key.equals(SKY)) {
            return LightLayer.SKY;
        }
        return null;
    }

}
