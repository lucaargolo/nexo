package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.feature.Feature;

import org.jetbrains.annotations.NotNull;

public record FeatureRegisteredEvent(@NotNull Feature<?, ?> value) implements Event<Feature<?, ?>> {

    @Override
    public boolean cancelable() {
        return false;
    }

}
