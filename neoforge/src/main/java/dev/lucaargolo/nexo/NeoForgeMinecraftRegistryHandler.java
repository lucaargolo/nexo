package dev.lucaargolo.nexo;

import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.event.DynamicRegistrySetupEvent;
import dev.lucaargolo.nexo.event.WorldDimensionsBakeEvent;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.item.MinecraftItemCategory;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.NeoForgeVaultFluidHandler;
import dev.lucaargolo.nexo.unit.NeoForgeVaultItemHandler;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import dev.lucaargolo.nexo.util.DynamicRegistryView;
import dev.lucaargolo.nexo.util.MinecraftLight;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.holdersets.AnyHolderSet;
import net.neoforged.neoforge.registries.holdersets.OrHolderSet;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforge.registries.callback.AddCallback;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class NeoForgeMinecraftRegistryHandler extends MinecraftRegistryHandler {

    private final Map<Registry<?>, Map<String, DeferredRegister<?>>> deferredRegistries = new HashMap<>();
    private final Map<DataBase<?>, Holder<AttachmentType<?>>> dataAttachmentMap = new LinkedHashMap<>();
    private @Nullable Holder<AttachmentType<?>> modifierAttachment;
    private final List<Consumer<RegisterCapabilitiesEvent>> inventoryRegistrars = new ArrayList<>();
    private final ThreadLocal<Set<Object>> activeVaultFeatures = ThreadLocal.withInitial(() -> Collections.newSetFromMap(new IdentityHashMap<>()));
    private final Set<ResourceKey<? extends Registry<?>>> firedRegistries = ConcurrentHashMap.newKeySet();
    private boolean registeringNexoFeatures;
    private boolean nexoFeaturesRegistered;

    public NeoForgeMinecraftRegistryHandler(NeoForgeNexoMinecraft nexo) {
        super(nexo);
    }

    public @NotNull AttachmentType<MinecraftDataModifiers.Store> getModifierAttachment() {
        Class<AttachmentType<MinecraftDataModifiers.Store>> clazz = Nexo.type(AttachmentType.class);
        return clazz.cast(Objects.requireNonNull(this.modifierAttachment, "Modifier attachment has not been initialized").value());
    }

    @Override
    public void init() {
        NeoForgeNexoMinecraft nexo = (NeoForgeNexoMinecraft) this.nexo();
        nexo.modBus().addListener(RegisterEvent.class, event -> this.firedRegistries.add(event.getRegistryKey()));
        super.init();
        ResourceLocation modifierId = NexoMinecraft.rl(MinecraftDataModifiers.LOCATION);
        AttachmentType.Builder<MinecraftDataModifiers.Store> modifierBuilder = AttachmentType.builder(() -> MinecraftDataModifiers.Store.EMPTY)
                .serialize(MinecraftDataModifiers.CODEC)
                .copyOnDeath()
                .sync(MinecraftDataModifiers.STREAM_CODEC);
        this.modifierAttachment = this.registerDeferred(NeoForgeRegistries.ATTACHMENT_TYPES, modifierId, modifierBuilder::build);
        nexo.modBus().addListener(RegisterCapabilitiesEvent.class, event -> this.inventoryRegistrars.forEach(registrar -> registrar.accept(event)));
        NeoForge.EVENT_BUS.addListener(DynamicRegistrySetupEvent.class, event -> {
            for (Feature.Type<?, ?> featureType : Feature.Type.values()) {
                MinecraftFeature.Type<?, ?> type = MinecraftFeature.of(featureType);
                if (type.registryType() != MinecraftFeature.RegistryType.DIRECT) {
                    this.addDynamicRegistryListener(event.view(), type);
                }
            }
            registerLayer(event.view().asDynamicRegistryManager(), event.parent());
        });
        NeoForge.EVENT_BUS.addListener(WorldDimensionsBakeEvent.class, event -> event.dimensions().forEach((key, stem) -> {
            Holder<LevelStem> holder = event.registry().getHolderOrThrow(key);
            MinecraftFeature.WORLD.index(this.nexo(), holder);
        }));
    }

    @Override
    public void registerBiomeDecoration(@NotNull DecorationBase decoration, @NotNull ResourceKey<PlacedFeature> feature, @NotNull GenerationStep.Decoration step) {
        registerDynamicFeature(NeoForgeRegistries.Keys.BIOME_MODIFIERS, feature.location(), context -> {
            HolderGetter<Biome> lookup = context.lookup(Registries.BIOME);
            List<HolderSet<Biome>> targets = new ArrayList<>();
            if (!decoration.biomes().isEmpty()) {
                targets.add(HolderSet.direct(id -> lookup.getOrThrow(ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(id))), List.copyOf(decoration.biomes())));
            }
            for (Feature.Tag tag : decoration.biomeTags()) {
                targets.add(lookup.getOrThrow(TagKey.create(Registries.BIOME, NexoMinecraft.rl(tag.location()))));
            }
            HolderSet<Biome> biomes = targets.isEmpty() ? new AnyHolderSet<>(context.registry(Registries.BIOME).asLookup()) : new OrHolderSet<>(targets);
            return new BiomeModifiers.AddFeaturesBiomeModifier(biomes, HolderSet.direct(context.get(feature)), step);
        });
    }

    @Override
    public void run(@NotNull Runnable registration) {
        NeoForgeNexoMinecraft nexo = (NeoForgeNexoMinecraft) this.nexo();
        nexo.modBus().addListener(RegisterEvent.class, event -> {
            if (this.nexoFeaturesRegistered) {
                return;
            }
            this.nexoFeaturesRegistered = true;
            this.registeringNexoFeatures = true;
            try {
                registration.run();
            } finally {
                this.registeringNexoFeatures = false;
            }
        });
    }

    @Override
    public <T> @NotNull Holder<T> registerBuiltinFeature(@NotNull Registry<T> registry, @NotNull ResourceLocation id, @NotNull Supplier<T> feature) {
        return this.registerDeferred(registry, id, feature);
    }

    @Override
    public <D> void registerDataAttachment(@NotNull DataBase<D> data) {
        ResourceLocation id = NexoMinecraft.rl(data.location());
        AttachmentType.Builder<D> builder = AttachmentType.builder(data::initial);
        if (data.persistent()) {
            Codec<D> codec = NexoMinecraft.codec(data);
            builder.serialize(codec);
            builder.copyOnDeath();
        }
        if (data.synced()) {
            StreamCodec<RegistryFriendlyByteBuf, D> codec = NexoMinecraft.packetCodec(data);
            builder.sync(codec);
        }
        Holder<AttachmentType<?>> holder = this.registerDeferred(NeoForgeRegistries.ATTACHMENT_TYPES, id, builder::build);
        dataAttachmentMap.put(data, holder);
    }

    @Override
    public void registerFluidType(@NotNull MinecraftFluid.Entry entry) {
        ResourceLocation id = NexoMinecraft.rl(entry.location());
        this.registerDeferred(NeoForgeRegistries.FLUID_TYPES, id, () -> {
            FluidBase fluid = this.nexo().features().get(Feature.Type.FLUID, entry.location()).orElse(null);
            FluidUnit unit = fluid != null ? this.nexo().units().create(fluid.identity()) : null;
            int lightLevel = fluid != null && unit != null ? MinecraftLight.toEmission(fluid.light(unit)) : 0;
            return new FluidType(FluidType.Properties.create()
                    .descriptionId(entry.location().namespace() + ".fluid." + entry.location().path().replace('/', '.'))
                    .fallDistanceModifier(0.0F)
                    .canExtinguish(true)
                    .canConvertToSource(false)
                    .canSwim(true)
                    .canDrown(true)
                    .supportsBoating(true)
                    .density(1000)
                    .temperature(300)
                    .viscosity(1000)
                    .lightLevel(lightLevel));
        });
    }

    @Override
    public @NotNull CreativeModeTab craftCreativeTab(@NotNull ItemCategoryBase category) {
        Component title = Component.translatable(category.languageKey());
        return CreativeModeTab.builder()
                .title(title)
                .icon(() -> MinecraftItemCategory.icon(category))
                .displayItems((parameters, output) ->
                        MinecraftItemCategory.items(category).forEach(item -> output.accept(MinecraftFeature.ITEM.convert(item)))
                )
                .build();
    }

    @Override
    public <D> MinecraftScreen.ExtendedMenuType<D> craftMenuType(@NotNull ScreenBase<D> screen, @NotNull MinecraftScreen.MenuCrafter<D> menuCrafter) {
        return new ExtendedMenuTypeImpl<>(this.nexo(), screen, menuCrafter);
    }

    @Override
    public @NotNull MinecraftFluid.ExtendedFluid craftFluid(@NotNull MinecraftFluid.Entry entry, boolean source) {
        return new ExtendedFluidImpl(entry, source);
    }

    @Override
    public <T extends Feature<T, U> & VaultFactory<U>, U extends Unit<T> & VaultProvider, M> void registerVaults(
            @NotNull MinecraftFeature.Type<T, M> type,
            @NotNull T feature,
            @NotNull Supplier<M> minecraft
    ) {
        Map<String, Function<U, Vault.Slotted<ItemUnit>>> itemFactories = feature.vaults(ItemUnit.class);
        Map<String, Function<U, Vault.Slotted<FluidUnit>>> fluidFactories = feature.vaults(FluidUnit.class);
        if (itemFactories.isEmpty() && fluidFactories.isEmpty()) {
            return;
        }
        if (type.minecraftType() == Block.class) {
            this.inventoryRegistrars.add(event -> {
                Block block = (Block) minecraft.get();
                if (!(block instanceof EntityBlock)) {
                    throw new IllegalArgumentException("Blocks with Vaults must implement EntityBlock");
                }
                if (!itemFactories.isEmpty()) {
                    event.registerBlock(Capabilities.ItemHandler.BLOCK, (level, pos, state, blockEntity, context) -> this.createVaultCapability(feature, () -> this.createVaultHandler(this.createVaults(this.nexo().blockToUnit(level, pos, state, blockEntity, context), itemFactories))), block);
                }
                if (!fluidFactories.isEmpty()) {
                    event.registerBlock(Capabilities.FluidHandler.BLOCK, (level, pos, state, blockEntity, context) -> this.createVaultCapability(feature, () -> this.createFluidVaultHandler(this.createVaults(this.nexo().blockToUnit(level, pos, state, blockEntity, context), fluidFactories))), block);
                }
            });
        } else if (type.minecraftType() == Item.class) {
            this.inventoryRegistrars.add(event -> {
                Item item = (Item) minecraft.get();
                if (!itemFactories.isEmpty()) {
                    event.registerItem(Capabilities.ItemHandler.ITEM, (stack, context) -> this.createVaultCapability(feature, () -> this.createVaultHandler(this.createVaults(this.nexo().stackToUnit(stack), itemFactories))), item);
                }
                if (!fluidFactories.isEmpty()) {
                    event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> this.createVaultCapability(feature, () -> this.createFluidItemHandler(stack, this.createVaults(this.nexo().stackToUnit(stack), fluidFactories))), item);
                }
            });
        } else if (type.minecraftType() == EntityType.class) {
            this.inventoryRegistrars.add(event -> {
                EntityType<?> entityType = Nexo.<EntityType<?>>type(EntityType.class).cast(minecraft.get());
                if (!itemFactories.isEmpty()) {
                    event.registerEntity(Capabilities.ItemHandler.ENTITY, entityType, (entity, context) -> this.createVaultCapability(feature, () -> this.createVaultHandler(this.createVaults(this.nexo().entityToUnit(entity), itemFactories))));
                }
                if (!fluidFactories.isEmpty()) {
                    event.registerEntity(Capabilities.FluidHandler.ENTITY, entityType, (entity, context) -> this.createVaultCapability(feature, () -> this.createFluidVaultHandler(this.createVaults(this.nexo().entityToUnit(entity), fluidFactories))));
                }
            });
        } else {
            throw new IllegalArgumentException("Unsupported vault feature type: " + type.minecraftType().getName());
        }
    }

    @Override
    protected <T> @NotNull Registry<T> createRegistry(@NotNull ResourceKey<Registry<T>> registryKey) {
        DeferredRegister<T> deferredRegistry = DeferredRegister.create(registryKey, Nexo.MOD_ID);
        Registry<T> registry = deferredRegistry.makeRegistry(builder -> {});
        NeoForgeNexoMinecraft nexo = (NeoForgeNexoMinecraft) this.nexo();
        deferredRegistry.register(nexo.modBus());
        deferredRegistries.computeIfAbsent(registry, key -> new HashMap<>()).put(Nexo.MOD_ID, deferredRegistry);
        return registry;
    }

    @Override
    protected <M> void addBuiltinRegistryListener(@NotNull MinecraftFeature.Type<?, M> type) {
        Consumer<Registry<M>> listener = registry -> {
            Consumer<Holder<M>> consumer = holder -> emitFeatureRegistered(type.index(this.nexo(), holder));
            registry.addCallback((AddCallback<M>) (r, raw, id, value) -> {
                // Look the holder up by key: the raw id only matches the appended byId index during
                // mod-order dispatch, not while NeoForge replays a snapshot (revertToVanilla).
                consumer.accept(r.getHolder(id).orElseThrow());
            });
            registry.holders().toList().forEach(consumer);
        };
        ResourceKey<Registry<M>> registryKey = Objects.requireNonNull(type.registry(), "Registered feature type has no registry");
        if (type.registryType() == MinecraftFeature.RegistryType.CUSTOM) {
            listener.accept(this.getOrCreateRegistry(registryKey));
        } else {
            RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY).registry(registryKey).ifPresent(listener);
        }
    }

    @Override
    protected void addAttributeRegistryListener() {
        Consumer<Holder<Attribute>> consumer = holder -> emitFeatureRegistered(MinecraftAttributeData.index(this.nexo(), holder));
        BuiltInRegistries.ATTRIBUTE.addCallback((AddCallback<Attribute>) (r, raw, id, value) -> consumer.accept(r.getHolder(id).orElseThrow()));
        BuiltInRegistries.ATTRIBUTE.holders().toList().forEach(consumer);
    }

    @Override
    protected RegistryAccess localAccess() {
        return null;
    }

    public <D> @NotNull AttachmentType<D> getDataAttachment(@NotNull DataBase<D> data) {
        Class<AttachmentType<D>> clazz = Nexo.type(AttachmentType.class);
        return clazz.cast(dataAttachmentMap.get(data).value());
    }

    public @NotNull List<@NotNull DataBase<?>> getAttachedData(@NotNull IAttachmentHolder target) {
        List<@NotNull DataBase<?>> data = new ArrayList<>();
        for (Map.Entry<DataBase<?>, Holder<AttachmentType<?>>> entry : dataAttachmentMap.entrySet()) {
            if (target.hasData(entry.getValue().value())) {
                data.add(entry.getKey());
            }
        }
        return data;
    }

    public @NotNull FluidType getFluidType(@NotNull MinecraftFluid.Entry entry) {
        ResourceLocation id = NexoMinecraft.rl(entry.location());
        FluidType type = NeoForgeRegistries.FLUID_TYPES.get(id);
        if (type == null) {
            throw new IllegalStateException("FluidType is not registered for fluid " + id);
        }
        return type;
    }

    private <M> void addDynamicRegistryListener(DynamicRegistryView view, MinecraftFeature.Type<?, M> type) {
        ResourceKey<Registry<M>> registryKey = Objects.requireNonNull(type.registry(), "Registered feature type has no registry");
        view.registerEntryAdded(registryKey, (r, raw, id, value) -> {
            Holder.Reference<M> holder = view.getOptional(registryKey).flatMap(registry -> registry.getHolder(raw)).orElseThrow();
            emitFeatureRegistered(type.index(this.nexo(), holder));
        });
    }

    private <R> Holder<R> registerDeferred(Registry<R> registry, ResourceLocation id, Supplier<R> feature) {
        if (this.registeringNexoFeatures || this.firedRegistries.contains(registry.key())) {
            // NeoForge unfreezes every registry before dispatching the first RegisterEvent. Nexo initializes
            // its mods from that event and registers directly so every feature is usable during its entrypoint,
            // matching Fabric. Registrations made after a registry's event use the same open window.
            return Registry.registerForHolder(registry, id, feature.get());
        }
        return getOrCreateDeferredRegister(registry, id.getNamespace()).register(id.getPath(), feature);
    }

    private @Nullable IItemHandler createVaultHandler(@NotNull List<Vault.Slotted<ItemUnit>> vaults) {
        return vaults.isEmpty() ? null : new NeoForgeVaultItemHandler(this.nexo(), vaults);
    }

    private @Nullable IFluidHandler createFluidVaultHandler(@NotNull List<Vault.Slotted<FluidUnit>> vaults) {
        return vaults.isEmpty() ? null : new NeoForgeVaultFluidHandler(this.nexo(), vaults);
    }

    private @NotNull IFluidHandlerItem createFluidItemHandler(@NotNull ItemStack stack, @NotNull List<Vault.Slotted<FluidUnit>> vaults) {
        return new NeoForgeVaultFluidHandler.Item(this.nexo(), stack, vaults);
    }

    private <T> @Nullable T createVaultCapability(@NotNull Object feature, @NotNull Supplier<T> creator) {
        Set<Object> active = this.activeVaultFeatures.get();
        if (!active.add(feature)) {
            return null;
        }
        try {
            return creator.get();
        } finally {
            active.remove(feature);
            if (active.isEmpty()) {
                this.activeVaultFeatures.remove();
            }
        }
    }

    private <R> DeferredRegister<R> getOrCreateDeferredRegister(Registry<R> registry, String namespace) {
        DeferredRegister<?> deferredRegister = deferredRegistries
                .computeIfAbsent(registry, r -> new HashMap<>())
                .computeIfAbsent(namespace, n -> {
                    DeferredRegister<R> r = DeferredRegister.create(registry, namespace);
                    r.register(((NeoForgeNexoMinecraft) this.nexo()).modBus());
                    return r;
                });
        Class<DeferredRegister<R>> clazz = Nexo.type(DeferredRegister.class);
        return clazz.cast(deferredRegister);
    }

    private static final class ExtendedMenuTypeImpl<D> extends MenuType<AbstractContainerMenu> implements MinecraftScreen.ExtendedMenuType<D> {

        private final MinecraftScreen.MenuCrafter<D> menuCrafter;

        private ExtendedMenuTypeImpl(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> screen, MinecraftScreen.MenuCrafter<D> menuCrafter) {
            super(createMenuFactory(nexo, screen, menuCrafter), FeatureFlags.VANILLA_SET);
            this.menuCrafter = menuCrafter;
        }

        @Override
        public @NotNull MenuType<?> type() {
            return this;
        }

        @Override
        public @NotNull MinecraftScreen.ExtendedMenu<D> craft(int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner) {
            return this.menuCrafter.craft(new MinecraftScreen.MenuParameters<>(this, id, inventory, data, owner));
        }

        private static <D> IContainerFactory<AbstractContainerMenu> createMenuFactory(
                @NotNull NexoMinecraft nexo,
                @NotNull ScreenBase<D> screen,
                @NotNull MinecraftScreen.MenuCrafter<D> menuCrafter
        ) {
            return (id, inventory, buf) -> {
                D data = NexoMinecraft.packetCodec(screen.data()).decode(buf);
                Unit<?> owner = MinecraftScreenUnit.decodeOwner(nexo, buf, inventory.player);
                return menuCrafter.craft(new MinecraftScreen.MenuParameters<>(MinecraftScreen.menuHolder(screen).value(), id, inventory, data, owner));
            };
        }

    }

    private final class ExtendedFluidImpl extends MinecraftFluid.ExtendedFluid {

        private ExtendedFluidImpl(@NotNull MinecraftFluid.Entry entry, boolean source) {
            super(entry, source);
        }

        @Override
        public @NotNull FluidType getFluidType() {
            return NeoForgeMinecraftRegistryHandler.this.getFluidType(this.entry());
        }

    }

}
