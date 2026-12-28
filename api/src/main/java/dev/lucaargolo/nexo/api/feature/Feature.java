package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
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
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

public abstract class Feature<T extends Feature<T, U>, U extends Unit<T>> {

    private static final @NotNull List<@NotNull Feature<?, ?>> INVALID = new CopyOnWriteArrayList<>();

    private final @NotNull Supplier<Role> role;
    private @Nullable Nexo.Identity identity = null;

    public Feature(@NotNull Supplier<Role> role) {
        this.role = role;
        INVALID.add(this);
    }

    public Feature() {
        this(() -> null);
    }

    public @Nullable Role role() {
        return role.get();
    }

    public final @NotNull Nexo.Identity identity() {
        if (identity == null) {
            throw new IllegalStateException("Feature has not been registered");
        }
        return identity;
    }

    @Override
    @SuppressWarnings("checkstyle:EqualsHashCode")
    public final int hashCode() {
        int result = type().hashCode();
        result = 31 * result + identity().hashCode();
        return result;
    }

    public void identify(@NotNull Nexo nexo, @NotNull Nexo.Identity identity) {
        if (this.identity == null) {
            if (nexo.validate(identity)) {
                INVALID.remove(this);
                this.identity = identity;
            } else {
                throw new IllegalStateException("Feature identity is not valid for current platform");
            }
        } else {
            throw new IllegalStateException("Feature already has an identity");
        }
    }

    public abstract @NotNull Type<T, U> type();

    public final @NotNull Nexo nexo() {
        return identity().nexo();
    }

    public final @NotNull Location location() {
        return identity().location();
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
        return nexo().getTags(this);
    }

    public final boolean is(@NotNull Tag tag) {
        return nexo().isTagged(this, tag);
    }

    public static void validateAll() {
        if (!INVALID.isEmpty()) {
            throw new IllegalStateException("Some features were not properly identified");
        }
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

            @NotNull Builder<T> add(@NotNull T feature);

            @NotNull Builder<T> add(@NotNull Location location);

            @NotNull Builder<T> addOptional(@NotNull Location location);

            @NotNull Builder<T> addTag(@NotNull Tag tag);

            @NotNull Builder<T> addOptionalTag(@NotNull Tag tag);

            @NotNull Builder<T> remove(@NotNull T feature);

            @NotNull Builder<T> remove(@NotNull Location location);

            @NotNull Builder<T> removeTag(@NotNull Tag tag);

            @NotNull Builder<T> replace();

        }

    }

    public static final class Type<T extends Feature<?, ?>, U extends Unit<?>> {

        private static final @NotNull List<@NotNull Type<?, ?>> ALL = new ArrayList<>();

        public static final @NotNull Type<?, ?> DATA = new Type<>("data", DataBase.class);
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

}
