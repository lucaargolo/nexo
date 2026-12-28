package dev.lucaargolo.nexo.platform.minecraft.tag.world.structure;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.world.structure.MinecraftStructureTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftStructureTagsImpl implements MinecraftStructureTags {

    @Override
    public @Nullable Feature.Tag catsSpawnAsBlack() {
        return get("cats_spawn_as_black");
    }

    @Override
    public @Nullable Feature.Tag catsSpawnIn() {
        return get("cats_spawn_in");
    }

    @Override
    public @Nullable Feature.Tag dolphinLocated() {
        return get("dolphin_located");
    }

    @Override
    public @Nullable Feature.Tag eyeOfEnderLocated() {
        return get("eye_of_ender_located");
    }

    @Override
    public @Nullable Feature.Tag mineshaft() {
        return get("mineshaft");
    }

    @Override
    public @Nullable Feature.Tag oceanRuin() {
        return get("ocean_ruin");
    }

    @Override
    public @Nullable Feature.Tag onOceanExplorerMaps() {
        return get("on_ocean_explorer_maps");
    }

    @Override
    public @Nullable Feature.Tag onTreasureMaps() {
        return get("on_treasure_maps");
    }

    @Override
    public @Nullable Feature.Tag onTrialChambersMaps() {
        return get("on_trial_chambers_maps");
    }

    @Override
    public @Nullable Feature.Tag onWoodlandExplorerMaps() {
        return get("on_woodland_explorer_maps");
    }

    @Override
    public @Nullable Feature.Tag ruinedPortal() {
        return get("ruined_portal");
    }

    @Override
    public @Nullable Feature.Tag shipwreck() {
        return get("shipwreck");
    }

    @Override
    public @Nullable Feature.Tag village() {
        return get("village");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
