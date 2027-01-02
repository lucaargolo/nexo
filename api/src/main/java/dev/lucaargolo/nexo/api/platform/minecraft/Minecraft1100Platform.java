package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1100Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft190Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft190Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft191Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft190Platform.Keys keys();

    @NotNull Minecraft190Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft190Platform.SoundsItem item();

        @NotNull Minecraft172Platform.SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft172Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft190Platform.LootsBlock block();

        @NotNull Minecraft191Platform.LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull Minecraft190Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft190Platform.Items {

        @NotNull Feature.Identity<ItemBase> boneBlock();

        @NotNull Feature.Identity<ItemBase> magmaBlock();

        @NotNull Feature.Identity<ItemBase> netherWartBlock();

        @NotNull Feature.Identity<ItemBase> redNetherBricks();

        @NotNull Feature.Identity<ItemBase> structureBlock();

        @NotNull Feature.Identity<ItemBase> structureVoid();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft190Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> enchantmentTableUse();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft190Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> huskAmbient();

        @NotNull Feature.Identity<SoundBase> huskDeath();

        @NotNull Feature.Identity<SoundBase> huskHurt();

        @NotNull Feature.Identity<SoundBase> huskStep();

        @NotNull Feature.Identity<SoundBase> polarBearAmbient();

        @NotNull Feature.Identity<SoundBase> polarBearAmbientBaby();

        @NotNull Feature.Identity<SoundBase> polarBearDeath();

        @NotNull Feature.Identity<SoundBase> polarBearHurt();

        @NotNull Feature.Identity<SoundBase> polarBearStep();

        @NotNull Feature.Identity<SoundBase> polarBearWarning();

        @NotNull Feature.Identity<SoundBase> strayAmbient();

        @NotNull Feature.Identity<SoundBase> strayDeath();

        @NotNull Feature.Identity<SoundBase> strayHurt();

        @NotNull Feature.Identity<SoundBase> strayStep();

        @NotNull Feature.Identity<SoundBase> witherSkeletonAmbient();

        @NotNull Feature.Identity<SoundBase> witherSkeletonDeath();

        @NotNull Feature.Identity<SoundBase> witherSkeletonHurt();

        @NotNull Feature.Identity<SoundBase> witherSkeletonStep();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft190Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> fallingDust();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft190Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> polarBear();

        @NotNull Feature.Identity<LootBase> stray();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft188Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> chorusPlant();

        @NotNull Feature.Identity<DecorationBase> endIslandDecorated();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft190Platform.Structures {

        @NotNull Feature.Identity<StructureBase> mineshaftMesa();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft193Platform.Commands {

        @NotNull Feature.Identity<CommandBase> teleport();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft190Platform.ImagesBlock {

        @Nullable Resource<Image> boneBlockSide();

        @Nullable Resource<Image> boneBlockTop();

        @Nullable Resource<Image> magma();

        @Nullable Resource<Image> netherWartBlock();

        @Nullable Resource<Image> redNetherBrick();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft190Platform.ImagesEntity {

        @Nullable Resource<Image> bearPolarbear();

        @Nullable Resource<Image> skeletonStray();

        @Nullable Resource<Image> skeletonStrayOverlay();

        @Nullable Resource<Image> zombieHusk();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft190Platform.ImagesItem {

        @Nullable Resource<Image> structureVoid();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft190Platform.ModelsBlock {

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> magma();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> redNetherBrick();

        @Nullable Resource<Model> structureVoid();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft190Platform.ModelsItem {

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> magma();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> redNetherBrick();

        @Nullable Resource<Model> structureVoid();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft190Platform.Languages {

        @Nullable Resource<Language> deAt();

        @Nullable Resource<Language> hawUs();

        @Nullable Resource<Language> mnMn();

        @Nullable Resource<Language> swgDe();

    }

}
