package dev.lucaargolo.nexo.feature.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.feature.data.MinecraftPropertyData;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MinecraftBlock extends BlockBase {

    @NotNull
    private final NexoMinecraft nexo;

    private final @NotNull List<@NotNull DataBase<?>> initialData;

    private MinecraftBlock(@NotNull NexoMinecraft nexo, @NotNull Holder<Block> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.BLOCK, holder));
        MinecraftFeature.BLOCK.identifyMinecraft(nexo, this, holder);
        this.nexo = nexo;
        Block block = holder.value();
        BlockState defaultState = block.defaultBlockState();
        List<@NotNull DataBase<?>> initialData = new ArrayList<>();
        for (Property<?> property : block.getStateDefinition().getProperties()) {
            Location location = NexoMinecraft.id(holder).withPath(l -> l.path() + "/" + property.getName());
            MinecraftPropertyData<?> data = MinecraftPropertyData.of(property, defaultState::getValue);
            nexo.registerFeature(data, location);
            initialData.add(data);
        }
        this.initialData = List.copyOf(initialData);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return this.initialData;
    }

    @Override
    public @NotNull Interaction onInteract(@NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location, @NotNull ItemUnit item) {
        MinecraftBlockUnit minecraftBlock = (MinecraftBlockUnit) block;
        MinecraftWorldUnit world = minecraftBlock.world();
        Vector3i pos = minecraftBlock.position();
        if (world == null || pos == null) {
            return Interaction.PASS;
        }
        BlockState state = minecraftBlock.get();
        Level level = world.get();
        Player player = (Player) ((MinecraftEntityUnit<?>) entity).get();
        ItemStack stack = ((MinecraftItemUnit) item).get();
        Vec3 hitPos = new Vec3(location.x(), location.y(), location.z());
        Direction direction = toDirection(Interaction.face(pos, location));
        BlockHitResult hitResult = new BlockHitResult(hitPos, direction, new BlockPos(pos.x(), pos.y(), pos.z()), false);
        ItemInteractionResult itemResult = state.useItemOn(stack, level, player, InteractionHand.MAIN_HAND, hitResult);
        if (itemResult.consumesAction()) {
            return Interaction.SUCCESS;
        }
        if (itemResult == ItemInteractionResult.FAIL) {
            return Interaction.FAIL;
        }
        if (itemResult == ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION) {
            InteractionResult result = state.useWithoutItem(level, player, hitResult);
            return switch (result) {
                case SUCCESS, SUCCESS_NO_ITEM_USED, CONSUME, CONSUME_PARTIAL -> Interaction.SUCCESS;
                case PASS -> Interaction.PASS;
                case FAIL -> Interaction.FAIL;
            };
        }
        return Interaction.PASS;
    }

    private static @NotNull Direction toDirection(@NotNull Orientation orientation) {
        return switch (orientation) {
            case UP -> Direction.UP;
            case DOWN -> Direction.DOWN;
            case NORTH -> Direction.NORTH;
            case SOUTH -> Direction.SOUTH;
            case EAST -> Direction.EAST;
            case WEST -> Direction.WEST;
        };
    }

    @Override
    public @Nullable ItemBase item() {
        Item item = identity(this).value().asItem();
        return item != Items.AIR ? MinecraftFeature.ITEM.convert(nexo, item) : null;
    }

    @Override
    public @Nullable LootBase loot() {
        ResourceKey<LootTable> key = identity(this).value().getLootTable();
        if (key.equals(BuiltInLootTables.EMPTY)) {
            return null;
        }
        return MinecraftLoot.wrap(this.nexo, key, null);
    }

    @Override
    public @Nullable Renderer<Graphics3D, BlockUnit> renderer() {
        // Minecraft-backed features are created from vanilla holders and carry no user-supplied renderer.
        return null;
    }

    @Override
    public @Nullable SoundBase breakSound(@NotNull BlockUnit block) {
        return MinecraftFeature.SOUND.convert(this.nexo, ((MinecraftBlockUnit) block).get().getSoundType().getBreakSound());
    }

    @Override
    public @Nullable SoundBase placeSound(@NotNull BlockUnit block) {
        return MinecraftFeature.SOUND.convert(this.nexo, ((MinecraftBlockUnit) block).get().getSoundType().getPlaceSound());
    }

    @Override
    public @Nullable SoundBase hitSound(@NotNull BlockUnit block) {
        return MinecraftFeature.SOUND.convert(this.nexo, ((MinecraftBlockUnit) block).get().getSoundType().getHitSound());
    }

    @Override
    public @Nullable SoundBase stepSound(@NotNull BlockUnit block) {
        return MinecraftFeature.SOUND.convert(this.nexo, ((MinecraftBlockUnit) block).get().getSoundType().getStepSound());
    }

    @Override
    public @Nullable SoundBase fallSound(@NotNull BlockUnit block) {
        return MinecraftFeature.SOUND.convert(this.nexo, ((MinecraftBlockUnit) block).get().getSoundType().getFallSound());
    }

    @Override
    public float soundVolume(@NotNull BlockUnit block) {
        return ((MinecraftBlockUnit) block).get().getSoundType().getVolume();
    }

    @Override
    public float soundPitch(@NotNull BlockUnit block) {
        return ((MinecraftBlockUnit) block).get().getSoundType().getPitch();
    }

    public static BlockBase register(NexoMinecraft nexo, BlockBase block) {
        ResourceLocation id = NexoMinecraft.rl(block.location());
        Holder<Block> blockHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.BLOCK, id, MinecraftFeature.BLOCK.craft(nexo, block));
        identity(block).bind(blockHolder);
        nexo.getRegistryHandler().registerVaults(MinecraftFeature.BLOCK, block, blockHolder::value);
        if (MinecraftBlock.isDynamicBlock(block)) {
            Identity identity = identity(block);
            Holder<BlockEntityType<?>> holder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, () -> BlockEntityType.Builder.of(identity.entitySupplier(), blockHolder.value()).build(null));
            identity.bindEntity(holder);
        }
        return block;
    }

    public static BlockBase index(NexoMinecraft nexo, Holder<Block> holder) {
        return new MinecraftBlock(nexo, holder);
    }

    public static <M extends Block> Block craft(NexoMinecraft nexo, @NotNull Utils.Extender<M> extender, @Nullable Function<BlockBehaviour.Properties, M> factory, BlockBase block) {
        List<MinecraftDataProperty<?>> dataProperties = new ArrayList<>();
        for (DataBase<?> data : block.initialData()) {
            if (data instanceof DataBase.Constrained<?> constrained) {
                dataProperties.add(new MinecraftDataProperty<>(constrained));
            }
        }
        extender.initialize(feature -> {
            BlockState state = feature.getStateDefinition().any();
            for (MinecraftDataProperty<?> property : dataProperties) {
                state = property.setDefault(state);
            }
            feature.registerDefaultState(state);
            return null;
        });
        extender.override("createBlockStateDefinition", void.class, Nexo.<StateDefinition.Builder<Block, BlockState>>type(StateDefinition.Builder.class), (feature, superCall, builder) -> {
            superCall.apply(feature, builder);
            for (MinecraftDataProperty<?> property : dataProperties) {
                builder.add(property);
            }
            return null;
        });
        extender.override("useItemOn", ItemInteractionResult.class, ItemStack.class, BlockState.class, Level.class, BlockPos.class, Player.class, InteractionHand.class, BlockHitResult.class, (feature, superCall, stack, state, level, pos, player, hand, hitResult) -> {
            BlockUnit unit = nexo.blockToUnit(level, pos, state);
            Vec3 hit = hitResult.getLocation();
            Interaction interaction = block.onInteract(
                    unit,
                    nexo.entityToUnit(player),
                    new Vector3d(hit.x, hit.y, hit.z),
                    nexo.stackToUnit(stack)
            );
            return switch (interaction) {
                case PASS -> superCall.apply(feature, stack, state, level, pos, player, hand, hitResult);
                case FAIL -> ItemInteractionResult.FAIL;
                case SUCCESS -> ItemInteractionResult.sidedSuccess(level.isClientSide);
            };
        });
        extender.override("setPlacedBy", void.class, Level.class, BlockPos.class, BlockState.class, LivingEntity.class, ItemStack.class, (feature, superCall, level, pos, state, placer, stack) -> {
            superCall.apply(feature, level, pos, state, placer, stack);
            BlockUnit unit = nexo.blockToUnit(level, pos, state);
            EntityUnit entity = placer != null ? nexo.entityToUnit(placer) : null;
            ItemUnit item = nexo.stackToUnit(stack);
            unit = copySharedData(item, unit);
            block.onPlace(unit, entity, item);
            return null;
        });
        extender.override("onRemove", void.class, BlockState.class, Level.class, BlockPos.class, BlockState.class, boolean.class, (feature, superCall, state, level, pos, newState, isMoving) -> {
            if (state.getBlock() != newState.getBlock() && !level.isClientSide) {
                block.onBreak(nexo.blockToUnit(level, pos, state, level.getBlockEntity(pos)));
            }
            superCall.apply(feature, state, level, pos, newState, isMoving);
            return null;
        });
        extender.override("getDrops", Nexo.<List<ItemStack>>type(List.class), BlockState.class, LootParams.Builder.class, (feature, superCall, state, builder) -> {
            LootBase loot = block.loot();
            if (loot == null) {
                return superCall.apply(feature, state, builder);
            }
            return MinecraftLoot.generateBlockDrops(nexo, loot, state, builder);
        });
        extender.override("getSoundType", SoundType.class, BlockState.class, (feature, superCall, state) -> {
            SoundType base = superCall.apply(feature, state);
            BlockUnit unit = nexo.stateToUnit(state);
            SoundBase breakSound = block.breakSound(unit);
            SoundBase stepSound = block.stepSound(unit);
            SoundBase placeSound = block.placeSound(unit);
            SoundBase hitSound = block.hitSound(unit);
            SoundBase fallSound = block.fallSound(unit);
            float volume = block.soundVolume(unit);
            float pitch = block.soundPitch(unit);
            if (breakSound == null && stepSound == null && placeSound == null && hitSound == null && fallSound == null
                    && volume == 1.0F && pitch == 1.0F) {
                return base;
            }
            return new SoundType(
                    volume,
                    pitch,
                    breakSound != null ? MinecraftSound.event(breakSound) : base.getBreakSound(),
                    stepSound != null ? MinecraftSound.event(stepSound) : base.getStepSound(),
                    placeSound != null ? MinecraftSound.event(placeSound) : base.getPlaceSound(),
                    hitSound != null ? MinecraftSound.event(hitSound) : base.getHitSound(),
                    fallSound != null ? MinecraftSound.event(fallSound) : base.getFallSound()
            );
        });
        if (MinecraftBlock.isDynamicBlock(block)) {
            extender.implement(EntityBlock.class, feature -> new EntityBlock() {
                @Nullable
                private BlockEntityType<?> blockEntityType;

                {
                    identity(block).bindEntitySupplier(this::newBlockEntity);
                }

                @Override
                public @NotNull BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
                    return new Entity(pos, state);
                }

                @Override
                public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
                    Ticker<BlockUnit> ticker = block.ticker();
                    if (ticker == null || type != blockEntityType()) {
                        return null;
                    }
                    return (tickerLevel, pos, tickerState, entity) -> ticker.tick(nexo.blockToUnit(level, pos, state, entity));
                }

                private @NotNull BlockEntityType<?> blockEntityType() {
                    if (this.blockEntityType == null) {
                        this.blockEntityType = MinecraftBlock.blockEntityType(block);
                    }
                    return this.blockEntityType;
                }

                class Entity extends BlockEntity {
                    public Entity(BlockPos pPos, BlockState pBlockState) {
                        super(blockEntityType(), pPos, pBlockState);
                    }
                }
            });
        }
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of();
        if (factory != null) {
            return factory.apply(properties);
        }
        return extender.instantiate(properties);
    }

    private static @NotNull BlockUnit copySharedData(@NotNull ItemUnit item, @NotNull BlockUnit block) {
        List<@NotNull DataBase<?>> blockData = block.feature().initialData();
        if (blockData.isEmpty()) {
            return block;
        }
        List<@NotNull DataBase<?>> itemData = item.feature().initialData();
        if (itemData.isEmpty()) {
            return block;
        }
        BlockUnit current = block;
        for (DataBase<?> data : blockData) {
            if (itemData.contains(data)) {
                current = copyData(item, current, data);
            }
        }
        return current;
    }

    private static <D> @NotNull BlockUnit copyData(@NotNull ItemUnit item, @NotNull BlockUnit block, @NotNull DataBase<D> data) {
        D value = item.getBaseData(data);
        if (value != null) {
            return block.setData(data, value);
        }
        return block;
    }

    private static boolean isDynamicBlock(@NotNull BlockBase block) {
        Renderer<Graphics3D, BlockUnit> renderer = block.renderer();
        return block.ticker() != null
                || (renderer != null && !(renderer instanceof StaticRenderer<?, ?>))
                || block.initialData().stream().anyMatch(data -> !(data instanceof DataBase.Constrained<?>))
                || !block.vaults(ItemUnit.class).isEmpty()
                || !block.vaults(FluidUnit.class).isEmpty();
    }

    public static @NotNull BlockEntityType<?> blockEntityType(@NotNull BlockBase block) {
        return identity(block).entityHolder().value();
    }

    private static @NotNull Identity identity(@NotNull BlockBase block) {
        if (!(block.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Block " + block.location() + " does not have a valid block identity");
        }
        return identity;
    }

    public static final class Identity extends MinecraftFeature.Identity<Block> {

        private @Nullable BlockEntityType.BlockEntitySupplier<?> entitySupplier;
        private @Nullable Holder<BlockEntityType<?>> entityHolder;

        public Identity(@NotNull NexoMinecraft nexo, @NotNull Location location) {
            super(nexo, location);
        }

        private Identity(@NotNull NexoMinecraft nexo, @NotNull Holder<Block> holder) {
            super(nexo, holder);
        }

        private void bindEntitySupplier(@NotNull BlockEntityType.BlockEntitySupplier<?> entitySupplier) {
            this.entitySupplier = entitySupplier;
        }

        private @NotNull BlockEntityType.BlockEntitySupplier<?> entitySupplier() {
            if (this.entitySupplier == null) {
                throw new IllegalStateException("Block " + location() + " has no block-entity supplier");
            }
            return this.entitySupplier;
        }

        private void bindEntity(@NotNull Holder<BlockEntityType<?>> entityHolder) {
            this.entityHolder = entityHolder;
        }

        private @NotNull Holder<BlockEntityType<?>> entityHolder() {
            if (this.entityHolder == null) {
                throw new IllegalStateException("Block " + location() + " has no block-entity holder");
            }
            return this.entityHolder;
        }

    }

}
