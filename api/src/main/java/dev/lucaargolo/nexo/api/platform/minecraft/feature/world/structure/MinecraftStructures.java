package dev.lucaargolo.nexo.api.platform.minecraft.feature.world.structure;

import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftStructures {

    default @NotNull Feature.Identity<StructureBase> abandonedCampBambooJungle() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_bamboo_jungle"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampBirchForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_birch_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampCherryGrove() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_cherry_grove"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampDappledForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_dappled_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampFlowerForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_flower_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampMeadow() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_meadow"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthBirchForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_birch_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthPineTaiga() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_pine_taiga"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthSpruceTaiga() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_spruce_taiga"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampPaleGarden() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_pale_garden"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampSavanna() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_savanna"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampSnowyTaiga() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_snowy_taiga"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampSparseJungle() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_sparse_jungle"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampSwamp() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_swamp"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampTaiga() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_taiga"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampWindsweptForest() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_windswept_forest"));
    }

    default @NotNull Feature.Identity<StructureBase> abandonedCampWoodedBadlands() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_wooded_badlands"));
    }

    default @NotNull Feature.Identity<StructureBase> ancientCity() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ancient_city"));
    }

    default @NotNull Feature.Identity<StructureBase> bastionRemnant() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "bastion_remnant"));
    }

    default @NotNull Feature.Identity<StructureBase> buriedTreasure() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "buried_treasure"));
    }

    default @NotNull Feature.Identity<StructureBase> desertPyramid() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "desert_pyramid"));
    }

    default @NotNull Feature.Identity<StructureBase> endCity() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "end_city"));
    }

    default @NotNull Feature.Identity<StructureBase> fortress() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "fortress"));
    }

    default @NotNull Feature.Identity<StructureBase> igloo() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "igloo"));
    }

    default @NotNull Feature.Identity<StructureBase> junglePyramid() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "jungle_pyramid"));
    }

    default @NotNull Feature.Identity<StructureBase> mansion() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "mansion"));
    }

    default @NotNull Feature.Identity<StructureBase> mineshaft() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "mineshaft"));
    }

    default @NotNull Feature.Identity<StructureBase> mineshaftMesa() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "mineshaft_mesa"));
    }

    default @NotNull Feature.Identity<StructureBase> monument() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "monument"));
    }

    default @NotNull Feature.Identity<StructureBase> netherFossil() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "nether_fossil"));
    }

    default @NotNull Feature.Identity<StructureBase> oceanRuinCold() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ocean_ruin_cold"));
    }

    default @NotNull Feature.Identity<StructureBase> oceanRuinWarm() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ocean_ruin_warm"));
    }

    default @NotNull Feature.Identity<StructureBase> pillagerOutpost() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "pillager_outpost"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortal() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalDesert() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_desert"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalJungle() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_jungle"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalMountain() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_mountain"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalNether() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_nether"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalOcean() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_ocean"));
    }

    default @NotNull Feature.Identity<StructureBase> ruinedPortalSwamp() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "ruined_portal_swamp"));
    }

    default @NotNull Feature.Identity<StructureBase> shipwreck() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "shipwreck"));
    }

    default @NotNull Feature.Identity<StructureBase> shipwreckBeached() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "shipwreck_beached"));
    }

    default @NotNull Feature.Identity<StructureBase> stronghold() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "stronghold"));
    }

    default @NotNull Feature.Identity<StructureBase> swampHut() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "swamp_hut"));
    }

    default @NotNull Feature.Identity<StructureBase> trailRuins() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "trail_ruins"));
    }

    default @NotNull Feature.Identity<StructureBase> trialChambers() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "trial_chambers"));
    }

    default @NotNull Feature.Identity<StructureBase> villageDesert() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "village_desert"));
    }

    default @NotNull Feature.Identity<StructureBase> villagePlains() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "village_plains"));
    }

    default @NotNull Feature.Identity<StructureBase> villageSavanna() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "village_savanna"));
    }

    default @NotNull Feature.Identity<StructureBase> villageSnowy() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "village_snowy"));
    }

    default @NotNull Feature.Identity<StructureBase> villageTaiga() {
        return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "village_taiga"));
    }

}
