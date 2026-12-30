package dev.lucaargolo.nexo.api.resource;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft114LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft117LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1205LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft120LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1212LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft19LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft263LootLoader;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft112RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft113RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft114RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft116RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1205RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft120RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1212RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft264RecipeLoader;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.resource.audio.loader.Mp3AudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.OggAudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.WavAudioLoader;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.font.loader.OtfFontLoader;
import dev.lucaargolo.nexo.api.resource.font.loader.TtfFontLoader;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.image.loader.JpegImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.PngImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.WebpImageLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.language.loader.JsonLanguageLoader;
import dev.lucaargolo.nexo.api.resource.language.loader.LangLanguageLoader;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.model.loader.GltfModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1152ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft12111ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1212ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1216ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1219ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft18ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft19ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft261ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft263ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.ObjModelLoader;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft115ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft117ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft12111ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft1212ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft1215ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft1216ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft17ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft264ShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.NexoShaderLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public final class Resource<V> {

    private final @NotNull Type<V> type;
    private final @NotNull Location location;
    private @Nullable V value;
    private final @Nullable Supplier<@Nullable V> supplier;

    @ApiStatus.Internal
    public Resource(@NotNull Type<V> type, @NotNull Location location, @Nullable V value, @Nullable Supplier<@Nullable V> supplier) {
        this.type = Objects.requireNonNull(type, "type");
        this.location = Objects.requireNonNull(location, "location");
        this.value = value;
        this.supplier = supplier;
    }

    public @NotNull Type<V> type() {
        return this.type;
    }

    public @NotNull Location location() {
        return this.location;
    }

    public @NotNull V value() {
        V resolved = orNull();
        if (resolved == null) {
            throw new IllegalStateException("Resource " + this.location + " is not resolved");
        }
        return resolved;
    }

    public @Nullable V orNull() {
        if (this.value == null && this.supplier != null) {
            this.value = this.supplier.get();
        }
        return this.value;
    }

    public byte @Nullable [] data() {
        V resolved = orNull();
        return resolved != null ? this.type.data(resolved) : null;
    }

    public boolean resolved() {
        return this.value != null;
    }

    public enum Policy {
        LENIENT,
        STRICT
    }

    public static final class Type<V> {

        public static final @NotNull Type<Model> MODEL = new Type<>(
                Model.class,
                "model",
                List.of("models/", "model/"),
                false,
                Model::data,
                List.of(
                        new Minecraft18ModelLoader(),
                        new Minecraft19ModelLoader(),
                        new Minecraft1152ModelLoader(),
                        new Minecraft1212ModelLoader(),
                        new Minecraft1216ModelLoader(),
                        new Minecraft1219ModelLoader(),
                        new Minecraft12111ModelLoader(),
                        new Minecraft261ModelLoader(),
                        new Minecraft263ModelLoader(),
                        new ObjModelLoader(),
                        new GltfModelLoader()
                )
        );

        public static final @NotNull Type<Image> IMAGE = new Type<>(
                Image.class,
                "image",
                List.of("textures/", "texture/", "images/", "image/"),
                false,
                Image::data,
                List.of(new PngImageLoader(), new JpegImageLoader(), new WebpImageLoader())
        );

        public static final @NotNull Type<Shader> SHADER = new Type<>(
                Shader.class,
                "shader",
                List.of("shaders/", "shader/"),
                false,
                Shader::data,
                List.of(
                        new Minecraft17ShaderLoader(),
                        new Minecraft115ShaderLoader(),
                        new Minecraft117ShaderLoader(),
                        new Minecraft1212ShaderLoader(),
                        new Minecraft1215ShaderLoader(),
                        new Minecraft1216ShaderLoader(),
                        new Minecraft12111ShaderLoader(),
                        new Minecraft264ShaderLoader(),
                        new NexoShaderLoader()
                )
        );

        public static final @NotNull Type<Font> FONT = new Type<>(
                Font.class,
                "font",
                List.of("fonts/", "font/"),
                false,
                Font::data,
                List.of(new TtfFontLoader(), new OtfFontLoader())
        );

        public static final @NotNull Type<Language> LANGUAGE = new Type<>(
                Language.class,
                "language",
                List.of("lang/", "language/", "languages/"),
                false,
                Language::data,
                List.of(new JsonLanguageLoader(), new LangLanguageLoader())
        );

        public static final @NotNull Type<Audio> AUDIO = new Type<>(
                Audio.class,
                "audio",
                List.of("sounds/", "sound/", "audio/"),
                true,
                Audio::data,
                List.of(new OggAudioLoader(), new WavAudioLoader(), new Mp3AudioLoader())
        );

        public static final @NotNull Type<Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase>> RECIPE = new Type<>(
                Nexo.type(Function.class),
                "recipe",
                List.of("recipes/", "recipe/"),
                false,
                value -> null,
                List.of(
                        new Minecraft112RecipeLoader(),
                        new Minecraft113RecipeLoader(),
                        new Minecraft114RecipeLoader(),
                        new Minecraft116RecipeLoader(),
                        new Minecraft120RecipeLoader(),
                        new Minecraft1205RecipeLoader(),
                        new Minecraft1212RecipeLoader(),
                        new Minecraft264RecipeLoader()
                )
        );

        public static final @NotNull Type<Function<Feature.@NotNull Identity<?>, @Nullable LootBase>> LOOT = new Type<>(
                Nexo.type(Function.class),
                "loot",
                List.of("loot_tables/", "loot_table/", "loots/", "loot/"),
                false,
                value -> null,
                List.of(
                        new Minecraft19LootLoader(),
                        new Minecraft114LootLoader(),
                        new Minecraft117LootLoader(),
                        new Minecraft120LootLoader(),
                        new Minecraft1205LootLoader(),
                        new Minecraft1212LootLoader(),
                        new Minecraft263LootLoader()
                )
        );

        private final @NotNull Class<V> type;
        private final @NotNull String name;
        private final @NotNull List<@NotNull String> prefixes;
        private final boolean fallbackAll;
        private final @NotNull Function<@NotNull V, byte @Nullable []> dataExtractor;
        private final @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders;

        private Type(
                @NotNull Class<V> type,
                @NotNull String name,
                @NotNull List<@NotNull String> prefixes,
                boolean fallbackAll,
                @NotNull Function<@NotNull V, byte @Nullable []> dataExtractor,
                @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders
        ) {
            this.type = type;
            this.name = name;
            this.prefixes = List.copyOf(prefixes);
            this.fallbackAll = fallbackAll;
            this.dataExtractor = dataExtractor;
            this.defaultLoaders = List.copyOf(defaultLoaders);
        }

        public @NotNull Class<V> type() {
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
            if (!(o instanceof Type<?> that)) {
                return false;
            }
            return this.type.equals(that.type) && this.name.equals(that.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.type, this.name);
        }

        public byte @Nullable [] data(@NotNull V value) {
            return this.dataExtractor.apply(value);
        }

        public boolean isInstance(@NotNull Resource<?> resource) {
            return this.equals(resource.type());
        }

        public @NotNull Resource<V> cast(@NotNull Resource<?> resource) {
            if (!isInstance(resource)) {
                throw new ClassCastException("Resource " + resource.location() + " is not of type " + this.name);
            }
            return Nexo.<Resource<V>>type(Resource.class).cast(resource);
        }

        public static <V> @NotNull Type<V> of(
                @NotNull Class<V> type,
                @NotNull String name,
                @NotNull List<@NotNull String> prefixes,
                @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders
        ) {
            return new Type<>(
                    Objects.requireNonNull(type, "type"),
                    Objects.requireNonNull(name, "name"),
                    Objects.requireNonNull(prefixes, "prefixes"),
                    false,
                    value -> null,
                    Objects.requireNonNull(defaultLoaders, "defaultLoaders")
            );
        }

        public static <V> @NotNull Type<V> of(
                @NotNull Class<V> type,
                @NotNull String name,
                @NotNull List<@NotNull String> prefixes,
                boolean fallbackAll,
                @NotNull Function<@NotNull V, byte @Nullable []> dataExtractor,
                @NotNull List<@NotNull ResourceLoader<V>> defaultLoaders
        ) {
            return new Type<>(
                    Objects.requireNonNull(type, "type"),
                    Objects.requireNonNull(name, "name"),
                    Objects.requireNonNull(prefixes, "prefixes"),
                    fallbackAll,
                    Objects.requireNonNull(dataExtractor, "dataExtractor"),
                    Objects.requireNonNull(defaultLoaders, "defaultLoaders")
            );
        }

    }

}
