package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.function.Consumer;

public final class TagLoadEvent implements Event<Feature.Type<?, ?>> {

    private final @NotNull Feature.Type<?, ?> featureType;
    private final @NotNull Mutator mutator;

    public TagLoadEvent(@NotNull Feature.Type<?, ?> featureType, @NotNull Mutator mutator) {
        this.featureType = Objects.requireNonNull(featureType, "featureType");
        this.mutator = Objects.requireNonNull(mutator, "mutator");
    }

    public @NotNull Feature.Type<?, ?> featureType() {
        return this.featureType;
    }

    @Override
    public @NotNull Feature.Type<?, ?> value() {
        return this.featureType;
    }

    @Override
    public boolean cancelable() {
        return false;
    }

    public <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> builder
    ) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(builder, "builder");
        if (!this.featureType.equals(type)) {
            return;
        }
        this.mutator.tag(tag, Nexo.<Consumer<Feature.Tag.Builder<?>>>type(Consumer.class).cast(builder));
    }

    public <T extends Feature<T, U>, U extends Unit<T>> void tag(@NotNull Feature.Identity<? extends T> feature, @NotNull Feature.Tag... tags) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(tags, "tags");
        Feature.Type<T, U> type = Nexo.<Feature.Type<T, U>>type(Feature.Type.class).cast(feature.type());
        for (Feature.Tag tag : tags) {
            tag(type, tag, b -> b.add(feature));
        }
    }

    public <T extends Feature<T, U>, U extends Unit<T>> void tag(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag parent, @NotNull Feature.Tag... children) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(parent, "parent");
        Objects.requireNonNull(children, "children");
        tag(type, parent, b -> {
            for (Feature.Tag child : children) {
                b.addTag(child);
            }
        });
    }

    @FunctionalInterface
    public interface Mutator {

        void tag(@NotNull Feature.Tag tag, @NotNull Consumer<Feature.Tag.@NotNull Builder<?>> builder);

    }

}
