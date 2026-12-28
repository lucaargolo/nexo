package dev.lucaargolo.nexo.render.model;

import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.render.BakedMinecraftGraphics3D;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

@SideExclusive(Side.CLIENT)
public abstract class NexoBakedModel<M, U> implements BakedModel {

    protected final @NotNull NexoUnbakedModel<M, U> model;
    protected final @NotNull Function<Material, TextureAtlasSprite> textureGetter;
    protected final @NotNull Matrix4f modelTransform;
    protected final boolean ambientOcclusion;
    protected final @NotNull ItemTransforms transforms;
    protected final @NotNull TextureAtlasSprite particle;

    /*
     * BlockState is immutable and fully describes the value passed to a static block renderer. The
     * cache belongs to this baked-model instance, so it is discarded with the texture/model reload
     * that created the instance. ItemStack values remain uncached because their mutable components
     * can change while the same stack is rendered.
     */
    private final @NotNull Map<BlockState, BakedMinecraftGraphics3D> bakedByState = new ConcurrentHashMap<>();

    public NexoBakedModel(
            @NotNull NexoUnbakedModel<M, U> model,
            @NotNull Function<Material, TextureAtlasSprite> textureGetter,
            @NotNull Matrix4f modelTransform,
            boolean ambientOcclusion,
            @NotNull ItemTransforms transforms,
            @NotNull TextureAtlasSprite particle
    ) {
        this.model = model;
        this.textureGetter = textureGetter;
        this.modelTransform = new Matrix4f(modelTransform);
        this.ambientOcclusion = ambientOcclusion;
        this.transforms = transforms;
        this.particle = particle;
    }

    @Override
    public final @NotNull ItemTransforms getTransforms() {
        return transforms;
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(
            @Nullable BlockState state,
            @Nullable Direction side,
            @NotNull RandomSource random
    ) {
        if (model.type == BlockState.class) {
            return bake(state != null ? model.type.cast(state) : model.base).quads(side);
        }
        return List.of();
    }

    @Override
    public final boolean useAmbientOcclusion() {
        return ambientOcclusion;
    }

    @Override
    public final boolean isGui3d() {
        return true;
    }

    @Override
    public final boolean usesBlockLight() {
        return guiLight() == null;
    }

    @Override
    public final boolean isCustomRenderer() {
        return false;
    }

    @Override
    public final @NotNull TextureAtlasSprite getParticleIcon() {
        return particle;
    }

    @Override
    public final @NotNull ItemOverrides getOverrides() {
        return ItemOverrides.EMPTY;
    }

    public final @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
        return model.renderer.light(key);
    }

    public final @Nullable Vector3f guiLight() {
        Key<Key.ModelLight> gui = model.nexo.minecraft().modelLights().gui();
        return gui != null ? model.renderer.light(gui) : null;
    }

    protected final @NotNull BakedMinecraftGraphics3D bake(@NotNull M value) {
        if (model.type == BlockState.class && value instanceof BlockState state) {
            return bakedByState.computeIfAbsent(state, ignored -> bakeUncached(value));
        }
        return bakeUncached(value);
    }

    private @NotNull BakedMinecraftGraphics3D bakeUncached(@NotNull M value) {
        Key<Key.ModelLight> blockKey = model.nexo.minecraft().modelLights().block();
        Vector3f blockLight = model.type == BlockState.class && blockKey != null ? model.renderer.light(blockKey) : null;
        return BakedMinecraftGraphics3D.bake(
                model.nexo,
                model.renderer,
                model.factory.apply(value),
                textureGetter,
                modelTransform,
                blockLight
        );
    }
}
