package dev.lucaargolo.nexo.render.model;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.render.BakedMinecraftGraphics3D;
import net.fabricmc.fabric.api.renderer.v1.Renderer;
import net.fabricmc.fabric.api.renderer.v1.RendererAccess;
import net.fabricmc.fabric.api.renderer.v1.material.BlendMode;
import net.fabricmc.fabric.api.renderer.v1.material.MaterialFinder;
import net.fabricmc.fabric.api.renderer.v1.material.RenderMaterial;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

@SideExclusive(Side.CLIENT)
public final class FabricNexoBakedModel<M, U> extends NexoBakedModel<M, U> implements FabricBakedModel {

    private final @NotNull Renderer renderer;
    private final @NotNull Map<Key<Key.RenderLayer>, RenderMaterial> materials = new ConcurrentHashMap<>();

    public FabricNexoBakedModel(
            @NotNull NexoUnbakedModel<M, U> model,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @NotNull Matrix4f modelTransform,
            boolean ambientOcclusion,
            @NotNull ItemTransforms transforms,
            @NotNull TextureAtlasSprite particle
    ) {
        super(model, textureGetter, modelTransform, ambientOcclusion, transforms, particle);
        Renderer instance = RendererAccess.INSTANCE.getRenderer();
        if (instance == null) {
            throw new IllegalStateException("Fabric Renderer API is not initialized");
        }
        this.renderer = instance;
    }

    @Override
    public boolean isVanillaAdapter() {
        return false;
    }

    @Override
    public void emitBlockQuads(
            @NotNull BlockAndTintGetter blockView,
            @NotNull BlockState state,
            @NotNull BlockPos pos,
            @NotNull Supplier<RandomSource> randomSupplier,
            @NotNull RenderContext context
    ) {
        if (model.type == BlockState.class) {
            emit(bake(model.type.cast(state)), context);
        } else {
            super.emitBlockQuads(blockView, state, pos, randomSupplier, context);
        }
    }

    @Override
    public void emitItemQuads(
            @NotNull ItemStack stack,
            @NotNull Supplier<RandomSource> randomSupplier,
            @NotNull RenderContext context
    ) {
        if (model.type == ItemStack.class) {
            emit(bake(model.type.cast(stack)), context);
        } else {
            super.emitItemQuads(stack, randomSupplier, context);
        }
    }

    private void emit(@NotNull BakedMinecraftGraphics3D graphics, @NotNull RenderContext context) {
        QuadEmitter emitter = context.getEmitter();
        for (Key<Key.RenderLayer> layer : graphics.layers()) {
            RenderMaterial material = materialFor(layer);
            for (Direction direction : Direction.values()) {
                for (BakedQuad quad : graphics.quads(layer, direction)) {
                    emitter.fromVanilla(quad, material, direction).emit();
                }
            }
            for (BakedQuad quad : graphics.quads(layer, null)) {
                emitter.fromVanilla(quad, material, null).emit();
            }
        }
    }

    private @NotNull RenderMaterial materialFor(@NotNull Key<Key.RenderLayer> layer) {
        return materials.computeIfAbsent(layer, key -> {
            MaterialFinder finder = renderer.materialFinder();
            return finder.clear().blendMode(toBlendMode(model.nexo, key)).find();
        });
    }

    private static @NotNull BlendMode toBlendMode(@NotNull NexoMinecraft nexo, @NotNull Key<Key.RenderLayer> layer) {
        var layers = nexo.minecraft().renderLayers();
        if (layer.equals(layers.cutout())) {
            return BlendMode.CUTOUT;
        }
        if (layer.equals(layers.cutoutMipped())) {
            return BlendMode.CUTOUT_MIPPED;
        }
        if (layer.equals(layers.translucent())) {
            return BlendMode.TRANSLUCENT;
        }
        return BlendMode.SOLID;
    }

}
