package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.test.TestBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemCategoryUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.biome.BiomeUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public abstract class Feature<T extends Feature<T, U>, U extends Unit<T>> {

    private final @NotNull Identity<?> identity;
    private final @NotNull Supplier<Role> role;

    public Feature(@NotNull Identity<?> identity, @NotNull Supplier<Role> role) {
        Objects.requireNonNull(identity, "identity");
        Objects.requireNonNull(role, "role");
        if (identity.nexo() == null) {
            throw new IllegalStateException("Feature identity is not bound to a platform");
        }
        this.identity = identity;
        this.role = role;
    }

    public Feature(@NotNull Identity<?> identity) {
        this(identity, () -> null);
    }

    public final @NotNull Identity<T> identity() {
        return Nexo.<Identity<T>>type(Identity.class).cast(this.identity);
    }

    public @Nullable Role role() {
        return this.role.get();
    }

    public abstract @NotNull Feature.Type<T, U> type();

    public final @NotNull Nexo nexo() {
        return Objects.requireNonNull(this.identity.nexo(), "Feature identity is not bound to a platform");
    }

    public final @NotNull Location location() {
        return this.identity.location();
    }

    public final @NotNull Status status() {
        Status status = this.identity.status();
        if (status == Status.ERRORED) {
            return Status.ERRORED;
        }
        return this.identity.orElse(null) == this ? Status.BOUND : Status.UNBOUND;
    }

    public final @NotNull String languageKey() {
        return type().identifier + "." + location().namespace() + "." + location().path().replace("/", ".");
    }

    public <C extends Role> boolean has(@NotNull Class<C> type) {
        return type.isInstance(role());
    }

    public @NotNull <C extends Role> C get(@NotNull Class<C> type) {
        Role role = role();
        if (type.isInstance(role)) {
            return type.cast(role);
        }
        if (role == null) {
            throw new IllegalArgumentException("Feature " + location() + " has no role configured");
        }
        throw new IllegalArgumentException("Feature " + location() + " does not have role type " + type.getName() + ", found " + role.getClass().getName());
    }

    public @NotNull List<@NotNull Tag> initialTags() {
        return List.of();
    }

    public final @NotNull Set<@NotNull Tag> tags() {
        return nexo().features().tags(identity());
    }

    public final boolean is(@NotNull Tag tag) {
        return nexo().features().isTagged(identity(), tag);
    }

    public enum Status {
        BOUND,
        UNBOUND,
        ERRORED
    }

    public record Tag(@NotNull Location location) {

        public Tag {
            Objects.requireNonNull(location, "location");
        }

        public static @NotNull Tag of(@NotNull Location location) {
            return new Tag(location);
        }

        public static @NotNull Tag of(@NotNull String namespace, @NotNull String path) {
            return new Tag(Location.of(namespace, path));
        }

        public static @NotNull Tag of(@NotNull String location) {
            return new Tag(Location.parse(location));
        }

        public interface Builder<T extends Feature<T, ?>> {

            default @NotNull Builder<T> add(@NotNull Identity<? extends T> feature) {
                return add(feature.location());
            }

            @NotNull Builder<T> add(@NotNull Location location);

            @NotNull Builder<T> addOptional(@NotNull Location location);

            default @NotNull Builder<T> addOptional(@NotNull Identity<? extends T> feature) {
                return addOptional(feature.location());
            }

            @NotNull Builder<T> addTag(@NotNull Tag tag);

            @NotNull Builder<T> addOptionalTag(@NotNull Tag tag);

            default @NotNull Builder<T> remove(@NotNull Identity<? extends T> feature) {
                return remove(feature.location());
            }

            @NotNull Builder<T> remove(@NotNull Location location);

            @NotNull Builder<T> removeTag(@NotNull Tag tag);

            @NotNull Builder<T> replace();

        }

    }

    @ApiStatus.NonExtendable
    public abstract static class Identity<T extends Feature<?, ?>> {

        private final @Nullable Nexo nexo;

        @ApiStatus.Internal
        protected Identity(@NotNull Nexo.Platform platform) {
            Objects.requireNonNull(platform, "platform");
            if (!platform.nexo().validate(platform)) {
                throw new IllegalStateException("Platform " + platform + " is not valid for current Nexo instance");
            }
            this.nexo = platform.nexo();
        }

        private Identity() {
            this.nexo = null;
        }

        public final @Nullable Nexo nexo() {
            return this.nexo;
        }

        @Override
        public final boolean equals(@Nullable Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Identity<?> other)) {
                return false;
            }
            return Objects.equals(this.nexo, other.nexo)
                    && this.type().equals(other.type())
                    && this.location().equals(other.location());
        }

        @Override
        public final int hashCode() {
            return Objects.hash(this.nexo, this.type(), this.location());
        }

        public abstract @NotNull Location location();

        public abstract @NotNull Feature.Type<?, ?> type();

        public abstract @NotNull Status status();

        public final boolean isPresent() {
            return status() == Status.BOUND;
        }

        public final boolean isEmpty() {
            return !isPresent();
        }

        public abstract @Nullable T orNull();

        public abstract @NotNull T get();

        public final @Nullable T orElse(@Nullable T other) {
            T current = orNull();
            return current != null ? current : other;
        }

        public final @NotNull T orElseGet(@NotNull Supplier<? extends @NotNull T> supplier) {
            Objects.requireNonNull(supplier, "supplier");
            T current = orNull();
            return current != null ? current : Objects.requireNonNull(supplier.get(), "supplier result");
        }

        public final void ifPresent(@NotNull Consumer<? super @NotNull T> action) {
            Objects.requireNonNull(action, "action");
            T current = orNull();
            if (current != null) {
                action.accept(current);
            }
        }

        public final <R> @NotNull Optional<R> map(@NotNull Function<? super @NotNull T, ? extends @Nullable R> mapper) {
            Objects.requireNonNull(mapper, "mapper");
            T current = orNull();
            return current != null ? Optional.ofNullable(mapper.apply(current)) : Optional.empty();
        }

        public final @NotNull Optional<T> asOptional() {
            return Optional.ofNullable(orNull());
        }

        public abstract void onBind(@NotNull Consumer<? super @NotNull T> listener);

        public abstract void onUnbind(@NotNull Consumer<? super @NotNull T> listener);

        public abstract void onError(@NotNull Consumer<@NotNull Throwable> listener);

        public static <T extends Feature<?, ?>> @NotNull Identity<T> unbound(@NotNull Feature.Type<? super T, ?> type, @NotNull Location location) {
            return new UnboundIdentity<>(type, location);
        }

    }

    public static final class Type<T extends Feature<?, ?>, U extends Unit<?>> {

        private static final @NotNull List<@NotNull Type<?, ?>> ALL = new ArrayList<>();

        public static final @NotNull Type<DataBase<?>, Unit<?>> DATA = new Type<>("data", Nexo.type(DataBase.class));
        public static final @NotNull Type<PacketBase<?, ?>, PacketUnit<?, ?>> PACKET = new Type<>("packet", Nexo.type(PacketBase.class), Nexo.type(PacketUnit.class));
        public static final @NotNull Type<CommandBase, CommandUnit> COMMAND = new Type<>("command", CommandBase.class, CommandUnit.class);
        public static final @NotNull Type<BlockBase, BlockUnit> BLOCK = new Type<>("block", BlockBase.class, Nexo.type(BlockUnit.class));
        public static final @NotNull Type<FluidBase, FluidUnit> FLUID = new Type<>("fluid", FluidBase.class, Nexo.type(FluidUnit.class));
        public static final @NotNull Type<ItemBase, ItemUnit> ITEM = new Type<>("item", ItemBase.class, Nexo.type(ItemUnit.class));
        public static final @NotNull Type<ItemCategoryBase, ItemCategoryUnit> ITEM_CATEGORY = new Type<>("item_category", ItemCategoryBase.class, Nexo.type(ItemCategoryUnit.class));
        public static final @NotNull Type<EntityBase, EntityUnit> ENTITY = new Type<>("entity", EntityBase.class, Nexo.type(EntityUnit.class));
        public static final @NotNull Type<WorldBase, WorldUnit> WORLD = new Type<>("world", WorldBase.class, Nexo.type(WorldUnit.class));
        public static final @NotNull Type<BiomeBase, BiomeUnit> BIOME = new Type<>("biome", BiomeBase.class, BiomeUnit.class);
        public static final @NotNull Type<DecorationBase, DecorationUnit> DECORATION = new Type<>("decoration", DecorationBase.class, DecorationUnit.class);
        public static final @NotNull Type<StructureBase, StructureUnit> STRUCTURE = new Type<>("structure", StructureBase.class, StructureUnit.class);
        public static final @NotNull Type<ScreenBase<?>, ScreenUnit<?>> SCREEN = new Type<>("screen", Nexo.type(ScreenBase.class), Nexo.type(ScreenUnit.class));
        public static final @NotNull Type<RecipeBase, RecipeUnit> RECIPE = new Type<>("recipe", RecipeBase.class, Nexo.type(RecipeUnit.class));
        public static final @NotNull Type<LootBase, LootUnit> LOOT = new Type<>("loot", LootBase.class, Nexo.type(LootUnit.class));
        public static final @NotNull Type<SoundBase, SoundUnit> SOUND = new Type<>("sound", SoundBase.class, Nexo.type(SoundUnit.class));
        public static final @NotNull Type<ParticleBase, ParticleUnit> PARTICLE = new Type<>("particle", ParticleBase.class, Nexo.type(ParticleUnit.class));
        public static final @NotNull Type<EmitterBase, EmitterUnit> EMITTER = new Type<>("emitter", EmitterBase.class, Nexo.type(EmitterUnit.class));
        public static final @NotNull Type<TestBase, TestUnit> TEST = new Type<>("test", TestBase.class, TestUnit.class);

        private final @NotNull String identifier;
        private final @NotNull Class<T> featureType;
        private final @Nullable Class<U> unitType;

        private Type(@NotNull String identifier, @NotNull Class<T> featureType, @Nullable Class<U> unitType) {
            this.identifier = identifier;
            this.featureType = featureType;
            this.unitType = unitType;
            ALL.add(this);
        }

        private Type(@NotNull String identifier, @NotNull Class<T> featureType) {
            this(identifier, featureType, null);
        }

        public @NotNull String identifier() {
            return identifier;
        }

        @Override
        public boolean equals(@Nullable Object o) {
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Type<?, ?> type = (Type<?, ?>) o;
            return Objects.equals(identifier, type.identifier) && Objects.equals(featureType, type.featureType) && Objects.equals(unitType, type.unitType);
        }

        @Override
        public int hashCode() {
            return Objects.hash(identifier, featureType, unitType);
        }

        public boolean isInstance(@NotNull Feature<?, ?> feature) {
            return featureType.isInstance(feature);
        }

        // Returns false for every unit when this feature type does not support units.
        public boolean isInstance(@Nullable Unit<?> unit) {
            return unitType != null && unitType.isInstance(unit);
        }

        public @NotNull T cast(@NotNull Feature<?, ?> feature) {
            return featureType.cast(feature);
        }

        public @NotNull U cast(@NotNull Unit<?> feature) {
            if (unitType == null) {
                throw new IllegalStateException("Feature type " + identifier + " does not support units");
            }
            return unitType.cast(feature);
        }

        public static @NotNull Iterable<@NotNull Type<?, ?>> values() {
            return Collections.unmodifiableList(ALL);
        }

        public static @NotNull Feature.Type<DataBase<?>, Unit<DataBase<?>>> data() {
            Class<Type<DataBase<?>, Unit<DataBase<?>>>> clazz = Nexo.type(Type.class);
            return clazz.cast(DATA);
        }

        public static <D, R extends PacketReceiver> @NotNull Feature.Type<PacketBase<D, R>, PacketUnit<D, R>> packet() {
            Class<Feature.Type<PacketBase<D, R>, PacketUnit<D, R>>> clazz = Nexo.type(Type.class);
            return clazz.cast(PACKET);
        }

        public static <D> @NotNull Feature.Type<ScreenBase<D>, ScreenUnit<D>> screen() {
            Class<Feature.Type<ScreenBase<D>, ScreenUnit<D>>> clazz = Nexo.type(Type.class);
            return clazz.cast(SCREEN);
        }

    }

    private static final class UnboundIdentity<T extends Feature<?, ?>> extends Identity<T> {

        private final @NotNull Feature.Type<?, ?> type;
        private final @NotNull Location location;

        private UnboundIdentity(@NotNull Feature.Type<?, ?> type, @NotNull Location location) {
            this.type = Objects.requireNonNull(type, "type");
            this.location = Objects.requireNonNull(location, "location");
        }

        @Override
        public @NotNull Feature.Type<?, ?> type() {
            return this.type;
        }

        @Override
        public @NotNull Location location() {
            return this.location;
        }

        @Override
        public @NotNull Status status() {
            return Status.UNBOUND;
        }

        @Override
        public @Nullable T orNull() {
            return null;
        }

        @Override
        public @NotNull T get() {
            throw new NoSuchElementException("Feature " + this.type.identifier() + " " + this.location + " is not bound");
        }

        @Override
        public void onBind(@NotNull Consumer<? super @NotNull T> listener) {
            Objects.requireNonNull(listener, "listener");
        }

        @Override
        public void onUnbind(@NotNull Consumer<? super @NotNull T> listener) {
            Objects.requireNonNull(listener, "listener");
        }

        @Override
        public void onError(@NotNull Consumer<@NotNull Throwable> listener) {
            Objects.requireNonNull(listener, "listener");
        }

    }

}
