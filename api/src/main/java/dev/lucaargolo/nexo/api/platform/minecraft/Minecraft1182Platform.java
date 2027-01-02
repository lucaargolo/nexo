package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1182Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1170Platform.Blocks blocks();

    @NotNull Minecraft1180Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1170Platform.Entities entities();

    @NotNull Minecraft1180Platform.Sounds sounds();

    @NotNull Minecraft1180Platform.Particles particles();

    @NotNull Minecraft1170Platform.Loots loots();

    @NotNull Minecraft1180Platform.Biomes biomes();

    @NotNull Minecraft1180Platform.Decorations decorations();

    @NotNull Minecraft1162Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1170Platform.Properties properties();

    @NotNull Minecraft1170Platform.Shaders shaders();

    @NotNull Minecraft1180Platform.Images images();

    @NotNull Minecraft1180Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1180Platform.Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull Minecraft1180Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1170Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull BiomeTags biomeTags();

    @NotNull StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

    @NotNull Minecraft1160Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1180Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1180Platform.Commands {

        @NotNull Feature.Identity<CommandBase> placefeature();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1180Platform.BlockTags {

        @NotNull Feature.Tag fallDamageResetting();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags {

        @NotNull Feature.Tag hasStructureBastionRemnant();

        @NotNull Feature.Tag hasStructureBuriedTreasure();

        @NotNull Feature.Tag hasStructureDesertPyramid();

        @NotNull Feature.Tag hasStructureEndCity();

        @NotNull Feature.Tag hasStructureIgloo();

        @NotNull Feature.Tag hasStructureJungleTemple();

        @NotNull Feature.Tag hasStructureMineshaft();

        @NotNull Feature.Tag hasStructureMineshaftMesa();

        @NotNull Feature.Tag hasStructureNetherFortress();

        @NotNull Feature.Tag hasStructureNetherFossil();

        @NotNull Feature.Tag hasStructureOceanMonument();

        @NotNull Feature.Tag hasStructureOceanRuinCold();

        @NotNull Feature.Tag hasStructureOceanRuinWarm();

        @NotNull Feature.Tag hasStructurePillagerOutpost();

        @NotNull Feature.Tag hasStructureRuinedPortalDesert();

        @NotNull Feature.Tag hasStructureRuinedPortalJungle();

        @NotNull Feature.Tag hasStructureRuinedPortalMountain();

        @NotNull Feature.Tag hasStructureRuinedPortalNether();

        @NotNull Feature.Tag hasStructureRuinedPortalOcean();

        @NotNull Feature.Tag hasStructureRuinedPortalStandard();

        @NotNull Feature.Tag hasStructureRuinedPortalSwamp();

        @NotNull Feature.Tag hasStructureShipwreck();

        @NotNull Feature.Tag hasStructureShipwreckBeached();

        @NotNull Feature.Tag hasStructureStronghold();

        @NotNull Feature.Tag hasStructureSwampHut();

        @NotNull Feature.Tag hasStructureVillageDesert();

        @NotNull Feature.Tag hasStructureVillagePlains();

        @NotNull Feature.Tag hasStructureVillageSavanna();

        @NotNull Feature.Tag hasStructureVillageSnowy();

        @NotNull Feature.Tag hasStructureVillageTaiga();

        @NotNull Feature.Tag hasStructureWoodlandMansion();

        @NotNull Feature.Tag isBadlands();

        @NotNull Feature.Tag isBeach();

        @NotNull Feature.Tag isDeepOcean();

        @NotNull Feature.Tag isForest();

        @NotNull Feature.Tag isHill();

        @NotNull Feature.Tag isJungle();

        @NotNull Feature.Tag isMountain();

        @NotNull Feature.Tag isNether();

        @NotNull Feature.Tag isOcean();

        @NotNull Feature.Tag isRiver();

        @NotNull Feature.Tag isTaiga();

    }

    @ApiStatus.NonExtendable
    interface StructureTags {

        @NotNull Feature.Tag dolphinLocated();

        @NotNull Feature.Tag eyeOfEnderLocated();

        @NotNull Feature.Tag mineshaft();

        @NotNull Feature.Tag oceanRuin();

        @NotNull Feature.Tag onOceanExplorerMaps();

        @NotNull Feature.Tag onTreasureMaps();

        @NotNull Feature.Tag onWoodlandExplorerMaps();

        @NotNull Feature.Tag ruinedPortal();

        @NotNull Feature.Tag shipwreck();

        @NotNull Feature.Tag village();

    }

}
