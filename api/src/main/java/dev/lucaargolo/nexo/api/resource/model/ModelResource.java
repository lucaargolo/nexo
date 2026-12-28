package dev.lucaargolo.nexo.api.resource.model;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftModelTransforms;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.render.model.Mesh;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.render.model.loader.MinecraftModelLoader;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ModelResource extends Resource<ModelResource> {

    protected @Nullable Model model;

    private final @NotNull Supplier<Model> supplier;

    @ApiStatus.Internal
    public ModelResource(@NotNull Location location, @NotNull Supplier<Model> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public @NotNull Model model() {
        if (model == null) {
            model = Objects.requireNonNull(supplier.get());
        }
        return model;
    }

    @Override
    public final @NotNull Type<ModelResource> type() {
        return Type.MODEL;
    }

    @Override
    public byte @Nullable [] data() {
        return this.model().data();
    }

    public static @NotNull ModelResource full(@NotNull Nexo nexo, @NotNull Location location) {
        return full(nexo, location.withoutExtension(), Material.of(location));
    }

    public static @NotNull ModelResource full(
            @NotNull Nexo nexo,
            @NotNull Location location,
            @NotNull Material<?> material
    ) {
        float[] vertices = MinecraftModelLoader.boxVertices(0, 0, 0, 16, 16, 16);
        MinecraftModelTransforms mcTransforms = nexo.minecraft().modelTransforms();
        Map<Key<Key.ModelTransform>, Transform> transforms = new LinkedHashMap<>();
        putTransform(transforms, mcTransforms.gui(), new Transform(new Vector3f(30, 225, 0), new Vector3f(0, 0, 0), new Vector3f(0.625f, 0.625f, 0.625f)));
        putTransform(transforms, mcTransforms.ground(), new Transform(new Vector3f(0, 0, 0), new Vector3f(0, 3, 0), new Vector3f(0.25f, 0.25f, 0.25f)));
        putTransform(transforms, mcTransforms.fixed(), new Transform(new Vector3f(0, 0, 0), new Vector3f(0, 0, 0), new Vector3f(0.5f, 0.5f, 0.5f)));
        putTransform(transforms, mcTransforms.thirdpersonRighthand(), new Transform(new Vector3f(75, 45, 0), new Vector3f(0, 2.5f, 0), new Vector3f(0.375f, 0.375f, 0.375f)));
        putTransform(transforms, mcTransforms.firstpersonRighthand(), new Transform(new Vector3f(0, 45, 0), new Vector3f(0, 0, 0), new Vector3f(0.4f, 0.4f, 0.4f)));
        putTransform(transforms, mcTransforms.firstpersonLefthand(), new Transform(new Vector3f(0, 225, 0), new Vector3f(0, 0, 0), new Vector3f(0.4f, 0.4f, 0.4f)));
        return new ModelResource(location, () -> new Model(new byte[0], List.of(new Mesh(PrimitiveType.QUADS, "all", vertices)), Map.of("all", material), transforms, true)) {
            @Override
            public boolean resolved() {
                return true;
            }
        };
    }

    private static void putTransform(
            @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms,
            @Nullable Key<Key.ModelTransform> key,
            @NotNull Transform transform
    ) {
        if (key != null) {
            transforms.put(key, transform);
        }
    }


}
