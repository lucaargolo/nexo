package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public final class MinecraftRenderLayer {

    public static final @NotNull Location SOLID = Location.of("minecraft", "solid");
    public static final @NotNull Location CUTOUT = Location.of("minecraft", "cutout");
    public static final @NotNull Location CUTOUT_MIPPED = Location.of("minecraft", "cutout_mipped");
    public static final @NotNull Location TRANSLUCENT = Location.of("minecraft", "translucent");
    public static final @NotNull Location TRIPWIRE = Location.of("minecraft", "tripwire");

    private MinecraftRenderLayer() {

    }

    public static @NotNull Location resolve(@Nullable Material<?> material) {
        if (material != null) {
            Location explicit = material.layer();
            if (explicit != null) {
                return explicit;
            }
            if (material.blendMode() != BlendMode.DISABLED) {
                return TRANSLUCENT;
            }
        }
        return SOLID;
    }

    public static boolean isKnown(@Nullable Location layer) {
        return SOLID.equals(layer)
                || CUTOUT.equals(layer)
                || CUTOUT_MIPPED.equals(layer)
                || TRANSLUCENT.equals(layer)
                || TRIPWIRE.equals(layer);
    }

    public static int rank(@Nullable Location layer) {
        if (TRANSLUCENT.equals(layer)) {
            return 2;
        }
        if (CUTOUT.equals(layer) || CUTOUT_MIPPED.equals(layer) || TRIPWIRE.equals(layer)) {
            return 1;
        }
        return 0;
    }

    public static @NotNull RenderType toRenderType(@NotNull Location layer) {
        if (CUTOUT.equals(layer)) {
            return RenderType.cutout();
        }
        if (CUTOUT_MIPPED.equals(layer)) {
            return RenderType.cutoutMipped();
        }
        if (TRANSLUCENT.equals(layer)) {
            return RenderType.translucent();
        }
        if (TRIPWIRE.equals(layer)) {
            return RenderType.tripwire();
        }
        return RenderType.solid();
    }

    public static @Nullable Location fromRenderType(@NotNull RenderType renderType) {
        if (renderType == RenderType.solid()) {
            return SOLID;
        }
        if (renderType == RenderType.cutout()) {
            return CUTOUT;
        }
        if (renderType == RenderType.cutoutMipped()) {
            return CUTOUT_MIPPED;
        }
        if (renderType == RenderType.translucent()) {
            return TRANSLUCENT;
        }
        if (renderType == RenderType.tripwire()) {
            return TRIPWIRE;
        }
        return null;
    }

}
