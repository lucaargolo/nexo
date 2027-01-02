package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

@ApiStatus.NonExtendable
public interface Features {

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Feature.Identity<T> get(@NotNull Feature.Type<T, U> type, @NotNull Location location);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> all(@NotNull Feature.Type<T, U> type);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> all(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag);

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Function<Feature.@NotNull Identity<?>, @Nullable F> factory
    ) {
        return register(type, location, Resource.Policy.LENIENT, (identity, policy) -> factory.apply(identity));
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull BiFunction<Feature.@NotNull Identity<?>, Resource.@NotNull Policy, @Nullable F> factory
    ) {
        return register(type, location, Resource.Policy.LENIENT, factory);
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @NotNull Function<Feature.@NotNull Identity<?>, @Nullable F> factory
    ) {
        return register(type, location, policy, (identity, ignored) -> factory.apply(identity));
    }

    @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @NotNull BiFunction<Feature.@NotNull Identity<?>, Resource.@NotNull Policy, @Nullable F> factory
    );

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @Nullable Resource<? extends Function<Feature.@NotNull Identity<?>, @Nullable F>> resource
    ) {
        return register(type, location, Resource.Policy.LENIENT, resource);
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @Nullable Resource<? extends Function<Feature.@NotNull Identity<?>, @Nullable F>> resource
    ) {
        return register(type, location, policy, (identity, ignored) -> {
            Function<Feature.Identity<?>, F> factory = resource != null ? resource.orNull() : null;
            return factory != null ? factory.apply(identity) : null;
        });
    }

    @NotNull Set<Feature.@NotNull Tag> tags(@NotNull Feature.Identity<?> feature);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Set<Feature.@NotNull Tag> tags(@NotNull Feature.Type<T, U> type);

    boolean isTagged(@NotNull Feature.Identity<?> feature, @NotNull Feature.Tag tag);

    <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> builder
    );

    default <T extends Feature<T, U>, U extends Unit<T>> void tag(@NotNull Feature.Identity<? extends T> feature, @NotNull Feature.Tag... tags) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(tags, "tags");
        Feature.Type<T, U> type = Nexo.<Feature.Type<T, U>>type(Feature.Type.class).cast(feature.type());
        for (Feature.Tag tag : tags) {
            tag(type, tag, b -> b.add(feature.location()));
        }
    }

    default <T extends Feature<T, U>, U extends Unit<T>> void tag(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag parent, @NotNull Feature.Tag... children) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(parent, "parent");
        Objects.requireNonNull(children, "children");
        tag(type, parent, b -> {
            for (Feature.Tag child : children) {
                b.addTag(child);
            }
        });
    }

}
