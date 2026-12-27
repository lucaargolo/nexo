package dev.lucaargolo.nexo.api.render.model;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.render.model.loader.GltfModelLoader;
import dev.lucaargolo.nexo.api.render.model.loader.MinecraftModelLoader;
import dev.lucaargolo.nexo.api.render.model.loader.ModelLoader;
import dev.lucaargolo.nexo.api.render.model.loader.ObjModelLoader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public record Model(
        byte @NotNull [] data,
        @NotNull List<@NotNull Mesh> meshes,
        @NotNull Map<@NotNull String, @NotNull Material<?>> materials,
        @NotNull Map<@NotNull Key<Key.ModelTransform>, @NotNull Transform> transforms,
        boolean shade,
        @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights
) {

    private static final @NotNull List<ModelLoader> LOADERS = new CopyOnWriteArrayList<>();

    static {
        registerLoader(new MinecraftModelLoader());
        registerLoader(new ObjModelLoader());
        registerLoader(new GltfModelLoader());
    }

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
            materialCopy.put(
                    Objects.requireNonNull(entry.getKey(), "material key"),
                    Objects.requireNonNull(entry.getValue(), "material value")
            );
        }
        this.materials = Collections.unmodifiableMap(materialCopy);
        for (Mesh mesh : this.meshes) {
            if (!this.materials.containsKey(mesh.material())) {
                throw new IllegalArgumentException("Mesh references unknown material '" + mesh.material() + "'");
            }
        }
        Map<Key<Key.ModelTransform>, Transform> transformCopy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelTransform>, Transform> entry : Objects.requireNonNull(transforms, "transforms").entrySet()) {
            transformCopy.put(
                    Objects.requireNonNull(entry.getKey(), "transform key"),
                    Objects.requireNonNull(entry.getValue(), "transform value")
            );
        }
        this.transforms = Collections.unmodifiableMap(transformCopy);
        this.shade = shade;
        Map<Key<Key.ModelLight>, Vector3f> lightCopy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelLight>, Vector3f> entry : Objects.requireNonNull(lights, "lights").entrySet()) {
            lightCopy.put(
                    Objects.requireNonNull(entry.getKey(), "light key"),
                    new Vector3f(Objects.requireNonNull(entry.getValue(), "light value"))
            );
        }
        this.lights = Collections.unmodifiableMap(lightCopy);
    }

    @Override
    public byte @NotNull [] data() {
        return data.clone();
    }

    @Override
    public @NotNull Map<@NotNull Key<Key.ModelLight>, @NotNull Vector3f> lights() {
        Map<Key<Key.ModelLight>, Vector3f> copy = new LinkedHashMap<>();
        for (Map.Entry<Key<Key.ModelLight>, Vector3f> entry : lights.entrySet()) {
            copy.put(entry.getKey(), new Vector3f(entry.getValue()));
        }
        return Collections.unmodifiableMap(copy);
    }

    public @Nullable Transform transform(@NotNull Key<Key.ModelTransform> key) {
        return transforms.get(key);
    }

    public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
        Vector3f light = lights.get(key);
        return light == null ? null : new Vector3f(light);
    }

    public static @Nullable Model load(@NotNull Nexo nexo, @NotNull Location path) {
        Model model = loadResource(nexo, path);
        if (model != null) {
            return model;
        }

        if (!path.path().contains("models/")) {
            model = loadResource(nexo, path.withPathPrefix("models/"));
            if (model != null) {
                return model;
            }
        }

        nexo.getLogger().debug("Could not find model for location {}", path);
        return null;
    }

    public static @Nullable Model load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        for (ModelLoader loader : LOADERS) {
            if (!loader.supports(path)) {
                continue;
            }
            Model model = load(loader, nexo, path, data);
            if (model != null) {
                return model;
            }
        }
        return null;
    }

    public static void registerLoader(@NotNull ModelLoader loader) {
        LOADERS.add(loader);
    }

    private static @Nullable Model loadResource(@NotNull Nexo nexo, @NotNull Location path) {
        for (ModelLoader loader : LOADERS) {
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = nexo.loadResource(resolvedPath);
                if (data == null) {
                    continue;
                }
                Model model = load(loader, nexo, resolvedPath, data);
                if (model != null) {
                    return model;
                }
            }
        }
        return null;
    }

    private static @Nullable Model load(
            @NotNull ModelLoader loader,
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data
    ) {
        try {
            return loader.load(nexo, path, data);
        } catch (Exception e) {
            nexo.getLogger().error("Failed to parse model {} with {}", path, loader.getClass().getSimpleName(), e);
            return null;
        }
    }
}
