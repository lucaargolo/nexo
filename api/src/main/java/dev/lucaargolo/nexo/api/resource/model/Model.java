package dev.lucaargolo.nexo.api.resource.model;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Mesh;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class Model {

    private final byte @NotNull [] data;
    private final @NotNull List<@NotNull Mesh> meshes;
    private final @NotNull Map<@NotNull String, @NotNull Material<?>> materials;
    private final @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms;
    private final boolean shade;
    private final @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights;

    public Model(
            byte @NotNull [] data,
            @NotNull List<@NotNull Mesh> meshes,
            @NotNull Map<@NotNull String, @NotNull Material<?>> materials,
            @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms,
            boolean shade
    ) {
        this(data, meshes, materials, transforms, shade, Map.of());
    }

    public Model(
            byte @NotNull [] data,
            @NotNull List<@NotNull Mesh> meshes,
            @NotNull Map<@NotNull String, @NotNull Material<?>> materials,
            @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms,
            boolean shade,
            @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights
    ) {
        this.data = Objects.requireNonNull(data, "data").clone();
        this.meshes = List.copyOf(Objects.requireNonNull(meshes, "meshes"));
        Map<String, Material<?>> materialCopy = new LinkedHashMap<>();
        for (Map.Entry<String, Material<?>> entry : Objects.requireNonNull(materials, "materials").entrySet()) {
            materialCopy.put(Objects.requireNonNull(entry.getKey(), "material key"), Objects.requireNonNull(entry.getValue(), "material value"));
        }
        this.materials = Collections.unmodifiableMap(materialCopy);
        for (Mesh mesh : this.meshes) {
            if (!this.materials.containsKey(mesh.material())) {
                throw new IllegalArgumentException("Mesh references unknown material '" + mesh.material() + "'");
            }
        }
        Map<Key<Key.ModelTransform>, Transform> transformCopy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelTransform>, Transform> entry : Objects.requireNonNull(transforms, "transforms").entrySet()) {
            transformCopy.put(Objects.requireNonNull(entry.getKey(), "transform key"), Objects.requireNonNull(entry.getValue(), "transform value"));
        }
        this.transforms = Collections.unmodifiableMap(transformCopy);
        this.shade = shade;
        Map<Key<Key.ModelLight>, Vector3f> lightCopy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelLight>, Vector3f> entry : Objects.requireNonNull(lights, "lights").entrySet()) {
            lightCopy.put(Objects.requireNonNull(entry.getKey(), "light key"), new Vector3f(Objects.requireNonNull(entry.getValue(), "light value")));
        }
        this.lights = Collections.unmodifiableMap(lightCopy);
    }

    public byte @NotNull [] data() {
        return data.clone();
    }

    public @NotNull List<@NotNull Mesh> meshes() {
        return meshes;
    }

    public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
        return materials;
    }

    public @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms() {
        return transforms;
    }

    public boolean shade() {
        return shade;
    }

    public @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights() {
        Map<Key<Key.ModelLight>, Vector3f> copy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelLight>, Vector3f> entry : lights.entrySet()) {
            copy.put(entry.getKey(), new Vector3f(entry.getValue()));
        }
        return Collections.unmodifiableMap(copy);
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Model other)) {
            return false;
        }
        return shade == other.shade
                && Arrays.equals(data, other.data)
                && meshes.equals(other.meshes)
                && materials.equals(other.materials)
                && transforms.equals(other.transforms)
                && lights.equals(other.lights);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(meshes, materials, transforms, shade, lights);
        return 31 * result + Arrays.hashCode(data);
    }

    @Override
    public @NotNull String toString() {
        return "Model[meshes=" + meshes.size() + ", materials=" + materials.size() + ", shade=" + shade + "]";
    }

    public @Nullable Transform transform(@NotNull Key<Key.ModelTransform> key) {
        return transforms.get(key);
    }

    public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
        Vector3f light = lights.get(key);
        return light == null ? null : new Vector3f(light);
    }

    public static @Nullable Model load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, Resource.Type.MODEL, path);
    }

    public static @Nullable Model load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, Resource.Type.MODEL, path, data);
    }

}
