package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public final class MinecraftRenderLayer {

    public static final @NotNull Key<Key.RenderLayer> SOLID = Key.create("minecraft", "solid");
    public static final @NotNull Key<Key.RenderLayer> CUTOUT = Key.create("minecraft", "cutout");
    public static final @NotNull Key<Key.RenderLayer> CUTOUT_MIPPED = Key.create("minecraft", "cutout_mipped");
    public static final @NotNull Key<Key.RenderLayer> TRANSLUCENT = Key.create("minecraft", "translucent");
    public static final @NotNull Key<Key.RenderLayer> TRIPWIRE = Key.create("minecraft", "tripwire");

    private MinecraftRenderLayer() {

    }

    public static @NotNull Key<Key.RenderLayer> resolve(@Nullable Material<?> material) {
        if (material != null) {
            Key<Key.RenderLayer> explicit = material.layer();
            if (explicit != null) {
                return explicit;
            }
            if (material.blendMode() != BlendMode.DISABLED) {
                return TRANSLUCENT;
            }
        }
        return SOLID;
    }

    public static boolean isKnown(@Nullable Key<Key.RenderLayer> layer) {
        return SOLID.equals(layer)
                || CUTOUT.equals(layer)
                || CUTOUT_MIPPED.equals(layer)
                || TRANSLUCENT.equals(layer)
                || TRIPWIRE.equals(layer);
    }

    public static int rank(@Nullable Key<Key.RenderLayer> layer) {
        if (TRANSLUCENT.equals(layer)) {
            return 2;
        }
        if (CUTOUT.equals(layer) || CUTOUT_MIPPED.equals(layer) || TRIPWIRE.equals(layer)) {
            return 1;
        }
        return 0;
    }

    public static @NotNull RenderType toRenderType(@NotNull Key<Key.RenderLayer> layer) {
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

    public static @Nullable Key<Key.RenderLayer> fromRenderType(@NotNull RenderType renderType) {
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
