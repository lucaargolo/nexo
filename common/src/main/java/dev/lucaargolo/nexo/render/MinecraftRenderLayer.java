package dev.lucaargolo.nexo.render;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftRenderLayers;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

@SideExclusive(Side.CLIENT)
public final class MinecraftRenderLayer {

    private MinecraftRenderLayer() {

    }

    public static @NotNull Key<Key.RenderLayer> resolve(@NotNull Nexo nexo, @Nullable Material<?> material) {
        MinecraftRenderLayers layers = nexo.minecraft().renderLayers();
        if (material != null) {
            Key<Key.RenderLayer> explicit = material.layer();
            if (explicit != null) {
                return explicit;
            }
            if (material.blendMode() != BlendMode.DISABLED) {
                return Objects.requireNonNull(layers.translucent());
            }
        }
        return Objects.requireNonNull(layers.solid());
    }

    public static boolean isKnown(@NotNull Nexo nexo, @Nullable Key<Key.RenderLayer> layer) {
        if (layer == null) {
            return false;
        }
        MinecraftRenderLayers layers = nexo.minecraft().renderLayers();
        return layer.equals(layers.solid())
                || layer.equals(layers.cutout())
                || layer.equals(layers.cutoutMipped())
                || layer.equals(layers.translucent())
                || layer.equals(layers.tripwire());
    }

    public static int rank(@NotNull Nexo nexo, @Nullable Key<Key.RenderLayer> layer) {
        if (layer == null) {
            return 0;
        }
        MinecraftRenderLayers layers = nexo.minecraft().renderLayers();
        if (layer.equals(layers.translucent())) {
            return 2;
        }
        if (layer.equals(layers.cutout()) || layer.equals(layers.cutoutMipped()) || layer.equals(layers.tripwire())) {
            return 1;
        }
        return 0;
    }

    public static @NotNull RenderType toRenderType(@NotNull Nexo nexo, @NotNull Key<Key.RenderLayer> layer) {
        MinecraftRenderLayers layers = nexo.minecraft().renderLayers();
        if (layer.equals(layers.cutout())) {
            return RenderType.cutout();
        }
        if (layer.equals(layers.cutoutMipped())) {
            return RenderType.cutoutMipped();
        }
        if (layer.equals(layers.translucent())) {
            return RenderType.translucent();
        }
        if (layer.equals(layers.tripwire())) {
            return RenderType.tripwire();
        }
        return RenderType.solid();
    }

    public static @Nullable Key<Key.RenderLayer> fromRenderType(@NotNull Nexo nexo, @NotNull RenderType renderType) {
        MinecraftRenderLayers layers = nexo.minecraft().renderLayers();
        if (renderType == RenderType.solid()) {
            return layers.solid();
        }
        if (renderType == RenderType.cutout()) {
            return layers.cutout();
        }
        if (renderType == RenderType.cutoutMipped()) {
            return layers.cutoutMipped();
        }
        if (renderType == RenderType.translucent()) {
            return layers.translucent();
        }
        if (renderType == RenderType.tripwire()) {
            return layers.tripwire();
        }
        return null;
    }

}
