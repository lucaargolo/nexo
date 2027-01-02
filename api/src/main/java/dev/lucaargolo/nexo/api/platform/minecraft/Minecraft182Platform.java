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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull Minecraft180Platform.ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull Minecraft100Platform.BlockShapes blockShape();

        @NotNull Minecraft142Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft100Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft100Platform.FluidSounds fluidSound();

        @NotNull Minecraft172Platform.SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull Minecraft172Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft180Platform.RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft180Platform.Entities {

        @NotNull Feature.Identity<EntityBase> egg();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft180Platform.ModelsBlock {

        @Nullable Resource<Model> blackPaneNew();

        @Nullable Resource<Model> blackPaneNsw();

        @Nullable Resource<Model> blackPaneNw();

        @Nullable Resource<Model> blackPaneS();

        @Nullable Resource<Model> blackPaneSe();

        @Nullable Resource<Model> blackPaneSew();

        @Nullable Resource<Model> blackPaneSw();

        @Nullable Resource<Model> bluePaneNew();

        @Nullable Resource<Model> bluePaneNsw();

        @Nullable Resource<Model> bluePaneNw();

        @Nullable Resource<Model> bluePaneS();

        @Nullable Resource<Model> bluePaneSe();

        @Nullable Resource<Model> bluePaneSew();

        @Nullable Resource<Model> bluePaneSw();

        @Nullable Resource<Model> brownPaneNew();

        @Nullable Resource<Model> brownPaneNsw();

        @Nullable Resource<Model> brownPaneNw();

        @Nullable Resource<Model> brownPaneS();

        @Nullable Resource<Model> brownPaneSe();

        @Nullable Resource<Model> brownPaneSew();

        @Nullable Resource<Model> brownPaneSw();

        @Nullable Resource<Model> cyanPaneNew();

        @Nullable Resource<Model> cyanPaneNsw();

        @Nullable Resource<Model> cyanPaneNw();

        @Nullable Resource<Model> cyanPaneS();

        @Nullable Resource<Model> cyanPaneSe();

        @Nullable Resource<Model> cyanPaneSew();

        @Nullable Resource<Model> cyanPaneSw();

        @Nullable Resource<Model> glassPaneNew();

        @Nullable Resource<Model> glassPaneNsw();

        @Nullable Resource<Model> glassPaneNw();

        @Nullable Resource<Model> glassPaneS();

        @Nullable Resource<Model> glassPaneSe();

        @Nullable Resource<Model> glassPaneSew();

        @Nullable Resource<Model> glassPaneSw();

        @Nullable Resource<Model> grayPaneNew();

        @Nullable Resource<Model> grayPaneNsw();

        @Nullable Resource<Model> grayPaneNw();

        @Nullable Resource<Model> grayPaneS();

        @Nullable Resource<Model> grayPaneSe();

        @Nullable Resource<Model> grayPaneSew();

        @Nullable Resource<Model> grayPaneSw();

        @Nullable Resource<Model> greenPaneNew();

        @Nullable Resource<Model> greenPaneNsw();

        @Nullable Resource<Model> greenPaneNw();

        @Nullable Resource<Model> greenPaneS();

        @Nullable Resource<Model> greenPaneSe();

        @Nullable Resource<Model> greenPaneSew();

        @Nullable Resource<Model> greenPaneSw();

        @Nullable Resource<Model> lightBluePaneNew();

        @Nullable Resource<Model> lightBluePaneNsw();

        @Nullable Resource<Model> lightBluePaneNw();

        @Nullable Resource<Model> lightBluePaneS();

        @Nullable Resource<Model> lightBluePaneSe();

        @Nullable Resource<Model> lightBluePaneSew();

        @Nullable Resource<Model> lightBluePaneSw();

        @Nullable Resource<Model> limePaneNew();

        @Nullable Resource<Model> limePaneNsw();

        @Nullable Resource<Model> limePaneNw();

        @Nullable Resource<Model> limePaneS();

        @Nullable Resource<Model> limePaneSe();

        @Nullable Resource<Model> limePaneSew();

        @Nullable Resource<Model> limePaneSw();

        @Nullable Resource<Model> magentaPaneNew();

        @Nullable Resource<Model> magentaPaneNsw();

        @Nullable Resource<Model> magentaPaneNw();

        @Nullable Resource<Model> magentaPaneS();

        @Nullable Resource<Model> magentaPaneSe();

        @Nullable Resource<Model> magentaPaneSew();

        @Nullable Resource<Model> magentaPaneSw();

        @Nullable Resource<Model> orangePaneNew();

        @Nullable Resource<Model> orangePaneNsw();

        @Nullable Resource<Model> orangePaneNw();

        @Nullable Resource<Model> orangePaneS();

        @Nullable Resource<Model> orangePaneSe();

        @Nullable Resource<Model> orangePaneSew();

        @Nullable Resource<Model> orangePaneSw();

        @Nullable Resource<Model> paneNew();

        @Nullable Resource<Model> paneNsw();

        @Nullable Resource<Model> paneNw();

        @Nullable Resource<Model> paneS();

        @Nullable Resource<Model> paneSe();

        @Nullable Resource<Model> paneSew();

        @Nullable Resource<Model> paneSw();

        @Nullable Resource<Model> pinkPaneNew();

        @Nullable Resource<Model> pinkPaneNsw();

        @Nullable Resource<Model> pinkPaneNw();

        @Nullable Resource<Model> pinkPaneS();

        @Nullable Resource<Model> pinkPaneSe();

        @Nullable Resource<Model> pinkPaneSew();

        @Nullable Resource<Model> pinkPaneSw();

        @Nullable Resource<Model> purplePaneNew();

        @Nullable Resource<Model> purplePaneNsw();

        @Nullable Resource<Model> purplePaneNw();

        @Nullable Resource<Model> purplePaneS();

        @Nullable Resource<Model> purplePaneSe();

        @Nullable Resource<Model> purplePaneSew();

        @Nullable Resource<Model> purplePaneSw();

        @Nullable Resource<Model> redPaneNew();

        @Nullable Resource<Model> redPaneNsw();

        @Nullable Resource<Model> redPaneNw();

        @Nullable Resource<Model> redPaneS();

        @Nullable Resource<Model> redPaneSe();

        @Nullable Resource<Model> redPaneSew();

        @Nullable Resource<Model> redPaneSw();

        @Nullable Resource<Model> silverPaneNew();

        @Nullable Resource<Model> silverPaneNsw();

        @Nullable Resource<Model> silverPaneNw();

        @Nullable Resource<Model> silverPaneS();

        @Nullable Resource<Model> silverPaneSe();

        @Nullable Resource<Model> silverPaneSew();

        @Nullable Resource<Model> silverPaneSw();

        @Nullable Resource<Model> whitePaneNew();

        @Nullable Resource<Model> whitePaneNsw();

        @Nullable Resource<Model> whitePaneNw();

        @Nullable Resource<Model> whitePaneS();

        @Nullable Resource<Model> whitePaneSe();

        @Nullable Resource<Model> whitePaneSew();

        @Nullable Resource<Model> whitePaneSw();

        @Nullable Resource<Model> yellowPaneNew();

        @Nullable Resource<Model> yellowPaneNsw();

        @Nullable Resource<Model> yellowPaneNw();

        @Nullable Resource<Model> yellowPaneS();

        @Nullable Resource<Model> yellowPaneSe();

        @Nullable Resource<Model> yellowPaneSew();

        @Nullable Resource<Model> yellowPaneSw();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms extends Minecraft180Platform.ModelTransforms {

        @Nullable Key<Key.ModelTransform> ground();

        @Nullable Key<Key.ModelTransform> head();

        @Nullable Key<Key.ModelTransform> none();

    }

}
