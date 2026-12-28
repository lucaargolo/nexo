package dev.lucaargolo.nexo.resource;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.resource.font.FontResource;
import dev.lucaargolo.nexo.api.resource.image.ImageResource;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.resource.audio.MinecraftAudioResource;
import dev.lucaargolo.nexo.resource.font.MinecraftFontResource;
import dev.lucaargolo.nexo.resource.image.MinecraftImageResource;
import dev.lucaargolo.nexo.resource.language.MinecraftLanguageResource;
import dev.lucaargolo.nexo.resource.model.MinecraftModelResource;
import dev.lucaargolo.nexo.resource.shader.MinecraftShaderResource;
import org.apache.commons.lang3.function.TriFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class MinecraftResourceType<T extends Resource<T>> {

    private static final @NotNull Map<Resource.Type<?>, @NotNull MinecraftResourceType<?>> TYPES = new HashMap<>();

    public static final @NotNull MinecraftResourceType<ModelResource> MODEL = new MinecraftResourceType<>(
            Resource.Type.MODEL,
            MinecraftModelResource::lookup,
            MinecraftModelResource::register,
            MinecraftModelResource::register
    );

    public static final @NotNull MinecraftResourceType<ImageResource> IMAGE = new MinecraftResourceType<>(
            Resource.Type.IMAGE,
            MinecraftImageResource::lookup,
            MinecraftImageResource::register,
            MinecraftImageResource::register
    );

    public static final @NotNull MinecraftResourceType<ShaderResource> SHADER = new MinecraftResourceType<>(
            Resource.Type.SHADER,
            MinecraftShaderResource::lookup,
            MinecraftShaderResource::register,
            MinecraftShaderResource::register
    );

    public static final @NotNull MinecraftResourceType<FontResource> FONT = new MinecraftResourceType<>(
            Resource.Type.FONT,
            MinecraftFontResource::lookup,
            MinecraftFontResource::register,
            MinecraftFontResource::register
    );

    public static final @NotNull MinecraftResourceType<LanguageResource> LANGUAGE = new MinecraftResourceType<>(
            Resource.Type.LANGUAGE,
            MinecraftLanguageResource::lookup,
            MinecraftLanguageResource::register,
            MinecraftLanguageResource::register
    );

    public static final @NotNull MinecraftResourceType<AudioResource> AUDIO = new MinecraftResourceType<>(
            Resource.Type.AUDIO,
            MinecraftAudioResource::lookup,
            MinecraftAudioResource::register,
            MinecraftAudioResource::register
    );

    private final @NotNull BiFunction<@NotNull NexoMinecraft, @NotNull Location, @Nullable T> lookup;
    private final @NotNull BiFunction<@NotNull NexoMinecraft, @NotNull Location, @NotNull T> registrar;
    private final @NotNull TriFunction<@NotNull NexoMinecraft, @NotNull Location, byte @NotNull [], @NotNull T> dataRegistrar;

    private MinecraftResourceType(
            @NotNull Resource.Type<T> type,
            @NotNull BiFunction<@NotNull NexoMinecraft, @NotNull Location, @Nullable T> lookup,
            @NotNull TriFunction<@NotNull NexoMinecraft, @NotNull Location, byte @NotNull [], @NotNull T> registrar
    ) {
        this.lookup = lookup;
        this.registrar = (nexo, location) -> {
            T resource = lookup.apply(nexo, location);
            if (resource == null) {
                throw new IllegalStateException("Could not register resource " + location);
            }
            byte[] data = resource.data();
            if (data == null) {
                throw new IllegalStateException("Could not register unresolved resource " + location);
            }
            return registrar.apply(nexo, location, data);
        };
        this.dataRegistrar = registrar;
        TYPES.put(type, this);
    }

    private MinecraftResourceType(
            @NotNull Resource.Type<T> type,
            @NotNull BiFunction<@NotNull NexoMinecraft, @NotNull Location, @Nullable T> lookup,
            @NotNull BiFunction<@NotNull NexoMinecraft, @NotNull Location, @NotNull T> registrar,
            @NotNull TriFunction<@NotNull NexoMinecraft, @NotNull Location, byte @NotNull [], @NotNull T> dataRegistrar
    ) {
        this.lookup = lookup;
        this.registrar = registrar;
        this.dataRegistrar = dataRegistrar;
        TYPES.put(type, this);
    }

    public @Nullable T lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return lookup.apply(nexo, location);
    }

    public @NotNull T register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return registrar.apply(nexo, location);
    }

    public @NotNull T register(@NotNull NexoMinecraft nexo, @NotNull Location location, byte @NotNull [] data) {
        return dataRegistrar.apply(nexo, location, data);
    }

    public static <T extends Resource<T>> @NotNull MinecraftResourceType<T> of(@NotNull Resource.Type<T> type) {
        MinecraftResourceType<?> t = TYPES.get(type);
        if (t == null) {
            throw new UnsupportedOperationException("Unsupported resource type: " + type);
        }
        Class<MinecraftResourceType<T>> clazz = Nexo.type(MinecraftResourceType.class);
        return clazz.cast(t);
    }

}
