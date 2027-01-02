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

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft142Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft172Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft142Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft172Platform.Shaders {

        @Nullable Resource<Shader> notch();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft172Platform.Images {

        @Nullable Resource<Image> effectDither();

        @Nullable Resource<Image> guiStreamIndicator();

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
