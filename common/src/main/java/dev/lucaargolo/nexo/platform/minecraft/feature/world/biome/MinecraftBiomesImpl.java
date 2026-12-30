package dev.lucaargolo.nexo.platform.minecraft.feature.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.biome.MinecraftBiomes;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.feature.Feature;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomesImpl implements MinecraftBiomes {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftBiomesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> badlands() {
        return get("badlands");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> bambooJungle() {
        return get("bamboo_jungle");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> basaltDeltas() {
        return get("basalt_deltas");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> beach() {
        return get("beach");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> birchForest() {
        return get("birch_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> cherryGrove() {
        return get("cherry_grove");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> coldOcean() {
        return get("cold_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> crimsonForest() {
        return get("crimson_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> darkForest() {
        return get("dark_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> deepColdOcean() {
        return get("deep_cold_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> deepDark() {
        return get("deep_dark");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> deepFrozenOcean() {
        return get("deep_frozen_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> deepLukewarmOcean() {
        return get("deep_lukewarm_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> deepOcean() {
        return get("deep_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> desert() {
        return get("desert");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> dripstoneCaves() {
        return get("dripstone_caves");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> endBarrens() {
        return get("end_barrens");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> endHighlands() {
        return get("end_highlands");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> endMidlands() {
        return get("end_midlands");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> erodedBadlands() {
        return get("eroded_badlands");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> flowerForest() {
        return get("flower_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> forest() {
        return get("forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> frozenOcean() {
        return get("frozen_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> frozenPeaks() {
        return get("frozen_peaks");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> frozenRiver() {
        return get("frozen_river");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> grove() {
        return get("grove");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> iceSpikes() {
        return get("ice_spikes");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> jaggedPeaks() {
        return get("jagged_peaks");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> jungle() {
        return get("jungle");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> lukewarmOcean() {
        return get("lukewarm_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> lushCaves() {
        return get("lush_caves");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> mangroveSwamp() {
        return get("mangrove_swamp");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> meadow() {
        return get("meadow");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> mushroomFields() {
        return get("mushroom_fields");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> netherWastes() {
        return get("nether_wastes");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> ocean() {
        return get("ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> oldGrowthBirchForest() {
        return get("old_growth_birch_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> oldGrowthPineTaiga() {
        return get("old_growth_pine_taiga");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> oldGrowthSpruceTaiga() {
        return get("old_growth_spruce_taiga");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> plains() {
        return get("plains");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> river() {
        return get("river");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> savanna() {
        return get("savanna");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> savannaPlateau() {
        return get("savanna_plateau");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> smallEndIslands() {
        return get("small_end_islands");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> snowyBeach() {
        return get("snowy_beach");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> snowyPlains() {
        return get("snowy_plains");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> snowySlopes() {
        return get("snowy_slopes");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> snowyTaiga() {
        return get("snowy_taiga");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> soulSandValley() {
        return get("soul_sand_valley");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> sparseJungle() {
        return get("sparse_jungle");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> stonyPeaks() {
        return get("stony_peaks");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> stonyShore() {
        return get("stony_shore");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> sunflowerPlains() {
        return get("sunflower_plains");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> swamp() {
        return get("swamp");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> taiga() {
        return get("taiga");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> theEnd() {
        return get("the_end");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> theVoid() {
        return get("the_void");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> warmOcean() {
        return get("warm_ocean");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> warpedForest() {
        return get("warped_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> windsweptForest() {
        return get("windswept_forest");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> windsweptGravellyHills() {
        return get("windswept_gravelly_hills");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> windsweptHills() {
        return get("windswept_hills");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> windsweptSavanna() {
        return get("windswept_savanna");
    }

    @Override
    public @NotNull Feature.Identity<BiomeBase> woodedBadlands() {
        return get("wooded_badlands");
    }

    private @NotNull Feature.Identity<BiomeBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.BIOME, Location.of("minecraft", id));
    }

}
