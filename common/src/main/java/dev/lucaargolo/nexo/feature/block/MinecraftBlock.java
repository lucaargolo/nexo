package dev.lucaargolo.nexo.feature.block;

import dev.lucaargolo.nexo.api.feature.Feature;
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
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.math.Shape;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.feature.data.MinecraftPropertyData;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.mixed.ExtendedLightMixed;
import dev.lucaargolo.nexo.mixed.ExtractableBlockMixed;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.util.MinecraftLight;
import dev.lucaargolo.nexo.util.MinecraftShape;
import dev.lucaargolo.nexo.util.MinecraftSignal;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EmptyBlockGetter;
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
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class MinecraftBlock extends BlockBase {

    private static final @NotNull IntegerProperty LIGHT_EMISSION = IntegerProperty.create("nexo_light", 0, 15);

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData;

    private MinecraftBlock(@NotNull NexoMinecraft nexo, @NotNull Holder<Block> holder) {
        super(MinecraftFeature.BLOCK.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.BLOCK, holder));
        this.nexo = nexo;
        Block block = holder.value();
        BlockState defaultState = block.defaultBlockState();
        List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData = new ArrayList<>();
        for (Property<?> property : block.getStateDefinition().getProperties()) {
            Location location = NexoMinecraft.id(holder).withPath(l -> l.path() + "/" + property.getName());
            Feature.Identity<DataBase<?>> data = nexo.features().register(Type.data(), location, id -> MinecraftPropertyData.of(id, property, defaultState::getValue));
            initialData.add(data);
        }
        this.initialData = List.copyOf(initialData);
    }

    @Override
    public @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData() {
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
    public @NotNull Shape shape(@NotNull Key<Key.BlockShape> type, @NotNull BlockUnit block, @Nullable EntityUnit entity) {
        MinecraftBlockUnit minecraftBlock = (MinecraftBlockUnit) block;
        BlockState state = minecraftBlock.get();
        MinecraftWorldUnit world = minecraftBlock.world();
        Vector3i pos = minecraftBlock.position();
        BlockGetter getter = world != null ? world.get() : EmptyBlockGetter.INSTANCE;
        BlockPos blockPos = pos != null ? new BlockPos(pos.x(), pos.y(), pos.z()) : BlockPos.ZERO;
        CollisionContext context = entity != null ? CollisionContext.of(((MinecraftEntityUnit<?>) entity).get()) : CollisionContext.empty();
        var shapes = this.nexo.minecraft().v1211().keys().blockShape();
        if (type.equals(shapes.outline())) {
            return MinecraftShape.fromVoxelShape(state.getShape(getter, blockPos, context));
        }
        if (type.equals(shapes.collision())) {
            return MinecraftShape.fromVoxelShape(state.getCollisionShape(getter, blockPos, context));
        }
        if (type.equals(shapes.occlusion())) {
            return MinecraftShape.fromVoxelShape(state.getOcclusionShape(getter, blockPos));
        }
        if (type.equals(shapes.support())) {
            return MinecraftShape.fromVoxelShape(state.getBlockSupportShape(getter, blockPos));
        }
        if (type.equals(shapes.visual())) {
            return MinecraftShape.fromVoxelShape(state.getVisualShape(getter, blockPos, context));
        }
        if (type.equals(shapes.interaction())) {
            return MinecraftShape.fromVoxelShape(state.getInteractionShape(getter, blockPos));
        }
        return Shape.EMPTY;
    }

    @Override
    public @Nullable SoundUnit sound(@NotNull Key<Key.BlockSound> type, @NotNull BlockUnit block) {
        BlockState state = block.feature() == this ? ((MinecraftBlockUnit) block).get() : identity(this).value().defaultBlockState();
        SoundType soundType = state.getSoundType();
        var blockSounds = this.nexo.minecraft().v1211().keys().blockSound();
        SoundEvent event;
        if (type.equals(blockSounds.breakSound())) {
            event = soundType.getBreakSound();
        } else if (type.equals(blockSounds.step())) {
            event = soundType.getStepSound();
        } else if (type.equals(blockSounds.place())) {
            event = soundType.getPlaceSound();
        } else if (type.equals(blockSounds.hit())) {
            event = soundType.getHitSound();
        } else if (type.equals(blockSounds.fall())) {
            event = soundType.getFallSound();
        } else {
            return null;
        }
        SoundBase sound = MinecraftFeature.SOUND.convert(this.nexo, event);
        return this.nexo.units().create(sound.identity(), soundType.getVolume(), soundType.getPitch());
    }

    @Override
    public @Nullable Color color(@NotNull Key<Key.BlockColor> type, @NotNull BlockUnit block) {
        if (type.equals(this.nexo.minecraft().v1211().keys().blockColor().map())) {
            BlockState state = block.feature() == this ? ((MinecraftBlockUnit) block).get() : identity(this).value().defaultBlockState();
            MapColor mapColor = state.getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
            return mapColor == MapColor.NONE ? null : Color.ofRgb(mapColor.col);
        }
        return null;
    }

    @Override
    public @NotNull Light light(@NotNull BlockUnit block) {
        return MinecraftLight.fromEmission(((MinecraftBlockUnit) block).get().getLightEmission());
    }

    @Override
    public float signal(@NotNull Key<Key.Signal> type, @NotNull BlockUnit block, @Nullable Orientation side) {
        MinecraftBlockUnit minecraftBlock = (MinecraftBlockUnit) block;
        BlockState state = minecraftBlock.get();
        MinecraftWorldUnit world = minecraftBlock.world();
        Vector3i pos = minecraftBlock.position();
        BlockGetter getter = world != null ? world.get() : EmptyBlockGetter.INSTANCE;
        BlockPos blockPos = pos != null ? new BlockPos(pos.x(), pos.y(), pos.z()) : BlockPos.ZERO;
        var signals = this.nexo.minecraft().v1211().keys().signal();
        if (type.equals(signals.analog())) {
            if (world != null && pos != null) {
                return MinecraftSignal.fromRedstone(analogOutput(state, world.liveLevel(), blockPos));
            }
            return 0.0F;
        }
        if (type.equals(signals.redstoneWeak())) {
            if (side != null) {
                return MinecraftSignal.fromRedstone(state.getSignal(getter, blockPos, MinecraftSignal.toDirection(side).getOpposite()));
            }
            int max = 0;
            for (Direction dir : Direction.values()) {
                max = Math.max(max, state.getSignal(getter, blockPos, dir));
            }
            return MinecraftSignal.fromRedstone(max);
        }
        if (type.equals(signals.redstoneStrong())) {
            if (side != null) {
                return MinecraftSignal.fromRedstone(state.getDirectSignal(getter, blockPos, MinecraftSignal.toDirection(side).getOpposite()));
            }
            int max = 0;
            for (Direction dir : Direction.values()) {
                max = Math.max(max, state.getDirectSignal(getter, blockPos, dir));
            }
            return MinecraftSignal.fromRedstone(max);
        }
        return 0.0F;
    }

    @Override
    public float hardness() {
        float destroyTime = identity(this).value().defaultDestroyTime();
        return destroyTime < 0.0F ? Float.POSITIVE_INFINITY : destroyTime * 10.0F;
    }

    @Override
    public float resistance() {
        float resistance = identity(this).value().getExplosionResistance();
        return resistance >= 3_600_000.0F ? Float.POSITIVE_INFINITY : resistance * 0.01F;
    }

    @Override
    public float friction() {
        return 1.0F - identity(this).value().getFriction();
    }

    @Override
    public float traversability() {
        return identity(this).value().getSpeedFactor();
    }

    @Override
    public float stickiness() {
        return 1.0F - identity(this).value().getJumpFactor();
    }

    @Override
    public boolean replaceable() {
        return identity(this).value().defaultBlockState().canBeReplaced();
    }

    @Override
    public boolean flammable() {
        return identity(this).value().defaultBlockState().ignitedByLava();
    }

    @Override
    public @Nullable Key<Key.BlockMobility> mobility() {
        PushReaction reaction = identity(this).value().defaultBlockState().getPistonPushReaction();
        var mobilities = this.nexo.minecraft().v1211().keys().blockMobility();
        return switch (reaction) {
            case NORMAL -> mobilities.normal();
            case DESTROY -> mobilities.destroy();
            case BLOCK -> mobilities.block();
            case IGNORE -> mobilities.ignore();
            case PUSH_ONLY -> mobilities.pushOnly();
        };
    }

    @Override
    public float extractability(@NotNull BlockUnit block, @Nullable EntityUnit entity, @Nullable ItemUnit item) {
        BlockState state = block.feature() == this ? ((MinecraftBlockUnit) block).get() : identity(this).value().defaultBlockState();
        ItemStack stack = item != null ? ((MinecraftItemUnit) item).get() : ItemStack.EMPTY;
        return evaluateVanillaExtractability(this.nexo, state, stack);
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

    public static <M extends Block> Block craft(
            NexoMinecraft nexo,
            @NotNull Utils.Extender<M> extender,
            @Nullable Function<BlockBehaviour.Properties, M> factory,
            BlockBase block
    ) {
        boolean lightOverride;
        try {
            lightOverride = block.getClass().getMethod("light", BlockUnit.class).getDeclaringClass() != BlockBase.class;
        } catch (NoSuchMethodException e) {
            lightOverride = false;
        }
        boolean overridesLight = lightOverride;
        boolean signalOverride;
        try {
            signalOverride = block.getClass().getMethod("signal", Key.class, BlockUnit.class, Orientation.class).getDeclaringClass() != BlockBase.class;
        } catch (NoSuchMethodException e) {
            signalOverride = false;
        }
        boolean overridesSignal = signalOverride;
        boolean neighborOverride;
        try {
            neighborOverride = block.getClass().getMethod("onNeighborChange", BlockUnit.class, Vector3i.class).getDeclaringClass() != BlockBase.class;
        } catch (NoSuchMethodException e) {
            neighborOverride = false;
        }
        boolean overridesNeighbor = neighborOverride;
        boolean dynamicBlock = MinecraftBlock.isDynamicBlock(block);
        boolean dynamicLight = overridesLight && dynamicBlock;
        boolean dynamicSignal = overridesSignal && dynamicBlock;
        List<MinecraftDataProperty<?>> dataProperties = new ArrayList<>();
        for (Feature.Identity<? extends DataBase<?>> dataIdentity : block.initialData()) {
            DataBase<?> data = dataIdentity.orElse(null);
            if (data instanceof DataBase.Constrained<?> constrained) {
                dataProperties.add(new MinecraftDataProperty<>(constrained));
            }
        }
        extender.initialize(feature -> {
            BlockState state = feature.getStateDefinition().any();
            for (MinecraftDataProperty<?> property : dataProperties) {
                state = property.setDefault(state);
            }
            if (dynamicLight) {
                state = state.setValue(LIGHT_EMISSION, 0);
            }
            feature.registerDefaultState(state);
            return null;
        });
        extender.override("createBlockStateDefinition", void.class, Nexo.<StateDefinition.Builder<Block, BlockState>>type(StateDefinition.Builder.class), (@NotNull var feature, @NotNull var superCall, @NotNull var builder) -> {
            superCall.apply(feature, builder);
            for (MinecraftDataProperty<?> property : dataProperties) {
                builder.add(property);
            }
            if (dynamicLight) {
                builder.add(LIGHT_EMISSION);
            }
            return null;
        });
        extender.override("useItemOn", ItemInteractionResult.class, ItemStack.class, BlockState.class, Level.class, BlockPos.class, Player.class, InteractionHand.class, BlockHitResult.class, (@NotNull var feature, @NotNull var superCall, @NotNull var stack, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var player, @NotNull var hand, @NotNull var hitResult) -> {
            BlockUnit unit = nexo.blockToUnit(level, pos, state);
            Vec3 hit = hitResult.getLocation();
            Interaction interaction = block.onInteract(unit, nexo.entityToUnit(player), new Vector3d(hit.x, hit.y, hit.z), nexo.stackToUnit(stack));
            return switch (interaction) {
                case PASS -> superCall.apply(feature, stack, state, level, pos, player, hand, hitResult);
                case FAIL -> ItemInteractionResult.FAIL;
                case SUCCESS -> ItemInteractionResult.sidedSuccess(level.isClientSide);
            };
        });
        extender.override("setPlacedBy", void.class, Level.class, BlockPos.class, BlockState.class, LivingEntity.class, ItemStack.class, (@NotNull var feature, @NotNull var superCall, @NotNull var level, @NotNull var pos, @NotNull var state, @Nullable var placer, @NotNull var stack) -> {
            superCall.apply(feature, level, pos, state, placer, stack);
            BlockUnit unit = nexo.blockToUnit(level, pos, state);
            EntityUnit entity = placer != null ? nexo.entityToUnit(placer) : null;
            ItemUnit item = nexo.stackToUnit(stack);
            unit = copySharedData(item, unit);
            block.onPlace(unit, entity, item);
            return null;
        });
        extender.override("onRemove", void.class, BlockState.class, Level.class, BlockPos.class, BlockState.class, boolean.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var newState, @NotNull var isMoving) -> {
            if (state.getBlock() != newState.getBlock() && !level.isClientSide) {
                if (overridesLight && level instanceof ServerLevel serverLevel) {
                    ((ExtendedLightMixed) serverLevel).nexo$lightTracker().removeSource(serverLevel, pos);
                }
                if (overridesSignal) {
                    level.updateNeighbourForOutputSignal(pos, feature);
                    level.updateNeighborsAt(pos, feature);
                    for (Direction dir : Direction.values()) {
                        level.updateNeighborsAt(pos.relative(dir), feature);
                    }
                }
                block.onBreak(nexo.blockToUnit(level, pos, state, level.getBlockEntity(pos)));
            }
            superCall.apply(feature, state, level, pos, newState, isMoving);
            return null;
        });
        if (overridesLight && !dynamicBlock) {
            extender.override("onPlace", void.class, BlockState.class, Level.class, BlockPos.class, BlockState.class, boolean.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var oldState, @NotNull var movedByPiston) -> {
                superCall.apply(feature, state, level, pos, oldState, movedByPiston);
                if (level instanceof ServerLevel serverLevel) {
                    Light current = block.light(nexo.blockToUnit(serverLevel, pos, state));
                    ((ExtendedLightMixed) serverLevel).nexo$lightTracker().updateSource(serverLevel, pos, feature, nexo.getBuiltinHandler().lightBlock(), current);
                }
                return null;
            });
        }
        extender.override("getDrops", Nexo.<List<ItemStack>>type(List.class), BlockState.class, LootParams.Builder.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var builder) -> {
            LootBase loot = block.loot();
            if (loot == null) {
                return superCall.apply(feature, state, builder);
            }
            return MinecraftLoot.generateBlockDrops(nexo, loot, state, builder);
        });
        boolean overridesSound = hasTemplateOverride(block, "sound", Key.class, BlockUnit.class);
        if (overridesSound) {
            extender.override("getSoundType", SoundType.class, BlockState.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state) -> {
                SoundType base = Objects.requireNonNull(superCall.apply(feature, state));
                BlockUnit unit = nexo.stateToUnit(state);
                var blockSounds = nexo.minecraft().v1211().keys().blockSound();
                SoundUnit breakSound = block.sound(Objects.requireNonNull(blockSounds.breakSound()), unit);
                SoundUnit stepSound = block.sound(Objects.requireNonNull(blockSounds.step()), unit);
                SoundUnit placeSound = block.sound(Objects.requireNonNull(blockSounds.place()), unit);
                SoundUnit hitSound = block.sound(Objects.requireNonNull(blockSounds.hit()), unit);
                SoundUnit fallSound = block.sound(Objects.requireNonNull(blockSounds.fall()), unit);
                SoundUnit primary = breakSound != null ? breakSound
                        : placeSound != null ? placeSound
                        : stepSound != null ? stepSound
                        : hitSound != null ? hitSound
                        : fallSound;
                if (primary == null) {
                    return base;
                }
                return new SoundType(
                        primary.volume(),
                        primary.pitch(),
                        breakSound != null ? MinecraftSound.event(breakSound.feature()) : base.getBreakSound(),
                        stepSound != null ? MinecraftSound.event(stepSound.feature()) : base.getStepSound(),
                        placeSound != null ? MinecraftSound.event(placeSound.feature()) : base.getPlaceSound(),
                        hitSound != null ? MinecraftSound.event(hitSound.feature()) : base.getHitSound(),
                        fallSound != null ? MinecraftSound.event(fallSound.feature()) : base.getFallSound()
                );
            });
        }
        boolean overridesShape;
        try {
            overridesShape = block.getClass().getMethod("shape", Key.class, BlockUnit.class, EntityUnit.class).getDeclaringClass() != BlockBase.class;
        } catch (NoSuchMethodException e) {
            overridesShape = false;
        }
        if (overridesShape) {
            var blockShapes = nexo.minecraft().v1211().keys().blockShape();
            Key<Key.BlockShape> outline = Objects.requireNonNull(blockShapes.outline());
            Key<Key.BlockShape> collision = Objects.requireNonNull(blockShapes.collision());
            Key<Key.BlockShape> occlusion = Objects.requireNonNull(blockShapes.occlusion());
            Key<Key.BlockShape> support = Objects.requireNonNull(blockShapes.support());
            Key<Key.BlockShape> visual = Objects.requireNonNull(blockShapes.visual());
            Key<Key.BlockShape> interaction = Objects.requireNonNull(blockShapes.interaction());
            extender.override("getShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, CollisionContext.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var context) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                EntityUnit entity = extractEntity(nexo, context);
                return MinecraftShape.toVoxelShape(block.shape(outline, unit, entity));
            });
            extender.override("getCollisionShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, CollisionContext.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var context) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                EntityUnit entity = extractEntity(nexo, context);
                return MinecraftShape.toVoxelShape(block.shape(collision, unit, entity));
            });
            extender.override("getOcclusionShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                return MinecraftShape.toVoxelShape(block.shape(occlusion, unit, null));
            });
            extender.override("getBlockSupportShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                return MinecraftShape.toVoxelShape(block.shape(support, unit, null));
            });
            extender.override("getVisualShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, CollisionContext.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var context) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                EntityUnit entity = extractEntity(nexo, context);
                return MinecraftShape.toVoxelShape(block.shape(visual, unit, entity));
            });
            extender.override("getInteractionShape", VoxelShape.class, BlockState.class, BlockGetter.class, BlockPos.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos) -> {
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                return MinecraftShape.toVoxelShape(block.shape(interaction, unit, null));
            });
            extender.override("useShapeForLightOcclusion", boolean.class, BlockState.class, (feature, superCall, state) -> true);
            extender.override("hasDynamicShape", boolean.class, (feature, superCall) -> true);
        }
        if (overridesSignal) {
            var signals = nexo.minecraft().v1211().keys().signal();
            Key<Key.Signal> redstoneWeak = Objects.requireNonNull(signals.redstoneWeak());
            Key<Key.Signal> redstoneStrong = Objects.requireNonNull(signals.redstoneStrong());
            Key<Key.Signal> analog = Objects.requireNonNull(signals.analog());
            extender.override("isSignalSource", boolean.class, BlockState.class, (feature, superCall, state) -> true);
            extender.override("getSignal", int.class, BlockState.class, BlockGetter.class, BlockPos.class, Direction.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var dir) -> {
                BlockUnit unit = blockUnitForSignal(nexo, level, pos, state, dynamicBlock);
                if (unit == null) {
                    return 0;
                }
                return MinecraftSignal.toRedstone(block.signal(redstoneWeak, unit, MinecraftSignal.fromDirection(dir.getOpposite())));
            });
            extender.override("getDirectSignal", int.class, BlockState.class, BlockGetter.class, BlockPos.class, Direction.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var dir) -> {
                BlockUnit unit = blockUnitForSignal(nexo, level, pos, state, dynamicBlock);
                if (unit == null) {
                    return 0;
                }
                return MinecraftSignal.toRedstone(block.signal(redstoneStrong, unit, MinecraftSignal.fromDirection(dir.getOpposite())));
            });
            extender.override("hasAnalogOutputSignal", boolean.class, BlockState.class, (feature, superCall, state) -> true);
            extender.override("getAnalogOutputSignal", int.class, BlockState.class, Level.class, BlockPos.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos) -> {
                BlockUnit unit = blockUnitForSignal(nexo, level, pos, state, dynamicBlock);
                if (unit == null) {
                    return 0;
                }
                return MinecraftSignal.toRedstone(block.signal(analog, unit, null));
            });
        }
        if (overridesNeighbor) {
            extender.override("neighborChanged", void.class, BlockState.class, Level.class, BlockPos.class, Block.class, BlockPos.class, boolean.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var level, @NotNull var pos, @NotNull var neighborBlock, @NotNull var neighborPos, @NotNull var movedByPiston) -> {
                superCall.apply(feature, state, level, pos, neighborBlock, neighborPos, movedByPiston);
                BlockUnit unit = nexo.blockToUnit(level, pos, state);
                block.onNeighborChange(unit, new Vector3i(neighborPos.getX(), neighborPos.getY(), neighborPos.getZ()));
                return null;
            });
        }
        if (dynamicBlock) {
            extender.implement(EntityBlock.class, feature -> new EntityBlock() {
                private @Nullable BlockEntityType<?> blockEntityType;

                {
                    identity(block).bindEntitySupplier(this::newBlockEntity);
                }

                @Override
                public @NotNull BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
                    return new Entity(pos, state);
                }

                @Override
                public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(
                        @NotNull Level level,
                        @NotNull BlockState state,
                        @NotNull BlockEntityType<T> type
                ) {
                    Ticker<BlockUnit> ticker = block.ticker();
                    boolean checkLight = dynamicLight && !level.isClientSide;
                    boolean checkSignal = dynamicSignal && !level.isClientSide;
                    if ((ticker == null && !checkLight && !checkSignal) || type != blockEntityType()) {
                        return null;
                    }
                    return (tickerLevel, pos, tickerState, entity) -> {
                        BlockUnit unit = nexo.blockToUnit(tickerLevel, pos, tickerState, entity);
                        if (ticker != null) {
                            ticker.tick(unit);
                        }
                        if (checkLight && entity instanceof Entity lightEntity && tickerLevel instanceof ServerLevel serverLevel) {
                            Light current = block.light(unit);
                            if (!current.equals(lightEntity.lastLight)) {
                                lightEntity.lastLight = current;
                                int emission = MinecraftLight.toBlockEmission(current);
                                if (emission != tickerState.getValue(LIGHT_EMISSION)) {
                                    tickerLevel.setBlock(pos, tickerState.setValue(LIGHT_EMISSION, emission), Block.UPDATE_ALL);
                                }
                                ((ExtendedLightMixed) serverLevel).nexo$lightTracker().updateSource(
                                        serverLevel,
                                        pos,
                                        tickerState.getBlock(),
                                        nexo.getBuiltinHandler().lightBlock(),
                                        current
                                );
                            }
                        }
                        if (checkSignal && entity instanceof Entity signalEntity && tickerLevel instanceof ServerLevel serverLevel) {
                            var signals = nexo.minecraft().v1211().keys().signal();
                            Key<Key.Signal> analogKey = Objects.requireNonNull(signals.analog());
                            Key<Key.Signal> weakKey = Objects.requireNonNull(signals.redstoneWeak());
                            Key<Key.Signal> strongKey = Objects.requireNonNull(signals.redstoneStrong());
                            int analog = MinecraftSignal.toRedstone(block.signal(analogKey, unit, null));
                            if (analog != signalEntity.lastAnalog) {
                                signalEntity.lastAnalog = analog;
                                serverLevel.updateNeighbourForOutputSignal(pos, tickerState.getBlock());
                            }
                            boolean neighborChanged = false;
                            Orientation[] orientations = Orientation.values();
                            for (int i = 0; i < orientations.length; i++) {
                                Orientation side = orientations[i];
                                int weak = MinecraftSignal.toRedstone(block.signal(weakKey, unit, side));
                                int strong = MinecraftSignal.toRedstone(block.signal(strongKey, unit, side));
                                if (weak != signalEntity.lastWeak[i]) {
                                    signalEntity.lastWeak[i] = weak;
                                    neighborChanged = true;
                                }
                                if (strong != signalEntity.lastStrong[i]) {
                                    signalEntity.lastStrong[i] = strong;
                                    neighborChanged = true;
                                    serverLevel.updateNeighborsAt(pos.relative(MinecraftSignal.toDirection(side)), tickerState.getBlock());
                                }
                            }
                            if (neighborChanged) {
                                serverLevel.updateNeighborsAt(pos, tickerState.getBlock());
                            }
                        }
                    };
                }

                private @NotNull BlockEntityType<?> blockEntityType() {
                    if (this.blockEntityType == null) {
                        this.blockEntityType = MinecraftBlock.blockEntityType(block);
                    }
                    return this.blockEntityType;
                }

                class Entity extends BlockEntity {

                    private @Nullable Light lastLight;
                    private int lastAnalog;
                    private final int[] lastWeak = new int[6];
                    private final int[] lastStrong = new int[6];

                    Entity(BlockPos pPos, BlockState pBlockState) {
                        super(blockEntityType(), pPos, pBlockState);
                    }

                    @Override
                    protected void collectImplicitComponents(@NotNull DataComponentMap.Builder components) {
                        super.collectImplicitComponents(components);
                        if (this.level != null && !block.initialData().isEmpty()) {
                            BlockUnit unit = nexo.blockToUnit(this.level, this.worldPosition, this.getBlockState(), this);
                            for (Feature.Identity<? extends DataBase<?>> data : block.initialData()) {
                                collectComponentWildcard(unit, components, data);
                            }
                        }
                    }

                }
            });
        }
        boolean overridesExtractability = hasExtractability(block);
        if (overridesExtractability) {
            extender.implement(ExtractableBlockMixed.class, feature -> (state, player) -> {
                BlockUnit unit = nexo.stateToUnit(block, state);
                if (player == null) {
                    return block.extractability(unit, null, null) > 0.0F;
                }
                EntityUnit entity = nexo.entityToUnit(player);
                ItemStack held = player.getMainHandItem();
                ItemUnit item = held.isEmpty() ? null : nexo.stackToUnit(held);
                return block.extractability(unit, entity, item) > 0.0F;
            });
            extender.override("getDestroyProgress", float.class, BlockState.class, Player.class, BlockGetter.class, BlockPos.class, (@NotNull var feature, @NotNull var superCall, @NotNull var state, @NotNull var player, @NotNull var level, @NotNull var pos) -> {
                float destroyTime = state.getDestroySpeed(level, pos);
                if (destroyTime == -1.0F) {
                    return 0.0F;
                }
                BlockUnit unit = blockUnitForShape(nexo, level, pos, state);
                EntityUnit entity = nexo.entityToUnit(player);
                ItemStack held = player.getMainHandItem();
                ItemUnit item = held.isEmpty() ? null : nexo.stackToUnit(held);
                float extractability = block.extractability(unit, entity, item);
                if (extractability <= 0.0F) {
                    float speed = applyPlayerDestroyModifiers(player, 1.0F);
                    return speed / destroyTime / 100.0F;
                }
                float speed = applyPlayerDestroyModifiers(player, extractability);
                return speed / destroyTime / 30.0F;
            });
        }
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of();
        float hardness = block.hardness();
        float destroyTime = Float.isInfinite(hardness) || hardness < 0.0F ? -1.0F : hardness / 10.0F;
        float resistance = block.resistance();
        float explosionResistance = Float.isInfinite(resistance) ? 3_600_000.0F : Math.max(0.0F, resistance * 100.0F);
        properties.strength(destroyTime, explosionResistance);
        properties.friction(Math.clamp(1.0F - block.friction(), 0.0F, 1.0F));
        properties.speedFactor(Math.max(0.0F, block.traversability()));
        properties.jumpFactor(Math.max(0.0F, 1.0F - block.stickiness()));
        if (block.replaceable()) {
            properties.replaceable();
        }
        if (block.flammable()) {
            properties.ignitedByLava();
        }
        Key<Key.BlockMobility> mobility = block.mobility();
        if (mobility != null) {
            properties.pushReaction(toPushReaction(nexo, mobility));
        }
        if (hasTemplateOverride(block, "color", Key.class, BlockUnit.class)) {
            Key<Key.BlockColor> mapColorKey = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockColor().map());
            properties.mapColor(state -> {
                Color color = block.color(mapColorKey, nexo.stateToUnit(block, state));
                return color != null ? nearestMapColor(color) : MapColor.NONE;
            });
        }
        if (overridesShape) {
            properties.noOcclusion();
        }
        if (dynamicLight) {
            properties.lightLevel(state -> state.getValue(LIGHT_EMISSION));
        } else if (overridesLight) {
            properties.lightLevel(state -> MinecraftLight.toBlockEmission(block.light(nexo.stateToUnit(block, state))));
        }
        if (factory != null) {
            return factory.apply(properties);
        }
        return extender.instantiate(properties);
    }

    public static @NotNull BlockEntityType<?> blockEntityType(@NotNull BlockBase block) {
        return identity(block).entityHolder().value();
    }

    public static boolean hasExtractability(@NotNull BlockBase block) {
        return hasTemplateOverride(block, "extractability", BlockUnit.class, EntityUnit.class, ItemUnit.class);
    }

    public static float evaluateVanillaExtractability(@NotNull NexoMinecraft nexo, @NotNull BlockState state, @NotNull ItemStack stack) {
        if (nexo.getTagHandler().isBuildingBlockTags()) {
            return evaluateExtractabilityDuringTagBuild(nexo, state, stack);
        }
        boolean canHarvest = !state.requiresCorrectToolForDrops() || stack.isCorrectToolForDrops(state);
        return canHarvest ? stack.getDestroySpeed(state) : 0.0F;
    }

    private static float evaluateExtractabilityDuringTagBuild(@NotNull NexoMinecraft nexo, @NotNull BlockState state, @NotNull ItemStack stack) {
        Tool tool = stack.get(DataComponents.TOOL);
        if (tool == null) {
            return state.requiresCorrectToolForDrops() ? 0.0F : 1.0F;
        }
        Holder<Block> holder = state.getBlockHolder();
        boolean canHarvest = !state.requiresCorrectToolForDrops();
        if (!canHarvest) {
            for (Tool.Rule rule : tool.rules()) {
                if (rule.correctForDrops().isPresent() && matchesDuringTagBuild(nexo, rule.blocks(), holder)) {
                    canHarvest = rule.correctForDrops().get();
                    break;
                }
            }
        }
        if (!canHarvest) {
            return 0.0F;
        }
        for (Tool.Rule rule : tool.rules()) {
            if (rule.speed().isPresent() && matchesDuringTagBuild(nexo, rule.blocks(), holder)) {
                return rule.speed().get();
            }
        }
        return tool.defaultMiningSpeed();
    }

    private static boolean matchesDuringTagBuild(@NotNull NexoMinecraft nexo, @NotNull HolderSet<Block> blocks, @NotNull Holder<Block> holder) {
        if (blocks instanceof HolderSet.Named<Block> named) {
            return nexo.getTagHandler().isInBuildingBlockTag(named.key().location(), holder);
        }
        return blocks.contains(holder);
    }

    private static float applyPlayerDestroyModifiers(@NotNull Player player, float baseSpeed) {
        float speed = baseSpeed;
        if (speed > 1.0F) {
            speed += (float) player.getAttributeValue(Attributes.MINING_EFFICIENCY);
        }
        if (MobEffectUtil.hasDigSpeed(player)) {
            speed *= 1.0F + (float) (MobEffectUtil.getDigSpeedAmplification(player) + 1) * 0.2F;
        }
        MobEffectInstance fatigue = player.getEffect(MobEffects.DIG_SLOWDOWN);
        if (fatigue != null) {
            float penalty = switch (fatigue.getAmplifier()) {
                case 0 -> 0.3F;
                case 1 -> 0.09F;
                case 2 -> 0.0027F;
                default -> 8.1E-4F;
            };
            speed *= penalty;
        }
        speed *= (float) player.getAttributeValue(Attributes.BLOCK_BREAK_SPEED);
        if (player.isEyeInFluid(FluidTags.WATER)) {
            speed *= (float) player.getAttributeValue(Attributes.SUBMERGED_MINING_SPEED);
        }
        if (!player.onGround()) {
            speed /= 5.0F;
        }
        return speed;
    }

    private static @NotNull PushReaction toPushReaction(@NotNull NexoMinecraft nexo, @NotNull Key<Key.BlockMobility> mobility) {
        var mobilities = nexo.minecraft().v1211().keys().blockMobility();
        if (mobility.equals(mobilities.destroy())) {
            return PushReaction.DESTROY;
        }
        if (mobility.equals(mobilities.block())) {
            return PushReaction.BLOCK;
        }
        if (mobility.equals(mobilities.ignore())) {
            return PushReaction.IGNORE;
        }
        if (mobility.equals(mobilities.pushOnly())) {
            return PushReaction.PUSH_ONLY;
        }
        return PushReaction.NORMAL;
    }

    private static @NotNull MapColor nearestMapColor(@NotNull Color color) {
        int r = color.red();
        int g = color.green();
        int b = color.blue();
        MapColor best = MapColor.NONE;
        int bestDist = Integer.MAX_VALUE;
        for (int i = 1; i < 64; i++) {
            MapColor candidate = MapColor.byId(i);
            if (candidate == MapColor.NONE) {
                continue;
            }
            int col = candidate.col;
            int dr = r - ((col >> 16) & 0xFF);
            int dg = g - ((col >> 8) & 0xFF);
            int db = b - (col & 0xFF);
            int dist = dr * dr + dg * dg + db * db;
            if (dist < bestDist) {
                bestDist = dist;
                best = candidate;
            }
        }
        return best;
    }

    private static boolean hasTemplateOverride(@NotNull BlockBase block, @NotNull String methodName, @NotNull Class<?>... paramTypes) {
        for (BlockBase current = block; current != null; current = current.template()) {
            try {
                if (current.getClass().getMethod(methodName, paramTypes).getDeclaringClass() != BlockBase.class) {
                    return true;
                }
            } catch (NoSuchMethodException ignored) {}
        }
        return false;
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

    private static int analogOutput(@NotNull BlockState state, @Nullable Level level, @NotNull BlockPos pos) {
        if (level == null) {
            return 0;
        }
        return state.getAnalogOutputSignal(level, pos);
    }

    private static @NotNull BlockUnit copySharedData(@NotNull ItemUnit item, @NotNull BlockUnit block) {
        List<Feature.@NotNull Identity<? extends DataBase<?>>> blockData = block.feature().initialData();
        if (blockData.isEmpty()) {
            return block;
        }
        List<Feature.@NotNull Identity<? extends DataBase<?>>> itemData = item.feature().initialData();
        if (itemData.isEmpty()) {
            return block;
        }
        BlockUnit current = block;
        for (Feature.Identity<? extends DataBase<?>> data : blockData) {
            if (itemData.contains(data)) {
                current = copyDataWildcard(item, current, data);
            }
        }
        return current;
    }

    private static <D> @NotNull BlockUnit copyData(@NotNull ItemUnit item, @NotNull BlockUnit block, @NotNull Feature.Identity<? extends DataBase<D>> data) {
        D value = item.getBaseData(data);
        if (value != null) {
            return block.setData(data, value);
        }
        return block;
    }

    private static @NotNull BlockUnit copyDataWildcard(@NotNull ItemUnit item, @NotNull BlockUnit block, @NotNull Feature.Identity<? extends DataBase<?>> data) {
        return copyData(item, block, Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(data));
    }

    private static <D> void collectComponent(
            @NotNull BlockUnit unit,
            @NotNull DataComponentMap.Builder components,
            @NotNull Feature.Identity<? extends DataBase<D>> data
    ) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return;
        }
        D value = unit.getBaseData(data);
        if (value != null) {
            DataComponentType<D> type = Nexo.<DataComponentType<D>>type(DataComponentType.class).cast(MinecraftFeature.DATA.convert(resolved));
            components.set(type, value);
        }
    }

    private static void collectComponentWildcard(
            @NotNull BlockUnit unit,
            @NotNull DataComponentMap.Builder components,
            @NotNull Feature.Identity<? extends DataBase<?>> data
    ) {
        collectComponent(unit, components, Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(data));
    }

    private static @NotNull BlockUnit blockUnitForShape(@NotNull NexoMinecraft nexo, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull BlockState state) {
        if (level instanceof Level actualLevel) {
            return nexo.blockToUnit(actualLevel, pos, state);
        }
        return nexo.stateToUnit(state);
    }

    private static @Nullable BlockUnit blockUnitForSignal(
            @NotNull NexoMinecraft nexo,
            @NotNull BlockGetter level,
            @NotNull BlockPos pos,
            @NotNull BlockState state,
            boolean dynamicBlock
    ) {
        if (level instanceof Level actualLevel) {
            if (dynamicBlock) {
                BlockEntity blockEntity = actualLevel.getBlockEntity(pos);
                return blockEntity != null ? nexo.blockToUnit(actualLevel, pos, state, blockEntity) : null;
            }
            return nexo.blockToUnit(actualLevel, pos, state);
        }
        return dynamicBlock ? null : nexo.stateToUnit(state);
    }

    private static @Nullable EntityUnit extractEntity(@NotNull NexoMinecraft nexo, @NotNull CollisionContext context) {
        if (context instanceof EntityCollisionContext entityContext && entityContext.getEntity() != null) {
            return nexo.entityToUnit(entityContext.getEntity());
        }
        return null;
    }

    private static boolean isDynamicBlock(@NotNull BlockBase block) {
        Renderer<Graphics3D, BlockUnit> renderer = block.renderer();
        return block.ticker() != null
                || (renderer != null && !(renderer instanceof StaticRenderer<?, ?>))
                || block.initialData().stream().anyMatch(data -> !(data.orElse(null) instanceof DataBase.Constrained<?>))
                || !block.vaults(ItemUnit.class).isEmpty()
                || !block.vaults(FluidUnit.class).isEmpty();
    }

    private static @NotNull Identity identity(@NotNull BlockBase block) {
        if (!(block.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Block " + block.location() + " does not have a valid block identity");
        }
        return identity;
    }

    public static final class Identity extends MinecraftFeature.Identity<BlockBase, Block> {

        private @Nullable BlockEntityType.BlockEntitySupplier<?> entitySupplier;
        private @Nullable Holder<BlockEntityType<?>> entityHolder;

        public Identity(@NotNull NexoMinecraft nexo, @NotNull Feature.Type<BlockBase, ?> type, @NotNull Location location) {
            super(nexo, type, location);
        }

        private @NotNull BlockEntityType.BlockEntitySupplier<?> entitySupplier() {
            if (this.entitySupplier == null) {
                throw new IllegalStateException("Block " + location() + " has no block-entity supplier");
            }
            return this.entitySupplier;
        }

        private @NotNull Holder<BlockEntityType<?>> entityHolder() {
            if (this.entityHolder == null) {
                throw new IllegalStateException("Block " + location() + " has no block-entity holder");
            }
            return this.entityHolder;
        }

        private void bindEntitySupplier(@NotNull BlockEntityType.BlockEntitySupplier<?> entitySupplier) {
            this.entitySupplier = entitySupplier;
        }

        private void bindEntity(@NotNull Holder<BlockEntityType<?>> entityHolder) {
            this.entityHolder = entityHolder;
        }

    }

}
