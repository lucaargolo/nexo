package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft121Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft100Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft100Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft100Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft100Platform.Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft110Platform.LootsChest chest();

        @NotNull LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull Minecraft100Platform.ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull Minecraft100Platform.ImagesEnvironment environment();

        @NotNull Minecraft110Platform.ImagesFont font();

        @NotNull Minecraft100Platform.ImagesGui gui();

        @NotNull Minecraft100Platform.ImagesItem item();

        @NotNull Minecraft100Platform.ImagesMisc misc();

        @NotNull ImagesMob mob();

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
    interface Blocks extends Minecraft100Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> redstoneLamp();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft110Platform.Items {

        @NotNull Feature.Identity<ItemBase> experienceBottle();

        @NotNull Feature.Identity<ItemBase> fireCharge();

        @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> redstoneLamp();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft100Platform.Entities {

        @NotNull Feature.Identity<EntityBase> experienceBottle();

        @NotNull Feature.Identity<EntityBase> ironGolem();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> potion();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft100Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> lavaAmbient();

        @NotNull Feature.Identity<SoundBase> lavaPop();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft100Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> catAmbient();

        @NotNull Feature.Identity<SoundBase> catHurt();

        @NotNull Feature.Identity<SoundBase> catPurr();

        @NotNull Feature.Identity<SoundBase> catPurreow();

        @NotNull Feature.Identity<SoundBase> ironGolemAttack();

        @NotNull Feature.Identity<SoundBase> ironGolemDeath();

        @NotNull Feature.Identity<SoundBase> ironGolemHurt();

        @NotNull Feature.Identity<SoundBase> ironGolemStep();

        @NotNull Feature.Identity<SoundBase> zombieAttackIronDoor();

        @NotNull Feature.Identity<SoundBase> zombieAttackWoodenDoor();

        @NotNull Feature.Identity<SoundBase> zombieBreakWoodenDoor();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft100Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> redstoneLamp();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft100Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> ironGolem();

        @NotNull Feature.Identity<LootBase> ocelot();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft110Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> jungle();

    }

    @ApiStatus.NonExtendable
    interface ImagesMob extends Minecraft100Platform.ImagesMob {

        @Nullable Resource<Image> catBlack();

        @Nullable Resource<Image> catRed();

        @Nullable Resource<Image> catSiamese();

        @Nullable Resource<Image> ozelot();

        @Nullable Resource<Image> villagerGolem();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft100Platform.ModelsBlock {

        @Nullable Resource<Model> redstoneLamp();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft110Platform.ModelsItem {

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> redstoneLamp();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft110Platform.Languages {

        @Nullable Resource<Language> eoUy();

        @Nullable Resource<Language> mtMt();

    }

}
