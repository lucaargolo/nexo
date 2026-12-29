package dev.lucaargolo.nexo.resource.shader;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftShaderResource extends ShaderResource {

    private final @NotNull NexoMinecraft nexo;
    private final boolean resolved;
    private final boolean registered;

    private MinecraftShaderResource(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            boolean resolved,
            boolean registered,
            @NotNull Supplier<@Nullable Shader> supplier
    ) {
        super(location, supplier);
        this.nexo = nexo;
        this.resolved = resolved;
        this.registered = registered;
    }

    @Override
    public boolean resolved() {
        return shader != null || resolved;
    }

    public boolean builtinVanilla() {
        if (registered || !"minecraft".equals(location().namespace()) || nexo.getSide() != Side.CLIENT) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        ResourceManager manager = minecraft.getResourceManager();
        String path = location().path();
        if (!path.startsWith("shaders/")) {
            path = "shaders/" + path;
        }
        List<String> candidates = candidatePaths(path);
        boolean foundAny = false;
        for (String candidate : candidates) {
            var resource = manager.getResource(ResourceLocation.fromNamespaceAndPath("minecraft", candidate));
            if (resource.isPresent()) {
                foundAny = true;
                if (!"vanilla".equals(resource.get().sourcePackId())) {
                    return false;
                }
            }
        }
        return foundAny;
    }

    public static @NotNull ShaderResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        ShaderResource registered = nexo.getResources(Resource.Type.SHADER).get(location);
        if (registered != null) {
            return registered;
        }
        Map<Location, ShaderResource> cache = nexo.getResourceCache(Resource.Type.SHADER);
        ShaderResource cached = cache.get(location);
        if (cached != null) {
            return cached;
        }

        Shader loaded = Shader.load(nexo, location);
        return cache.computeIfAbsent(location, key -> new MinecraftShaderResource(
                nexo,
                location,
                loaded != null,
                false,
                loaded != null ? () -> loaded : () -> Shader.load(nexo, location)
        ));
    }

    public static @NotNull ShaderResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Shader.load(nexo, location));
    }

    public static @NotNull ShaderResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, byte @NotNull [] data) {
        return register(nexo, location, Shader.load(nexo, location, data));
    }

    private static @NotNull ShaderResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable Shader loaded) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load shader " + location);
        }

        ShaderResource resource = new MinecraftShaderResource(nexo, location, true, true, () -> loaded);
        nexo.getResources(Resource.Type.SHADER).put(location, resource);
        nexo.getResourceCache(Resource.Type.SHADER).remove(location);
        return resource;
    }

    private static @NotNull List<@NotNull String> candidatePaths(@NotNull String path) {
        if (path.endsWith(".json") || path.endsWith(".vsh") || path.endsWith(".fsh")) {
            String base = path.substring(0, path.lastIndexOf('.'));
            return List.of(base + ".json", base + ".vsh", base + ".fsh");
        }
        return List.of(path + ".json", path + ".vsh", path + ".fsh");
    }

}
