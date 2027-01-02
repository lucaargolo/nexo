package dev.lucaargolo.nexo.render.model;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import com.mojang.math.Transformation;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.render.atlas.MinecraftAtlasHandler;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransform;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

@SideExclusive(Side.CLIENT)
public final class NexoUnbakedModel<M, U> implements UnbakedModel {

    final @NotNull NexoMinecraft nexo;
    final @NotNull Class<M> type;
    final @NotNull M base;
    final @NotNull Function<M, U> factory;
    final @NotNull StaticRenderer<Graphics3D, U> renderer;

    public NexoUnbakedModel(
            @NotNull NexoMinecraft nexo,
            @NotNull Class<M> type,
            @NotNull M base,
            @NotNull Function<M, U> factory,
            @NotNull StaticRenderer<Graphics3D, U> renderer
    ) {
        this.nexo = nexo;
        this.type = type;
        this.base = base;
        this.factory = factory;
        this.renderer = renderer;
    }

    @Override
    public @NotNull Collection<ResourceLocation> getDependencies() {
        return List.of();
    }

    @Override
    public void resolveParents(@NotNull Function<ResourceLocation, UnbakedModel> resolver) {}

    @Override
    public @NotNull BakedModel bake(
            @NotNull ModelBaker baker,
            @NotNull Function<net.minecraft.client.resources.model.Material, TextureAtlasSprite> textureGetter,
            @NotNull ModelState modelState
    ) {
        Transformation transformation = modelState.getRotation();
        Matrix4f matrix = transformation.getMatrix();
        return Utils.loadPlatformClass(this.nexo, NexoBakedModel.class,
                this,
                textureGetter,
                matrix,
                renderer.shaded(),
                getItemTransforms(nexo, renderer::transform),
                getParticleSprite(renderer, textureGetter)
        );
    }

    public static @NotNull UnbakedModel builtin(@NotNull NexoMinecraft nexo, @NotNull Renderer<?, ?> renderer) {
        Objects.requireNonNull(nexo, "nexo");
        Objects.requireNonNull(renderer, "renderer");
        return new UnbakedModel() {
            @Override
            public @NotNull Collection<ResourceLocation> getDependencies() {
                return List.of();
            }

            @Override
            public void resolveParents(@NotNull Function<ResourceLocation, UnbakedModel> pResolver) {}

            @Override
            public BakedModel bake(
                    @NotNull ModelBaker pBaker,
                    @NotNull Function<net.minecraft.client.resources.model.Material, TextureAtlasSprite> pSpriteGetter,
                    @NotNull ModelState pState
            ) {
                return new NexoBuiltInModel(nexo, getItemTransforms(nexo, renderer::transform), ItemOverrides.EMPTY, getParticleSprite(renderer, pSpriteGetter), renderer::light);
            }
        };
    }

