package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.FeatureRegisteredEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public abstract class MinecraftRegistryHandler {

    private final Map<ResourceKey<?>, Registry<?>> customRegistries = new LinkedHashMap<>();

    private static final List<ResourceKey<? extends Registry<?>>> ORDER = List.of(Registries.CONFIGURED_FEATURE, Registries.PLACED_FEATURE, Registries.BIOME, Registries.STRUCTURE, Registries.STRUCTURE_SET, Registries.DIMENSION_TYPE, Registries.LEVEL_STEM);
    private static final ThreadLocal<RegistryAccess> PARENT = new ThreadLocal<>();
    private final ThreadLocal<RegistryAccess> loading = new ThreadLocal<>();
    private final Map<ResourceKey<?>, Consumer<Registry<?>>> dynamicRegistrars = new LinkedHashMap<>();

    private final Set<Feature<?, ?>> pendingFeatures = new HashSet<>();
    private final Set<Feature<?, ?>> emittedFeatures = new HashSet<>();

    private boolean active = false;

    private final @NotNull NexoMinecraft nexo;

    public MinecraftRegistryHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @NotNull NexoMinecraft nexo() {
        return nexo;
    }

    public void init() {
        this.active = true;
        for (Feature.Type<?, ?> featureType : Feature.Type.values()) {
            MinecraftFeature.Type<?, ?> type = MinecraftFeature.of(featureType);
            if (type.registryType() == MinecraftFeature.RegistryType.CUSTOM) {
                this.initializeCustomRegistry(type);
            }
            if (type.registryType() != MinecraftFeature.RegistryType.DIRECT) {
                this.addBuiltinRegistryListener(type);
            }
        }
        this.addAttributeRegistryListener();
    }

    public abstract void run(@NotNull Runnable registration);

    public void finish() {
        this.active = false;
        Iterator<Feature<?, ?>> iterator = this.pendingFeatures.iterator();
        while(iterator.hasNext()) {
            FeatureRegisteredEvent event = new FeatureRegisteredEvent(iterator.next());
            this.nexo.emit(event);
            iterator.remove();
        }
    }

    public void emitFeatureRegistered(@NotNull Feature<?, ?> value) {
        if (!this.emittedFeatures.add(value)) {
            return;
        }
        if (this.active) {
            this.pendingFeatures.add(value);
        } else {
            FeatureRegisteredEvent event = new FeatureRegisteredEvent(value);
            this.nexo().emit(event);
        }
    }

    public abstract <T> @NotNull Holder<T> registerBuiltinFeature(@NotNull Registry<T> registry, @NotNull ResourceLocation id, @NotNull Supplier<T> feature);

    public final <T> @NotNull Holder<T> registerBuiltinFeature(@NotNull ResourceKey<Registry<T>> registryKey, @NotNull ResourceLocation id, @NotNull Supplier<T> feature) {
        return registerBuiltinFeature(getOrCreateRegistry(registryKey), id, feature);
    }

    public <T> void registerDynamicFeature(@NotNull ResourceKey<? extends Registry<T>> registryKey, @NotNull ResourceLocation id, @NotNull Supplier<T> feature) {
        ResourceKey<T> key = ResourceKey.create(registryKey, id);
        dynamicRegistrars.put(key, r -> {
            Class<Registry<T>> clazz = Nexo.type(Registry.class);
            Registry.registerForHolder(clazz.cast(r), key.location(), feature.get());
        });
    }

    public static RegistryAccess.Frozen loadLayer(RegistryAccess parent, Supplier<RegistryAccess.Frozen> load) {
        PARENT.set(parent);
        try {
            return load.get();
        } finally {
            PARENT.remove();
        }
    }

    public static boolean loadingResources() {
        return PARENT.get() != null;
    }

    protected final void registerLayer(RegistryAccess layer) {
        loading.set(layer);
        try {
            dynamicRegistrars.entrySet().stream().sorted(Comparator.comparingInt(entry -> {
                int index = ORDER.indexOf(entry.getKey().registryKey());
                return index < 0 ? ORDER.size() : index;
            })).forEachOrdered(entry -> layer.registry(entry.getKey().registryKey()).ifPresent(entry.getValue()));
        } finally {
            loading.remove();
        }
    }

    public final <T> @NotNull Registry<T> registry(@NotNull ResourceKey<Registry<T>> key) {
        return loading.get().registry(key).orElseGet(() -> PARENT.get().registryOrThrow(key));
    }

    public final <T> @NotNull HolderGetter<T> lookup(@NotNull ResourceKey<Registry<T>> key) {
        Registry<T> current = loading.get().registry(key).orElse(null);
        return current == null ? PARENT.get().registryOrThrow(key).asTagAddingLookup() : ((WritableRegistry<T>) current).createRegistrationLookup();
    }

    public <T> @NotNull Holder<T> getDynamicFeature(@NotNull ResourceKey<T> key) {
        return lookup(key.registryKey()).getOrThrow(key);
    }

    public abstract void registerBiomeDecoration(@NotNull DecorationBase decoration, @NotNull ResourceKey<PlacedFeature> feature, GenerationStep.@NotNull Decoration step);

    protected final <T> @NotNull Registry<T> getOrCreateRegistry(@NotNull ResourceKey<Registry<T>> registryKey) {
        RegistryAccess registries = RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
        return registries.registry(registryKey).orElseGet(() -> {
            Registry<?> existing = customRegistries.get(registryKey);
            if (existing == null) {
                existing = createRegistry(registryKey);
                customRegistries.put(registryKey, existing);
            }
            Class<Registry<T>> clazz = Nexo.type(Registry.class);
            return clazz.cast(existing);
        });
    }

    private <M> void initializeCustomRegistry(@NotNull MinecraftFeature.Type<?, M> type) {
        ResourceKey<Registry<M>> registryKey = type.registry();
        if (registryKey == null) {
            throw new IllegalStateException("Custom feature type " + type + " has no registry");
        }
        this.getOrCreateRegistry(registryKey);
    }

    protected abstract <T> @NotNull Registry<T> createRegistry(@NotNull ResourceKey<Registry<T>> registryKey);

    protected abstract <M> void addBuiltinRegistryListener(@NotNull MinecraftFeature.Type<?, M> type);

    protected abstract void addAttributeRegistryListener();

    public abstract <D> void registerDataAttachment(@NotNull DataBase<D> data);

    public abstract void registerFluidType(@NotNull MinecraftFluid.Entry entry);

    public abstract @NotNull CreativeModeTab craftCreativeTab(@NotNull ItemCategoryBase category);

    public abstract <D> MinecraftScreen.ExtendedMenuType<D> craftMenuType(@NotNull ScreenBase<D> screen, @NotNull MinecraftScreen.MenuCrafter<D> menuCrafter);

    public abstract @NotNull MinecraftFluid.ExtendedFluid craftFluid(@NotNull MinecraftFluid.Entry entry, boolean source);

    public abstract <T extends Feature<T, U> & VaultFactory<U>, U extends Unit<T> & VaultProvider, M> void registerVaults(@NotNull MinecraftFeature.Type<T, M> type, @NotNull T feature, @NotNull Supplier<M> minecraft);

    protected final <U extends Unit<?>> @NotNull List<Vault.Slotted<U>> createVaults(@NotNull Unit<?> unit, @NotNull Map<String, ? extends Function<?, ? extends Vault.Slotted<U>>> vaultFactories) {
        List<String> names = new ArrayList<>(vaultFactories.keySet());
        names.sort(String::compareTo);
        List<Vault.Slotted<U>> vaults = new ArrayList<>(names.size());
        Class<Function<Unit<?>, ? extends Vault.Slotted<U>>> type = Nexo.type(Function.class);
        for (String name : names) {
            Function<?, ? extends Vault.Slotted<U>> factory = Objects.requireNonNull(vaultFactories.get(name), "Vault factory '" + name + "' is null");
            Vault.Slotted<U> vault = Objects.requireNonNull(type.cast(factory).apply(unit), "Vault factory '" + name + "' returned null");
            vaults.add(vault);
        }
        return List.copyOf(vaults);
    }

    protected abstract RegistryAccess localAccess();

    public final RegistryAccess access() {
        RegistryAccess localAccess = localAccess();
        if (localAccess != null) {
            return localAccess;
        }
        MinecraftServer currentServer = this.nexo.getServer();
        if (currentServer != null && currentServer.isSameThread()) {
            return currentServer.registryAccess();
        }
        return RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
    }

}
