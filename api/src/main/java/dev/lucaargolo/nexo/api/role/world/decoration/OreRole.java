package dev.lucaargolo.nexo.api.role.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public record OreRole(
        @NotNull Map<Feature.@NotNull Tag, Feature.@NotNull Identity<? extends BlockBase>> targets,
        int veinSize,
        float airExposureDiscard
) implements Role {

    public OreRole {
        targets = Map.copyOf(targets);
        if (targets.isEmpty() || veinSize < 1) {
            throw new IllegalArgumentException("Expected ore targets and a positive vein size");
        }
        if (!(airExposureDiscard >= 0.0F && airExposureDiscard <= 1.0F)) {
            throw new IllegalArgumentException("Invalid air exposure discard probability");
        }
    }

}