    public static @NotNull ItemTransforms getItemTransforms(@NotNull NexoMinecraft nexo, @NotNull Function<Key<Key.ModelTransform>, Transform> function) {
        ItemTransform thirdPersonRight = transform(nexo, function, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
        ItemTransform thirdPersonLeft = transform(nexo, function, ItemDisplayContext.THIRD_PERSON_LEFT_HAND);
        ItemTransform firstPersonRight = transform(nexo, function, ItemDisplayContext.FIRST_PERSON_RIGHT_HAND);
        ItemTransform firstPersonLeft = transform(nexo, function, ItemDisplayContext.FIRST_PERSON_LEFT_HAND);
        ItemTransform head = transform(nexo, function, ItemDisplayContext.HEAD);
        ItemTransform gui = transform(nexo, function, ItemDisplayContext.GUI);
        ItemTransform ground = transform(nexo, function, ItemDisplayContext.GROUND);
        ItemTransform fixed = transform(nexo, function, ItemDisplayContext.FIXED);

        if (ItemTransform.NO_TRANSFORM.equals(thirdPersonLeft)) {
            thirdPersonLeft = thirdPersonRight;
        }
        if (ItemTransform.NO_TRANSFORM.equals(firstPersonLeft)) {
            firstPersonLeft = firstPersonRight;
        }

        return new ItemTransforms(thirdPersonLeft, thirdPersonRight, firstPersonLeft, firstPersonRight, head, gui, ground, fixed);
    }

    private static @NotNull TextureAtlasSprite getParticleSprite(
            @NotNull Renderer<?, ?> renderer,
            @NotNull Function<net.minecraft.client.resources.model.Material, TextureAtlasSprite> textureGetter
    ) {
        Material<?> chosen = renderer.material("particle");
        if (chosen == null) {
            for (Material<?> candidate : renderer.materials().values()) {
                if (candidate.location() != null) {
                    chosen = candidate;
                    break;
                }
            }
        }
        if (chosen == null) {
            for (Material<?> candidate : renderer.materials().values()) {
                chosen = candidate;
                break;
            }
        }
        if (chosen == null) {
            return textureGetter.apply(new net.minecraft.client.resources.model.Material(InventoryMenu.BLOCK_ATLAS, MissingTextureAtlasSprite.getLocation()));
        }
        Location location = chosen.location();
        Location spriteLocation;
        if (location != null) {
            spriteLocation = location.withoutExtension();
            if ("minecraft".equals(spriteLocation.namespace()) && spriteLocation.path().startsWith("textures/")) {
                spriteLocation = Location.of(spriteLocation.namespace(), spriteLocation.path().substring("textures/".length()));
            }
        } else {
            spriteLocation = MinecraftAtlasHandler.colorSpriteLocation(chosen.color());
        }
        return textureGetter.apply(new net.minecraft.client.resources.model.Material(InventoryMenu.BLOCK_ATLAS, NexoMinecraft.rl(spriteLocation)));
    }

    private static @NotNull ItemTransform transform(
            @NotNull NexoMinecraft nexo,
            @NotNull Function<Key<Key.ModelTransform>, Transform> function,
            @NotNull ItemDisplayContext context
    ) {
        var transforms = nexo.minecraft().v1211().keys().modelTransform();
        Key<Key.ModelTransform> key = Objects.requireNonNull(switch (context) {
            case NONE -> transforms.none();
            case THIRD_PERSON_LEFT_HAND -> transforms.thirdpersonLefthand();
            case THIRD_PERSON_RIGHT_HAND -> transforms.thirdpersonRighthand();
            case FIRST_PERSON_LEFT_HAND -> transforms.firstpersonLefthand();
            case FIRST_PERSON_RIGHT_HAND -> transforms.firstpersonRighthand();
            case HEAD -> transforms.head();
            case GUI -> transforms.gui();
            case GROUND -> transforms.ground();
            case FIXED -> transforms.fixed();
        });
        Transform transform = function.apply(key);
        return new ItemTransform(new Vector3f(transform.rotation()), new Vector3f(transform.translation()).mul(0.0625F), new Vector3f(transform.scale()));
    }

    public static final class NexoBuiltInModel extends BuiltInModel {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull Function<Key<Key.ModelLight>, @Nullable Vector3f> light;

        private NexoBuiltInModel(
                @NotNull NexoMinecraft nexo,
                @NotNull ItemTransforms transforms,
                @NotNull ItemOverrides overrides,
                @NotNull TextureAtlasSprite particle,
                @NotNull Function<Key<Key.ModelLight>, @Nullable Vector3f> light
        ) {
            super(transforms, overrides, particle, guiLight(nexo, light) == null);
            this.nexo = nexo;
            this.light = light;
        }

        public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
            return light.apply(key);
        }

        public @Nullable Vector3f guiLight() {
            return guiLight(nexo, light);
        }

        private static @Nullable Vector3f guiLight(@NotNull NexoMinecraft nexo, @NotNull Function<Key<Key.ModelLight>, @Nullable Vector3f> light) {
            Key<Key.ModelLight> gui = nexo.minecraft().v1211().keys().modelLight().gui();
            return gui != null ? light.apply(gui) : null;
        }

    }

}
