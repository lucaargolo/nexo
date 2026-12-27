package dev.lucaargolo.nexo;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.event.DynamicRegistryLayerCallback;
import dev.lucaargolo.nexo.event.WorldDimensionsBakeCallback;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.item.MinecraftItemCategory;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.unit.FabricAttachmentData;
import dev.lucaargolo.nexo.unit.FabricItemContextStorage;
import dev.lucaargolo.nexo.unit.FabricVaultFluidStorage;
import dev.lucaargolo.nexo.unit.FabricVaultItemStorage;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryEntryAddedCallback;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.lookup.v1.entity.EntityApiLookup;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.base.CombinedSlottedStorage;
import net.minecraft.core.Holder;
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
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

@SuppressWarnings("UnstableApiUsage")
public class FabricMinecraftRegistryHandler extends MinecraftRegistryHandler {

    public static final EntityApiLookup<Storage<ItemVariant>, Void> ENTITY_ITEM_STORAGE = EntityApiLookup.get(ResourceLocation.fromNamespaceAndPath(Nexo.MOD_ID, "entity_item_storage"), Storage.asClass(), Void.class);
    public static final EntityApiLookup<Storage<FluidVariant>, Void> ENTITY_FLUID_STORAGE = EntityApiLookup.get(ResourceLocation.fromNamespaceAndPath(Nexo.MOD_ID, "entity_fluid_storage"), Storage.asClass(), Void.class);

    private final Map<DataBase<?>, AttachmentType<?>> dataAttachmentMap = new LinkedHashMap<>();
    private final Map<AttachmentType<?>, DataBase<?>> attachmentDataMap = new IdentityHashMap<>();
    private final ThreadLocal<Set<Object>> activeVaultFeatures = ThreadLocal.withInitial(() -> Collections.newSetFromMap(new IdentityHashMap<>()));

