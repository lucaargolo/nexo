package dev.lucaargolo.nexo.api.render.model;

import dev.lucaargolo.nexo.api.render.*;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ModelRenderer<U> implements StaticRenderer<Graphics3D, U> {

    private static final float POINT_RADIUS = 1.0F / 128.0F;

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
                    graphics.bindMaterial(material);
                    PrimitiveType primitive = mesh.primitiveType() == PrimitiveType.POINTS ? PrimitiveType.LINES : mesh.primitiveType();
                    graphics.begin(primitive, VertexLayout.POSITION_COLOR_TEX_NORMAL);
                    float[] data = mesh.vertexData();
                    for (int offset = 0; offset < data.length; offset += Mesh.VERTEX_STRIDE) {
                        if (mesh.primitiveType() == PrimitiveType.POINTS) {
                            vertex(graphics, data, offset, -POINT_RADIUS, 0, 0);
                            vertex(graphics, data, offset, POINT_RADIUS, 0, 0);
                            vertex(graphics, data, offset, 0, -POINT_RADIUS, 0);
                            vertex(graphics, data, offset, 0, POINT_RADIUS, 0);
                            vertex(graphics, data, offset, 0, 0, -POINT_RADIUS);
                            vertex(graphics, data, offset, 0, 0, POINT_RADIUS);
                        } else {
                            vertex(graphics, data, offset, 0, 0, 0);
                        }
                    }
                    graphics.end();
                    graphics.popState();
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

    private static void vertex(
            @NotNull Graphics3D graphics,
            float @NotNull [] data,
            int offset,
            float x,
            float y,
            float z
    ) {
        graphics.vertex(
                    data[offset] + x, data[offset + 1] + y, data[offset + 2] + z,
                    data[offset + 3], data[offset + 4], data[offset + 5], data[offset + 6],
                    data[offset + 7], data[offset + 8],
                    data[offset + 9], data[offset + 10], data[offset + 11]
        );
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
