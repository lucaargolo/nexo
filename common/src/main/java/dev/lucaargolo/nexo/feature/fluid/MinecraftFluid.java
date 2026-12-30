package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftPropertyData;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.util.MinecraftLight;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MinecraftFluid extends FluidBase {

    protected final @NotNull NexoMinecraft nexo;

    private final @NotNull Holder<Fluid> holder;
    private final @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData;

    public MinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(MinecraftFeature.FLUID.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.FLUID, holder));
        this.nexo = nexo;
        this.holder = holder;
        Fluid fluid = holder.value();
        FluidState defaultState = fluid.defaultFluidState();
        List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData = new ArrayList<>();
        for (Property<?> property : fluid.getStateDefinition().getProperties()) {
            Location location = NexoMinecraft.id(holder).withPath(l -> l.path() + "/" + property.getName());
            Feature.Identity<DataBase<?>> data = nexo.registerFeature(Type.data(), location, id -> MinecraftPropertyData.of(id, property, defaultState::getValue));
            initialData.add(data);
        }
        this.initialData = List.copyOf(initialData);
    }

    public @NotNull Holder<Fluid> holder() {
        return this.holder;
    }

    @Override
    public @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData() {
        return this.initialData;
    }

    @Override
    public @NotNull Location sprite() {
        ResourceLocation spriteId = this.fluid().isSame(Fluids.LAVA)
                ? ResourceLocation.withDefaultNamespace("block/lava_still")
                : ResourceLocation.withDefaultNamespace("block/water_still");
        return NexoMinecraft.id(spriteId);
    }

    @Override
    public @NotNull Color color(@NotNull FluidUnit unit) {
        return this.fluid().isSame(Fluids.LAVA) ? Color.WHITE : Color.ofRgb(0x3F76E4);
    }

    @Override
    public boolean evaporates(@NotNull WorldUnit world) {
        if (world instanceof MinecraftWorldUnit mcWorld) {
            return ultraWarm(mcWorld.liveLevel()) && this.holder.is(FluidTags.WATER);
        }
        return false;
    }

    @Override
    public @NotNull Light light(@NotNull FluidUnit unit) {
        return MinecraftLight.fromEmission(this.fluid().defaultFluidState().createLegacyBlock().getLightEmission());
    }

    public @NotNull Fluid fluid() {
        return this.holder.value();
    }

    protected @Nullable SoundUnit wrapSound(@Nullable SoundEvent sound) {
        if (sound == null) {
            return null;
        }
        SoundBase wrapped = MinecraftFeature.SOUND.convert(this.nexo, sound);
        return this.nexo.unit(wrapped.identity());
    }

    public static FluidBase register(NexoMinecraft nexo, FluidBase fluid) {
        ResourceLocation id = NexoMinecraft.rl(fluid.location());
        ResourceLocation flowingId = ResourceLocation.fromNamespaceAndPath(id.getNamespace(), "flowing_" + id.getPath());
        Entry entry = entryFor(fluid);
        nexo.getRegistryHandler().registerFluidType(entry);
        Holder<Fluid> source = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.FLUID, id, entry::source);
        identity(fluid).bind(source);
        nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.FLUID, flowingId, entry::flowing);
        Holder<Block> block = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.BLOCK, id, () -> new RegisteredFluidBlock(nexo, fluid, entry.source()));
        entry.setBlock(block);
        return fluid;
    }

    public static FluidBase index(NexoMinecraft nexo, Holder<Fluid> holder) {
        return Utils.loadPlatformClass(nexo, MinecraftFluid.class, nexo, holder);
    }

    public static Fluid craft(NexoMinecraft nexo, FluidBase fluid) {
        return entryFor(fluid).source();
    }

    public static @Nullable Entry entry(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        FluidBase fluid = MinecraftFeature.FLUID.lookup(location);
        return fluid == null ? null : entry(fluid);
    }

    public static @Nullable Entry entry(@NotNull FluidBase fluid) {
        return identity(fluid).entry;
    }

    private static @NotNull Entry entryFor(@NotNull FluidBase fluid) {
        return identity(fluid).entry();
    }

    private static @NotNull Identity identity(@NotNull FluidBase fluid) {
        if (!(fluid.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Fluid " + fluid.location() + " does not have a valid fluid identity");
        }
        return identity;
    }

    private static boolean ultraWarm(@Nullable Level level) {
        return level != null && level.dimensionType().ultraWarm();
    }

    public static class ExtendedFluid extends FlowingFluid {

        private final @NotNull Entry entry;
        private final boolean source;

        public ExtendedFluid(@NotNull Entry entry, boolean source) {
            this.entry = entry;
            this.source = source;
        }

        public @NotNull Entry entry() {
            return this.entry;
        }

        @Override
        public @NotNull Fluid getSource() {
            return this.entry.source();
        }

        @Override
        public @NotNull Fluid getFlowing() {
            return this.entry.flowing();
        }

        @Override
        public @NotNull Item getBucket() {
            return Items.AIR;
        }

        @Override
        public int getTickDelay(@NotNull LevelReader level) {
            return 5;
        }

        @Override
        public boolean isSame(@NotNull Fluid fluid) {
            return fluid == this.entry.source() || fluid == this.entry.flowing();
        }

        @Override
        public boolean isSource(@NotNull FluidState state) {
            return this.source;
        }

        @Override
        public int getAmount(@NotNull FluidState state) {
            return this.source ? 8 : state.getValue(LEVEL);
        }

        @Override
        protected void createFluidStateDefinition(@NotNull StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            if (!this.source) {
                builder.add(LEVEL);
            }
        }

        @Override
        protected boolean canBeReplacedWith(
                @NotNull FluidState state,
                @NotNull BlockGetter level,
                @NotNull BlockPos pos,
                @NotNull Fluid fluid,
                @NotNull Direction direction
        ) {
            return direction == Direction.DOWN && !this.isSame(fluid);
        }

        @Override
        protected boolean canConvertToSource(@NotNull Level level) {
            return false;
        }

        @Override
        protected void beforeDestroyingBlock(@NotNull LevelAccessor level, @NotNull BlockPos pos, @NotNull BlockState state) {
            BlockEntity blockEntity = state.hasBlockEntity() ? level.getBlockEntity(pos) : null;
            Block.dropResources(state, level, pos, blockEntity);
        }

        @Override
        protected int getSlopeFindDistance(@NotNull LevelReader level) {
            return 4;
        }

        @Override
        protected int getDropOff(@NotNull LevelReader level) {
            return 1;
        }

        @Override
        protected @NotNull BlockState createLegacyBlock(@NotNull FluidState state) {
            Holder<Block> block = this.entry.block();
            if (block == null) {
                return Blocks.AIR.defaultBlockState();
            }
            return block.value().defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
        }

        @Override
        protected float getExplosionResistance() {
            return 100.0F;
        }

    }

    public static final class Entry {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull Location location;
        private @Nullable ExtendedFluid source;
        private @Nullable ExtendedFluid flowing;
        private @Nullable Holder<Block> block;

        Entry(@NotNull NexoMinecraft nexo, @NotNull Location location) {
            this.nexo = nexo;
            this.location = location;
        }

        public @NotNull Location location() {
            return this.location;
        }

        /**
         * Fluid objects are created lazily: NeoForge only allows constructing vanilla
         * Fluids while its registries are open (inside RegisterEvent), so both the
         * source and the flowing fluid are built on first access instead of eagerly.
         */
        public @NotNull ExtendedFluid source() {
            if (this.source == null) {
                this.source = createFluid(true);
            }
            return this.source;
        }

        public @NotNull ExtendedFluid flowing() {
            if (this.flowing == null) {
                this.flowing = createFluid(false);
            }
            return this.flowing;
        }

        @Nullable Holder<Block> block() {
            return this.block;
        }

        void setBlock(@NotNull Holder<Block> block) {
            if (this.block != null) {
                throw new IllegalStateException("Fluid block is already registered");
            }
            this.block = block;
        }

        private @NotNull ExtendedFluid createFluid(boolean source) {
            return this.nexo.getRegistryHandler().craftFluid(this, source);
        }

    }

    public static final class Identity extends MinecraftFeature.Identity<FluidBase, Fluid> {

        private @Nullable Entry entry;

        public Identity(@NotNull NexoMinecraft nexo, @NotNull Feature.Type<FluidBase, ?> type, @NotNull Location location) {
            super(nexo, type, location);
        }

        private @NotNull Entry entry() {
            if (this.entry == null) {
                this.entry = new Entry((NexoMinecraft) nexo(), location());
            }
            return this.entry;
        }

    }

    private static final class RegisteredFluidBlock extends LiquidBlock {

        private RegisteredFluidBlock(@NotNull NexoMinecraft nexo, @NotNull FluidBase fluidBase, @NotNull FlowingFluid fluid) {
            super(fluid, BlockBehaviour.Properties.of()
                    .replaceable()
                    .noCollission()
                    .strength(100.0F)
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
                    .lightLevel(state -> {
                        FluidUnit unit = nexo.unit(fluidBase.identity());
                        return unit != null ? MinecraftLight.toEmission(fluidBase.light(unit)) : 0;
                    })
                    .liquid());
        }

    }

}