    public FabricMinecraftRegistryHandler(FabricNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public void init() {
        super.init();
        Objects.requireNonNull(FabricAttachmentData.MODIFIER_ATTACHMENT);
        DynamicRegistrySetupCallback.EVENT.register(view -> {
            Feature.Type.values().forEach(featureType -> {
                MinecraftFeature.Type<?, ?> type = MinecraftFeature.of(featureType);
                if (type.registryType() == MinecraftFeature.RegistryType.DIRECT) {
                    return;
                }
                Class<MinecraftFeature.Type<?, Object>> featureTypeClass = Nexo.type(MinecraftFeature.Type.class);
                MinecraftFeature.Type<?, Object> typedType = featureTypeClass.cast(type);
                view.registerEntryAdded(typedType.registry(), (raw, id, value) -> {
                    Holder.Reference<Object> holder = view.getOptional(typedType.registry()).flatMap(registry -> registry.getHolder(raw)).orElseThrow();
                    emitFeatureRegistered(typedType.index(this.nexo(), holder));
                });
            });
        });
        DynamicRegistryLayerCallback.EVENT.register(this::registerLayer);
        WorldDimensionsBakeCallback.EVENT.register((registry, dimensions) -> {
            dimensions.forEach((key, stem) -> {
                Holder<LevelStem> holder = registry.getHolderOrThrow(key);
                MinecraftFeature.WORLD.index(this.nexo(), holder);
            });
        });
    }

    @Override
    public void registerBiomeDecoration(
            @NotNull DecorationBase decoration,
            @NotNull ResourceKey<PlacedFeature> feature,
            @NotNull GenerationStep.Decoration step
    ) {
        var tags = decoration.biomeTags().stream().map(tag -> TagKey.create(Registries.BIOME, NexoMinecraft.rl(tag.location()))).toList();
        BiomeModifications.addFeature(context -> (decoration.biomes().isEmpty() && tags.isEmpty())
                || decoration.biomes().contains(NexoMinecraft.id(context.getBiomeKey().location()))
                || tags.stream().anyMatch(context.getBiomeRegistryEntry()::is), step, feature);
    }

    @Override
    public void run(@NotNull Runnable registration) {
        registration.run();
    }

    @Override
    public <T> @NotNull Holder<T> registerBuiltinFeature(
            @NotNull Registry<T> registry,
            @NotNull ResourceLocation id,
            @NotNull Supplier<T> feature
    ) {
        return Registry.registerForHolder(registry, id, feature.get());
    }

    @Override
    public <D> void registerDataAttachment(@NotNull DataBase<D> data) {
        ResourceLocation id = NexoMinecraft.rl(data.location());
        AttachmentType<D> type = AttachmentRegistry.create(id, builder -> {
            builder.initializer(data::initial);
            if (data.persistent()) {
                Codec<D> codec = NexoMinecraft.codec(data);
                builder.persistent(codec);
                builder.copyOnDeath();
            }
            if (data.synced()) {
                StreamCodec<RegistryFriendlyByteBuf, D> codec = NexoMinecraft.packetCodec(data);
                builder.syncWith(codec, AttachmentSyncPredicate.all());
            }
        });
        dataAttachmentMap.put(data, type);
        attachmentDataMap.put(type, data);
    }

    @Override
    public void registerFluidType(@NotNull MinecraftFluid.Entry entry) {

    }

    @Override
    public @NotNull CreativeModeTab craftCreativeTab(@NotNull ItemCategoryBase category) {
        Component title = Component.translatable(category.languageKey());
        return FabricItemGroup.builder().title(title).displayItems((parameters, output) -> {
            MinecraftItemCategory.items(category).forEach(item -> {
                output.accept(MinecraftFeature.ITEM.convert(item));
            });
        }).build();
    }

    @Override
    public <D> MinecraftScreen.ExtendedMenuType<D> craftMenuType(
            @NotNull ScreenBase<D> screen,
            @NotNull MinecraftScreen.MenuCrafter<D> menuCrafter
    ) {
        return new ExtendedMenuTypeImpl<>(screen, menuCrafter);
    }

    @Override
    public @NotNull MinecraftFluid.ExtendedFluid craftFluid(@NotNull MinecraftFluid.Entry entry, boolean source) {
        return new MinecraftFluid.ExtendedFluid(entry, source);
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
        M value = minecraft.get();
        if (type.minecraftType() == Block.class) {
            if (!(value instanceof EntityBlock)) {
                throw new IllegalArgumentException("Blocks with Vaults must implement EntityBlock");
            }
            Block block = (Block) value;
            if (!itemFactories.isEmpty()) {
                ItemStorage.SIDED.registerForBlocks((world, pos, state, blockEntity, direction) -> this.createVaultCapability(feature, () -> this.createVaultStorage(this.createVaults(this.nexo().blockToUnit(world, pos, state, blockEntity, direction), itemFactories))), block);
            }
            if (!fluidFactories.isEmpty()) {
                FluidStorage.SIDED.registerForBlocks((world, pos, state, blockEntity, direction) -> this.createVaultCapability(feature, () -> this.createFluidVaultStorage(this.createVaults(this.nexo().blockToUnit(world, pos, state, blockEntity, direction), fluidFactories))), block);
            }
        } else if (type.minecraftType() == Item.class) {
            Item item = (Item) value;
            if (!itemFactories.isEmpty()) {
                ItemStorage.ITEM.registerForItems((stack, context) -> this.createVaultCapability(feature, () -> {
                    Storage<ItemVariant> storage = this.createVaultStorage(this.createVaults(this.nexo().stackToUnit(stack), itemFactories));
                    return storage != null ? new FabricItemContextStorage<>(storage, stack, context) : null;
                }), item);
            }
            if (!fluidFactories.isEmpty()) {
                FluidStorage.ITEM.registerForItems((stack, context) -> this.createVaultCapability(feature, () -> {
                    Storage<FluidVariant> storage = this.createFluidVaultStorage(this.createVaults(this.nexo().stackToUnit(stack), fluidFactories));
                    return storage != null ? new FabricItemContextStorage<>(storage, stack, context) : null;
                }), item);
            }
        } else if (type.minecraftType() == EntityType.class) {
            EntityType<?> entityType = (EntityType<?>) value;
            if (!itemFactories.isEmpty()) {
                ENTITY_ITEM_STORAGE.registerForTypes((entity, context) -> this.createVaultCapability(feature, () -> this.createVaultStorage(this.createVaults(this.nexo().entityToUnit(entity), itemFactories))), entityType);
            }
            if (!fluidFactories.isEmpty()) {
                ENTITY_FLUID_STORAGE.registerForTypes((entity, context) -> this.createVaultCapability(feature, () -> this.createFluidVaultStorage(this.createVaults(this.nexo().entityToUnit(entity), fluidFactories))), entityType);
            }
        } else {
            throw new IllegalArgumentException("Unsupported vault feature type: " + type.minecraftType().getName());
        }
    }

    @Override
    protected <T> @NotNull Registry<T> createRegistry(@NotNull ResourceKey<Registry<T>> registryKey) {
        return FabricRegistryBuilder.createSimple(registryKey).buildAndRegister();
    }

    @Override
    protected <M> void addBuiltinRegistryListener(@NotNull MinecraftFeature.Type<?, M> type) {
        RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY).registry(type.registry()).ifPresent(registry -> {
            RegistryEntryAddedCallback.allEntries(registry, holder -> {
                emitFeatureRegistered(type.index(this.nexo(), holder));
            });
        });
    }

