package dev.lucaargolo.nexo.api.platform.minecraft.feature.world.biome;

import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftBiomes {

    default @NotNull Feature.Identity<BiomeBase> badlands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "badlands"));
    }

    default @NotNull Feature.Identity<BiomeBase> bambooJungle() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "bamboo_jungle"));
    }

    default @NotNull Feature.Identity<BiomeBase> basaltDeltas() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "basalt_deltas"));
    }

    default @NotNull Feature.Identity<BiomeBase> beach() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "beach"));
    }

    default @NotNull Feature.Identity<BiomeBase> birchForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "birch_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> cherryGrove() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "cherry_grove"));
    }

    default @NotNull Feature.Identity<BiomeBase> coldOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "cold_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> crimsonForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "crimson_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> dappledForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "dappled_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> darkForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "dark_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> deepColdOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "deep_cold_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> deepDark() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "deep_dark"));
    }

    default @NotNull Feature.Identity<BiomeBase> deepFrozenOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "deep_frozen_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> deepLukewarmOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "deep_lukewarm_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> deepOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "deep_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> desert() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "desert"));
    }

    default @NotNull Feature.Identity<BiomeBase> dripstoneCaves() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "dripstone_caves"));
    }

    default @NotNull Feature.Identity<BiomeBase> endBarrens() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "end_barrens"));
    }

    default @NotNull Feature.Identity<BiomeBase> endHighlands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "end_highlands"));
    }

    default @NotNull Feature.Identity<BiomeBase> endMidlands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "end_midlands"));
    }

    default @NotNull Feature.Identity<BiomeBase> erodedBadlands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "eroded_badlands"));
    }

    default @NotNull Feature.Identity<BiomeBase> flowerForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "flower_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> forest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> frozenOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "frozen_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> frozenPeaks() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "frozen_peaks"));
    }

    default @NotNull Feature.Identity<BiomeBase> frozenRiver() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "frozen_river"));
    }

    default @NotNull Feature.Identity<BiomeBase> grove() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "grove"));
    }

    default @NotNull Feature.Identity<BiomeBase> iceCaves() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "ice_caves"));
    }

    default @NotNull Feature.Identity<BiomeBase> iceSpikes() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "ice_spikes"));
    }

    default @NotNull Feature.Identity<BiomeBase> jaggedPeaks() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "jagged_peaks"));
    }

    default @NotNull Feature.Identity<BiomeBase> jungle() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "jungle"));
    }

    default @NotNull Feature.Identity<BiomeBase> lukewarmOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "lukewarm_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> lushCaves() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "lush_caves"));
    }

    default @NotNull Feature.Identity<BiomeBase> mangroveSwamp() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "mangrove_swamp"));
    }

    default @NotNull Feature.Identity<BiomeBase> meadow() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "meadow"));
    }

    default @NotNull Feature.Identity<BiomeBase> mushroomFields() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "mushroom_fields"));
    }

    default @NotNull Feature.Identity<BiomeBase> netherWastes() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "nether_wastes"));
    }

    default @NotNull Feature.Identity<BiomeBase> ocean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> oldGrowthBirchForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "old_growth_birch_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> oldGrowthPineTaiga() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "old_growth_pine_taiga"));
    }

    default @NotNull Feature.Identity<BiomeBase> oldGrowthSpruceTaiga() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "old_growth_spruce_taiga"));
    }

    default @NotNull Feature.Identity<BiomeBase> paleGarden() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "pale_garden"));
    }

    default @NotNull Feature.Identity<BiomeBase> plains() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "plains"));
    }

    default @NotNull Feature.Identity<BiomeBase> river() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "river"));
    }

    default @NotNull Feature.Identity<BiomeBase> savanna() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "savanna"));
    }

    default @NotNull Feature.Identity<BiomeBase> savannaPlateau() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "savanna_plateau"));
    }

    default @NotNull Feature.Identity<BiomeBase> smallEndIslands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "small_end_islands"));
    }

    default @NotNull Feature.Identity<BiomeBase> snowyBeach() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "snowy_beach"));
    }

    default @NotNull Feature.Identity<BiomeBase> snowyPlains() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "snowy_plains"));
    }

    default @NotNull Feature.Identity<BiomeBase> snowySlopes() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "snowy_slopes"));
    }

    default @NotNull Feature.Identity<BiomeBase> snowyTaiga() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "snowy_taiga"));
    }

    default @NotNull Feature.Identity<BiomeBase> soulSandValley() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "soul_sand_valley"));
    }

    default @NotNull Feature.Identity<BiomeBase> sparseJungle() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "sparse_jungle"));
    }

    default @NotNull Feature.Identity<BiomeBase> stonyPeaks() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "stony_peaks"));
    }

    default @NotNull Feature.Identity<BiomeBase> stonyShore() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "stony_shore"));
    }

    default @NotNull Feature.Identity<BiomeBase> sulfurCaves() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "sulfur_caves"));
    }

    default @NotNull Feature.Identity<BiomeBase> sunflowerPlains() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "sunflower_plains"));
    }

    default @NotNull Feature.Identity<BiomeBase> swamp() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "swamp"));
    }

    default @NotNull Feature.Identity<BiomeBase> taiga() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "taiga"));
    }

    default @NotNull Feature.Identity<BiomeBase> theEnd() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "the_end"));
    }

    default @NotNull Feature.Identity<BiomeBase> theVoid() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "the_void"));
    }

    default @NotNull Feature.Identity<BiomeBase> warmOcean() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "warm_ocean"));
    }

    default @NotNull Feature.Identity<BiomeBase> warpedForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "warped_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> windsweptForest() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "windswept_forest"));
    }

    default @NotNull Feature.Identity<BiomeBase> windsweptGravellyHills() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "windswept_gravelly_hills"));
    }

    default @NotNull Feature.Identity<BiomeBase> windsweptHills() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "windswept_hills"));
    }

    default @NotNull Feature.Identity<BiomeBase> windsweptSavanna() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "windswept_savanna"));
    }

    default @NotNull Feature.Identity<BiomeBase> woodedBadlands() {
        return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "wooded_badlands"));
    }

}
