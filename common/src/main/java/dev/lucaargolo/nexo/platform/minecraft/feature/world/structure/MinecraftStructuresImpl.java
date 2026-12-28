package dev.lucaargolo.nexo.platform.minecraft.feature.world.structure;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.structure.MinecraftStructures;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftStructuresImpl implements MinecraftStructures {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftStructuresImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable StructureBase ancientCity() {
        return get("ancient_city");
    }

    @Override
    public @Nullable StructureBase bastionRemnant() {
        return get("bastion_remnant");
    }

    @Override
    public @Nullable StructureBase buriedTreasure() {
        return get("buried_treasure");
    }

    @Override
    public @Nullable StructureBase desertPyramid() {
        return get("desert_pyramid");
    }

    @Override
    public @Nullable StructureBase endCity() {
        return get("end_city");
    }

    @Override
    public @Nullable StructureBase fortress() {
        return get("fortress");
    }

    @Override
    public @Nullable StructureBase igloo() {
        return get("igloo");
    }

    @Override
    public @Nullable StructureBase junglePyramid() {
        return get("jungle_pyramid");
    }

    @Override
    public @Nullable StructureBase mansion() {
        return get("mansion");
    }

    @Override
    public @Nullable StructureBase mineshaft() {
        return get("mineshaft");
    }

    @Override
    public @Nullable StructureBase mineshaftMesa() {
        return get("mineshaft_mesa");
    }

    @Override
    public @Nullable StructureBase monument() {
        return get("monument");
    }

    @Override
    public @Nullable StructureBase netherFossil() {
        return get("nether_fossil");
    }

    @Override
    public @Nullable StructureBase oceanRuinCold() {
        return get("ocean_ruin_cold");
    }

    @Override
    public @Nullable StructureBase oceanRuinWarm() {
        return get("ocean_ruin_warm");
    }

    @Override
    public @Nullable StructureBase pillagerOutpost() {
        return get("pillager_outpost");
    }

    @Override
    public @Nullable StructureBase ruinedPortal() {
        return get("ruined_portal");
    }

    @Override
    public @Nullable StructureBase ruinedPortalDesert() {
        return get("ruined_portal_desert");
    }

    @Override
    public @Nullable StructureBase ruinedPortalJungle() {
        return get("ruined_portal_jungle");
    }

    @Override
    public @Nullable StructureBase ruinedPortalMountain() {
        return get("ruined_portal_mountain");
    }

    @Override
    public @Nullable StructureBase ruinedPortalNether() {
        return get("ruined_portal_nether");
    }

    @Override
    public @Nullable StructureBase ruinedPortalOcean() {
        return get("ruined_portal_ocean");
    }

    @Override
    public @Nullable StructureBase ruinedPortalSwamp() {
        return get("ruined_portal_swamp");
    }

    @Override
    public @Nullable StructureBase shipwreck() {
        return get("shipwreck");
    }

    @Override
    public @Nullable StructureBase shipwreckBeached() {
        return get("shipwreck_beached");
    }

    @Override
    public @Nullable StructureBase stronghold() {
        return get("stronghold");
    }

    @Override
    public @Nullable StructureBase swampHut() {
        return get("swamp_hut");
    }

    @Override
    public @Nullable StructureBase trailRuins() {
        return get("trail_ruins");
    }

    @Override
    public @Nullable StructureBase trialChambers() {
        return get("trial_chambers");
    }

    @Override
    public @Nullable StructureBase villageDesert() {
        return get("village_desert");
    }

    @Override
    public @Nullable StructureBase villagePlains() {
        return get("village_plains");
    }

    @Override
    public @Nullable StructureBase villageSavanna() {
        return get("village_savanna");
    }

    @Override
    public @Nullable StructureBase villageSnowy() {
        return get("village_snowy");
    }

    @Override
    public @Nullable StructureBase villageTaiga() {
        return get("village_taiga");
    }

    private @Nullable StructureBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.STRUCTURE, Location.of("minecraft", id));
    }

}
