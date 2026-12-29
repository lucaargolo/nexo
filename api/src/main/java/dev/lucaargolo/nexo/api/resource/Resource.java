package dev.lucaargolo.nexo.api.resource;

import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.resource.audio.loader.Mp3AudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.OggAudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.WavAudioLoader;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.font.FontResource;
import dev.lucaargolo.nexo.api.resource.font.loader.OtfFontLoader;
import dev.lucaargolo.nexo.api.resource.font.loader.TtfFontLoader;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.image.ImageResource;
import dev.lucaargolo.nexo.api.resource.image.loader.JpegImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.PngImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.WebpImageLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.resource.language.loader.JsonLanguageLoader;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.resource.model.loader.GltfModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.MinecraftModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.ObjModelLoader;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.resource.shader.loader.MinecraftShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.NexoShaderLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class Resource<V> {

    private final @NotNull Location location;
    private @Nullable V value;
    private final @Nullable Supplier<@Nullable V> supplier;

    @ApiStatus.Internal
    public Resource(@NotNull Location location, @NotNull V value) {
        this.location = Objects.requireNonNull(location, "location");
        this.value = Objects.requireNonNull(value, "value");
        this.supplier = null;
    }

    @ApiStatus.Internal
    public Resource(@NotNull Location location, @NotNull Supplier<@Nullable V> supplier) {
        this.location = Objects.requireNonNull(location, "location");
        this.value = null;
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull Location location() {
        return this.location;
    }

    protected final @NotNull V value() {
        if (this.value == null && this.supplier != null) {
            this.value = this.supplier.get();
        }
        if (this.value == null) {
            throw new IllegalStateException("Resource " + this.location + " is not resolved");
        }
        return this.value;
    }

    public boolean resolved() {
        return this.value != null;
    }

    public abstract @NotNull Type<?, V> type();

    public abstract byte @Nullable [] data();

    public static final class Type<T extends Resource<V>, V> {

        public static final @NotNull Type<ModelResource, Model> MODEL = new Type<>(
                ModelResource.class,
                "model",
                List.of("models/", "model/"),
                false,
                List.of(new MinecraftModelLoader(), new ObjModelLoader(), new GltfModelLoader())
        );

        public static final @NotNull Type<ImageResource, Image> IMAGE = new Type<>(
                ImageResource.class,
                "image",
                List.of("textures/", "texture/", "images/", "image/"),
                false,
                List.of(new PngImageLoader(), new JpegImageLoader(), new WebpImageLoader())
        );

        public static final @NotNull Type<ShaderResource, Shader> SHADER = new Type<>(
                ShaderResource.class,
                "shader",
                List.of("shaders/", "shader/"),
                false,
                List.of(new MinecraftShaderLoader(), new NexoShaderLoader())
        );

        public static final @NotNull Type<FontResource, Font> FONT = new Type<>(
                FontResource.class,
                "font",
                List.of("fonts/", "font/"),
                false,
                List.of(new TtfFontLoader(), new OtfFontLoader())
        );

        public static final @NotNull Type<LanguageResource, Language> LANGUAGE = new Type<>(
                LanguageResource.class,
                "language",
                List.of("lang/", "language/", "languages/"),
                false,
                List.of(new JsonLanguageLoader())
        );

        public static final @NotNull Type<AudioResource, Audio> AUDIO = new Type<>(
                AudioResource.class,
                "audio",
                List.of("sounds/", "sound/", "audio/"),
                true,
                List.of(new OggAudioLoader(), new WavAudioLoader(), new Mp3AudioLoader())
        );

        private final @NotNull Class<T> type;
        private final @NotNull String name;
        private final @NotNull List<@NotNull String> prefixes;
        private final boolean fallbackAll;
        private final @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders;

        private Type(
                @NotNull Class<T> type,
                @NotNull String name,
                @NotNull List<@NotNull String> prefixes,
                boolean fallbackAll,
                @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders
        ) {
            this.type = type;
            this.name = name;
            this.prefixes = List.copyOf(prefixes);
            this.fallbackAll = fallbackAll;
            this.defaultLoaders = List.copyOf(defaultLoaders);
        }

        public @NotNull Class<T> type() {
            return this.type;
        }

        public @NotNull String name() {
            return this.name;
        }

        public @NotNull List<@NotNull String> prefixes() {
            return this.prefixes;
        }

        public boolean fallbackAll() {
            return this.fallbackAll;
        }

        public @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders() {
            return this.defaultLoaders;
        }

        @Override
        public boolean equals(@Nullable Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Type<?, ?> that)) {
                return false;
            }
            return this.type.equals(that.type);
        }

        @Override
        public int hashCode() {
            return this.type.hashCode();
        }

        public boolean isInstance(@NotNull Resource<?> resource) {
            return this.type.isInstance(resource);
        }

        public @NotNull T cast(@NotNull Resource<?> resource) {
            return this.type.cast(resource);
        }

    }

}
