package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import dev.lucaargolo.nexo.unit.loot.MinecraftLootUnit;
import dev.lucaargolo.nexo.unit.recipe.MinecraftRecipeUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public abstract class MinecraftWorldUnit extends WorldUnit implements MinecraftUnit<Level> {

    @NotNull
    protected final NexoMinecraft nexo;
    @NotNull
    protected final Level level;

    public MinecraftWorldUnit(@NotNull NexoMinecraft nexo, @NotNull WorldBase feature, @Nullable Role role, @NotNull Level level) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.level = level;
    }

    @Override
    public @NotNull Level get() {
        return this.level;
    }

    @Override
    public @NotNull Side side() {
        return this.level.isClientSide ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @Nullable BlockUnit getBlock(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> getBlockOnThread(mcPos)).join();
        }
        return getBlockOnThread(mcPos);
    }

    private @Nullable BlockUnit getBlockOnThread(@NotNull BlockPos mcPos) {
        BlockState state = level.getBlockState(mcPos);
        if (state.isAir()) {
            return null;
        }
        return this.nexo.blockToUnit(level, mcPos, state);
    }

    @Override
    public boolean setBlock(@NotNull Vector3i pos, @NotNull BlockUnit block) {
        if (!(block instanceof MinecraftBlockUnit minecraftBlock)) {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftBlockUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        return level.setBlockAndUpdate(mcPos, minecraftBlock.get());
    }

    @Override
    public @Nullable FluidUnit getFluid(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        FluidState state = level.getFluidState(mcPos);
        if (state.isEmpty()) {
            return null;
        }
        return this.nexo.fluidToUnit(level, mcPos, state);
    }

    @Override
    public boolean setFluid(@NotNull Vector3i pos, @NotNull FluidUnit fluid) {
        if (!(fluid instanceof MinecraftFluidUnit minecraftFluid)) {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftFluidUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        FluidState fluidState = minecraftFluid.getState();
        return setFluid(level, mcPos, fluidState);
    }

    @Override
    public @NotNull Collection<@NotNull RecipeBase> recipes() {
        Map<Location, RecipeBase> all = new LinkedHashMap<>();
        for (RecipeHolder<?> holder : this.level.getRecipeManager().getRecipes()) {
            RecipeBase recipe = MinecraftRecipe.wrap(this.nexo, holder);
            all.put(recipe.location(), recipe);
        }
        for (RecipeBase recipe : MinecraftFeature.RECIPE.values()) {
            all.putIfAbsent(recipe.location(), recipe);
        }
        return List.copyOf(all.values());
    }

    @Override
    public @NotNull Collection<@NotNull RecipeBase> recipes(@NotNull Feature.Tag tag) {
        Objects.requireNonNull(tag, "tag");
        List<RecipeBase> filtered = new ArrayList<>();
        for (RecipeBase recipe : this.recipes()) {
            if (recipe.is(tag)) {
                filtered.add(recipe);
            }
        }
        return List.copyOf(filtered);
    }

    @Override
    public @NotNull Collection<@NotNull RecipeBase> recipes(@NotNull Class<? extends Role> role) {
        Objects.requireNonNull(role, "role");
        List<RecipeBase> filtered = new ArrayList<>();
        for (RecipeBase recipe : this.recipes()) {
            if (recipe.has(role)) {
                filtered.add(recipe);
            }
        }
        return List.copyOf(filtered);
    }

    @Override
    public @NotNull Optional<@NotNull RecipeUnit> findRecipe(@NotNull Feature.Tag tag, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(vaults, "vaults");
        if (this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> findRecipe(tag, vaults)).join();
        }
        for (RecipeBase recipe : this.recipes(tag)) {
            RecipeUnit unit = new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), this, vaults);
            if (unit.matches()) {
                return Optional.of(unit);
            }
        }
        return Optional.empty();
    }

    @Override
    public @NotNull List<@NotNull RecipeUnit> findRecipes(@NotNull Feature.Tag tag, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(vaults, "vaults");
        if (this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> findRecipes(tag, vaults)).join();
        }
        List<RecipeUnit> matches = new ArrayList<>();
        for (RecipeBase recipe : this.recipes(tag)) {
            RecipeUnit unit = new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), this, vaults);
            if (unit.matches()) {
                matches.add(unit);
            }
        }
        return List.copyOf(matches);
    }

    @Override
    public @NotNull Optional<@NotNull RecipeUnit> findRecipe(@NotNull Class<? extends Role> role, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(role, "role");
        Objects.requireNonNull(vaults, "vaults");
        if (this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> findRecipe(role, vaults)).join();
        }
        for (RecipeBase recipe : this.recipes(role)) {
            RecipeUnit unit = new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), this, vaults);
            if (unit.matches()) {
                return Optional.of(unit);
            }
        }
        return Optional.empty();
    }

    @Override
    public @NotNull List<@NotNull RecipeUnit> findRecipes(@NotNull Class<? extends Role> role, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(role, "role");
        Objects.requireNonNull(vaults, "vaults");
        if (this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> findRecipes(role, vaults)).join();
        }
        List<RecipeUnit> matches = new ArrayList<>();
        for (RecipeBase recipe : this.recipes(role)) {
            RecipeUnit unit = new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), this, vaults);
            if (unit.matches()) {
                matches.add(unit);
            }
        }
        return List.copyOf(matches);
    }

    @Override
    public @NotNull Collection<@NotNull LootBase> loots() {
        Map<Location, LootBase> all = new LinkedHashMap<>();
        if (this.level instanceof ServerLevel serverLevel) {
            Registry<LootTable> registry = serverLevel.getServer().reloadableRegistries().get().registryOrThrow(Registries.LOOT_TABLE);
            for (Map.Entry<ResourceKey<LootTable>, LootTable> entry : registry.entrySet()) {
                LootBase loot = MinecraftLoot.wrap(this.nexo, entry.getKey(), entry.getValue());
                all.put(loot.location(), loot);
            }
        }
        for (LootBase loot : MinecraftFeature.LOOT.values()) {
            all.putIfAbsent(loot.location(), loot);
        }
        return List.copyOf(all.values());
    }

    @Override
    public @NotNull Collection<@NotNull LootBase> loots(@NotNull Feature.Tag tag) {
        Objects.requireNonNull(tag, "tag");
        List<LootBase> filtered = new ArrayList<>();
        for (LootBase loot : this.loots()) {
            if (loot.is(tag)) {
                filtered.add(loot);
            }
        }
        return List.copyOf(filtered);
    }

    @Override
    public @NotNull Collection<@NotNull LootBase> loots(@NotNull Class<? extends Role> role) {
        Objects.requireNonNull(role, "role");
        List<LootBase> filtered = new ArrayList<>();
        for (LootBase loot : this.loots()) {
            if (loot.has(role)) {
                filtered.add(loot);
            }
        }
        return List.copyOf(filtered);
    }

    @Override
    public @NotNull Optional<@NotNull LootBase> loot(@NotNull Location location) {
        Objects.requireNonNull(location, "location");
        LootBase registered = MinecraftFeature.LOOT.lookup(location);
        if (registered != null) {
            return Optional.of(registered);
        }
        if (this.level instanceof ServerLevel serverLevel) {
            ResourceKey<LootTable> key = ResourceKey.create(Registries.LOOT_TABLE, NexoMinecraft.rl(location));
            LootTable table = serverLevel.getServer().reloadableRegistries().getLootTable(key);
            if (table != LootTable.EMPTY) {
                return Optional.of(MinecraftLoot.wrap(this.nexo, key, table));
            }
        }
        return Optional.empty();
    }

    @Override
    public @NotNull LootUnit loot(@NotNull LootBase loot, @NotNull VaultProvider vaults, @Nullable Role role) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(vaults, "vaults");
        return new MinecraftLootUnit(this.nexo, loot, role, this, vaults);
    }

    @Override
    public @Nullable SoundUnit playSound(@Nullable EntityUnit except, @NotNull SoundBase sound, @NotNull Vector3d pos, @NotNull SoundChannel channel, float volume, float pitch, boolean looping) {
        return this.nexo.getAudioHandler().playWorld(this.level, except, sound, pos, channel, volume, pitch, looping);
    }

    public static boolean setFluid(Level level, BlockPos pos, FluidState fluidState) {
        Fluid mcFluid = fluidState.getType();
        BlockState blockState = level.getBlockState(pos);
        // Removing fluid from a waterlogged block
        if (fluidState.isEmpty()) {
            if (blockState.hasProperty(BlockStateProperties.WATERLOGGED) && blockState.getValue(BlockStateProperties.WATERLOGGED)) {

                return level.setBlockAndUpdate(
                        pos,
                        blockState.setValue(BlockStateProperties.WATERLOGGED, false)
                );
            }

            return false;
        }

        // Respect waterlogging / fluid-container behavior
        if (blockState.getBlock() instanceof LiquidBlockContainer container) {
            if (container.canPlaceLiquid(null, level, pos, blockState, mcFluid)) {
                return container.placeLiquid(level, pos, blockState, fluidState);
            }
        }

        // If the block can simply be replaced by the fluid
        if (blockState.canBeReplaced(mcFluid)) {
            return level.setBlockAndUpdate(pos, fluidState.createLegacyBlock());
        }

        return false;
    }
}
