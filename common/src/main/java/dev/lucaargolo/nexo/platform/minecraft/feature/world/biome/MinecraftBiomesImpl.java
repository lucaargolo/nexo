package dev.lucaargolo.nexo.platform.minecraft.feature.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.biome.MinecraftBiomes;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.world.biome.MinecraftBiome;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomesImpl implements MinecraftBiomes {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftBiomesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull BiomeBase badlands() {
        return get("badlands");
    }

    @Override
    public @NotNull BiomeBase bambooJungle() {
        return get("bamboo_jungle");
    }

    @Override
    public @NotNull BiomeBase basaltDeltas() {
        return get("basalt_deltas");
    }

    @Override
    public @NotNull BiomeBase beach() {
        return get("beach");
    }

    @Override
    public @NotNull BiomeBase birchForest() {
        return get("birch_forest");
    }

    @Override
    public @NotNull BiomeBase cherryGrove() {
        return get("cherry_grove");
    }

    @Override
    public @NotNull BiomeBase coldOcean() {
        return get("cold_ocean");
    }

    @Override
    public @NotNull BiomeBase crimsonForest() {
        return get("crimson_forest");
    }

    @Override
    public @NotNull BiomeBase darkForest() {
        return get("dark_forest");
    }

    @Override
    public @NotNull BiomeBase deepColdOcean() {
        return get("deep_cold_ocean");
    }

    @Override
    public @NotNull BiomeBase deepDark() {
        return get("deep_dark");
    }

    @Override
    public @NotNull BiomeBase deepFrozenOcean() {
        return get("deep_frozen_ocean");
    }

    @Override
    public @NotNull BiomeBase deepLukewarmOcean() {
        return get("deep_lukewarm_ocean");
    }

    @Override
    public @NotNull BiomeBase deepOcean() {
        return get("deep_ocean");
    }

    @Override
    public @NotNull BiomeBase desert() {
        return get("desert");
    }

    @Override
    public @NotNull BiomeBase dripstoneCaves() {
        return get("dripstone_caves");
    }

    @Override
    public @NotNull BiomeBase endBarrens() {
        return get("end_barrens");
    }

    @Override
    public @NotNull BiomeBase endHighlands() {
        return get("end_highlands");
    }

    @Override
    public @NotNull BiomeBase endMidlands() {
        return get("end_midlands");
    }

    @Override
    public @NotNull BiomeBase erodedBadlands() {
        return get("eroded_badlands");
    }

    @Override
    public @NotNull BiomeBase flowerForest() {
        return get("flower_forest");
    }

    @Override
    public @NotNull BiomeBase forest() {
        return get("forest");
    }

    @Override
    public @NotNull BiomeBase frozenOcean() {
        return get("frozen_ocean");
    }

    @Override
    public @NotNull BiomeBase frozenPeaks() {
        return get("frozen_peaks");
    }

    @Override
    public @NotNull BiomeBase frozenRiver() {
        return get("frozen_river");
    }

    @Override
    public @NotNull BiomeBase grove() {
        return get("grove");
    }

    @Override
    public @NotNull BiomeBase iceSpikes() {
        return get("ice_spikes");
    }

    @Override
    public @NotNull BiomeBase jaggedPeaks() {
        return get("jagged_peaks");
    }

    @Override
    public @NotNull BiomeBase jungle() {
        return get("jungle");
    }

    @Override
    public @NotNull BiomeBase lukewarmOcean() {
        return get("lukewarm_ocean");
    }

    @Override
    public @NotNull BiomeBase lushCaves() {
        return get("lush_caves");
    }

    @Override
    public @NotNull BiomeBase mangroveSwamp() {
        return get("mangrove_swamp");
    }

    @Override
    public @NotNull BiomeBase meadow() {
        return get("meadow");
    }

    @Override
    public @NotNull BiomeBase mushroomFields() {
        return get("mushroom_fields");
    }

    @Override
    public @NotNull BiomeBase netherWastes() {
        return get("nether_wastes");
    }

    @Override
    public @NotNull BiomeBase ocean() {
        return get("ocean");
    }

    @Override
    public @NotNull BiomeBase oldGrowthBirchForest() {
        return get("old_growth_birch_forest");
    }

    @Override
    public @NotNull BiomeBase oldGrowthPineTaiga() {
        return get("old_growth_pine_taiga");
    }

    @Override
    public @NotNull BiomeBase oldGrowthSpruceTaiga() {
        return get("old_growth_spruce_taiga");
    }

    @Override
    public @NotNull BiomeBase plains() {
        return get("plains");
    }

    @Override
    public @NotNull BiomeBase river() {
        return get("river");
    }

    @Override
    public @NotNull BiomeBase savanna() {
        return get("savanna");
    }

    @Override
    public @NotNull BiomeBase savannaPlateau() {
        return get("savanna_plateau");
    }

    @Override
    public @NotNull BiomeBase smallEndIslands() {
        return get("small_end_islands");
    }

    @Override
    public @NotNull BiomeBase snowyBeach() {
        return get("snowy_beach");
    }

    @Override
    public @NotNull BiomeBase snowyPlains() {
        return get("snowy_plains");
    }

    @Override
    public @NotNull BiomeBase snowySlopes() {
        return get("snowy_slopes");
    }

    @Override
    public @NotNull BiomeBase snowyTaiga() {
        return get("snowy_taiga");
    }

    @Override
    public @NotNull BiomeBase soulSandValley() {
        return get("soul_sand_valley");
    }

    @Override
    public @NotNull BiomeBase sparseJungle() {
        return get("sparse_jungle");
    }

    @Override
    public @NotNull BiomeBase stonyPeaks() {
        return get("stony_peaks");
    }

    @Override
    public @NotNull BiomeBase stonyShore() {
        return get("stony_shore");
    }

    @Override
    public @NotNull BiomeBase sunflowerPlains() {
        return get("sunflower_plains");
    }

    @Override
    public @NotNull BiomeBase swamp() {
        return get("swamp");
    }

    @Override
    public @NotNull BiomeBase taiga() {
        return get("taiga");
    }

    @Override
    public @NotNull BiomeBase theEnd() {
        return get("the_end");
    }

    @Override
    public @NotNull BiomeBase theVoid() {
        return get("the_void");
    }

    @Override
    public @NotNull BiomeBase warmOcean() {
        return get("warm_ocean");
    }

    @Override
    public @NotNull BiomeBase warpedForest() {
        return get("warped_forest");
    }

    @Override
    public @NotNull BiomeBase windsweptForest() {
        return get("windswept_forest");
    }

    @Override
    public @NotNull BiomeBase windsweptGravellyHills() {
        return get("windswept_gravelly_hills");
    }

    @Override
    public @NotNull BiomeBase windsweptHills() {
        return get("windswept_hills");
    }

    @Override
    public @NotNull BiomeBase windsweptSavanna() {
        return get("windswept_savanna");
    }

    @Override
    public @NotNull BiomeBase woodedBadlands() {
        return get("wooded_badlands");
    }

    private @NotNull BiomeBase get(@NotNull String id) {
        return MinecraftBiome.reference(this.nexo, Location.of("minecraft", id));
    }

}
