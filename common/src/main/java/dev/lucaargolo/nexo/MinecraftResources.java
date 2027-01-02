package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.Resources;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.resource.MinecraftResourceType;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.packs.PackType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class MinecraftResources implements Resources {

    private final @NotNull NexoMinecraft nexo;
    private final Map<Resource.Type<?>, Map<Location, Resource<?>>> registered = new ConcurrentHashMap<>();
    private final Map<Resource.Type<?>, Map<MinecraftResourceType.CacheKey, Resource<?>>> cache = new ConcurrentHashMap<>();
    private final Map<Resource.Type<?>, List<ResourceLoader<?>>> loaders = new ConcurrentHashMap<>();

    public MinecraftResources(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
    }

    public <V> @NotNull Map<Location, Resource<V>> registered(@NotNull Resource.Type<V> type) {
        return Nexo.<Map<Location, Resource<V>>>type(Map.class).cast(this.registered.computeIfAbsent(type, k -> new ConcurrentHashMap<>()));
    }

    public <V> @NotNull Map<MinecraftResourceType.CacheKey, Resource<V>> cache(@NotNull Resource.Type<V> type) {
        return Nexo.<Map<MinecraftResourceType.CacheKey, Resource<V>>>type(Map.class).cast(this.cache.computeIfAbsent(type, k -> new ConcurrentHashMap<>()));
    }

    @Override
    public <V> @NotNull List<@NotNull ResourceLoader<V>> loaders(@NotNull Resource.Type<V> type) {
        Objects.requireNonNull(type, "type");
        List<ResourceLoader<?>> typeLoaders = this.loaders.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>(type.defaultLoaders()));
        return Nexo.<List<ResourceLoader<V>>>type(List.class).cast(Collections.unmodifiableList(typeLoaders));
    }

    @Override
    public byte @Nullable [] read(@NotNull Location location) {
        ResourceLocation rl = NexoMinecraft.rl(location);

        if (this.nexo.getSide().isClient()) {
            try {
                Minecraft minecraft = Minecraft.getInstance();
                if (minecraft != null && minecraft.getResourceManager() != null) {
                    var optResource = minecraft.getResourceManager().getResource(rl);
                    if (optResource.isPresent()) {
                        try (InputStream is = optResource.get().open()) {
                            return is.readAllBytes();
                        }
                    }
                }
            } catch (Exception e) {
                NexoMinecraft.LOGGER.debug("Failed to read resource {} from Minecraft client resource manager", location);
            }
        }

        MinecraftServer currentServer = this.nexo.getServer();
        if (currentServer != null) {
            try {
                var optResource = currentServer.getResourceManager().getResource(rl);
                if (optResource.isPresent()) {
                    try (InputStream is = optResource.get().open()) {
                        return is.readAllBytes();
                    }
                }
            } catch (Exception e) {
                NexoMinecraft.LOGGER.debug("Failed to read resource {} from Minecraft server resource manager", location);
            }
        }

        if (Nexo.MOD_ID.equals(location.namespace())) {
            try (InputStream is = Nexo.class.getResourceAsStream("/" + location.path())) {
                if (is != null) {
                    return is.readAllBytes();
                }
            } catch (IOException e) {
                NexoMinecraft.LOGGER.debug("Failed to read bundled Nexo API resource {}", location);
            }
        }

        Nexo.Mod mod = this.nexo.mod(location.namespace());
        if (mod != null) {
            try {
                byte[] modBytes = this.nexo.getDiscoveryHandler().readModResource(mod, location.path());
                if (modBytes != null) {
                    return modBytes;
                }
            } catch (IOException e) {
                NexoMinecraft.LOGGER.debug("Failed to read resource {} from mod {}", location, mod.value());
            }
        }

        if (this.nexo.getSide().isClient()) {
            try {
                var vanillaPack = Minecraft.getInstance().getVanillaPackResources();
                var supplier = vanillaPack.getResource(PackType.CLIENT_RESOURCES, rl);
                if (supplier != null) {
                    try (InputStream is = supplier.get()) {
                        return is.readAllBytes();
                    }
                }
            } catch (Exception e) {
                NexoMinecraft.LOGGER.debug("Failed to read resource {} from Minecraft vanilla pack", location);
            }
            try (InputStream is = NexoMinecraft.class.getResourceAsStream("/assets/" + rl.getNamespace() + "/" + rl.getPath())) {
                if (is != null) {
                    return is.readAllBytes();
                }
            } catch (Exception e) {
                NexoMinecraft.LOGGER.debug("Failed to read asset {} from classpath", location);
            }
        }
        try (InputStream is = NexoMinecraft.class.getResourceAsStream("/data/" + rl.getNamespace() + "/" + rl.getPath())) {
            if (is != null) {
                return is.readAllBytes();
            }
        } catch (Exception e) {
            NexoMinecraft.LOGGER.debug("Failed to read data {} from classpath", location);
        }

        return null;
    }

    @Override
    public @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options) {
        Objects.requireNonNull(options, "options");
        byte[] data = options.data();
        if (data != null) {
            return this.loadFromBytes(type, location, data, options.platform(), options.policy());
        }
        return this.loadFromLocation(type, location, options.platform(), options.policy());
    }

    @Override
    public @Nullable <V> Resource<V> get(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options) {
        Objects.requireNonNull(options, "options");
        return MinecraftResourceType.of(type).lookup(this.nexo, location, options);
    }

    @Override
    public @NotNull <V> Resource<V> register(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options) {
        Objects.requireNonNull(options, "options");
        return MinecraftResourceType.of(type).register(this.nexo, location, options);
    }

    @Override
    public <V> void registerLoader(@NotNull Resource.Type<V> type, @NotNull ResourceLoader<V> loader) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(loader, "loader");
        this.loaders.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>(type.defaultLoaders())).add(loader);
    }

    public void clearCache() {
        this.cache.values().forEach(Map::clear);
    }

    private <T> @Nullable T loadFromLocation(
            @NotNull Resource.Type<T> type,
            @NotNull Location path,
            @Nullable Nexo.Platform platform,
            @NotNull Resource.Policy policy
    ) {
        List<Exception> failures = new ArrayList<>();
        String kind = type.name();
        List<? extends ResourceLoader<T>> typeLoaders = this.loaders(type);
        T resource = this.loadLocationResource(path, kind, typeLoaders, platform, policy, failures);
        if (resource != null) {
            return resource;
        }

        for (String prefix : type.prefixes()) {
            if (!path.path().startsWith(prefix)) {
                resource = this.loadLocationResource(path.withPathPrefix(prefix), kind, typeLoaders, platform, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }

        if (policy == Resource.Policy.STRICT && !failures.isEmpty()) {
            throw new IllegalStateException("Failed to parse " + kind + " " + path, failures.getFirst());
        }

        NexoMinecraft.LOGGER.debug("Could not find {} for location {}", kind, path);
        return null;
    }

    private <T> @Nullable T loadLocationResource(
            @NotNull Location path,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> typeLoaders,
            @Nullable Nexo.Platform platform,
            @NotNull Resource.Policy policy,
            @NotNull List<@NotNull Exception> failures
    ) {
        for (ResourceLoader<T> loader : typeLoaders) {
            if (!this.isLoaderApplicable(loader, platform)) {
                continue;
            }
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = this.read(resolvedPath);
                if (data == null) {
                    continue;
                }
                T resource = this.tryLoad(loader, platform, resolvedPath, data, kind, false, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }
        return null;
    }

    private <T> @Nullable T loadFromBytes(
            @NotNull Resource.Type<T> type,
            @NotNull Location path,
            byte @NotNull [] data,
            @Nullable Nexo.Platform platform,
            @NotNull Resource.Policy policy
    ) {
        List<Exception> failures = new ArrayList<>();
        String kind = type.name();
        List<? extends ResourceLoader<T>> typeLoaders = this.loaders(type);
        boolean fallbackAll = type.fallbackAll();
        for (ResourceLoader<T> loader : typeLoaders) {
            if (!this.isLoaderApplicable(loader, platform) || !loader.supports(path)) {
                continue;
            }
            T resource = this.tryLoad(loader, platform, path, data, kind, fallbackAll, policy, failures);
            if (resource != null) {
                return resource;
            }
        }
        if (fallbackAll) {
            for (ResourceLoader<T> loader : typeLoaders) {
                if (!this.isLoaderApplicable(loader, platform)) {
                    continue;
                }
                T resource = this.tryLoad(loader, platform, path, data, kind, true, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }
        if (policy == Resource.Policy.STRICT && !failures.isEmpty()) {
            throw new IllegalStateException("Failed to parse " + kind + " " + path, failures.getFirst());
        }
        return null;
    }

    private <T> boolean isLoaderApplicable(@NotNull ResourceLoader<T> loader, @Nullable Nexo.Platform platform) {
        if (loader instanceof ResourceLoader.Standalone<T>) {
            return true;
        }
        if (loader instanceof ResourceLoader.Platform<T, ?> platformLoader) {
            return platform != null && this.matchesLoaderPlatform(platformLoader, platform);
        }
        return false;
    }

    private <T, P extends Nexo.Platform> boolean matchesLoaderPlatform(@NotNull ResourceLoader.Platform<T, P> loader, @NotNull Nexo.Platform platform) {
        if (!loader.platform().isInstance(platform)) {
            return false;
        }
        return loader.supports(loader.platform().cast(platform));
    }

    private <T> @Nullable T tryLoad(
            @NotNull ResourceLoader<T> loader,
            @Nullable Nexo.Platform platform,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull String kind,
            boolean debugOnly,
            @NotNull Resource.Policy policy,
            @NotNull List<@NotNull Exception> failures
    ) {
        try {
            if (loader instanceof ResourceLoader.Standalone<T> standalone) {
                return standalone.load(this.nexo, path, data, policy);
            }
            if (loader instanceof ResourceLoader.Platform<T, ?> platformLoader && platform != null) {
                return this.invokePlatformLoader(platformLoader, platform, path, data, policy);
            }
            return null;
        } catch (Exception e) {
            if (policy == Resource.Policy.STRICT) {
                failures.add(e);
            }
            if (debugOnly) {
                NexoMinecraft.LOGGER.debug("Failed to parse {} {} with {}: {}", kind, path, loader.getClass().getSimpleName(), e.getMessage());
            } else {
                NexoMinecraft.LOGGER.error("Failed to parse {} {} with {}", kind, path, loader.getClass().getSimpleName(), e);
            }
            return null;
        }
    }

    private <T, P extends Nexo.Platform> @Nullable T invokePlatformLoader(
            @NotNull ResourceLoader.Platform<T, P> loader,
            @NotNull Nexo.Platform platform,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull Resource.Policy policy
    ) throws Exception {
        return loader.load(this.nexo, loader.platform().cast(platform), path, data, policy);
    }

}
