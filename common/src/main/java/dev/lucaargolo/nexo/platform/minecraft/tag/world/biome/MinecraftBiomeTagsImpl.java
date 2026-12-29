package dev.lucaargolo.nexo.platform.minecraft.tag.world.biome;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.world.biome.MinecraftBiomeTags;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomeTagsImpl implements MinecraftBiomeTags {

    @Override
    public @NotNull Feature.Tag allowsSurfaceSlimeSpawns() {
        return get("allows_surface_slime_spawns");
    }

    @Override
    public @NotNull Feature.Tag allowsTropicalFishSpawnsAtAnyHeight() {
        return get("allows_tropical_fish_spawns_at_any_height");
    }

    @Override
    public @NotNull Feature.Tag hasCloserWaterFog() {
        return get("has_closer_water_fog");
    }

    @Override
    public @NotNull Feature.Tag hasStructureAncientCity() {
        return get("has_structure/ancient_city");
    }

    @Override
    public @NotNull Feature.Tag hasStructureBastionRemnant() {
        return get("has_structure/bastion_remnant");
    }

    @Override
    public @NotNull Feature.Tag hasStructureBuriedTreasure() {
        return get("has_structure/buried_treasure");
    }

    @Override
    public @NotNull Feature.Tag hasStructureDesertPyramid() {
        return get("has_structure/desert_pyramid");
    }

    @Override
    public @NotNull Feature.Tag hasStructureEndCity() {
        return get("has_structure/end_city");
    }

    @Override
    public @NotNull Feature.Tag hasStructureIgloo() {
        return get("has_structure/igloo");
    }

    @Override
    public @NotNull Feature.Tag hasStructureJungleTemple() {
        return get("has_structure/jungle_temple");
    }

    @Override
    public @NotNull Feature.Tag hasStructureMineshaft() {
        return get("has_structure/mineshaft");
    }

    @Override
    public @NotNull Feature.Tag hasStructureMineshaftMesa() {
        return get("has_structure/mineshaft_mesa");
    }

    @Override
    public @NotNull Feature.Tag hasStructureNetherFortress() {
        return get("has_structure/nether_fortress");
    }

    @Override
    public @NotNull Feature.Tag hasStructureNetherFossil() {
        return get("has_structure/nether_fossil");
    }

    @Override
    public @NotNull Feature.Tag hasStructureOceanMonument() {
        return get("has_structure/ocean_monument");
    }

    @Override
    public @NotNull Feature.Tag hasStructureOceanRuinCold() {
        return get("has_structure/ocean_ruin_cold");
    }

    @Override
    public @NotNull Feature.Tag hasStructureOceanRuinWarm() {
        return get("has_structure/ocean_ruin_warm");
    }

    @Override
    public @NotNull Feature.Tag hasStructurePillagerOutpost() {
        return get("has_structure/pillager_outpost");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalDesert() {
        return get("has_structure/ruined_portal_desert");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalJungle() {
        return get("has_structure/ruined_portal_jungle");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalMountain() {
        return get("has_structure/ruined_portal_mountain");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalNether() {
        return get("has_structure/ruined_portal_nether");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalOcean() {
        return get("has_structure/ruined_portal_ocean");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalStandard() {
        return get("has_structure/ruined_portal_standard");
    }

    @Override
    public @NotNull Feature.Tag hasStructureRuinedPortalSwamp() {
        return get("has_structure/ruined_portal_swamp");
    }

    @Override
    public @NotNull Feature.Tag hasStructureShipwreck() {
        return get("has_structure/shipwreck");
    }

    @Override
    public @NotNull Feature.Tag hasStructureShipwreckBeached() {
        return get("has_structure/shipwreck_beached");
    }

    @Override
    public @NotNull Feature.Tag hasStructureStronghold() {
        return get("has_structure/stronghold");
    }

    @Override
    public @NotNull Feature.Tag hasStructureSwampHut() {
        return get("has_structure/swamp_hut");
    }

    @Override
    public @NotNull Feature.Tag hasStructureTrailRuins() {
        return get("has_structure/trail_ruins");
    }

    @Override
    public @NotNull Feature.Tag hasStructureTrialChambers() {
        return get("has_structure/trial_chambers");
    }

    @Override
    public @NotNull Feature.Tag hasStructureVillageDesert() {
        return get("has_structure/village_desert");
    }

    @Override
    public @NotNull Feature.Tag hasStructureVillagePlains() {
        return get("has_structure/village_plains");
    }

    @Override
    public @NotNull Feature.Tag hasStructureVillageSavanna() {
        return get("has_structure/village_savanna");
    }

    @Override
    public @NotNull Feature.Tag hasStructureVillageSnowy() {
        return get("has_structure/village_snowy");
    }

    @Override
    public @NotNull Feature.Tag hasStructureVillageTaiga() {
        return get("has_structure/village_taiga");
    }

    @Override
    public @NotNull Feature.Tag hasStructureWoodlandMansion() {
        return get("has_structure/woodland_mansion");
    }

    @Override
    public @NotNull Feature.Tag increasedFireBurnout() {
        return get("increased_fire_burnout");
    }

    @Override
    public @NotNull Feature.Tag isBadlands() {
        return get("is_badlands");
    }

    @Override
    public @NotNull Feature.Tag isBeach() {
        return get("is_beach");
    }

    @Override
    public @NotNull Feature.Tag isDeepOcean() {
        return get("is_deep_ocean");
    }

    @Override
    public @NotNull Feature.Tag isEnd() {
        return get("is_end");
    }

    @Override
    public @NotNull Feature.Tag isForest() {
        return get("is_forest");
    }

    @Override
    public @NotNull Feature.Tag isHill() {
        return get("is_hill");
    }

    @Override
    public @NotNull Feature.Tag isJungle() {
        return get("is_jungle");
    }

    @Override
    public @NotNull Feature.Tag isMountain() {
        return get("is_mountain");
    }

    @Override
    public @NotNull Feature.Tag isNether() {
        return get("is_nether");
    }

    @Override
    public @NotNull Feature.Tag isOcean() {
        return get("is_ocean");
    }

    @Override
    public @NotNull Feature.Tag isOverworld() {
        return get("is_overworld");
    }

    @Override
    public @NotNull Feature.Tag isRiver() {
        return get("is_river");
    }

    @Override
    public @NotNull Feature.Tag isSavanna() {
        return get("is_savanna");
    }

    @Override
    public @NotNull Feature.Tag isTaiga() {
        return get("is_taiga");
    }

    @Override
    public @NotNull Feature.Tag mineshaftBlocking() {
        return get("mineshaft_blocking");
    }

    @Override
    public @NotNull Feature.Tag moreFrequentDrownedSpawns() {
        return get("more_frequent_drowned_spawns");
    }

    @Override
    public @NotNull Feature.Tag playsUnderwaterMusic() {
        return get("plays_underwater_music");
    }

    @Override
    public @NotNull Feature.Tag polarBearsSpawnOnAlternateBlocks() {
        return get("polar_bears_spawn_on_alternate_blocks");
    }

    @Override
    public @NotNull Feature.Tag producesCoralsFromBonemeal() {
        return get("produces_corals_from_bonemeal");
    }

    @Override
    public @NotNull Feature.Tag reduceWaterAmbientSpawns() {
        return get("reduce_water_ambient_spawns");
    }

    @Override
    public @NotNull Feature.Tag requiredOceanMonumentSurrounding() {
        return get("required_ocean_monument_surrounding");
    }

    @Override
    public @NotNull Feature.Tag snowGolemMelts() {
        return get("snow_golem_melts");
    }

    @Override
    public @NotNull Feature.Tag spawnsColdVariantFrogs() {
        return get("spawns_cold_variant_frogs");
    }

    @Override
    public @NotNull Feature.Tag spawnsGoldRabbits() {
        return get("spawns_gold_rabbits");
    }

    @Override
    public @NotNull Feature.Tag spawnsSnowFoxes() {
        return get("spawns_snow_foxes");
    }

    @Override
    public @NotNull Feature.Tag spawnsWarmVariantFrogs() {
        return get("spawns_warm_variant_frogs");
    }

    @Override
    public @NotNull Feature.Tag spawnsWhiteRabbits() {
        return get("spawns_white_rabbits");
    }

    @Override
    public @NotNull Feature.Tag strongholdBiasedTo() {
        return get("stronghold_biased_to");
    }

    @Override
    public @NotNull Feature.Tag waterOnMapOutlines() {
        return get("water_on_map_outlines");
    }

    @Override
    public @NotNull Feature.Tag withoutPatrolSpawns() {
        return get("without_patrol_spawns");
    }

    @Override
    public @NotNull Feature.Tag withoutWanderingTraderSpawns() {
        return get("without_wandering_trader_spawns");
    }

    @Override
    public @NotNull Feature.Tag withoutZombieSieges() {
        return get("without_zombie_sieges");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
