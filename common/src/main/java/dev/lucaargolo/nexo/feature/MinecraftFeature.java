package dev.lucaargolo.nexo.feature;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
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
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.block.MinecraftBlock;
import dev.lucaargolo.nexo.feature.data.MinecraftData;
import dev.lucaargolo.nexo.feature.entity.MinecraftEntity;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.item.MinecraftItem;
import dev.lucaargolo.nexo.feature.item.MinecraftItemCategory;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacket;
import dev.lucaargolo.nexo.feature.particle.MinecraftEmitter;
import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import dev.lucaargolo.nexo.feature.world.biome.MinecraftBiome;
import dev.lucaargolo.nexo.feature.world.decoration.MinecraftDecoration;
import dev.lucaargolo.nexo.feature.world.structure.MinecraftStructure;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public final class MinecraftFeature {

    public static final Type<DataBase<?>, DataComponentType<?>> DATA = MinecraftFeature.base(
            Nexo.type(DataComponentType.class),
            Feature.Type.data(),
            Registries.DATA_COMPONENT_TYPE,
            MinecraftData.Identity::new,
            MinecraftData::register,
            MinecraftData::index,
            Map.of(DataComponentType.class, CraftStrategy.direct(Nexo.type(DataComponentType.class), MinecraftData::craft))
    );

    public static final Type<PacketBase<?, ?>, PacketBase<?, ?>> PACKET = MinecraftFeature.custom(
            Nexo.type(PacketBase.class),
            Feature.Type.PACKET,
            MinecraftPacket.REGISTRY,
            Identity::new,
            MinecraftPacket::register,
            MinecraftPacket::index,
            Map.of(PacketBase.class, CraftStrategy.direct(Nexo.type(PacketBase.class), MinecraftPacket::craft))
    );

    public static final Type<CommandBase, CommandBase> COMMAND = MinecraftFeature.direct(
            CommandBase.class,
            Feature.Type.COMMAND,
            Identity::new,
            (nexo, command) -> command,
            Map.of()
    );

    public static final Type<TestBase, TestBase> TEST = MinecraftFeature.direct(
            TestBase.class,
            Feature.Type.TEST,
            Identity::new,
            (nexo, test) -> {
                nexo.getTestHandler().register(test.location(), test);
                return test;
            },
            Map.of()
    );

    public static final Type<BlockBase, Block> BLOCK = MinecraftFeature.base(
            Block.class,
            Feature.Type.BLOCK,
            Registries.BLOCK,
            MinecraftBlock.Identity::new,
            MinecraftBlock::register,
            MinecraftBlock::index,
            Map.of(Block.class, CraftStrategy.extensible(Block.class, Block.class, BlockBehaviour.Properties.class, MinecraftBlock::craft))
    );

    public static final Type<FluidBase, Fluid> FLUID = MinecraftFeature.base(
            Fluid.class,
            Feature.Type.FLUID,
            Registries.FLUID,
            MinecraftFluid.Identity::new,
            MinecraftFluid::register,
            MinecraftFluid::index,
            Map.of(Fluid.class, CraftStrategy.direct(Fluid.class, MinecraftFluid::craft))
    );

    public static final Type<ItemBase, Item> ITEM = MinecraftFeature.base(
            Item.class,
            Feature.Type.ITEM,
            Registries.ITEM,
            Identity::new,
            MinecraftItem::register,
            MinecraftItem::index,
            Map.of(Item.class, CraftStrategy.extensible(Item.class, Item.class, Item.Properties.class, MinecraftItem::craft))
    );

    public static final Type<ItemCategoryBase, CreativeModeTab> ITEM_CATEGORY = MinecraftFeature.base(
            CreativeModeTab.class,
            Feature.Type.ITEM_CATEGORY,
            Registries.CREATIVE_MODE_TAB,
            MinecraftItemCategory.Identity::new,
            MinecraftItemCategory::register,
            MinecraftItemCategory::index,
            Map.of(CreativeModeTab.class, CraftStrategy.direct(CreativeModeTab.class, MinecraftItemCategory::craft))
    );

    public static final Type<EntityBase, EntityType<?>> ENTITY = MinecraftFeature.base(
            Nexo.type(EntityType.class),
            Feature.Type.ENTITY,
            Registries.ENTITY_TYPE,
            Identity::new,
            MinecraftEntity::register,
            MinecraftEntity::index,
            Map.of(EntityType.class, CraftStrategy.extensible(Nexo.type(EntityType.class), Entity.class, MinecraftEntity.Parameters.class, MinecraftEntity::craft))
    );

    public static final Type<WorldBase, LevelStem> WORLD = MinecraftFeature.base(
            LevelStem.class,
            Feature.Type.WORLD,
            Registries.LEVEL_STEM,
            Identity::new,
            MinecraftWorld::register,
            MinecraftWorld::index,
            Map.of(DimensionType.class, CraftStrategy.direct(DimensionType.class, MinecraftWorld::craftType))
    );

    public static final Type<BiomeBase, Biome> BIOME = MinecraftFeature.base(
            Biome.class,
            Feature.Type.BIOME,
            Registries.BIOME,
            Identity::new,
            MinecraftBiome::register,
            MinecraftBiome::index,
            Map.of(Biome.class, CraftStrategy.direct(Biome.class, MinecraftBiome::craft))
    );

    public static final Type<DecorationBase, DecorationBase> DECORATION = MinecraftFeature.direct(
            DecorationBase.class, Feature.Type.DECORATION, Identity::new, MinecraftDecoration::register, Map.of()
    );

    public static final Type<StructureBase, StructureBase> STRUCTURE = MinecraftFeature.direct(
            StructureBase.class, Feature.Type.STRUCTURE, Identity::new, MinecraftStructure::register, Map.of()
    );

    public static final Type<ScreenBase<?>, MinecraftScreen.ScreenCrafter<?>> SCREEN = MinecraftFeature.direct(
            Nexo.type(MinecraftScreen.ScreenCrafter.class),
            Feature.Type.SCREEN,
            MinecraftScreen.Identity::new,
            MinecraftScreen::register,
            Map.of(MinecraftScreen.ScreenCrafter.class, CraftStrategy.lazy(() -> CraftStrategy.extensible(Nexo.type(MinecraftScreen.ScreenCrafter.class), () -> Screen.class, Nexo.<MinecraftScreen.ScreenParameters<?>>type(MinecraftScreen.ScreenParameters.class), MinecraftScreen::craftScreen)),
                    MinecraftScreen.MenuCrafter.class, CraftStrategy.extensible(Nexo.type(MinecraftScreen.MenuCrafter.class), MinecraftScreen.ExtendedMenu.class, Nexo.<MinecraftScreen.MenuParameters<?>>type(MinecraftScreen.MenuParameters.class), MinecraftScreen::craftMenu))
    );

    public static final Type<RecipeBase, RecipeBase> RECIPE = MinecraftFeature.direct(
            RecipeBase.class,
            Feature.Type.RECIPE,
            Identity::new,
            MinecraftRecipe::register,
            Map.of()
    );

    public static final Type<LootBase, LootBase> LOOT = MinecraftFeature.direct(LootBase.class, Feature.Type.LOOT, Identity::new, MinecraftLoot::register, Map.of());

    public static final Type<SoundBase, SoundEvent> SOUND = MinecraftFeature.base(
            SoundEvent.class,
            Feature.Type.SOUND,
            Registries.SOUND_EVENT,
            Identity::new,
            MinecraftSound::register,
            MinecraftSound::index,
            Map.of(SoundEvent.class, CraftStrategy.direct(SoundEvent.class, MinecraftSound::craft))
    );

    public static final Type<ParticleBase, ParticleType<?>> PARTICLE = MinecraftFeature.base(
            Nexo.type(ParticleType.class),
            Feature.Type.PARTICLE,
            Registries.PARTICLE_TYPE,
            Identity::new,
            MinecraftParticle::register,
            MinecraftParticle::index,
            Map.of(ParticleType.class, CraftStrategy.direct(Nexo.type(ParticleType.class), MinecraftParticle::craft))
    );

    public static final Type<EmitterBase, EmitterBase> EMITTER = MinecraftFeature.direct(
            EmitterBase.class,
            Feature.Type.EMITTER,
            Identity::new,
            MinecraftEmitter::register,
            Map.of()
    );

    private MinecraftFeature() {}

    public static @NotNull Collection<@NotNull Type<?, ?>> values() {
        return List.of(
                DATA, PACKET, COMMAND, BLOCK, FLUID, ITEM, ITEM_CATEGORY,
                ENTITY, WORLD, BIOME, DECORATION, STRUCTURE, SCREEN, RECIPE, LOOT, SOUND, PARTICLE, EMITTER, TEST
        );
    }

    public static <T extends Feature<?, ?>> @NotNull Type<T, ?> of(Feature.Type<T, ?> type) {
        Class<Type<T, ?>> clazz = Nexo.type(Type.class);
        if (DATA.type.equals(type)) {
            return clazz.cast(DATA);
        }
        if (PACKET.type.equals(type)) {
            return clazz.cast(PACKET);
        }
        if (COMMAND.type.equals(type)) {
            return clazz.cast(COMMAND);
        }
        if (BLOCK.type.equals(type)) {
            return clazz.cast(BLOCK);
        }
        if (FLUID.type.equals(type)) {
            return clazz.cast(FLUID);
        }
        if (ITEM.type.equals(type)) {
            return clazz.cast(ITEM);
        }
        if (ITEM_CATEGORY.type.equals(type)) {
            return clazz.cast(ITEM_CATEGORY);
        }
        if (ENTITY.type.equals(type)) {
            return clazz.cast(ENTITY);
        }
        if (WORLD.type.equals(type)) {
            return clazz.cast(WORLD);
        }
        if (BIOME.type.equals(type)) {
            return clazz.cast(BIOME);
        }
        if (DECORATION.type.equals(type)) {
            return clazz.cast(DECORATION);
        }
        if (STRUCTURE.type.equals(type)) {
            return clazz.cast(STRUCTURE);
        }
        if (SCREEN.type.equals(type)) {
            return clazz.cast(SCREEN);
        }
        if (RECIPE.type.equals(type)) {
            return clazz.cast(RECIPE);
        }
        if (LOOT.type.equals(type)) {
            return clazz.cast(LOOT);
        }
        if (SOUND.type.equals(type)) {
            return clazz.cast(SOUND);
        }
        if (PARTICLE.type.equals(type)) {
            return clazz.cast(PARTICLE);
        }
        if (EMITTER.type.equals(type)) {
            return clazz.cast(EMITTER);
        }
        if (TEST.type.equals(type)) {
            return clazz.cast(TEST);
        }
        throw new UnsupportedOperationException("Unsupported feature type: " + type);
    }

    public static boolean isMinecraft(@NotNull Feature<?, ?> feature) {
        return feature.identity() instanceof Identity<?, ?> identity && identity.minecraft;
    }

    public static <S extends Feature<?, ?>, R extends Feature<?, ?>> @NotNull Feature.Identity<R> filter(
            @NotNull NexoMinecraft nexo,
            @NotNull Feature.Identity<S> delegate,
            @NotNull Function<@NotNull S, @Nullable R> mapper
    ) {
        return new FilteredIdentity<>(nexo, delegate, mapper);
    }

    private static <T extends Feature<?, ?>, M> Type<T, M> base(
            @NotNull Class<M> minecraftType,
            @NotNull Feature.Type<T, ?> type,
            @NotNull ResourceKey<Registry<M>> registry,
            @NotNull IdentityFactory<T, M> identityFactory,
            @NotNull BiFunction<NexoMinecraft, T, T> registrar,
            @NotNull BiFunction<NexoMinecraft, Holder<M>, T> holderIndex,
            @NotNull Map<Class<?>, CraftStrategy<T, ?>> crafters
    ) {
        return new Type<>(minecraftType, type, registry, RegistryType.BUILTIN, identityFactory, registrar, holderIndex, crafters);
    }

    private static <T extends Feature<?, ?>, M> Type<T, M> custom(
            @NotNull Class<M> minecraftType,
            @NotNull Feature.Type<T, ?> type,
            @NotNull ResourceKey<Registry<M>> registry,
            @NotNull IdentityFactory<T, M> identityFactory,
            @NotNull BiFunction<NexoMinecraft, T, T> registrar,
            @NotNull BiFunction<NexoMinecraft, Holder<M>, T> holderIndex,
            @NotNull Map<Class<?>, CraftStrategy<T, ?>> crafters
    ) {
        return new Type<>(minecraftType, type, registry, RegistryType.CUSTOM, identityFactory, registrar, holderIndex, crafters);
    }

    private static <T extends Feature<?, ?>, M> Type<T, M> direct(
            @NotNull Class<M> minecraftType,
            @NotNull Feature.Type<T, ?> type,
            @NotNull IdentityFactory<T, M> identityFactory,
            @NotNull BiFunction<NexoMinecraft, T, T> registrar,
            @NotNull Map<Class<?>, CraftStrategy<T, ?>> crafters
    ) {
        return new Type<>(minecraftType, type, null, RegistryType.DIRECT, identityFactory, registrar, null, crafters);
    }

    public enum RegistryType {
        BUILTIN,
        CUSTOM,
        DIRECT
    }

    @FunctionalInterface
    public interface IdentityFactory<T extends Feature<?, ?>, M> {

        @NotNull Identity<T, M> create(@NotNull NexoMinecraft nexo, @NotNull Feature.Type<T, ?> type, @NotNull Location location);

    }

    public static final class Type<T extends Feature<?, ?>, M> {

        private final Map<Location, Identity<T, M>> identities = new ConcurrentHashMap<>();
        private final Map<Location, T> registered = new ConcurrentHashMap<>();
        private final @NotNull Class<M> minecraftType;
        private final @NotNull Feature.Type<T, ?> type;
        private final @Nullable ResourceKey<Registry<M>> registry;
        private final @NotNull RegistryType registryType;
        private final @NotNull IdentityFactory<T, M> identityFactory;
        private final @NotNull BiFunction<NexoMinecraft, T, T> registrar;
        private final @Nullable BiFunction<NexoMinecraft, Holder<M>, T> index;
        private final @NotNull Map<Class<?>, CraftStrategy<T, ?>> crafters;

        private Type(
                @NotNull Class<M> minecraftType,
                @NotNull Feature.Type<T, ?> type,
                @Nullable ResourceKey<Registry<M>> registry,
                @NotNull RegistryType registryType,
                @NotNull IdentityFactory<T, M> identityFactory,
                @NotNull BiFunction<NexoMinecraft, T, T> registrar,
                @Nullable BiFunction<NexoMinecraft, Holder<M>, T> index,
                @NotNull Map<Class<?>, CraftStrategy<T, ?>> crafters
        ) {
            this.minecraftType = minecraftType;
            this.type = type;
            this.registry = registry;
            this.registryType = registryType;
            this.identityFactory = identityFactory;
            this.registrar = registrar;
            this.index = index;
            this.crafters = crafters;
        }

        public @Nullable T registered(@NotNull Location location) {
            return this.registered.get(location);
        }

        public Class<M> minecraftType() {
            return minecraftType;
        }

        public @Nullable ResourceKey<Registry<M>> registry() {
            return registry;
        }

        public @NotNull RegistryType registryType() {
            return registryType;
        }

        public @NotNull T index(@NotNull T feature) {
            T registeredFeature = this.registered.get(feature.location());
            T target = registeredFeature != null ? registeredFeature : feature;
            Identity<T, M> handle = identity(target);
            T existing = handle.orNull();
            if (existing != null) {
                return existing;
            }
            handle.bind(target);
            return target;
        }

        public @NotNull Identity<T, M> identity(@NotNull NexoMinecraft nexo, @NotNull Location location) {
            return this.identities.computeIfAbsent(location, loc -> this.identityFactory.create(nexo, this.type, loc));
        }

        public boolean isInstance(Feature<?, ?> feature) {
            return this.type.isInstance(feature);
        }

        public @NotNull Feature.Type<T, ?> featureType() {
            return this.type;
        }

        public @NotNull Identity<T, M> createIdentity(@NotNull NexoMinecraft nexo, @NotNull Location location, boolean minecraft) {
            Identity<T, M> identity = identity(nexo, location);
            if (!this.registered.containsKey(location) && identity.orNull() == null) {
                identity.minecraft = minecraft;
            }
            return identity;
        }

        public @NotNull Identity<T, M> createMinecraftIdentity(@NotNull NexoMinecraft nexo, @NotNull Holder<M> holder) {
            Identity<T, M> identity = createIdentity(nexo, NexoMinecraft.id(holder), true);
            identity.bind(holder);
            return identity;
        }

        public @NotNull T register(NexoMinecraft nexo, Feature<?, ?> feature) {
            T typed = type.cast(feature);
            T previous = this.registered.putIfAbsent(typed.location(), typed);
            if (previous != null && previous != typed) {
                throw new IllegalStateException("Feature " + feature.location() + " is already registered for type " + type.identifier());
            }
            try {
                T result = registrar.apply(nexo, typed);
                identity(nexo, typed.location()).bind(result);
                return result;
            } catch (RuntimeException e) {
                this.registered.remove(typed.location(), typed);
                throw e;
            }
        }

        public @NotNull T index(NexoMinecraft nexo, Holder<M> holder) {
            if (this.index == null) {
                throw new UnsupportedOperationException("Direct feature types do not support indexing");
            }
            Location location = NexoMinecraft.id(holder);
            Identity<T, M> handle = identity(nexo, location);
            T feature = handle.orElse(null);
            if (feature == null) {
                T registeredFeature = this.registered.get(location);
                feature = registeredFeature != null ? registeredFeature : this.index.apply(nexo, holder);
            }
            bind(feature, holder);
            return feature;
        }

        public boolean unindex(@NotNull Location location, @NotNull T expected) {
            Identity<T, M> handle = this.identities.get(location);
            return handle != null && handle.unbindIfSame(expected);
        }

        public void unbindAll() {
            for (Identity<T, M> handle : this.identities.values()) {
                handle.unbind();
            }
        }

        public void bind(@NotNull T feature, @NotNull Holder<M> holder) {
            Identity<T, M> handle = identity(feature);
            handle.bind(holder);
            handle.bind(feature);
        }

        public @Nullable T lookup(Location location) {
            Identity<T, M> handle = this.identities.get(location);
            return handle != null ? handle.orElse(null) : null;
        }

        public @NotNull Collection<@NotNull T> values() {
            List<T> values = new ArrayList<>();
            for (Identity<T, M> handle : this.identities.values()) {
                T current = handle.orElse(null);
                if (current != null) {
                    values.add(current);
                }
            }
            values.sort(Comparator.comparing(feature -> feature.location().toString()));
            return List.copyOf(values);
        }

        public @NotNull M convert(T feature) {
            return identity(feature).value();
        }

        public @NotNull Holder<M> holder(T feature) {
            return identity(feature).holder();
        }

        public @Nullable Holder<M> holderOrNull(T feature) {
            return identity(feature).holderOrNull();
        }

        public @NotNull T convert(NexoMinecraft nexo, M feature) {
            if (this.registry == null) {
                throw new IllegalStateException("Feature type has no registry");
            }
            Registry<M> registry = nexo.getRegistryHandler().access().registryOrThrow(this.registry);
            ResourceLocation location = registry.getKey(feature);
            if (location == null) {
                throw new IllegalArgumentException("Minecraft value is not registered in " + this.registry.location());
            }
            T converted = this.lookup(NexoMinecraft.id(location));
            if (converted == null) {
                throw new IllegalStateException("Minecraft feature " + location + " has not been indexed");
            }
            return converted;
        }

        public @NotNull Supplier<M> craft(NexoMinecraft nexo, T feature) {
            return craft(nexo, minecraftType, feature);
        }

        public @NotNull <MM> Supplier<MM> craft(NexoMinecraft nexo, Class<MM> minecraftType, T feature) {
            return () -> {
                CraftStrategy<T, ?> strategy = this.crafters.get(minecraftType);
                if (strategy == null) {
                    throw new UnsupportedOperationException("Unsupported feature crafter: " + minecraftType.getName());
                }
                return minecraftType.cast(strategy.craft(nexo, feature));
            };
        }

        private @NotNull Identity<T, M> identity(@NotNull T feature) {
            Feature.Identity<?> identity = feature.identity();
            if (!(identity instanceof Identity<?, ?> valid) || valid.nexo() != feature.nexo()) {
                throw new IllegalStateException("Feature " + feature.location() + " does not have a valid identity");
            }
            Class<Identity<T, M>> identityType = Nexo.type(Identity.class);
            return identityType.cast(valid);
        }

    }

    public static class Identity<T extends Feature<?, ?>, M> extends Feature.Identity<T> {

        private final @NotNull Feature.Type<T, ?> type;
        private final @NotNull Location location;
        private boolean minecraft;
        private volatile @NotNull Feature.Status status = Feature.Status.UNBOUND;
        private volatile @Nullable T value;
        private volatile @Nullable Throwable error;
        private @Nullable Holder<M> holder;
        private final @NotNull List<@NotNull Consumer<? super @NotNull T>> bindListeners = new CopyOnWriteArrayList<>();
        private final @NotNull List<@NotNull Consumer<? super @NotNull T>> unbindListeners = new CopyOnWriteArrayList<>();
        private final @NotNull List<@NotNull Consumer<@NotNull Throwable>> errorListeners = new CopyOnWriteArrayList<>();

        public Identity(@NotNull NexoMinecraft nexo, @NotNull Feature.Type<T, ?> type, @NotNull Location location) {
            super(nexo.minecraft());
            this.type = Objects.requireNonNull(type, "type");
            this.location = Objects.requireNonNull(location, "location");
        }

        public final @NotNull M value() {
            return this.holder().value();
        }

        public final @NotNull Holder<M> holder() {
            Holder<M> holder = this.holder;
            if (holder == null) {
                throw new IllegalStateException("Feature " + this.location + " has no Minecraft holder");
            }
            return holder;
        }

        @Override
        public final @NotNull Feature.Type<?, ?> type() {
            return this.type;
        }

        @Override
        public final @NotNull Location location() {
            return this.location;
        }

        @Override
        public final @NotNull Feature.Status status() {
            return this.status;
        }

        @Override
        public final @Nullable T orNull() {
            T current = this.value;
            return this.status == Feature.Status.BOUND ? current : null;
        }

        @Override
        public final @NotNull T get() {
            T current = this.value;
            if (this.status != Feature.Status.BOUND || current == null) {
                Throwable failure = this.error;
                if (failure != null) {
                    NoSuchElementException exception = new NoSuchElementException("Feature " + this.type.identifier() + " " + this.location + " failed to bind");
                    exception.initCause(failure);
                    throw exception;
                }
                throw new NoSuchElementException("Feature " + this.type.identifier() + " " + this.location + " is not bound");
            }
            return current;
        }

        @Override
        public final void onBind(@NotNull Consumer<? super @NotNull T> listener) {
            Objects.requireNonNull(listener, "listener");
            this.bindListeners.add(listener);
            T current = this.value;
            if (this.status == Feature.Status.BOUND && current != null) {
                listener.accept(current);
            }
        }

        @Override
        public final void onUnbind(@NotNull Consumer<? super @NotNull T> listener) {
            Objects.requireNonNull(listener, "listener");
            this.unbindListeners.add(listener);
        }

        @Override
        public final void onError(@NotNull Consumer<@NotNull Throwable> listener) {
            Objects.requireNonNull(listener, "listener");
            this.errorListeners.add(listener);
            Throwable failure = this.error;
            if (this.status == Feature.Status.ERRORED && failure != null) {
                listener.accept(failure);
            }
        }

        public final void bind(@NotNull Holder<M> holder) {
            Location holderLocation = NexoMinecraft.id(holder);
            if (!this.location.equals(holderLocation)) {
                throw new IllegalArgumentException("Cannot bind holder " + holderLocation + " to feature " + this.location);
            }
            this.holder = holder;
        }

        public final void bind(@NotNull T feature) {
            Objects.requireNonNull(feature, "feature");
            T previous = this.value;
            if (previous == feature && this.status == Feature.Status.BOUND) {
                return;
            }
            this.value = feature;
            this.error = null;
            this.status = Feature.Status.BOUND;
            if (previous != null) {
                for (Consumer<? super T> listener : this.unbindListeners) {
                    listener.accept(previous);
                }
            }
            for (Consumer<? super T> listener : this.bindListeners) {
                listener.accept(feature);
            }
        }

        public final boolean unbindIfSame(@NotNull T expected) {
            if (this.value != expected) {
                return false;
            }
            unbind();
            return true;
        }

        public final void unbind() {
            T previous = this.value;
            this.value = null;
            this.holder = null;
            this.error = null;
            this.status = Feature.Status.UNBOUND;
            if (previous != null) {
                for (Consumer<? super T> listener : this.unbindListeners) {
                    listener.accept(previous);
                }
            }
        }

        public final void fail(@NotNull Throwable throwable) {
            Objects.requireNonNull(throwable, "throwable");
            T previous = this.value;
            this.value = null;
            this.holder = null;
            this.error = throwable;
            this.status = Feature.Status.ERRORED;
            if (previous != null) {
                for (Consumer<? super T> listener : this.unbindListeners) {
                    listener.accept(previous);
                }
            }
            for (Consumer<Throwable> listener : this.errorListeners) {
                listener.accept(throwable);
            }
        }

        public final @Nullable Holder<M> holderOrNull() {
            return this.holder;
        }

    }

    @FunctionalInterface
    interface ExtensibleCrafter<T extends Feature<?, ?>, M, E, P> {
        @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull Utils.Extender<E> extender, @Nullable Function<P, E> factory, @NotNull T feature);
    }

    private interface CraftStrategy<T extends Feature<?, ?>, M> {
        @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull T feature);

        private static <T extends Feature<?, ?>, M> CraftStrategy<T, M> direct(Class<M> minecraftType, DirectCrafter<T, M> crafter) {
            return new DirectStrategy<>(minecraftType, crafter);
        }

        private static <T extends Feature<?, ?>, M, E, P> CraftStrategy<T, M> extensible(
                Class<M> minecraftType,
                Class<E> extensionType,
                Class<P> parameterType,
                ExtensibleCrafter<T, M, E, P> crafter
        ) {
            return extensible(minecraftType, () -> extensionType, parameterType, crafter);
        }

        private static <T extends Feature<?, ?>, M, E, P> CraftStrategy<T, M> extensible(
                Class<M> minecraftType,
                Supplier<Class<E>> extensionTypeSupplier,
                Class<P> parameterType,
                ExtensibleCrafter<T, M, E, P> crafter
        ) {
            return new ExtensibleStrategy<>(minecraftType, extensionTypeSupplier, parameterType, crafter);
        }

        private static <T extends Feature<?, ?>, M> CraftStrategy<T, M> lazy(Supplier<CraftStrategy<T, M>> delegateSupplier) {
            return new LazyStrategy<>(delegateSupplier);
        }

    }

    @FunctionalInterface
    private interface DirectCrafter<T extends Feature<?, ?>, M> {
        @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull T feature);
    }

    private record DirectStrategy<T extends Feature<?, ?>, M>(Class<M> minecraftType, DirectCrafter<T, M> crafter) implements CraftStrategy<T, M> {
        @Override
        public @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull T feature) {
            return crafter.craft(nexo, feature);
        }
    }

    private record ExtensibleStrategy<T extends Feature<?, ?>, M, E, P>(
            Class<M> minecraftType,
            Supplier<Class<E>> extensionTypeSupplier,
            Class<P> parameterType,
            ExtensibleCrafter<T, M, E, P> crafter
    ) implements CraftStrategy<T, M> {
        @Override
        public @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull T feature) {
            Class<E> extensionType = extensionTypeSupplier.get();
            if (!Utils.isExtendable(extensionType)) {
                throw new IllegalArgumentException(extensionType.getName() + " is not extendable");
            }
            MinecraftRoleType.Info<E, P> info = MinecraftRoleType.craft(nexo, feature, extensionType);
            if (info == null) {
                info = new MinecraftRoleType.Info<>(Utils.extend(nexo, extensionType), null);
            }
            Utils.Extender<E> extender = info.extender();
            return crafter.craft(nexo, extender, info.factory(), feature);
        }
    }

    private static final class LazyStrategy<T extends Feature<?, ?>, M> implements CraftStrategy<T, M> {
        private final Supplier<CraftStrategy<T, M>> delegateSupplier;
        private CraftStrategy<T, M> delegate;

        private LazyStrategy(Supplier<CraftStrategy<T, M>> delegateSupplier) {
            this.delegateSupplier = delegateSupplier;
        }

        @Override
        public @NotNull M craft(@NotNull NexoMinecraft nexo, @NotNull T feature) {
            if (this.delegate == null) {
                this.delegate = this.delegateSupplier.get();
            }
            return this.delegate.craft(nexo, feature);
        }
    }

    private static final class FilteredIdentity<S extends Feature<?, ?>, R extends Feature<?, ?>> extends Feature.Identity<R> {

        private final @NotNull Feature.Identity<S> delegate;
        private final @NotNull Function<@NotNull S, @Nullable R> mapper;

        private FilteredIdentity(@NotNull NexoMinecraft nexo, @NotNull Feature.Identity<S> delegate, @NotNull Function<@NotNull S, @Nullable R> mapper) {
            super(nexo.minecraft());
            this.delegate = Objects.requireNonNull(delegate, "delegate");
            this.mapper = Objects.requireNonNull(mapper, "mapper");
        }

        @Override
        public @NotNull Location location() {
            return this.delegate.location();
        }

        @Override
        public @NotNull Feature.Type<?, ?> type() {
            return this.delegate.type();
        }

        @Override
        public @NotNull Feature.Status status() {
            S raw = this.delegate.orNull();
            if (raw != null) {
                R mapped = this.mapper.apply(raw);
                return mapped != null ? Feature.Status.BOUND : Feature.Status.UNBOUND;
            }
            Feature.Status delegateStatus = this.delegate.status();
            return delegateStatus == Feature.Status.ERRORED ? Feature.Status.ERRORED : Feature.Status.UNBOUND;
        }

        @Override
        public @Nullable R orNull() {
            S raw = this.delegate.orNull();
            return raw != null ? this.mapper.apply(raw) : null;
        }

        @Override
        public @NotNull R get() {
            S raw = this.delegate.get();
            R mapped = this.mapper.apply(raw);
            if (mapped == null) {
                throw new NoSuchElementException("Feature " + type().identifier() + " " + location() + " does not match expected type");
            }
            return mapped;
        }

        @Override
        public void onBind(@NotNull Consumer<? super @NotNull R> listener) {
            Objects.requireNonNull(listener, "listener");
            this.delegate.onBind(value -> {
                R mapped = this.mapper.apply(value);
                if (mapped != null) {
                    listener.accept(mapped);
                }
            });
        }

        @Override
        public void onUnbind(@NotNull Consumer<? super @NotNull R> listener) {
            Objects.requireNonNull(listener, "listener");
            this.delegate.onUnbind(value -> {
                R mapped = this.mapper.apply(value);
                if (mapped != null) {
                    listener.accept(mapped);
                }
            });
        }

        @Override
        public void onError(@NotNull Consumer<@NotNull Throwable> listener) {
            this.delegate.onError(listener);
        }

    }

}
