package dev.lucaargolo.nexo.render.model;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.render.BakedMinecraftGraphics3D;
import dev.lucaargolo.nexo.render.MinecraftRenderLayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.ChunkRenderTypeSet;
import net.neoforged.neoforge.client.NamedRenderTypeManager;
import net.neoforged.neoforge.client.RenderTypeGroup;
import net.neoforged.neoforge.client.model.IModelBuilder;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@SideExclusive(Side.CLIENT)
public final class NeoForgeNexoBakedModel<M, U> extends NexoBakedModel<M, U> {

    private final Map<Item, BakedMinecraftGraphics3D> bakedByItem = new ConcurrentHashMap<>();

    public NeoForgeNexoBakedModel(
            @NotNull NexoUnbakedModel<M, U> model,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @NotNull Matrix4f modelTransform,
            boolean ambientOcclusion,
            @NotNull ItemTransforms transforms,
            @NotNull TextureAtlasSprite particle
    ) {
        super(model, textureGetter, modelTransform, ambientOcclusion, transforms, particle);
    }

    @Override
    public @NotNull ChunkRenderTypeSet getRenderTypes(@NotNull BlockState state, @NotNull RandomSource random, @NotNull ModelData data) {
        if (model.type != BlockState.class) {
            return super.getRenderTypes(state, random, data);
        }
        Set<Key<Key.RenderLayer>> layers = new LinkedHashSet<>();
        model.renderer.materials().values().forEach(material -> layers.add(MinecraftRenderLayer.resolve(model.nexo, material)));
        if (layers.isEmpty()) {
            Key<Key.RenderLayer> solid = model.nexo.minecraft().v1211().keys().renderLayer().solid();
            if (solid != null) {
                layers.add(solid);
            }
        }
        List<RenderType> renderTypes = new ArrayList<>(layers.size());
        for (Key<Key.RenderLayer> layer : layers) {
            renderTypes.add(MinecraftRenderLayer.toRenderType(model.nexo, layer));
        }
        return ChunkRenderTypeSet.of(renderTypes);
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(
            @Nullable BlockState state,
            @Nullable Direction side,
            @NotNull RandomSource random,
            @NotNull ModelData data,
            @Nullable RenderType renderType
    ) {
        if (model.type != BlockState.class) {
            return List.of();
        }
        BakedMinecraftGraphics3D graphics = bake(state != null ? model.type.cast(state) : model.base);
        if (renderType == null) {
            return graphics.quads(side);
        }
        List<BakedQuad> result = null;
        for (Key<Key.RenderLayer> layer : graphics.layers()) {
            if (MinecraftRenderLayer.toRenderType(model.nexo, layer) == renderType) {
                List<BakedQuad> quads = graphics.quads(layer, side);
                if (!quads.isEmpty()) {
                    if (result == null) {
                        result = quads;
                    } else {
                        List<BakedQuad> combined = new ArrayList<>(result.size() + quads.size());
                        combined.addAll(result);
                        combined.addAll(quads);
                        result = combined;
                    }
                }
            }
        }
        return result != null ? result : List.of();
    }

    @Override
    public @NotNull List<BakedModel> getRenderPasses(@NotNull ItemStack stack, boolean fabulous) {
        if (model.type == ItemStack.class) {
            // Static baked models are feature-level, so the bake result does not depend on the stack contents.
            BakedMinecraftGraphics3D graphics = bakedByItem.computeIfAbsent(stack.getItem(), ignored -> bake(model.type.cast(stack)));
            Set<Key<Key.RenderLayer>> layers = graphics.layers();
            List<BakedModel> passes = new ArrayList<>(layers.size());
            for (Key<Key.RenderLayer> layer : layers) {
                List<BakedQuad> quads = graphics.allQuads(layer);
                if (quads.isEmpty()) {
                    continue;
                }
                ResourceLocation groupId = NexoMinecraft.rl(layer);
                RenderTypeGroup group = NamedRenderTypeManager.get(groupId);
                if (group.isEmpty()) {
                    group = NamedRenderTypeManager.get(ResourceLocation.withDefaultNamespace("solid"));
                }
                IModelBuilder<?> builder = IModelBuilder.of(ambientOcclusion, usesBlockLight(), isGui3d(), transforms, getOverrides(), particle, group);
                for (BakedQuad quad : quads) {
                    builder.addUnculledFace(quad);
                }
                passes.add(builder.build());
            }
            return List.copyOf(passes);
        } else {
            return super.getRenderPasses(stack, fabulous);
        }
    }

}
