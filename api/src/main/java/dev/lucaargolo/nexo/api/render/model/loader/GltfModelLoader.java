package dev.lucaargolo.nexo.api.render.model.loader;

import de.javagl.jgltf.model.*;
import de.javagl.jgltf.model.io.GltfAsset;
import de.javagl.jgltf.model.io.GltfAssetReader;
import de.javagl.jgltf.model.io.GltfReference;
import de.javagl.jgltf.model.io.v2.GltfAssetV2;
import de.javagl.jgltf.model.v2.MaterialModelV2;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.model.Mesh;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.render.model.ModelResources;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.render.util.CullMode;
import dev.lucaargolo.nexo.api.render.util.LayerMode;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.*;

public final class GltfModelLoader implements ModelLoader {

    private static final @NotNull String DEFAULT_MATERIAL = "default";

    @Override
    public boolean supports(@NotNull Location path) {
        String value = path.path().toLowerCase(Locale.ROOT);
        return value.endsWith(".gltf") || value.endsWith(".glb");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".gltf", ".glb");
    }

    @Override
    public @NotNull Model load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception {
        GltfAssetReader reader = new GltfAssetReader();
        GltfAsset asset = reader.readWithoutReferences(new ByteArrayInputStream(data));
        if (!(asset instanceof GltfAssetV2)) {
            throw new IllegalArgumentException("Only glTF 2.0 assets are supported");
        }
        Set<String> externalImageUris = new HashSet<>();
        for (GltfReference reference : asset.getReferences()) {
            Location resource = ModelResources.resolve(path, reference.getUri());
            byte[] referencedData = nexo.loadResource(resource);
            if (referencedData == null) {
                if (reference.getName().startsWith("image")) {
                    externalImageUris.add(reference.getUri());
                    reference.getTarget().accept(ByteBuffer.allocate(0));
                    continue;
                }
                throw new IllegalArgumentException("Missing glTF " + reference.getName() + ": " + resource);
            }
            reference.getTarget().accept(ByteBuffer.wrap(referencedData).order(ByteOrder.LITTLE_ENDIAN));
        }
        GltfModel gltf = GltfModels.create(asset);

        IdentityHashMap<MaterialModel, String> materialKeys = new IdentityHashMap<>();
        IdentityHashMap<ImageModel, Pair<Location, ?>> imageLocations = new IdentityHashMap<>();
        Map<String, Material<?>> materials = createMaterials(
                path, gltf, materialKeys, imageLocations, externalImageUris
        );

        List<Mesh> meshes = new ArrayList<>();
        for (NodeModel node : sceneNodes(asset, gltf)) {
            appendNodeMeshes(node, materialKeys, meshes);
        }
        if (meshes.isEmpty()) {
            throw new IllegalArgumentException("glTF contains no renderable mesh primitives");
        }
        return new Model(data, meshes, materials, Map.of(), true);
    }

    private static @NotNull List<NodeModel> sceneNodes(@NotNull GltfAsset asset, @NotNull GltfModel model) {
        List<SceneModel> scenes = model.getSceneModels();
        if (!scenes.isEmpty()) {
            int scene = 0;
            if (asset instanceof GltfAssetV2 assetV2 && assetV2.getGltf().getScene() != null) {
                scene = assetV2.getGltf().getScene();
            }
            if (scene < 0 || scene >= scenes.size()) {
                throw new IllegalArgumentException("Invalid default glTF scene: " + scene);
            }
            return flatten(scenes.get(scene).getNodeModels());
        }
        List<NodeModel> roots = model.getNodeModels().stream().filter(node -> node.getParent() == null).toList();
        return flatten(roots);
    }

    private static @NotNull List<NodeModel> flatten(@NotNull List<NodeModel> roots) {
        List<NodeModel> result = new ArrayList<>();
        for (NodeModel root : roots) {
            appendNode(root, result);
        }
        return result;
    }

    private static void appendNode(@NotNull NodeModel node, @NotNull List<NodeModel> result) {
        result.add(node);
        for (NodeModel child : node.getChildren()) {
            appendNode(child, result);
        }
    }

    private static @NotNull Map<String, Material<?>> createMaterials(
            @NotNull Location modelPath,
            @NotNull GltfModel gltf,
            @NotNull Map<MaterialModel, String> materialKeys,
            @NotNull Map<ImageModel, Pair<Location, ?>> imageLocations,
            @NotNull Set<String> externalImageUris
    ) {
        Map<String, Material<?>> result = new LinkedHashMap<>();
        List<MaterialModel> source = gltf.getMaterialModels();
        for (int i = 0; i < source.size(); i++) {
            MaterialModel material = source.get(i);
            String name = material.getName() == null || material.getName().isBlank()
                    ? "material_" + i
                    : material.getName();
            if (result.containsKey(name)) {
                int suffix = 2;
                while (result.containsKey(name + "_" + suffix)) {
                    suffix++;
                }
                name += "_" + suffix;
            }
            materialKeys.put(material, name);
            if (material instanceof MaterialModelV2 pbr) {
                Pair<Location, ?> texture = textureLocation(modelPath, pbr.getBaseColorTexture(), gltf, imageLocations, externalImageUris);
                float[] factor = pbr.getBaseColorFactor().clone();
                CullMode cull = pbr.isDoubleSided() ? CullMode.DISABLED : CullMode.BACK;
                LayerMode layer = switch (pbr.getAlphaMode()) {
                    case OPAQUE -> LayerMode.SOLID;
                    case MASK -> LayerMode.CUTOUT;
                    case BLEND -> LayerMode.TRANSLUCENT;
                };
                BlendMode blend = layer == LayerMode.TRANSLUCENT ? BlendMode.ALPHA : BlendMode.DISABLED;
                if (texture != null) {
                    result.put(name, new Material<>(texture, factor, cull, blend, layer));
                } else {
                    result.put(name, new Material<Void>(null, factor, cull, blend, layer));
                }
            } else {
                result.put(name, Material.untextured());
            }
        }
        result.putIfAbsent(DEFAULT_MATERIAL, Material.untextured());
        return result;
    }

    private static @Nullable Pair<Location, ?> textureLocation(
            @NotNull Location modelPath,
            @Nullable TextureModel texture,
            @NotNull GltfModel gltf,
            @NotNull Map<ImageModel, Pair<Location, ?>> locations,
            @NotNull Set<String> externalImageUris
    ) {
        if (texture == null) {
            return null;
        }
        ImageModel image = texture.getImageModel();
        Pair<Location, ?> existing = locations.get(image);
        if (existing != null) {
            return existing;
        }
        String uri = image.getUri();
        ByteBuffer imageData = image.getImageData();
        if ((uri != null && externalImageUris.contains(uri)) || imageData == null || !imageData.hasRemaining()) {
            if (uri == null || uri.isBlank()) {
                throw new IllegalArgumentException("glTF texture has no image data");
            }
            Location resolved = ModelResources.resolve(modelPath, uri).withoutExtension();
            if (resolved.path().startsWith("textures/")) {
                resolved = Location.of(resolved.namespace(), resolved.path().substring("textures/".length()));
            }
            Pair<Location, Location> external = new Pair<>(resolved, resolved);
            locations.put(image, external);
            return external;
        }
        byte[] bytes = new byte[imageData.remaining()];
        imageData.get(bytes);
        int imageIndex = gltf.getImageModels().indexOf(image);
        Location location = modelPath.withoutExtension().withPathSuffix("/textures/image_" + imageIndex);
        Pair<Location, byte[]> pair = new Pair<>(location, bytes);
        locations.put(image, pair);
        return pair;
    }

    private static void appendNodeMeshes(
            @NotNull NodeModel node,
            @NotNull Map<MaterialModel, String> materialKeys,
            @NotNull List<Mesh> meshes
    ) {
        Matrix4f transform = new Matrix4f().set(node.computeGlobalTransform(null));
        Matrix3f normalTransform = new Matrix3f(transform).invert().transpose();
        for (MeshModel mesh : node.getMeshModels()) {
            float[] weights = node.getWeights() != null ? node.getWeights() : mesh.getWeights();
            for (MeshPrimitiveModel primitive : mesh.getMeshPrimitiveModels()) {
                Mesh created = createMesh(primitive, weights, transform, normalTransform, materialKeys);
                if (created != null) {
                    meshes.add(created);
                }
            }
        }
    }

    private static @Nullable Mesh createMesh(
            @NotNull MeshPrimitiveModel primitive,
            float @Nullable [] weights,
            @NotNull Matrix4f transform,
            @NotNull Matrix3f normalTransform,
            @NotNull Map<MaterialModel, String> materialKeys
    ) {
        AccessorModel positions = primitive.getAttributes().get("POSITION");
        if (positions == null) {
            throw new IllegalArgumentException("glTF mesh primitive has no POSITION attribute");
        }
        AccessorModel indexAccessor = primitive.getIndices();
        int[] indices;
        if (indexAccessor == null) {
            indices = new int[positions.getCount()];
            for (int i = 0; i < indices.length; i++) {
                indices[i] = i;
            }
        } else {
            AccessorData indexData = indexAccessor.getAccessorData();
            ByteBuffer indexBuffer = indexData.createByteBuffer().order(ByteOrder.LITTLE_ENDIAN);
            indices = new int[indexAccessor.getCount()];
            for (int i = 0; i < indices.length; i++) {
                indices[i] = switch (indexAccessor.getComponentType()) {
                    case 5121 -> Byte.toUnsignedInt(indexBuffer.get(i));
                    case 5123 -> Short.toUnsignedInt(indexBuffer.getShort(i * Short.BYTES));
                    case 5125 -> indexBuffer.getInt(i * Integer.BYTES);
                    default -> throw new IllegalArgumentException("Unsupported glTF index component type: " + indexAccessor.getComponentType());
                };
            }
        }
        PrimitiveType primitiveType;
        int[] expanded;
        switch (primitive.getMode()) {
            case 0 -> {
                primitiveType = PrimitiveType.POINTS;
                expanded = indices;
            }
            case 1 -> {
                primitiveType = PrimitiveType.LINES;
                expanded = indices;
            }
            case 2 -> {
                primitiveType = PrimitiveType.LINE_LOOP;
                expanded = indices;
            }
            case 3 -> {
                primitiveType = PrimitiveType.LINE_STRIP;
                expanded = indices;
            }
            case 4 -> {
                primitiveType = PrimitiveType.TRIANGLES;
                expanded = indices;
            }
            case 5 -> {
                primitiveType = PrimitiveType.TRIANGLES;
                if (indices.length < 3) {
                    expanded = new int[0];
                } else {
                    expanded = new int[(indices.length - 2) * 3];
                    for (int i = 2; i < indices.length; i++) {
                        int offset = (i - 2) * 3;
                        expanded[offset] = indices[(i & 1) == 0 ? i - 2 : i - 1];
                        expanded[offset + 1] = indices[(i & 1) == 0 ? i - 1 : i - 2];
                        expanded[offset + 2] = indices[i];
                    }
                }
            }
            case 6 -> {
                primitiveType = PrimitiveType.TRIANGLES;
                if (indices.length < 3) {
                    expanded = new int[0];
                } else {
                    expanded = new int[(indices.length - 2) * 3];
                    for (int i = 2; i < indices.length; i++) {
                        int offset = (i - 2) * 3;
                        expanded[offset] = indices[0];
                        expanded[offset + 1] = indices[i - 1];
                        expanded[offset + 2] = indices[i];
                    }
                }
            }
            default -> throw new IllegalArgumentException("Unsupported glTF primitive mode: " + primitive.getMode());
        }
        if (expanded.length == 0) {
            return null;
        }

        int textureSet = 0;
        if (primitive.getMaterialModel() instanceof MaterialModelV2 pbr && pbr.getBaseColorTexcoord() != null) {
            textureSet = pbr.getBaseColorTexcoord();
        }
        AccessorModel texCoords = primitive.getAttributes().get("TEXCOORD_" + textureSet);
        AccessorModel colors = primitive.getAttributes().get("COLOR_0");
        AccessorModel normals = primitive.getAttributes().get("NORMAL");
        validateAttribute("POSITION", positions, positions.getCount(), 3, 3);
        validateAttribute("NORMAL", normals, positions.getCount(), 3, 3);
        validateAttribute("TEXCOORD", texCoords, positions.getCount(), 2, 2);
        validateAttribute("COLOR_0", colors, positions.getCount(), 3, 4);
        FloatAccessor positionData = new FloatAccessor(positions);
        FloatAccessor textureData = texCoords == null ? null : new FloatAccessor(texCoords);
        FloatAccessor colorData = colors == null ? null : new FloatAccessor(colors);
        FloatAccessor normalData = normals == null ? null : new FloatAccessor(normals);
        List<MorphTarget> morphTargets;
        if (weights == null) {
            morphTargets = List.of();
        } else {
            List<MorphTarget> targets = new ArrayList<>();
            int targetCount = Math.min(weights.length, primitive.getTargets().size());
            for (int i = 0; i < targetCount; i++) {
                float weight = weights[i];
                if (weight == 0.0F) {
                    continue;
                }
                Map<String, AccessorModel> target = primitive.getTargets().get(i);
                AccessorModel targetPositions = target.get("POSITION");
                AccessorModel targetNormals = target.get("NORMAL");
                validateAttribute("morph POSITION", targetPositions, positions.getCount(), 3, 3);
                validateAttribute("morph NORMAL", targetNormals, positions.getCount(), 3, 3);
                targets.add(new MorphTarget(
                        weight,
                        targetPositions == null ? null : new FloatAccessor(targetPositions),
                        targetNormals == null ? null : new FloatAccessor(targetNormals)
                ));
            }
            morphTargets = List.copyOf(targets);
        }

        float[] vertices = new float[expanded.length * Mesh.VERTEX_STRIDE];
        for (int output = 0; output < expanded.length; output++) {
            int source = expanded[output];
            int offset = output * Mesh.VERTEX_STRIDE;
            Vector3f position = positionData.vector3(source);
            Vector3f normal = normalData == null
                    ? primitiveType == PrimitiveType.TRIANGLES ? new Vector3f() : new Vector3f(0, 1, 0)
                    : normalData.vector3(source);
            for (MorphTarget target : morphTargets) {
                if (target.positions() != null) {
                    position.fma(target.weight(), target.positions().vector3(source));
                }
                if (target.normals() != null) {
                    normal.fma(target.weight(), target.normals().vector3(source));
                }
            }
            transform.transformPosition(position);
            if (normalData != null) {
                normalTransform.transform(normal).normalize();
            }

            vertices[offset] = position.x;
            vertices[offset + 1] = position.y;
            vertices[offset + 2] = position.z;
            vertices[offset + 3] = colorData == null ? 1.0F : colorData.get(source, 0);
            vertices[offset + 4] = colorData == null ? 1.0F : colorData.get(source, 1);
            vertices[offset + 5] = colorData == null ? 1.0F : colorData.get(source, 2);
            vertices[offset + 6] = colorData == null || colorData.components < 4 ? 1.0F : colorData.get(source, 3);
            vertices[offset + 7] = textureData == null ? 0.0F : textureData.get(source, 0);
            vertices[offset + 8] = textureData == null ? 0.0F : textureData.get(source, 1);
            vertices[offset + 9] = normal.x;
            vertices[offset + 10] = normal.y;
            vertices[offset + 11] = normal.z;
        }
        if (normalData == null && primitiveType == PrimitiveType.TRIANGLES) {
            for (int offset = 0; offset < vertices.length; offset += Mesh.VERTEX_STRIDE * 3) {
                Vector3f a = new Vector3f(vertices[offset], vertices[offset + 1], vertices[offset + 2]);
                int bOffset = offset + Mesh.VERTEX_STRIDE;
                int cOffset = bOffset + Mesh.VERTEX_STRIDE;
                Vector3f edgeA = new Vector3f(vertices[bOffset], vertices[bOffset + 1], vertices[bOffset + 2]).sub(a);
                Vector3f edgeB = new Vector3f(vertices[cOffset], vertices[cOffset + 1], vertices[cOffset + 2]).sub(a);
                Vector3f generatedNormal = edgeA.cross(edgeB);
                if (generatedNormal.lengthSquared() == 0.0F) {
                    generatedNormal.set(0, 1, 0);
                } else {
                    generatedNormal.normalize();
                }
                for (int vertex = 0; vertex < 3; vertex++) {
                    int normalOffset = offset + vertex * Mesh.VERTEX_STRIDE + 9;
                    vertices[normalOffset] = generatedNormal.x;
                    vertices[normalOffset + 1] = generatedNormal.y;
                    vertices[normalOffset + 2] = generatedNormal.z;
                }
            }
        }

        MaterialModel material = primitive.getMaterialModel();
        String materialKey = material == null ? DEFAULT_MATERIAL : materialKeys.get(material);
        if (materialKey == null) {
            throw new IllegalArgumentException("glTF primitive references an unknown material");
        }
        return new Mesh(primitiveType, materialKey, vertices);
    }

    private static void validateAttribute(
            @NotNull String name,
            @Nullable AccessorModel accessor,
            int expectedCount,
            int minimumComponents,
            int maximumComponents
    ) {
        if (accessor == null) {
            return;
        }
        int components = accessor.getElementType().getNumComponents();
        if (components < minimumComponents || components > maximumComponents) {
            throw new IllegalArgumentException(
                    "glTF " + name + " attribute must have "
                            + (minimumComponents == maximumComponents
                            ? minimumComponents
                            : minimumComponents + " or " + maximumComponents)
                            + " components, found " + components
            );
        }
        if (accessor.getCount() != expectedCount) {
            throw new IllegalArgumentException(
                    "glTF " + name + " attribute has " + accessor.getCount()
                            + " elements, expected " + expectedCount
            );
        }
    }

    private record MorphTarget(
            float weight,
            @Nullable FloatAccessor positions,
            @Nullable FloatAccessor normals
    ) {
    }

    private static final class FloatAccessor {
        private final @NotNull AccessorModel accessor;
        private final @NotNull ByteBuffer data;
        private final int components;
        private final int componentSize;

        FloatAccessor(@NotNull AccessorModel accessor) {
            this.accessor = accessor;
            // AccessorData explicitly removes buffer-view offsets and byte strides.
            this.data = accessor.getAccessorData().createByteBuffer().order(ByteOrder.LITTLE_ENDIAN);
            this.components = accessor.getElementType().getNumComponents();
            this.componentSize = accessor.getComponentSizeInBytes();
        }

        float get(int element, int component) {
            if (element < 0 || element >= accessor.getCount()) {
                throw new IndexOutOfBoundsException(
                        "glTF accessor element " + element + " is outside [0, " + accessor.getCount() + ")"
                );
            }
            if (component < 0 || component >= components) {
                throw new IndexOutOfBoundsException(
                        "glTF accessor component " + component + " is outside [0, " + components + ")"
                );
            }
            int offset = (element * components + component) * componentSize;
            int type = accessor.getComponentType();
            boolean normalized = accessor.isNormalized();
            return switch (type) {
                case 5120 -> normalized ? Math.max(data.get(offset) / 127.0F, -1.0F) : data.get(offset);
                case 5121 -> normalized ? Byte.toUnsignedInt(data.get(offset)) / 255.0F : Byte.toUnsignedInt(data.get(offset));
                case 5122 -> normalized ? Math.max(data.getShort(offset) / 32767.0F, -1.0F) : data.getShort(offset);
                case 5123 -> normalized ? Short.toUnsignedInt(data.getShort(offset)) / 65535.0F : Short.toUnsignedInt(data.getShort(offset));
                case 5125 -> normalized
                        ? (float) (Integer.toUnsignedLong(data.getInt(offset)) / 4294967295.0)
                        : Integer.toUnsignedLong(data.getInt(offset));
                case 5126 -> data.getFloat(offset);
                default -> throw new IllegalArgumentException("Unsupported glTF accessor component type: " + type);
            };
        }

        @NotNull Vector3f vector3(int element) {
            return new Vector3f(get(element, 0), get(element, 1), get(element, 2));
        }
    }
}