    @Override
    protected void addAttributeRegistryListener() {
        RegistryEntryAddedCallback.allEntries(BuiltInRegistries.ATTRIBUTE, holder -> {
            emitFeatureRegistered(MinecraftAttributeData.index(this.nexo(), holder));
        });
    }

    @Override
    protected RegistryAccess localAccess() {
        return null;
    }

    public <D> @NotNull AttachmentType<D> getDataAttachment(@NotNull DataBase<D> data) {
        Class<AttachmentType<D>> clazz = Nexo.type(AttachmentType.class);
        AttachmentType<?> attachment = Objects.requireNonNull(dataAttachmentMap.get(data), "No Fabric attachment registered for data '" + data.location() + "'");
        return clazz.cast(attachment);
    }

    public @Nullable DataBase<?> getAttachmentData(@NotNull AttachmentType<?> type) {
        return attachmentDataMap.get(type);
    }

    private @Nullable Storage<ItemVariant> createVaultStorage(@NotNull List<Vault.Slotted<ItemUnit>> vaults) {
        List<SlottedStorage<ItemVariant>> storages = new ArrayList<>(vaults.size());
        for (Vault.Slotted<ItemUnit> vault : vaults) {
            storages.add(new FabricVaultItemStorage(this.nexo(), vault));
        }
        return switch (storages.size()) {
            case 0 -> null;
            case 1 -> storages.getFirst();
            default -> new CombinedSlottedStorage<>(storages);
        };
    }

    private @Nullable Storage<FluidVariant> createFluidVaultStorage(@NotNull List<Vault.Slotted<FluidUnit>> vaults) {
        List<SlottedStorage<FluidVariant>> storages = new ArrayList<>(vaults.size());
        for (Vault.Slotted<FluidUnit> vault : vaults) {
            storages.add(new FabricVaultFluidStorage(this.nexo(), vault));
        }
        return switch (storages.size()) {
            case 0 -> null;
            case 1 -> storages.getFirst();
            default -> new CombinedSlottedStorage<>(storages);
        };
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

    private final class ExtendedMenuTypeImpl<D> extends ExtendedScreenHandlerType<AbstractContainerMenu, Pair<D, byte[]>> implements MinecraftScreen.ExtendedMenuType<D> {

        private final MinecraftScreen.MenuCrafter<D> menuCrafter;

        private ExtendedMenuTypeImpl(@NotNull ScreenBase<D> screen, MinecraftScreen.MenuCrafter<D> menuCrafter) {
            super((id, inventory, pair) -> {
                Level level = inventory.player.level();
                RegistryFriendlyByteBuf ownerBuffer = new RegistryFriendlyByteBuf(Unpooled.wrappedBuffer(pair.getSecond()), level.registryAccess());
                Unit<?> owner;
                try {
                    owner = MinecraftScreenUnit.decodeOwner(nexo(), ownerBuffer, inventory.player);
                } finally {
                    ownerBuffer.release();
                }
                return menuCrafter.craft(new MinecraftScreen.MenuParameters<>(MinecraftScreen.menuHolder(screen).value(), id, inventory, pair.getFirst(), owner));
            }, new StreamCodec<>() {
                @Override
                public void encode(RegistryFriendlyByteBuf buf, Pair<D, byte[]> pair) {
                    NexoMinecraft.packetCodec(screen.data()).encode(buf, pair.getFirst());
                    buf.writeByteArray(pair.getSecond());
                }

                @Override
                public @NotNull Pair<D, byte[]> decode(RegistryFriendlyByteBuf buf) {
                    D data = NexoMinecraft.packetCodec(screen.data()).decode(buf);
                    return Pair.of(data, buf.readByteArray());
                }
            });
            this.menuCrafter = menuCrafter;
        }

        @Override
        public @NotNull MenuType<?> type() {
            return this;
        }

        @Override
        public @NotNull MinecraftScreen.ExtendedMenu<D> craft(
                int id,
                @NotNull Inventory inventory,
                @NotNull D data,
                @Nullable Unit<?> owner
        ) {
            return this.menuCrafter.craft(new MinecraftScreen.MenuParameters<>(this, id, inventory, data, owner));
        }

    }

}
