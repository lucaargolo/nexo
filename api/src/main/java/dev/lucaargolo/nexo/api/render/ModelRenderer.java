package dev.lucaargolo.nexo.api.render;

import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ModelRenderer<U> implements StaticRenderer<Graphics3D, U> {

    private final @NotNull ModelResource resource;
    private @Nullable CompiledModel compiled;

    public ModelRenderer(@NotNull ModelResource resource) {
        this.resource = resource;
    }

    private @NotNull CompiledModel compiled() {
        if (compiled == null) {
            Model model = this.resource.model();
            List<DrawCall<Graphics3D>> calls = new ArrayList<>(model.meshes().size());
            for (Mesh mesh : model.meshes()) {
                Material<?> material = model.materials().get(mesh.material());
                if (material == null) {
                    throw new IllegalArgumentException("Mesh references unknown material '" + mesh.material() + "'");
                }
                calls.add(graphics -> {
                    graphics.pushState();
                    try {
                        graphics.bindMaterial(material);
                        graphics.drawMesh(mesh);
                    } finally {
                        graphics.popState();
                    }
                });
            }
            compiled = new CompiledModel(calls, model.materials(), model.transforms(), model.shade(), model.lights());
        }
        return compiled;
    }

    @Override
    public @NotNull List<@NotNull DrawCall<Graphics3D>> calls(@NotNull U unit) {
        return compiled().calls();
    }

    @Override
    public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
        return compiled().materials();
    }

    @Override
    public @NotNull Transform transform(@NotNull Key<Key.ModelTransform> key) {
        Transform transform = compiled().transform(key);
        if (transform != null) {
            return transform;
        }
        return new Transform(new Vector3f(), new Vector3f(), new Vector3f(1.0F, 1.0F, 1.0F));
    }

    @Override
    public boolean resolved() {
        return this.resource.resolved();
    }

    @Override
    public boolean shaded() {
        return compiled().shade();
    }

    @Override
    public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
        Vector3f light = compiled().light(key);
        return light == null ? null : new Vector3f(light);
    }

    private record CompiledModel(
            @NotNull List<@NotNull DrawCall<Graphics3D>> calls,
            @NotNull Map<@NotNull String, @NotNull Material<?>> materials,
            @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms,
            boolean shade,
            @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights
    ) {

        public @Nullable Transform transform(@NotNull Key<Key.ModelTransform> key) {
            return transforms.get(key);
        }

        public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
            return lights.get(key);
        }
    }
}
