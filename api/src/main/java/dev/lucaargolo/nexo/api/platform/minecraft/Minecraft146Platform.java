package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft146Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft144Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft131Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft142Platform.Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull Minecraft142Platform.SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft131Platform.LootsChest chest();

        @NotNull Minecraft142Platform.LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull Minecraft142Platform.ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull Minecraft100Platform.ImagesEnvironment environment();

        @NotNull Minecraft110Platform.ImagesFont font();

        @NotNull Minecraft142Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft142Platform.ImagesMisc misc();

        @NotNull Minecraft142Platform.ImagesMob mob();

        @NotNull Minecraft100Platform.ImagesTerrain terrain();

        @NotNull Minecraft100Platform.ImagesTitle title();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> terrain2();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull Minecraft100Platform.ColorsDye dye();

        @NotNull ColorsFirework firework();

        @NotNull Minecraft100Platform.ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft142Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> netherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft144Platform.Items {

        @NotNull Feature.Identity<ItemBase> enchantedBook();

        @NotNull Feature.Identity<ItemBase> fireworkRocket();

        @NotNull Feature.Identity<ItemBase> fireworkStar();

        @NotNull Feature.Identity<ItemBase> netherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft142Platform.Entities {

        @NotNull Feature.Identity<EntityBase> fireworkRocket();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft142Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> arrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLaunch();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft142Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> firework();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft142Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> netherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft131Platform.ImagesItem {

        @Nullable Resource<Image> largexmaschest();

        @Nullable Resource<Image> skis();

        @Nullable Resource<Image> xmaschest();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft142Platform.ModelsBlock {

        @Nullable Resource<Model> netherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft144Platform.ModelsItem {

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> netherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface ColorsFirework {

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color brown();

        @Nullable Color cyan();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color lightBlue();

        @Nullable Color lime();

        @Nullable Color magenta();

        @Nullable Color orange();

        @Nullable Color pink();

        @Nullable Color purple();

        @Nullable Color red();

        @Nullable Color silver();

        @Nullable Color white();

        @Nullable Color yellow();

    }

}
