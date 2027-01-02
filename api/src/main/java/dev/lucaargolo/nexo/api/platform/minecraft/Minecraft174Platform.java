package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft174Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft172Platform.Blocks blocks();

    @NotNull Minecraft172Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft172Platform.Entities entities();

    @NotNull Minecraft172Platform.Sounds sounds();

    @NotNull Minecraft172Platform.Particles particles();

    @NotNull Minecraft172Platform.Loots loots();

    @NotNull Minecraft172Platform.Biomes biomes();

    @NotNull Minecraft172Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft172Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Minecraft172Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft172Platform.Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft172Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull ImagesEffect effect();

        @NotNull Minecraft161Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft172Platform.ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft161Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft172Platform.Shaders {

        @Nullable Resource<Shader> notch();

    }

    @ApiStatus.NonExtendable
    interface ImagesEffect {

        @Nullable Resource<Image> dither();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft172Platform.ImagesGui {

        @Nullable Resource<Image> streamIndicator();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft161Platform.Languages {

        @Nullable Resource<Language> astEs();

        @Nullable Resource<Language> gvIm();

        @Nullable Resource<Language> miNz();

        @Nullable Resource<Language> ndsDe();

        @Nullable Resource<Language> valEs();

    }

}
