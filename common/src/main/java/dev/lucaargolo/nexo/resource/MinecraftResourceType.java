package dev.lucaargolo.nexo.resource;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public final class MinecraftResourceType<V> {

    private static final @NotNull Map<Resource.Type<?>, @NotNull MinecraftResourceType<?>> TYPES = new HashMap<>();

    public static final @NotNull MinecraftResourceType<Model> MODEL = new MinecraftResourceType<>(
            Resource.Type.MODEL,
            (nexo, resource) -> {
                if (nexo.getSide() == Side.CLIENT) {
                    nexo.getRenderingHandler().registerModel(resource);
                }
            }
    );

    public static final @NotNull MinecraftResourceType<Image> IMAGE = new MinecraftResourceType<>(
            Resource.Type.IMAGE,
            (nexo, resource) -> {
                if (nexo.getSide() == Side.CLIENT) {
                    nexo.getRenderingHandler().atlasHandler().register(resource);
                }
            }
    );

    public static final @NotNull MinecraftResourceType<Shader> SHADER = new MinecraftResourceType<>(Resource.Type.SHADER, (nexo, resource) -> {});

    public static final @NotNull MinecraftResourceType<Font> FONT = new MinecraftResourceType<>(
            Resource.Type.FONT,
            (nexo, resource) -> {
                if (nexo.getSide() == Side.CLIENT) {
                    nexo.getRenderingHandler().fontHandler().register(resource.location(), resource.value());
                }
            }
    );

    public static final @NotNull MinecraftResourceType<Language> LANGUAGE = new MinecraftResourceType<>(
            Resource.Type.LANGUAGE,
            (nexo, resource) -> nexo.getLanguageHandler().register(resource)
    );

    public static final @NotNull MinecraftResourceType<Audio> AUDIO = new MinecraftResourceType<>(
            Resource.Type.AUDIO,
            (nexo, resource) -> nexo.getAudioHandler().registerResource(resource)
    );

    private final @NotNull Resource.Type<V> type;
    private final @NotNull BiConsumer<@NotNull NexoMinecraft, @NotNull Resource<V>> onRegister;

    private MinecraftResourceType(@NotNull Resource.Type<V> type, @NotNull BiConsumer<@NotNull NexoMinecraft, @NotNull Resource<V>> onRegister, boolean builtin) {
        this.type = type;
        this.onRegister = onRegister;
        if (builtin) {
            TYPES.put(type, this);
        }
    }

    private MinecraftResourceType(@NotNull Resource.Type<V> type, @NotNull BiConsumer<@NotNull NexoMinecraft, @NotNull Resource<V>> onRegister) {
        this(type, onRegister, true);
    }

    public @NotNull Resource<V> lookup(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable Nexo.Platform platform, @NotNull Resource.Policy policy) {
        Resource<V> registered = nexo.getResources(this.type).get(location);
        if (registered != null) {
            return registered;
        }
        Map<CacheKey, Resource<V>> cache = nexo.getResourceCache(this.type);
        CacheKey key = new CacheKey(location, platform);
        Resource<V> cached = cache.get(key);
        if (cached != null) {
            if (policy == Resource.Policy.STRICT && !cached.resolved()) {
                V loaded = nexo.load(this.type, location, platform, policy);
                if (loaded == null) {
                    throw new IllegalStateException("Could not load " + this.type.name() + " " + location);
                }
                Resource<V> resolved = new Resource<>(this.type, location, loaded, null);
                cache.put(key, resolved);
                return resolved;
            }
            return cached;
        }

        V loaded = nexo.load(this.type, location, platform, policy);
        if (loaded == null && policy == Resource.Policy.STRICT) {
            throw new IllegalStateException("Could not load " + this.type.name() + " " + location);
        }
        return cache.computeIfAbsent(key, ignored -> loaded != null
                ? new Resource<>(this.type, location, loaded, null)
                : new Resource<>(this.type, location, null, () -> nexo.load(this.type, location, platform, policy))
        );
    }

    public @NotNull Resource<V> register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            @Nullable Nexo.Platform platform,
            @NotNull Resource.Policy policy
    ) {
        return register(nexo, location, nexo.load(this.type, location, platform, policy));
    }

    public @NotNull Resource<V> register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            byte @NotNull [] data,
            @Nullable Nexo.Platform platform,
            @NotNull Resource.Policy policy
    ) {
        return register(nexo, location, nexo.load(this.type, location, data, platform, policy));
    }

    private @NotNull Resource<V> register(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable V loaded) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load " + this.type.name() + " " + location);
        }

        Resource<V> resource = new Resource<>(this.type, location, loaded, null);
        nexo.getResources(this.type).put(location, resource);
        nexo.getResourceCache(this.type).keySet().removeIf(key -> key.location().equals(location));
        this.onRegister.accept(nexo, resource);
        return resource;
    }

    public static <V> @NotNull MinecraftResourceType<V> of(@NotNull Resource.Type<V> type) {
        MinecraftResourceType<?> t = TYPES.get(type);
        if (t == null) {
            return new MinecraftResourceType<>(type, (nexo, resource) -> {}, false);
        }
        Class<MinecraftResourceType<V>> clazz = Nexo.type(MinecraftResourceType.class);
        return clazz.cast(t);
    }

    public record CacheKey(@NotNull Location location, @Nullable Nexo.Platform platform) {}

}
