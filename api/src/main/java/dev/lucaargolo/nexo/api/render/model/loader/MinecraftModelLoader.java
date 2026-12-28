package dev.lucaargolo.nexo.api.render.model.loader;

import com.google.gson.*;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.render.image.Image;
import dev.lucaargolo.nexo.api.render.model.Mesh;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.render.util.FloatBuilder;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class MinecraftModelLoader implements ModelLoader {

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".json");
    }

    @Override
    public @NotNull Model load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        JsonObject root = JsonParser.parseString(new String(data, StandardCharsets.UTF_8)).getAsJsonObject();
        List<JsonObject> chain = loadParentChain(nexo, path, root);

        Map<String, Material<?>> materials = new LinkedHashMap<>();
        parseMaterials(chain, materials);

        List<Mesh> meshes = List.of();
        for (JsonObject model : chain) {
            if (model.has("elements")) {
                JsonArray elements = model.getAsJsonArray("elements");
                Map<String, FloatBuilder> geometry = new LinkedHashMap<>();
                int directTextureIndex = 0;
                for (JsonElement element : elements) {
                    JsonObject object = element.getAsJsonObject();
                    Vector3f from = parseFloat3(object, "from", 0);
                    Vector3f to = parseFloat3(object, "to", 0);
                    Matrix4f transform = parseRotation(object);
                    JsonObject faces = object.getAsJsonObject("faces");
                    if (faces == null || faces.isEmpty()) {
                        throw new JsonParseException("Element has no faces");
                    }
                    for (var entry : faces.entrySet()) {
                        Orientation orientation;
                        try {
                            orientation = Orientation.valueOf(entry.getKey().toUpperCase(Locale.ROOT));
                        } catch (IllegalArgumentException e) {
                            throw new JsonParseException("Unknown face orientation: " + entry.getKey(), e);
                        }
                        JsonObject face = entry.getValue().getAsJsonObject();
                        JsonElement textureElement = face.get("texture");
                        if (textureElement == null) {
                            throw new JsonParseException("Face '" + entry.getKey() + "' is missing 'texture'");
                        }
                        String reference = textureElement.getAsString();
                        String material;
                        if (reference.startsWith("#")) {
                            material = reference.substring(1);
                        } else if (materials.containsKey(reference)) {
                            material = reference;
                        } else {
                            Location texture = parseResourceLocation(reference);
                            material = "direct_" + directTextureIndex++;
                            materials.put(material, Material.of(texture));
                        }
                        appendFace(geometry.computeIfAbsent(material, ignored -> new FloatBuilder()), from, to, orientation, face, transform);
                    }
                }
                List<Mesh> loadedMeshes = new ArrayList<>(geometry.size());
                for (var entry : geometry.entrySet()) {
                    loadedMeshes.add(new Mesh(PrimitiveType.QUADS, entry.getKey(), entry.getValue().toArray()));
                }
                meshes = List.copyOf(loadedMeshes);
                break;
            }
        }
        if (meshes.isEmpty() && isBuiltinGenerated(chain)) {
            meshes = buildGeneratedMeshes(nexo, materials);
        }

        Map<Key<Key.ModelTransform>, Transform> transforms = new LinkedHashMap<>();
        for (int i = chain.size() - 1; i >= 0; i--) {
            JsonObject display = chain.get(i).has("display")
                    ? chain.get(i).getAsJsonObject("display")
                    : chain.get(i).has("transforms") ? chain.get(i).getAsJsonObject("transforms") : null;
            if (display != null) {
                for (var entry : display.entrySet()) {
                    Key<Key.ModelTransform> transformKey = modelTransformKey(nexo, entry.getKey());
                    if (transformKey == null) {
                        continue;
                    }
                    JsonObject value = entry.getValue().getAsJsonObject();
                    transforms.put(transformKey, new Transform(
                            parseFloat3(value, "rotation", 0),
                            parseFloat3(value, "translation", 0),
                            parseFloat3(value, "scale", 1)
                    ));
                }
            }
        }

        boolean shade = true;
        for (JsonObject model : chain) {
            if (model.has("ambientocclusion")) {
                shade = model.get("ambientocclusion").getAsBoolean();
                break;
            }
        }
        Map<Key<Key.ModelLight>, Vector3f> lights = new LinkedHashMap<>();
        Vector3f guiLightDirection = isBuiltinGenerated(chain) ? new Vector3f(0.0F, 0.0F, 1.0F) : null;
        for (JsonObject model : chain) {
            if (model.has("gui_light")) {
                String guiLight = model.get("gui_light").getAsString().toLowerCase(Locale.ROOT);
                guiLightDirection = guiLight.equals("front") ? new Vector3f(0.0F, 0.0F, 1.0F) : null;
                break;
            }
        }
        if (guiLightDirection != null) {
            Key<Key.ModelLight> guiLightKey = nexo.minecraft().modelLights().gui();
            if (guiLightKey != null) {
                lights.put(guiLightKey, guiLightDirection);
            }
        }
        return new Model(data, meshes, materials, transforms, shade, lights);
    }

    public static float @NotNull [] boxVertices(
            float fromX,
            float fromY,
            float fromZ,
            float toX,
            float toY,
            float toZ
    ) {
        Vector3f from = new Vector3f(fromX, fromY, fromZ);
        Vector3f to = new Vector3f(toX, toY, toZ);
        FloatBuilder vertices = new FloatBuilder();
        for (Orientation orientation : Orientation.values()) {
            appendFace(vertices, from, to, orientation, new JsonObject(), new Matrix4f());
        }
        return vertices.toArray();
    }

    static @NotNull Location parseResourceLocation(@NotNull String value) {
        int colon = value.indexOf(':');
        return colon < 0
                ? Location.of("minecraft", value)
                : Location.of(value.substring(0, colon), value.substring(colon + 1));
    }

    private static boolean isBuiltinGenerated(@NotNull List<JsonObject> chain) {
        for (JsonObject model : chain) {
            if (model.has("parent")) {
                String parent = model.get("parent").getAsString();
                if (parent.equals("builtin/generated") || parent.equals("minecraft:builtin/generated")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static @NotNull List<Mesh> buildGeneratedMeshes(@NotNull Nexo nexo, @NotNull Map<String, Material<?>> materials) {
        List<Mesh> result = new ArrayList<>();
        Matrix4f identity = new Matrix4f();
        JsonObject frontFace = uvFace(0, 0, 16, 16);
        JsonObject backFace = uvFace(16, 0, 0, 16);
        for (int layer = 0; layer < 8; layer++) {
            String key = "layer" + layer;
            Material<?> material = materials.get(key);
            if (material == null) {
                continue;
            }
            Key<Key.RenderLayer> cutout = nexo.minecraft().renderLayers().cutout();
            if (cutout != null) {
                material.withLayer(cutout);
            }
            float zOffset = layer * 0.02F;
            float zMin = 7.5F - zOffset;
            float zMax = 8.5F + zOffset;
            Vector3f from = new Vector3f(0.0F, 0.0F, zMin);
            Vector3f to = new Vector3f(16.0F, 16.0F, zMax);
            FloatBuilder builder = new FloatBuilder();
            appendFace(builder, from, to, Orientation.SOUTH, frontFace, identity);
            appendFace(builder, from, to, Orientation.NORTH, backFace, identity);
            Location textureLocation = material.location();
            if (textureLocation != null) {
                appendExtrudedLayerEdges(nexo, textureLocation, builder, zMin, zMax, identity);
            }
            result.add(new Mesh(PrimitiveType.QUADS, key, builder.toArray()));
        }
        return List.copyOf(result);
    }

    private static void appendExtrudedLayerEdges(
            @NotNull Nexo nexo,
            @NotNull Location textureLocation,
            @NotNull FloatBuilder builder,
            float zMin,
            float zMax,
            @NotNull Matrix4f identity
    ) {
        Image image = Image.load(nexo, textureLocation);
        if (image == null) {
            return;
        }
        BufferedImage buffered;
        try {
            buffered = ImageIO.read(new ByteArrayInputStream(image.data()));
        } catch (IOException ignored) {
            return;
        }
        if (buffered == null || buffered.getWidth() <= 0 || buffered.getHeight() <= 0) {
            return;
        }
        int width = buffered.getWidth();
        int rawHeight = buffered.getHeight();
        int height = (rawHeight > width && rawHeight % width == 0) ? width : rawHeight;
        boolean[][] opaque = new boolean[height][width];
        for (int py = 0; py < height; py++) {
            for (int px = 0; px < width; px++) {
                opaque[py][px] = ((buffered.getRGB(px, py) >>> 24) & 0xFF) > 0;
            }
        }
        float sx = 16.0F / width;
        float sy = 16.0F / height;

        // Horizontal edge spans: UP and DOWN faces
        for (int py = 0; py < height; py++) {
            int upStart = -1;
            int downStart = -1;
            for (int px = 0; px <= width; px++) {
                boolean hasUp = px < width && opaque[py][px] && (py == 0 || !opaque[py - 1][px]);
                if (hasUp && upStart < 0) {
                    upStart = px;
                } else if (!hasUp && upStart >= 0) {
                    Vector3f from = new Vector3f(upStart * sx, (height - 1 - py) * sy, zMin);
                    Vector3f to = new Vector3f(px * sx, (height - py) * sy, zMax);
                    appendFace(builder, from, to, Orientation.UP, uvFace(upStart * sx, py * sy, px * sx, (py + 1) * sy), identity);
                    upStart = -1;
                }

                boolean hasDown = px < width && opaque[py][px] && (py == height - 1 || !opaque[py + 1][px]);
                if (hasDown && downStart < 0) {
                    downStart = px;
                } else if (!hasDown && downStart >= 0) {
                    Vector3f from = new Vector3f(downStart * sx, (height - 1 - py) * sy, zMin);
                    Vector3f to = new Vector3f(px * sx, (height - py) * sy, zMax);
                    appendFace(builder, from, to, Orientation.DOWN, uvFace(downStart * sx, (py + 1) * sy, px * sx, py * sy), identity);
                    downStart = -1;
                }
            }
        }

        // Vertical edge spans: WEST and EAST faces
        for (int px = 0; px < width; px++) {
            int westStart = -1;
            int eastStart = -1;
            for (int py = 0; py <= height; py++) {
                boolean hasWest = py < height && opaque[py][px] && (px == 0 || !opaque[py][px - 1]);
                if (hasWest && westStart < 0) {
                    westStart = py;
                } else if (!hasWest && westStart >= 0) {
                    Vector3f from = new Vector3f(px * sx, (height - py) * sy, zMin);
                    Vector3f to = new Vector3f((px + 1) * sx, (height - westStart) * sy, zMax);
                    appendFace(builder, from, to, Orientation.WEST, uvFace(px * sx, westStart * sy, (px + 1) * sx, py * sy), identity);
                    westStart = -1;
                }

                boolean hasEast = py < height && opaque[py][px] && (px == width - 1 || !opaque[py][px + 1]);
                if (hasEast && eastStart < 0) {
                    eastStart = py;
                } else if (!hasEast && eastStart >= 0) {
                    Vector3f from = new Vector3f(px * sx, (height - py) * sy, zMin);
                    Vector3f to = new Vector3f((px + 1) * sx, (height - eastStart) * sy, zMax);
                    appendFace(builder, from, to, Orientation.EAST, uvFace((px + 1) * sx, eastStart * sy, px * sx, py * sy), identity);
                    eastStart = -1;
                }
            }
        }
    }

    private static @NotNull JsonObject uvFace(float u0, float v0, float u1, float v1) {
        JsonObject face = new JsonObject();
        JsonArray uv = new JsonArray();
        uv.add(u0);
        uv.add(v0);
        uv.add(u1);
        uv.add(v1);
        face.add("uv", uv);
        return face;
    }

    private static @NotNull List<JsonObject> loadParentChain(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull JsonObject root
    ) {
        List<JsonObject> chain = new ArrayList<>();
        Set<Location> visited = new LinkedHashSet<>();
        visited.add(normalizeModelPath(path));
        chain.add(root);

        JsonObject current = root;
        while (current.has("parent")) {
            String rawParent = current.get("parent").getAsString();
            if (rawParent.equals("builtin/generated") || rawParent.equals("minecraft:builtin/generated")) {
                break;
            }
            Location parentPath = normalizeModelPath(parseResourceLocation(rawParent));
            if (!visited.add(parentPath)) {
                throw new JsonParseException("Cyclic model parent chain: " + String.join(" -> ", visited.stream().map(Location::toString).toList()) + " -> " + parentPath);
            }
            byte[] parentData = nexo.loadResource(parentPath);
            if (parentData == null) {
                throw new JsonParseException("Missing parent model: " + parentPath);
            }
            current = JsonParser.parseString(new String(parentData, StandardCharsets.UTF_8)).getAsJsonObject();
            chain.add(current);
        }
        return chain;
    }

    private static @NotNull Location normalizeModelPath(@NotNull Location path) {
        String value = path.path();
        if (!value.startsWith("models/")) {
            value = "models/" + value;
        }
        if (!value.endsWith(".json")) {
            value += ".json";
        }
        return Location.of(path.namespace(), value);
    }

    private static void parseMaterials(
            @NotNull List<JsonObject> chain,
            @NotNull Map<String, Material<?>> materials
    ) {
        Map<String, String> values = new LinkedHashMap<>();
        for (int i = chain.size() - 1; i >= 0; i--) {
            JsonObject root = chain.get(i);
            if (!root.has("textures")) {
                continue;
            }
            for (var entry : root.getAsJsonObject("textures").entrySet()) {
                JsonElement value = entry.getValue();
                if (value.isJsonPrimitive()) {
                    values.put(entry.getKey(), value.getAsString());
                } else if (value.isJsonObject() && value.getAsJsonObject().has("sprite")) {
                    values.put(entry.getKey(), value.getAsJsonObject().get("sprite").getAsString());
                }
            }
        }
        for (String key : values.keySet()) {
            Location texture = resolveTexture(key, values, new ArrayList<>());
            if (texture != null) {
                materials.put(key, Material.of(texture));
            }
        }
    }

    private static @Nullable Location resolveTexture(
            @NotNull String key,
            @NotNull Map<String, String> values,
            @NotNull List<String> chain
    ) {
        if (chain.contains(key)) {
            throw new JsonParseException("Cyclic texture reference: " + String.join(" -> ", chain) + " -> " + key);
        }
        String value = values.get(key);
        if (value == null) {
            return null;
        }
        if (!value.startsWith("#")) {
            return parseResourceLocation(value);
        }
        chain.add(key);
        Location resolved = resolveTexture(value.substring(1), values, chain);
        chain.removeLast();
        return resolved;
    }

    private static void appendFace(
            @NotNull FloatBuilder target,
            @NotNull Vector3f from,
            @NotNull Vector3f to,
            @NotNull Orientation orientation,
            @NotNull JsonObject face,
            @NotNull Matrix4f transform
    ) {
        float x0 = from.x / 16.0F;
        float y0 = from.y / 16.0F;
        float z0 = from.z / 16.0F;
        float x1 = to.x / 16.0F;
        float y1 = to.y / 16.0F;
        float z1 = to.z / 16.0F;
        float[][] positions = switch (orientation) {
            case UP -> new float[][]{{x0, y1, z0}, {x0, y1, z1}, {x1, y1, z1}, {x1, y1, z0}};
            case DOWN -> new float[][]{{x0, y0, z1}, {x0, y0, z0}, {x1, y0, z0}, {x1, y0, z1}};
            case NORTH -> new float[][]{{x1, y1, z0}, {x1, y0, z0}, {x0, y0, z0}, {x0, y1, z0}};
            case SOUTH -> new float[][]{{x0, y1, z1}, {x0, y0, z1}, {x1, y0, z1}, {x1, y1, z1}};
            case WEST -> new float[][]{{x0, y1, z0}, {x0, y0, z0}, {x0, y0, z1}, {x0, y1, z1}};
            case EAST -> new float[][]{{x1, y1, z1}, {x1, y0, z1}, {x1, y0, z0}, {x1, y1, z0}};
        };
        float[] rectangle;
        if (face.has("uv")) {
            JsonArray values = face.getAsJsonArray("uv");
            if (values.size() != 4) {
                throw new JsonParseException("Expected 4 UV values");
            }
            rectangle = new float[]{
                    values.get(0).getAsFloat(), values.get(1).getAsFloat(),
                    values.get(2).getAsFloat(), values.get(3).getAsFloat()
            };
        } else {
            rectangle = switch (orientation) {
                case DOWN -> new float[]{from.x, 16 - to.z, to.x, 16 - from.z};
                case UP -> new float[]{from.x, from.z, to.x, to.z};
                case NORTH -> new float[]{16 - to.x, 16 - to.y, 16 - from.x, 16 - from.y};
                case SOUTH -> new float[]{from.x, 16 - to.y, to.x, 16 - from.y};
                case WEST -> new float[]{from.z, 16 - to.y, to.z, 16 - from.y};
                case EAST -> new float[]{16 - to.z, 16 - to.y, 16 - from.z, 16 - from.y};
            };
        }
        float[][] uv = {
                {rectangle[0], rectangle[1]},
                {rectangle[0], rectangle[3]},
                {rectangle[2], rectangle[3]},
                {rectangle[2], rectangle[1]}
        };
        int turns = Math.floorMod(face.has("rotation") ? face.get("rotation").getAsInt() / 90 : 0, 4);
        Vector3f normal = switch (orientation) {
            case UP -> new Vector3f(0, 1, 0);
            case DOWN -> new Vector3f(0, -1, 0);
            case NORTH -> new Vector3f(0, 0, -1);
            case SOUTH -> new Vector3f(0, 0, 1);
            case WEST -> new Vector3f(-1, 0, 0);
            case EAST -> new Vector3f(1, 0, 0);
        };
        Matrix3f normalMatrix = new Matrix3f(transform).invert().transpose();
        normalMatrix.transform(normal).normalize();

        for (int i = 0; i < positions.length; i++) {
            Vector3f position = transform.transformPosition(new Vector3f(positions[i][0], positions[i][1], positions[i][2]));
            float[] texture = uv[(i + turns) % 4];
            target.add(
                    position.x, position.y, position.z,
                    1, 1, 1, 1,
                    texture[0] / 16.0F, texture[1] / 16.0F,
                    normal.x, normal.y, normal.z
            );
        }
    }

    private static @NotNull Matrix4f parseRotation(@NotNull JsonObject element) {
        Matrix4f matrix = new Matrix4f();
        if (!element.has("rotation")) {
            return matrix;
        }
        JsonObject rotation = element.getAsJsonObject("rotation");
        Vector3f origin = parseFloat3(rotation, "origin", 8).div(16.0F);
        matrix.translate(origin);
        if (rotation.has("axis") && rotation.has("angle")) {
            float angle = (float) Math.toRadians(rotation.get("angle").getAsFloat());
            String axis = rotation.get("axis").getAsString();
            switch (axis) {
                case "x" -> matrix.rotateX(angle);
                case "y" -> matrix.rotateY(angle);
                case "z" -> matrix.rotateZ(angle);
                default -> throw new JsonParseException("Unsupported model rotation axis: " + axis);
            }
            if (rotation.has("rescale") && rotation.get("rescale").getAsBoolean()) {
                float cosine = Math.abs((float) Math.cos(Math.toRadians(rotation.get("angle").getAsFloat())));
                float scale = cosine > 1.0E-4F ? 1.0F / cosine : 1.0F;
                switch (axis) {
                    case "x" -> matrix.scale(1, scale, scale);
                    case "y" -> matrix.scale(scale, 1, scale);
                    case "z" -> matrix.scale(scale, scale, 1);
                }
            }
        } else {
            if (rotation.has("x")) {
                matrix.rotateX((float) Math.toRadians(rotation.get("x").getAsFloat()));
            }
            if (rotation.has("y")) {
                matrix.rotateY((float) Math.toRadians(rotation.get("y").getAsFloat()));
            }
            if (rotation.has("z")) {
                matrix.rotateZ((float) Math.toRadians(rotation.get("z").getAsFloat()));
            }
        }
        return matrix.translate(-origin.x, -origin.y, -origin.z);
    }

    private static @NotNull Vector3f parseFloat3(@NotNull JsonObject object, @NotNull String key, float defaultValue) {
        if (!object.has(key)) {
            return new Vector3f(defaultValue);
        }
        JsonArray values = object.getAsJsonArray(key);
        if (values.size() != 3) {
            throw new JsonParseException("Expected 3 values for '" + key + "'");
        }
        return new Vector3f(values.get(0).getAsFloat(), values.get(1).getAsFloat(), values.get(2).getAsFloat());
    }

    private static @Nullable Key<Key.ModelTransform> modelTransformKey(@NotNull Nexo nexo, @NotNull String name) {
        return switch (name.toLowerCase(Locale.ROOT)) {
            case "none" -> nexo.minecraft().modelTransforms().none();
            case "thirdperson_lefthand" -> nexo.minecraft().modelTransforms().thirdpersonLefthand();
            case "thirdperson_righthand" -> nexo.minecraft().modelTransforms().thirdpersonRighthand();
            case "firstperson_lefthand" -> nexo.minecraft().modelTransforms().firstpersonLefthand();
            case "firstperson_righthand" -> nexo.minecraft().modelTransforms().firstpersonRighthand();
            case "head" -> nexo.minecraft().modelTransforms().head();
            case "gui" -> nexo.minecraft().modelTransforms().gui();
            case "ground" -> nexo.minecraft().modelTransforms().ground();
            case "fixed" -> nexo.minecraft().modelTransforms().fixed();
            case "on_shelf" -> nexo.minecraft().modelTransforms().onShelf();
            default -> null;
        };
    }

}
