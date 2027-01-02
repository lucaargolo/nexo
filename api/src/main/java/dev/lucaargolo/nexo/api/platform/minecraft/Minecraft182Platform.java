package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft182Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft180Platform.Blocks blocks();

    @NotNull Minecraft180Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Minecraft180Platform.Sounds sounds();

    @NotNull Minecraft180Platform.Particles particles();

    @NotNull Minecraft180Platform.Loots loots();

    @NotNull Minecraft180Platform.Biomes biomes();

    @NotNull Minecraft172Platform.Decorations decorations();

    @NotNull Minecraft180Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft180Platform.Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft180Platform.Languages languages();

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

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft180Platform.Entities {

        @NotNull Feature.Identity<EntityBase> egg();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft180Platform.Models {

        @Nullable Resource<Model> blockBlackPaneNew();

        @Nullable Resource<Model> blockBlackPaneNsw();

        @Nullable Resource<Model> blockBlackPaneNw();

        @Nullable Resource<Model> blockBlackPaneS();

        @Nullable Resource<Model> blockBlackPaneSe();

        @Nullable Resource<Model> blockBlackPaneSew();

        @Nullable Resource<Model> blockBlackPaneSw();

        @Nullable Resource<Model> blockBluePaneNew();

        @Nullable Resource<Model> blockBluePaneNsw();

        @Nullable Resource<Model> blockBluePaneNw();

        @Nullable Resource<Model> blockBluePaneS();

        @Nullable Resource<Model> blockBluePaneSe();

        @Nullable Resource<Model> blockBluePaneSew();

        @Nullable Resource<Model> blockBluePaneSw();

        @Nullable Resource<Model> blockBrownPaneNew();

        @Nullable Resource<Model> blockBrownPaneNsw();

        @Nullable Resource<Model> blockBrownPaneNw();

        @Nullable Resource<Model> blockBrownPaneS();

        @Nullable Resource<Model> blockBrownPaneSe();

        @Nullable Resource<Model> blockBrownPaneSew();

        @Nullable Resource<Model> blockBrownPaneSw();

        @Nullable Resource<Model> blockCyanPaneNew();

        @Nullable Resource<Model> blockCyanPaneNsw();

        @Nullable Resource<Model> blockCyanPaneNw();

        @Nullable Resource<Model> blockCyanPaneS();

        @Nullable Resource<Model> blockCyanPaneSe();

        @Nullable Resource<Model> blockCyanPaneSew();

        @Nullable Resource<Model> blockCyanPaneSw();

        @Nullable Resource<Model> blockGlassPaneNew();

        @Nullable Resource<Model> blockGlassPaneNsw();

        @Nullable Resource<Model> blockGlassPaneNw();

        @Nullable Resource<Model> blockGlassPaneS();

        @Nullable Resource<Model> blockGlassPaneSe();

        @Nullable Resource<Model> blockGlassPaneSew();

        @Nullable Resource<Model> blockGlassPaneSw();

        @Nullable Resource<Model> blockGrayPaneNew();

        @Nullable Resource<Model> blockGrayPaneNsw();

        @Nullable Resource<Model> blockGrayPaneNw();

        @Nullable Resource<Model> blockGrayPaneS();

        @Nullable Resource<Model> blockGrayPaneSe();

        @Nullable Resource<Model> blockGrayPaneSew();

        @Nullable Resource<Model> blockGrayPaneSw();

        @Nullable Resource<Model> blockGreenPaneNew();

        @Nullable Resource<Model> blockGreenPaneNsw();

        @Nullable Resource<Model> blockGreenPaneNw();

        @Nullable Resource<Model> blockGreenPaneS();

        @Nullable Resource<Model> blockGreenPaneSe();

        @Nullable Resource<Model> blockGreenPaneSew();

        @Nullable Resource<Model> blockGreenPaneSw();

        @Nullable Resource<Model> blockLightBluePaneNew();

        @Nullable Resource<Model> blockLightBluePaneNsw();

        @Nullable Resource<Model> blockLightBluePaneNw();

        @Nullable Resource<Model> blockLightBluePaneS();

        @Nullable Resource<Model> blockLightBluePaneSe();

        @Nullable Resource<Model> blockLightBluePaneSew();

        @Nullable Resource<Model> blockLightBluePaneSw();

        @Nullable Resource<Model> blockLimePaneNew();

        @Nullable Resource<Model> blockLimePaneNsw();

        @Nullable Resource<Model> blockLimePaneNw();

        @Nullable Resource<Model> blockLimePaneS();

        @Nullable Resource<Model> blockLimePaneSe();

        @Nullable Resource<Model> blockLimePaneSew();

        @Nullable Resource<Model> blockLimePaneSw();

        @Nullable Resource<Model> blockMagentaPaneNew();

        @Nullable Resource<Model> blockMagentaPaneNsw();

        @Nullable Resource<Model> blockMagentaPaneNw();

        @Nullable Resource<Model> blockMagentaPaneS();

        @Nullable Resource<Model> blockMagentaPaneSe();

        @Nullable Resource<Model> blockMagentaPaneSew();

        @Nullable Resource<Model> blockMagentaPaneSw();

        @Nullable Resource<Model> blockOrangePaneNew();

        @Nullable Resource<Model> blockOrangePaneNsw();

        @Nullable Resource<Model> blockOrangePaneNw();

        @Nullable Resource<Model> blockOrangePaneS();

        @Nullable Resource<Model> blockOrangePaneSe();

        @Nullable Resource<Model> blockOrangePaneSew();

        @Nullable Resource<Model> blockOrangePaneSw();

        @Nullable Resource<Model> blockPaneNew();

        @Nullable Resource<Model> blockPaneNsw();

        @Nullable Resource<Model> blockPaneNw();

        @Nullable Resource<Model> blockPaneS();

        @Nullable Resource<Model> blockPaneSe();

        @Nullable Resource<Model> blockPaneSew();

        @Nullable Resource<Model> blockPaneSw();

        @Nullable Resource<Model> blockPinkPaneNew();

        @Nullable Resource<Model> blockPinkPaneNsw();

        @Nullable Resource<Model> blockPinkPaneNw();

        @Nullable Resource<Model> blockPinkPaneS();

        @Nullable Resource<Model> blockPinkPaneSe();

        @Nullable Resource<Model> blockPinkPaneSew();

        @Nullable Resource<Model> blockPinkPaneSw();

        @Nullable Resource<Model> blockPurplePaneNew();

        @Nullable Resource<Model> blockPurplePaneNsw();

        @Nullable Resource<Model> blockPurplePaneNw();

        @Nullable Resource<Model> blockPurplePaneS();

        @Nullable Resource<Model> blockPurplePaneSe();

        @Nullable Resource<Model> blockPurplePaneSew();

        @Nullable Resource<Model> blockPurplePaneSw();

        @Nullable Resource<Model> blockRedPaneNew();

        @Nullable Resource<Model> blockRedPaneNsw();

        @Nullable Resource<Model> blockRedPaneNw();

        @Nullable Resource<Model> blockRedPaneS();

        @Nullable Resource<Model> blockRedPaneSe();

        @Nullable Resource<Model> blockRedPaneSew();

        @Nullable Resource<Model> blockRedPaneSw();

        @Nullable Resource<Model> blockSilverPaneNew();

        @Nullable Resource<Model> blockSilverPaneNsw();

        @Nullable Resource<Model> blockSilverPaneNw();

        @Nullable Resource<Model> blockSilverPaneS();

        @Nullable Resource<Model> blockSilverPaneSe();

        @Nullable Resource<Model> blockSilverPaneSew();

        @Nullable Resource<Model> blockSilverPaneSw();

        @Nullable Resource<Model> blockWhitePaneNew();

        @Nullable Resource<Model> blockWhitePaneNsw();

        @Nullable Resource<Model> blockWhitePaneNw();

        @Nullable Resource<Model> blockWhitePaneS();

        @Nullable Resource<Model> blockWhitePaneSe();

        @Nullable Resource<Model> blockWhitePaneSew();

        @Nullable Resource<Model> blockWhitePaneSw();

        @Nullable Resource<Model> blockYellowPaneNew();

        @Nullable Resource<Model> blockYellowPaneNsw();

        @Nullable Resource<Model> blockYellowPaneNw();

        @Nullable Resource<Model> blockYellowPaneS();

        @Nullable Resource<Model> blockYellowPaneSe();

        @Nullable Resource<Model> blockYellowPaneSew();

        @Nullable Resource<Model> blockYellowPaneSw();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms extends Minecraft180Platform.ModelTransforms {

        @Nullable Key<Key.ModelTransform> ground();

        @Nullable Key<Key.ModelTransform> head();

        @Nullable Key<Key.ModelTransform> none();

    }

}
