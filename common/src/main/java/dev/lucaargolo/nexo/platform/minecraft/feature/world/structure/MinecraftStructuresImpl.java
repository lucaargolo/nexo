package dev.lucaargolo.nexo.platform.minecraft.feature.world.structure;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.structure.MinecraftStructures;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftStructuresImpl implements MinecraftStructures {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftStructuresImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ancientCity() {
        return get("ancient_city");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> bastionRemnant() {
        return get("bastion_remnant");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> buriedTreasure() {
        return get("buried_treasure");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> desertPyramid() {
        return get("desert_pyramid");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> endCity() {
        return get("end_city");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> fortress() {
        return get("fortress");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> igloo() {
        return get("igloo");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> junglePyramid() {
        return get("jungle_pyramid");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> mansion() {
        return get("mansion");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> mineshaft() {
        return get("mineshaft");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> mineshaftMesa() {
        return get("mineshaft_mesa");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> monument() {
        return get("monument");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> netherFossil() {
        return get("nether_fossil");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> oceanRuinCold() {
        return get("ocean_ruin_cold");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> oceanRuinWarm() {
        return get("ocean_ruin_warm");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> pillagerOutpost() {
        return get("pillager_outpost");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortal() {
        return get("ruined_portal");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalDesert() {
        return get("ruined_portal_desert");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalJungle() {
        return get("ruined_portal_jungle");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalMountain() {
        return get("ruined_portal_mountain");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalNether() {
        return get("ruined_portal_nether");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalOcean() {
        return get("ruined_portal_ocean");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> ruinedPortalSwamp() {
        return get("ruined_portal_swamp");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> shipwreck() {
        return get("shipwreck");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> shipwreckBeached() {
        return get("shipwreck_beached");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> stronghold() {
        return get("stronghold");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> swampHut() {
        return get("swamp_hut");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> trailRuins() {
        return get("trail_ruins");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> trialChambers() {
        return get("trial_chambers");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> villageDesert() {
        return get("village_desert");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> villagePlains() {
        return get("village_plains");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> villageSavanna() {
        return get("village_savanna");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> villageSnowy() {
        return get("village_snowy");
    }

    @Override
    public @NotNull Feature.Identity<StructureBase> villageTaiga() {
        return get("village_taiga");
    }

    private @NotNull Feature.Identity<StructureBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.STRUCTURE, Location.of("minecraft", id));
    }

}
