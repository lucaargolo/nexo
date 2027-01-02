package dev.lucaargolo.nexo.api;

import dev.lucaargolo.nexo.api.event.Event;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

@ApiStatus.NonExtendable
public interface Nexo {

    @NotNull String MOD_ID = "nexo";

    @NotNull Platform getPlatform();

    @NotNull MinecraftPlatform minecraft();

    @Nullable Universe universe(@NotNull Side side);

    @Nullable Universe universe();

    @NotNull Logger getLogger();

    @NotNull Language language();

    @Nullable Mod getMod(@NotNull String id);

    @NotNull Collection<@NotNull Mod> mods();

    byte @Nullable [] loadResource(@NotNull Location location);

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return load(type, location, null, Resource.Policy.LENIENT);
    }

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, @Nullable Platform platform) {
        return load(type, location, platform, Resource.Policy.LENIENT);
    }

    @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, @Nullable Platform platform, @NotNull Resource.Policy policy);

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, byte @NotNull [] data) {
        return load(type, location, data, null, Resource.Policy.LENIENT);
    }

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, byte @NotNull [] data, @Nullable Platform platform) {
        return load(type, location, data, platform, Resource.Policy.LENIENT);
    }

    @Nullable <V> V load(
            @NotNull Resource.Type<V> type,
            @NotNull Location location,
            byte @NotNull [] data,
            @Nullable Platform platform,
            @NotNull Resource.Policy policy
    );

    @ApiStatus.Internal
    boolean validate(@NotNull Platform platform);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Feature.Identity<T> getFeature(@NotNull Feature.Type<T, U> type, @NotNull Location location);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag);

    @NotNull Set<Feature.@NotNull Tag> getTags(@NotNull Feature.Identity<?> feature);

    boolean isTagged(@NotNull Feature.Identity<?> feature, @NotNull Feature.Tag tag);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Set<Feature.@NotNull Tag> getTags(@NotNull Feature.Type<T, U> type);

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

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Function<Feature.@NotNull Identity<?>, @Nullable F> factory
    ) {
        return registerFeature(type, location, Resource.Policy.LENIENT, (identity, policy) -> factory.apply(identity));
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull BiFunction<Feature.@NotNull Identity<?>, Resource.@NotNull Policy, @Nullable F> factory
    ) {
        return registerFeature(type, location, Resource.Policy.LENIENT, factory);
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @NotNull Function<Feature.@NotNull Identity<?>, @Nullable F> factory
    ) {
        return registerFeature(type, location, policy, (identity, ignored) -> factory.apply(identity));
    }

    @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @NotNull BiFunction<Feature.@NotNull Identity<?>, Resource.@NotNull Policy, @Nullable F> factory
    );

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @Nullable Resource<? extends Function<Feature.@NotNull Identity<?>, @Nullable F>> resource
    ) {
        return registerFeature(type, location, Resource.Policy.LENIENT, resource);
    }

    default @NotNull <T extends Feature<?, ?>, F extends T> Feature.Identity<F> registerFeature(
            @NotNull Feature.Type<T, ?> type,
            @NotNull Location location,
            @NotNull Resource.Policy policy,
            @Nullable Resource<? extends Function<Feature.@NotNull Identity<?>, @Nullable F>> resource
    ) {
        return registerFeature(type, location, policy, (identity, ignored) -> {
            Function<Feature.Identity<?>, F> factory = resource != null ? resource.orNull() : null;
            return factory != null ? factory.apply(identity) : null;
        });
    }

    default @Nullable <V> Resource<V> getResource(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return getResource(type, location, Resource.Policy.LENIENT);
    }

    @Nullable <V> Resource<V> getResource(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Policy policy);

    default @Nullable <V> Resource<V> getResource(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Platform platform) {
        return getResource(type, location, platform, Resource.Policy.LENIENT);
    }

    @Nullable <V> Resource<V> getResource(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Platform platform, @NotNull Resource.Policy policy);

    default @NotNull <V> Resource<V> registerResource(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return registerResource(type, location, Resource.Policy.LENIENT);
    }

    @NotNull <V> Resource<V> registerResource(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Policy policy);

    default @NotNull <V> Resource<V> registerResource(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Platform platform) {
        return registerResource(type, location, platform, Resource.Policy.LENIENT);
    }

    @NotNull <V> Resource<V> registerResource(
            @NotNull Resource.Type<V> type,
            @NotNull Location location,
            @NotNull Platform platform,
            @NotNull Resource.Policy policy
    );

    default @NotNull <V> Resource<V> registerResource(@NotNull Resource.Type<V> type, @NotNull Location location, byte @NotNull [] data) {
        return registerResource(type, location, data, Resource.Policy.LENIENT);
    }

    @NotNull <V> Resource<V> registerResource(@NotNull Resource.Type<V> type, @NotNull Location location, byte @NotNull [] data, @NotNull Resource.Policy policy);

    default @NotNull <V> Resource<V> registerResource(
            @NotNull Resource.Type<V> type,
            @NotNull Location location,
            byte @NotNull [] data,
            @NotNull Platform platform
    ) {
        return registerResource(type, location, data, platform, Resource.Policy.LENIENT);
    }

    @NotNull <V> Resource<V> registerResource(
            @NotNull Resource.Type<V> type,
            @NotNull Location location,
            byte @NotNull [] data,
            @NotNull Platform platform,
            @NotNull Resource.Policy policy
    );

    <V> void registerLoader(@NotNull Resource.Type<V> type, @NotNull ResourceLoader<V> loader);

    <V> @NotNull List<@NotNull ResourceLoader<V>> getLoaders(@NotNull Resource.Type<V> type);

    <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Event.Priority priority, @NotNull Predicate<E> listener);

    default <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Predicate<E> listener) {
        on(eventType, Event.Priority.NORMAL, listener);
    }

    <E extends Event<T>, T> void off(@NotNull Class<E> eventType, @NotNull Predicate<E> listener);

    @Nullable <E extends Event<T>, T> T emit(@NotNull E event);

    <T extends Feature<T, U>, U extends Unit<T>> @Nullable U unit(@NotNull Feature.Identity<? extends T> feature);

    <T extends Feature<T, U>, U extends Unit<T>> @Nullable U unit(@NotNull Feature.Identity<? extends T> feature, @NotNull VaultProvider vaults);

    @Nullable ItemUnit unit(@NotNull Feature.Identity<? extends ItemBase> item, int amount);

    @Nullable <D, R extends PacketReceiver> PacketUnit<D, R> unit(@NotNull Feature.Identity<? extends PacketBase<D, R>> packet, @NotNull D value);

    @Nullable LootUnit unit(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults, @Nullable Role role);

    default @Nullable SoundUnit unit(@NotNull Feature.Identity<? extends SoundBase> sound, float volume) {
        return unit(sound, volume, 1.0F);
    }

    @Nullable SoundUnit unit(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch);

    @Nullable ParticleUnit spawnParticle(
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    default @Nullable ParticleUnit spawnParticle(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos, @NotNull Vector3d velocity) {
        return spawnParticle(particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    default @Nullable ParticleUnit spawnParticle(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos) {
        return spawnParticle(particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    default @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity
    ) {
        return spawnParticle(receiver, particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    default @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos
    ) {
        return spawnParticle(receiver, particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos);

    @Nullable EmitterUnit spawnEmitter(
            @NotNull PacketReceiver receiver,
            @NotNull Feature.Identity<? extends EmitterBase> emitter,
            @NotNull Vector3d pos,
            boolean force
    );

    void clearParticles();

    @Nullable SoundUnit playSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    default @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, resolved.channel(), volume, pitch, false) : null;
    }

    default @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    @Nullable SoundUnit playSound(
            @NotNull PacketReceiver receiver,
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    default @Nullable SoundUnit playSound(@NotNull PacketReceiver receiver, @NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(receiver, sound, resolved.channel(), volume, pitch, false) : null;
    }

    default @Nullable SoundUnit playSound(@NotNull PacketReceiver receiver, @NotNull Feature.Identity<? extends SoundBase> sound) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(receiver, sound, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    void stopSound(@Nullable Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel);

    default void stopSound(@Nullable Feature.Identity<? extends SoundBase> sound) {
        stopSound(sound, null);
    }

    default void stopSound() {
        stopSound((Feature.Identity<? extends SoundBase>) null, null);
    }

    void stopSound(@NotNull PacketReceiver receiver, @Nullable Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel);

    default void stopSound(@NotNull PacketReceiver receiver, @Nullable Feature.Identity<? extends SoundBase> sound) {
        stopSound(receiver, sound, null);
    }

    default void stopSound(@NotNull PacketReceiver receiver) {
        stopSound(receiver, null, null);
    }

    @SuppressWarnings("unchecked")
    static <T> @NotNull Class<T> type(@NotNull Class<?> type) {
        return (Class<T>) type;
    }

    @ApiStatus.NonExtendable
    interface Platform {

        @NotNull Nexo nexo();

        @NotNull String id();

        @NotNull String name();

        @NotNull String version();

        default boolean is(@NotNull String id) {
            return id().equals(id);
        }

    }

    record Mod(
            @NotNull String value,
            @NotNull String name,
            @NotNull String description,
            @NotNull String version,
            @NotNull List<@NotNull String> authors,
            @NotNull Path path
    ) {
        public Mod {
            Objects.requireNonNull(value, "value");
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(description, "description");
            Objects.requireNonNull(version, "version");
            authors = List.copyOf(Objects.requireNonNull(authors, "authors"));
            Objects.requireNonNull(path, "path");
        }
    }

}
