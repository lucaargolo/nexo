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

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft142Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft100Platform.Signals signals();

    @NotNull Colors colors();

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
    interface Sounds extends Minecraft142Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> entityArrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLaunch();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft142Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> firework();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft142Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft142Platform.Images {

        @Nullable Resource<Image> itemLargexmaschest();

        @Nullable Resource<Image> itemSkis();

        @Nullable Resource<Image> itemXmaschest();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft144Platform.Models {

        @Nullable Resource<Model> blockNetherBrickSlab();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemFireworkRocket();

        @Nullable Resource<Model> itemFireworkStar();

        @Nullable Resource<Model> itemNetherBrickSlab();

    }

    @ApiStatus.NonExtendable
    interface Colors extends Minecraft100Platform.Colors {

        @Nullable Color blackFirework();

        @Nullable Color blueFirework();

        @Nullable Color brownFirework();

        @Nullable Color cyanFirework();

        @Nullable Color grayFirework();

        @Nullable Color greenFirework();

        @Nullable Color lightBlueFirework();

        @Nullable Color limeFirework();

        @Nullable Color magentaFirework();

        @Nullable Color orangeFirework();

        @Nullable Color pinkFirework();

        @Nullable Color purpleFirework();

        @Nullable Color redFirework();

        @Nullable Color silverFirework();

        @Nullable Color whiteFirework();

        @Nullable Color yellowFirework();

    }

}
