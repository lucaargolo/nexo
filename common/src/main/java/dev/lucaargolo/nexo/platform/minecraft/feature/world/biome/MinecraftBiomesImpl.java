package dev.lucaargolo.nexo.platform.minecraft.feature.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.biome.MinecraftBiomes;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.world.biome.MinecraftBiome;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftBiomesImpl implements MinecraftBiomes {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftBiomesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable BiomeBase badlands() {
        return get("badlands");
    }

    @Override
    public @Nullable BiomeBase bambooJungle() {
        return get("bamboo_jungle");
    }

    @Override
    public @Nullable BiomeBase basaltDeltas() {
        return get("basalt_deltas");
    }

    @Override
    public @Nullable BiomeBase beach() {
        return get("beach");
    }

    @Override
    public @Nullable BiomeBase birchForest() {
        return get("birch_forest");
    }

    @Override
    public @Nullable BiomeBase cherryGrove() {
        return get("cherry_grove");
    }

    @Override
    public @Nullable BiomeBase coldOcean() {
        return get("cold_ocean");
    }

    @Override
    public @Nullable BiomeBase crimsonForest() {
        return get("crimson_forest");
    }

    @Override
    public @Nullable BiomeBase darkForest() {
        return get("dark_forest");
    }

    @Override
    public @Nullable BiomeBase deepColdOcean() {
        return get("deep_cold_ocean");
    }

    @Override
    public @Nullable BiomeBase deepDark() {
        return get("deep_dark");
    }

    @Override
    public @Nullable BiomeBase deepFrozenOcean() {
        return get("deep_frozen_ocean");
    }

    @Override
    public @Nullable BiomeBase deepLukewarmOcean() {
        return get("deep_lukewarm_ocean");
    }

    @Override
    public @Nullable BiomeBase deepOcean() {
        return get("deep_ocean");
    }

    @Override
    public @Nullable BiomeBase desert() {
        return get("desert");
    }

    @Override
    public @Nullable BiomeBase dripstoneCaves() {
        return get("dripstone_caves");
    }

    @Override
    public @Nullable BiomeBase endBarrens() {
        return get("end_barrens");
    }

    @Override
    public @Nullable BiomeBase endHighlands() {
        return get("end_highlands");
    }

    @Override
    public @Nullable BiomeBase endMidlands() {
        return get("end_midlands");
    }

    @Override
    public @Nullable BiomeBase erodedBadlands() {
        return get("eroded_badlands");
    }

    @Override
    public @Nullable BiomeBase flowerForest() {
        return get("flower_forest");
    }

    @Override
    public @Nullable BiomeBase forest() {
        return get("forest");
    }

    @Override
    public @Nullable BiomeBase frozenOcean() {
        return get("frozen_ocean");
    }

    @Override
    public @Nullable BiomeBase frozenPeaks() {
        return get("frozen_peaks");
    }

    @Override
    public @Nullable BiomeBase frozenRiver() {
        return get("frozen_river");
    }

    @Override
    public @Nullable BiomeBase grove() {
        return get("grove");
    }

    @Override
    public @Nullable BiomeBase iceSpikes() {
        return get("ice_spikes");
    }

    @Override
    public @Nullable BiomeBase jaggedPeaks() {
        return get("jagged_peaks");
    }

    @Override
    public @Nullable BiomeBase jungle() {
        return get("jungle");
    }

    @Override
    public @Nullable BiomeBase lukewarmOcean() {
        return get("lukewarm_ocean");
    }

    @Override
    public @Nullable BiomeBase lushCaves() {
        return get("lush_caves");
    }

    @Override
    public @Nullable BiomeBase mangroveSwamp() {
        return get("mangrove_swamp");
    }

    @Override
    public @Nullable BiomeBase meadow() {
        return get("meadow");
    }

    @Override
    public @Nullable BiomeBase mushroomFields() {
        return get("mushroom_fields");
    }

    @Override
    public @Nullable BiomeBase netherWastes() {
        return get("nether_wastes");
    }

    @Override
    public @Nullable BiomeBase ocean() {
        return get("ocean");
    }

    @Override
    public @Nullable BiomeBase oldGrowthBirchForest() {
        return get("old_growth_birch_forest");
    }

    @Override
    public @Nullable BiomeBase oldGrowthPineTaiga() {
        return get("old_growth_pine_taiga");
    }

    @Override
    public @Nullable BiomeBase oldGrowthSpruceTaiga() {
        return get("old_growth_spruce_taiga");
    }

    @Override
    public @Nullable BiomeBase plains() {
        return get("plains");
    }

    @Override
    public @Nullable BiomeBase river() {
        return get("river");
    }

    @Override
    public @Nullable BiomeBase savanna() {
        return get("savanna");
    }

    @Override
    public @Nullable BiomeBase savannaPlateau() {
        return get("savanna_plateau");
    }

    @Override
    public @Nullable BiomeBase smallEndIslands() {
        return get("small_end_islands");
    }

    @Override
    public @Nullable BiomeBase snowyBeach() {
        return get("snowy_beach");
    }

    @Override
    public @Nullable BiomeBase snowyPlains() {
        return get("snowy_plains");
    }

    @Override
    public @Nullable BiomeBase snowySlopes() {
        return get("snowy_slopes");
    }

    @Override
    public @Nullable BiomeBase snowyTaiga() {
        return get("snowy_taiga");
    }

    @Override
    public @Nullable BiomeBase soulSandValley() {
        return get("soul_sand_valley");
    }

    @Override
    public @Nullable BiomeBase sparseJungle() {
        return get("sparse_jungle");
    }

    @Override
    public @Nullable BiomeBase stonyPeaks() {
        return get("stony_peaks");
    }

    @Override
    public @Nullable BiomeBase stonyShore() {
        return get("stony_shore");
    }

    @Override
    public @Nullable BiomeBase sunflowerPlains() {
        return get("sunflower_plains");
    }

    @Override
    public @Nullable BiomeBase swamp() {
        return get("swamp");
    }

    @Override
    public @Nullable BiomeBase taiga() {
        return get("taiga");
    }

    @Override
    public @Nullable BiomeBase theEnd() {
        return get("the_end");
    }

    @Override
    public @Nullable BiomeBase theVoid() {
        return get("the_void");
    }

    @Override
    public @Nullable BiomeBase warmOcean() {
        return get("warm_ocean");
    }

    @Override
    public @Nullable BiomeBase warpedForest() {
        return get("warped_forest");
    }

    @Override
    public @Nullable BiomeBase windsweptForest() {
        return get("windswept_forest");
    }

    @Override
    public @Nullable BiomeBase windsweptGravellyHills() {
        return get("windswept_gravelly_hills");
    }

    @Override
    public @Nullable BiomeBase windsweptHills() {
        return get("windswept_hills");
    }

    @Override
    public @Nullable BiomeBase windsweptSavanna() {
        return get("windswept_savanna");
    }

    @Override
    public @Nullable BiomeBase woodedBadlands() {
        return get("wooded_badlands");
    }

    private @Nullable BiomeBase get(@NotNull String id) {
        return MinecraftBiome.reference(this.nexo, Location.of("minecraft", id));
    }

}
