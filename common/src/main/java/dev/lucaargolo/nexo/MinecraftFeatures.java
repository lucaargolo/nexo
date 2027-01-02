package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Features;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftPropertyData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public final class MinecraftFeatures implements Features {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftFeatures(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Feature.Identity<T> get(@NotNull Feature.Type<T, U> type, @NotNull Location location) {
        MinecraftFeature.Type<T, ?> minecraftType = MinecraftFeature.of(type);
        if (type.equals(Feature.Type.data()) && minecraftType.registered(location) == null) {
            location = MinecraftPropertyData.resolveLegacyFluidLocation(location);
        }
        return minecraftType.identity(this.nexo, location);
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> all(@NotNull Feature.Type<T, U> type) {
        return MinecraftFeature.of(type).values();
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> all(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag) {
        return this.nexo.getTagHandler().getFeatures(type, tag);
    }

    @Override
    public @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> register(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @NotNull BiFunction<Feature.@NotNull Identity<?>, Resource.@NotNull Policy, @Nullable F> factory
    ) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(policy, "policy");
        Objects.requireNonNull(factory, "factory");
        MinecraftFeature.Type<?, ?> t = MinecraftFeature.of(type);
        if (t.registered(location) != null) {
            throw new IllegalStateException("Feature " + location + " is already registered for type " + t.featureType().identifier());
        }
        MinecraftFeature.Identity<?, ?> handle = t.createIdentity(this.nexo, location, false);
        Feature.Identity<F> typedHandle = Nexo.<Feature.Identity<F>>type(Feature.Identity.class).cast(handle);
        F feature;
        try {
            feature = factory.apply(typedHandle, policy);
        } catch (Exception exception) {
            if (handle.orNull() == null) {
                handle.fail(exception);
            }
            if (policy == Resource.Policy.STRICT) {
                if (exception instanceof RuntimeException runtime) {
                    throw runtime;
                }
                throw new IllegalStateException("Failed to build feature " + location, exception);
            }
            NexoMinecraft.LOGGER.error("Failed to build feature {} ({})", location, t.featureType().identifier(), exception);
            return typedHandle;
        }
        if (feature == null) {
            if (policy == Resource.Policy.STRICT) {
                IllegalStateException error = new IllegalStateException("Feature factory returned null for " + location);
                if (handle.orNull() == null) {
                    handle.fail(error);
                }
                throw error;
            }
            return typedHandle;
        }
        if (!t.isInstance(feature)) {
            IllegalStateException error = new IllegalStateException("Feature factory built incompatible feature " + feature.getClass().getName() + " for " + location);
            if (handle.orNull() == null) {
                handle.fail(error);
            }
            throw error;
        }
        if (feature.identity() != handle) {
            IllegalStateException error = new IllegalStateException("Feature factory returned feature with mismatched identity for " + location);
            if (handle.orNull() == null) {
                handle.fail(error);
            }
            throw error;
        }
        Feature<?, ?> registered = t.register(this.nexo, feature);
        this.nexo.getTagHandler().recordInitialTags(registered);
        if (t.registryType() == MinecraftFeature.RegistryType.DIRECT) {
            this.nexo.getRegistryHandler().emitFeatureRegistered(registered);
        }
        return typedHandle;
    }

    @Override
    public @NotNull Set<Feature.@NotNull Tag> tags(@NotNull Feature.Identity<?> feature) {
        Feature<?, ?> resolved = feature.orElse(null);
        return resolved != null ? this.nexo.getTagHandler().getTags(resolved) : Set.of();
    }

    @Override
    public @NotNull <T extends Feature<T, U>, U extends Unit<T>> Set<Feature.@NotNull Tag> tags(@NotNull Feature.Type<T, U> type) {
        return this.nexo.getTagHandler().getTags(type);
    }

    @Override
    public boolean isTagged(@NotNull Feature.Identity<?> feature, @NotNull Feature.Tag tag) {
        Feature<?, ?> resolved = feature.orElse(null);
        return resolved != null && this.nexo.getTagHandler().isTagged(resolved, tag);
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> builder
    ) {
        this.nexo.getTagHandler().tag(type, tag, builder);
    }

}
