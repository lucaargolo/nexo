package dev.lucaargolo.nexo.api;

import dev.lucaargolo.nexo.api.event.Event;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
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
import java.util.function.Consumer;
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

    boolean validate(@NotNull Identity identity);

    boolean validate(@NotNull Unit<?> unit);

    boolean validate(@NotNull Key<?> key);

    @Nullable <T extends Feature<T, U>, U extends Unit<T>> T getFeature(@NotNull Feature.Type<T, U> type, @NotNull Location location);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag);

    @NotNull Set<Feature.@NotNull Tag> getTags(@NotNull Feature<?, ?> feature);

    boolean isTagged(@NotNull Feature<?, ?> feature, @NotNull Feature.Tag tag);

    @NotNull <T extends Feature<T, U>, U extends Unit<T>> Set<Feature.@NotNull Tag> getTags(@NotNull Feature.Type<T, U> type);

    <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> builder
    );

    default <T extends Feature<T, U>, U extends Unit<T>> void tag(@NotNull T feature, @NotNull Feature.Tag... tags) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(tags, "tags");
        for (Feature.Tag tag : tags) {
            tag(feature.type(), tag, b -> b.add(feature));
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

    @NotNull <T extends Feature<T, U>, U extends Unit<T>, F extends T> F registerFeature(@NotNull F feature, @NotNull Location location);

    @Nullable <T extends Resource<V>, V> T getResource(@NotNull Resource.Type<T, V> type, @NotNull Location location);

    @NotNull <T extends Resource<V>, V> T registerResource(@NotNull Resource.Type<T, V> type, @NotNull Location location);

    @NotNull <T extends Resource<V>, V> T registerResource(@NotNull Resource.Type<T, V> type, @NotNull Location location, byte @NotNull [] data);

    <T extends Resource<V>, V> void registerLoader(@NotNull Resource.Type<T, V> type, @NotNull ResourceLoader<V> loader);

    <T extends Resource<V>, V> @NotNull List<@NotNull ResourceLoader<V>> getLoaders(@NotNull Resource.Type<T, V> type);

    <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Event.Priority priority, @NotNull Predicate<E> listener);

    default <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Predicate<E> listener) {
        on(eventType, Event.Priority.NORMAL, listener);
    }

    <E extends Event<T>, T> void off(@NotNull Class<E> eventType, @NotNull Predicate<E> listener);

    @Nullable <E extends Event<T>, T> T emit(@NotNull E event);

    @NotNull BlockUnit unit(@NotNull BlockBase block);

    @NotNull FluidUnit unit(@NotNull FluidBase fluid);

    @NotNull ItemUnit unit(@NotNull ItemBase item);

    @NotNull ItemUnit unit(@NotNull ItemBase item, int amount);

    @NotNull <D, R extends PacketReceiver> PacketUnit<D, R> unit(@NotNull PacketBase<D, R> packet, @NotNull D value);

    default @NotNull <D, R extends PacketReceiver> PacketUnit<D, R> unit(@NotNull PacketBase<D, R> packet) {
        return unit(packet, packet.data().initial());
    }

    @NotNull <D> ScreenUnit<D> unit(@NotNull ScreenBase<D> screen);

    @NotNull RecipeUnit unit(@NotNull RecipeBase recipe);

    @NotNull RecipeUnit unit(@NotNull RecipeBase recipe, @NotNull VaultProvider vaults);

    @NotNull LootUnit unit(@NotNull LootBase loot);

    @NotNull LootUnit unit(@NotNull LootBase loot, @NotNull VaultProvider vaults);

    @NotNull LootUnit unit(@NotNull LootBase loot, @NotNull VaultProvider vaults, @Nullable Role role);

    default @NotNull SoundUnit unit(@NotNull SoundBase sound) {
        return unit(sound, 1.0F, 1.0F);
    }

    default @NotNull SoundUnit unit(@NotNull SoundBase sound, float volume) {
        return unit(sound, volume, 1.0F);
    }

    @NotNull SoundUnit unit(@NotNull SoundBase sound, float volume, float pitch);

    @NotNull ParticleUnit unit(@NotNull ParticleBase particle);

    @Nullable ParticleUnit spawnParticle(
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    default @Nullable ParticleUnit spawnParticle(@NotNull ParticleBase particle, @NotNull Vector3d pos, @NotNull Vector3d velocity) {
        return spawnParticle(particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    default @Nullable ParticleUnit spawnParticle(@NotNull ParticleBase particle, @NotNull Vector3d pos) {
        return spawnParticle(particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    default @Nullable ParticleUnit spawnParticle(
            @NotNull PacketReceiver receiver,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity
    ) {
        return spawnParticle(receiver, particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    default @Nullable ParticleUnit spawnParticle(@NotNull PacketReceiver receiver, @NotNull ParticleBase particle, @NotNull Vector3d pos) {
        return spawnParticle(receiver, particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    @Nullable EmitterUnit spawnEmitter(@NotNull EmitterBase emitter, @NotNull Vector3d pos);

    @Nullable EmitterUnit spawnEmitter(@NotNull PacketReceiver receiver, @NotNull EmitterBase emitter, @NotNull Vector3d pos, boolean force);

    void clearParticles();

    @Nullable SoundUnit playSound(@NotNull SoundBase sound, @Nullable Key<Key.SoundChannel> channel, float volume, float pitch, boolean looping);

    default @Nullable SoundUnit playSound(@NotNull SoundBase sound, float volume, float pitch) {
        return playSound(sound, sound.channel(), volume, pitch, false);
    }

    default @Nullable SoundUnit playSound(@NotNull SoundBase sound) {
        return playSound(sound, sound.channel(), 1.0F, 1.0F, false);
    }

    @Nullable SoundUnit playSound(
            @NotNull PacketReceiver receiver,
            @NotNull SoundBase sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    default @Nullable SoundUnit playSound(@NotNull PacketReceiver receiver, @NotNull SoundBase sound, float volume, float pitch) {
        return playSound(receiver, sound, sound.channel(), volume, pitch, false);
    }

    default @Nullable SoundUnit playSound(@NotNull PacketReceiver receiver, @NotNull SoundBase sound) {
        return playSound(receiver, sound, sound.channel(), 1.0F, 1.0F, false);
    }

    void stopSound(@Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel);

    default void stopSound(@Nullable SoundBase sound) {
        stopSound(sound, null);
    }

    default void stopSound() {
        stopSound((SoundBase) null, null);
    }

    void stopSound(@NotNull PacketReceiver receiver, @Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel);

    default void stopSound(@NotNull PacketReceiver receiver, @Nullable SoundBase sound) {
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
    interface Identity {

        @NotNull Nexo nexo();

        @NotNull Location location();

    }

    @ApiStatus.NonExtendable
    interface Platform {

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
