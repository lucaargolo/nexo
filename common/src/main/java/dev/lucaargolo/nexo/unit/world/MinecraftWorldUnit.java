package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.math.Box;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.block.NexoLightBlock;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import dev.lucaargolo.nexo.feature.world.decoration.MinecraftDecoration;
import dev.lucaargolo.nexo.feature.world.structure.MinecraftStructure;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import dev.lucaargolo.nexo.unit.loot.MinecraftLootUnit;
import dev.lucaargolo.nexo.unit.recipe.MinecraftRecipeUnit;
import dev.lucaargolo.nexo.unit.world.decoration.MinecraftDecorationUnit;
import dev.lucaargolo.nexo.unit.world.structure.MinecraftStructureUnit;
import dev.lucaargolo.nexo.util.MinecraftLight;
import dev.lucaargolo.nexo.util.MinecraftRaycast;
import dev.lucaargolo.nexo.util.MinecraftSignal;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.random.RandomGenerator;

public abstract class MinecraftWorldUnit extends WorldUnit implements MinecraftUnit<Level> {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull Level level;

    private final LevelAccessor accessor;
    private final @Nullable BoundingBox bounds;
    private final boolean generating;

    public MinecraftWorldUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull WorldBase feature,
            @Nullable Role role,
            @NotNull Level level,
            @Nullable WorldGenLevel region,
            @Nullable BoundingBox bounds
    ) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.level = level;
        this.accessor = region != null ? region : level;
        this.bounds = bounds;
        this.generating = region != null;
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
    public @NotNull Universe universe() {
        if (this.level instanceof ServerLevel serverLevel) {
            return this.nexo.serverToUniverse(serverLevel.getServer());
        }
        return this.nexo.clientToUniverse();
    }

    @Override
    public @NotNull Collection<@NotNull EntityUnit> players() {
        List<@NotNull EntityUnit> result = new ArrayList<>();
        for (Player player : this.level.players()) {
            result.add(this.nexo.entityToUnit(player));
        }
        return List.copyOf(result);
    }

    @Override
    public @Nullable BiomeBase getBiome(@NotNull Vector3i pos) {
        if (!generating && this.level instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(() -> getBiome(pos)).join();
        }
        if (generating && !accessor.hasChunk(pos.x >> 4, pos.z >> 4)) {
            return null;
        }
        return MinecraftFeature.BIOME.index(nexo, accessor.getBiome(new BlockPos(pos.x, pos.y, pos.z)));
    }

    @Override
    public @Nullable Vector3i findBiome(@NotNull Feature.Identity<? extends BiomeBase> biome, @NotNull Vector3i origin, int radius) {
        BiomeBase resolved = biome.orElse(null);
        if (resolved == null || generating || !(this.level instanceof ServerLevel server)) {
            return null;
        }
        if (!server.getServer().isSameThread()) {
            return server.getServer().submit(() -> findBiome(biome, origin, radius)).join();
        }
        ResourceKey<Biome> key = ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(resolved.location()));
        var found = server.findClosestBiome3d(holder -> holder.is(key), new BlockPos(origin.x, origin.y, origin.z), radius, 32, 64);
        if (found == null) {
            return null;
        }
        BlockPos pos = found.getFirst();
        return new Vector3i(pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public @Nullable Vector3i findStructure(@NotNull Feature.Identity<? extends StructureBase> structure, @NotNull Vector3i origin, int radius) {
        StructureBase resolved = structure.orElse(null);
        if (resolved == null || generating || !(this.level instanceof ServerLevel server)) {
            return null;
        }
        if (!server.getServer().isSameThread()) {
            return server.getServer().submit(() -> findStructure(structure, origin, radius)).join();
        }
        ResourceKey<Structure> key = ResourceKey.create(Registries.STRUCTURE, NexoMinecraft.rl(resolved.location()));
        Optional<Holder.Reference<Structure>> holder = server.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolder(key);
        if (holder.isEmpty()) {
            return null;
        }
        int chunkRadius = Math.max(1, Math.ceilDiv(radius, 16));
        var found = server.getChunkSource().getGenerator().findNearestMapStructure(server, HolderSet.direct(holder.get()), new BlockPos(origin.x, origin.y, origin.z), chunkRadius, false);
        if (found == null) {
            return null;
        }
        BlockPos pos = found.getFirst();
        return new Vector3i(pos.getX(), pos.getY(), pos.getZ());
    }

    @Override
    public @NotNull Collection<@NotNull StructureUnit> structures(@NotNull Vector3i min, @NotNull Vector3i max) {
        Level live = generating ? null : this.level;
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(() -> structures(min, max)).join();
        }
        if (live == null) {
            return List.of();
        }
        int minX = Math.min(min.x, max.x);
        int minY = Math.min(min.y, max.y);
        int minZ = Math.min(min.z, max.z);
        int maxX = Math.max(min.x, max.x);
        int maxY = Math.max(min.y, max.y);
        int maxZ = Math.max(min.z, max.z);
        int minChunkX = SectionPos.blockToSectionCoord(minX);
        int minChunkZ = SectionPos.blockToSectionCoord(minZ);
        int maxChunkX = SectionPos.blockToSectionCoord(maxX);
        int maxChunkZ = SectionPos.blockToSectionCoord(maxZ);

        Set<ChunkWorldGenStore.StructureEntry> entries = new LinkedHashSet<>();
        if (live instanceof ServerLevel server) {
            StructureManager structureManager = server.structureManager();
            Registry<Structure> registry = server.registryAccess().registryOrThrow(Registries.STRUCTURE);
            Set<StructureStart> starts = new LinkedHashSet<>();
            for (int cx = minChunkX; cx <= maxChunkX; cx++) {
                for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                    if (!server.hasChunk(cx, cz)) {
                        continue;
                    }
                    ChunkAccess chunk = server.getChunk(cx, cz);
                    for (Map.Entry<Structure, LongSet> ref : chunk.getAllReferences().entrySet()) {
                        structureManager.fillStartsForStructure(ref.getKey(), ref.getValue(), starts::add);
                    }
                }
            }
            for (StructureStart start : starts) {
                if (!start.isValid()) {
                    continue;
                }
                Holder<Structure> holder = registry.wrapAsHolder(start.getStructure());
                if (holder.unwrapKey().isEmpty()) {
                    continue;
                }
                ChunkWorldGenStore.StructureEntry entry = ChunkWorldGenStore.StructureEntry.fromStart(holder.unwrapKey().get().location(), start);
                if (entry != null) {
                    entries.add(entry);
                }
            }
        } else {
            for (int cx = minChunkX; cx <= maxChunkX; cx++) {
                for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                    if (!live.hasChunk(cx, cz)) {
                        continue;
                    }
                    LevelChunk chunk = live.getChunk(cx, cz);
                    ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
                    if (store != null) {
                        entries.addAll(store.structures());
                    }
                }
            }
        }

        if (entries.isEmpty()) {
            return List.of();
        }
        List<StructureUnit> result = new ArrayList<>();
        for (ChunkWorldGenStore.StructureEntry entry : entries) {
            Vector3i eMin = entry.min();
            Vector3i eMax = entry.max();
            if (eMax.x < minX || eMin.x > maxX || eMax.y < minY || eMin.y > maxY || eMax.z < minZ || eMin.z > maxZ) {
                continue;
            }
            StructureBase feature = MinecraftStructure.wrapById(this.nexo, entry.id());
            result.add(new MinecraftStructureUnit(this.nexo, feature, feature.role(), this, eMin, eMax, entry.pieces()));
        }
        return List.copyOf(result);
    }

    @Override
    public @Nullable DecorationUnit getDecoration(@NotNull Vector3i pos) {
        Level live = generating ? null : this.level;
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(() -> getDecoration(pos)).join();
        }
        if (live == null) {
            return null;
        }
        int cx = SectionPos.blockToSectionCoord(pos.x);
        int cz = SectionPos.blockToSectionCoord(pos.z);
        if (!(live instanceof ServerLevel) && !live.hasChunk(cx, cz)) {
            return null;
        }
        LevelChunk chunk = live.getChunk(cx, cz);
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
        if (store == null) {
            return null;
        }
        int palIdx = store.paletteIndex(new BlockPos(pos.x, pos.y, pos.z));
        if (palIdx < 0) {
            return null;
        }
        DecorationBase feature = MinecraftDecoration.wrapById(this.nexo, store.featureId(palIdx), store.stage(palIdx));
        return new MinecraftDecorationUnit(this.nexo, feature, feature.role(), this, new Vector3i(pos));
    }

    @Override
    public @NotNull Collection<@NotNull DecorationUnit> decorations(@NotNull Vector3i min, @NotNull Vector3i max) {
        Level live = generating ? null : this.level;
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(() -> decorations(min, max)).join();
        }
        if (live == null) {
            return List.of();
        }
        int minX = Math.min(min.x, max.x);
        int minY = Math.min(min.y, max.y);
        int minZ = Math.min(min.z, max.z);
        int maxX = Math.max(min.x, max.x);
        int maxY = Math.max(min.y, max.y);
        int maxZ = Math.max(min.z, max.z);
        int minChunkX = SectionPos.blockToSectionCoord(minX);
        int minChunkZ = SectionPos.blockToSectionCoord(minZ);
        int maxChunkX = SectionPos.blockToSectionCoord(maxX);
        int maxChunkZ = SectionPos.blockToSectionCoord(maxZ);

        List<DecorationUnit> result = new ArrayList<>();
        Map<ResourceLocation, DecorationBase> featureCache = new HashMap<>();
        for (int cx = minChunkX; cx <= maxChunkX; cx++) {
            for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                if (!live.hasChunk(cx, cz)) {
                    continue;
                }
                LevelChunk chunk = live.getChunk(cx, cz);
                ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
                if (store == null || !store.hasBlocks()) {
                    continue;
                }
                store.forEachBlockInYRange((x, y, z, featureId, stage) -> {
                    if (x >= minX && x <= maxX && z >= minZ && z <= maxZ) {
                        DecorationBase feature = featureCache.computeIfAbsent(featureId, id -> MinecraftDecoration.wrapById(this.nexo, id, stage));
                        result.add(new MinecraftDecorationUnit(this.nexo, feature, feature.role(), this, new Vector3i(x, y, z)));
                    }
                }, cx, cz, minY, maxY);
            }
        }
        return List.copyOf(result);
    }

    @Override
    public boolean place(@NotNull Feature.Identity<? extends DecorationBase> decoration, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        DecorationBase resolved = decoration.orElse(null);
        if (resolved == null) {
            return false;
        }
        if (!generating && this.level instanceof ServerLevel server) {
            if (!server.getServer().isSameThread()) {
                return server.getServer().submit(() -> place(decoration, origin, random)).join();
            }
            ResourceKey<ConfiguredFeature<?, ?>> key = ResourceKey.create(Registries.CONFIGURED_FEATURE, NexoMinecraft.rl(resolved.location()));
            Optional<Holder.Reference<ConfiguredFeature<?, ?>>> holder = server.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(key);
            if (holder.isPresent()) {
                return holder.get().value().place(server, server.getChunkSource().getGenerator(), RandomSource.create(random.nextLong()), new BlockPos(origin.x, origin.y, origin.z));
            }
        }
        return resolved.generate(this, origin, random);
    }

    @Override
    public int surfaceY(int x, int z) {
        if (!generating && this.level instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(() -> surfaceY(x, z)).join();
        }
        if (generating) {
            if (!accessor.hasChunk(x >> 4, z >> 4)) {
                throw new IllegalArgumentException("Column outside generation region");
            }
            return accessor.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
        }
        return level.getChunk(x >> 4, z >> 4).getHeight(Heightmap.Types.WORLD_SURFACE, x & 15, z & 15);
    }

    @Override
    public int minY() {
        return accessor.getMinBuildHeight();
    }

    @Override
    public int maxY() {
        return accessor.getMaxBuildHeight();
    }

    @Override
    public long seed() {
        return accessor instanceof WorldGenLevel seeded ? seeded.getSeed() : 0L;
    }

    @Override
    public @Nullable BlockUnit getBlock(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> getBlockOnThread(mcPos)).join();
        }
        return getBlockOnThread(mcPos);
    }

    @Override
    public boolean setBlock(@NotNull Vector3i pos, @NotNull BlockUnit block) {
        if (!(block instanceof MinecraftBlockUnit minecraftBlock)) {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftBlockUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        BlockState state = minecraftBlock.get();
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> setBlock(mcPos, state)).join();
        }
        return setBlock(mcPos, state);
    }

    @Override
    public @Nullable FluidUnit getFluid(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> getFluidOnThread(mcPos)).join();
        }
        return getFluidOnThread(mcPos);
    }

    @Override
    public boolean setFluid(@NotNull Vector3i pos, @Nullable FluidUnit fluid) {
        FluidState state;
        if (fluid == null) {
            state = Fluids.EMPTY.defaultFluidState();
        } else if (fluid instanceof MinecraftFluidUnit minecraftFluid) {
            state = minecraftFluid.getState();
        } else {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftFluidUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> setFluid(mcPos, state)).join();
        }
        return setFluid(mcPos, state);
    }

    @Override
    public @NotNull Light light(@NotNull Key<Key.LightLayer> layer, @NotNull Vector3i pos) {
        LightLayer mcLayer = MinecraftLight.toLightLayer(this.nexo, layer);
        if (mcLayer == null) {
            return Light.NONE;
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> MinecraftLight.fromEmission(accessor.getBrightness(mcLayer, mcPos))).join();
        }
        return MinecraftLight.fromEmission(accessor.getBrightness(mcLayer, mcPos));
    }

    @Override
    public @NotNull Light light(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> MinecraftLight.fromEmission(accessor.getMaxLocalRawBrightness(mcPos))).join();
        }
        return MinecraftLight.fromEmission(accessor.getMaxLocalRawBrightness(mcPos));
    }

    @Override
    public float signal(@NotNull Key<Key.Signal> type, @NotNull Vector3i pos, @Nullable Orientation side) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> signalOnThread(type, mcPos, side)).join();
        }
        return signalOnThread(type, mcPos, side);
    }

    @Override
    public boolean collides(@NotNull Box box, @Nullable EntityUnit ignored) {
        if (box.isEmpty()) {
            return false;
        }
        AABB aabb = new AABB(box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ());
        Entity entity = ignored != null ? ((MinecraftEntityUnit<?>) ignored).get() : null;
        return !this.accessor.noCollision(entity, aabb);
    }

    @Override
    public @Nullable Raycast.Hit raycast(
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            @NotNull Feature.Type<?, ?> @NotNull ... types
    ) {
        return MinecraftRaycast.raycast(this.nexo, this, start, end, filter, types);
    }

    @Override
    public @NotNull Collection<@NotNull RecipeBase> recipes() {
        Map<Location, RecipeBase> all = new LinkedHashMap<>();
        RecipeManager manager = this.level.getRecipeManager();
        for (RecipeHolder<?> holder : manager.getRecipes()) {
            RecipeBase recipe = MinecraftRecipe.wrap(this.nexo, manager, holder);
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
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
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
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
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
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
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
        if (!generating && this.level instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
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
    public @Nullable LootUnit loot(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults, @Nullable Role role) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(vaults, "vaults");
        LootBase resolved = loot.orElse(null);
        return resolved != null ? new MinecraftLootUnit(this.nexo, resolved, role, this, vaults) : null;
    }

    @Override
    public @Nullable SoundUnit playSound(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @NotNull Vector3d pos,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        if (generating) {
            throw new UnsupportedOperationException("Cannot play sounds during generation");
        }
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? this.nexo.getAudioHandler().playWorld(this.level, except, resolved, pos, channel, volume, pitch, looping) : null;
    }

    @Override
    public @Nullable ParticleUnit spawnParticle(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        if (generating) {
            throw new UnsupportedOperationException("Cannot spawn particles during generation");
        }
        ParticleBase resolved = particle.orElse(null);
        return resolved != null ? this.nexo.getParticleHandler().spawnWorld(this.level, except, resolved, pos, velocity, count, spread, force, configurator) : null;
    }

    @Override
    public @Nullable EmitterUnit spawnEmitter(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends EmitterBase> emitter,
            @NotNull Vector3d pos,
            boolean force
    ) {
        if (generating) {
            throw new UnsupportedOperationException("Cannot spawn particle emitters during generation");
        }
        EmitterBase resolved = emitter.orElse(null);
        return resolved != null ? this.nexo.getParticleHandler().spawnEmitterWorld(this.level, except, resolved, pos, force) : null;
    }

    public final @Nullable Level liveLevel() {
        return generating ? null : level;
    }

    public final boolean setBlock(@NotNull BlockPos pos, @NotNull BlockState state) {
        return generating ? canWrite(pos) && accessor.setBlock(pos, state, 2) : level.setBlockAndUpdate(pos, state);
    }

    public final boolean setFluid(@NotNull BlockPos pos, @NotNull FluidState fluidState) {
        if (generating) {
            return canWrite(pos) && !fluidState.isEmpty() && accessor.getBlockState(pos).canBeReplaced(fluidState.getType()) && accessor.setBlock(pos, fluidState.createLegacyBlock(), 2);
        }
        Fluid mcFluid = fluidState.getType();
        BlockState blockState = level.getBlockState(pos);
        // Removing fluid from a waterlogged block or liquid block
        if (fluidState.isEmpty()) {
            if (blockState.hasProperty(BlockStateProperties.WATERLOGGED) && blockState.getValue(BlockStateProperties.WATERLOGGED)) {
                return level.setBlockAndUpdate(pos, blockState.setValue(BlockStateProperties.WATERLOGGED, false));
            }
            if (blockState.getBlock() instanceof LiquidBlock) {
                return level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            }
            if (blockState.getBlock() instanceof BucketPickup pickup) {
                return !pickup.pickupBlock(null, level, pos, blockState).isEmpty();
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
            if (!blockState.isAir() && !(blockState.getBlock() instanceof LiquidBlock)) {
                level.destroyBlock(pos, true);
            }
            return level.setBlockAndUpdate(pos, fluidState.createLegacyBlock());
        }

        return false;
    }

    protected final @NotNull Level writableLevel() {
        if (generating) {
            throw new UnsupportedOperationException("Global world data is read-only during generation");
        }
        return level;
    }

    private float signalOnThread(@NotNull Key<Key.Signal> type, @NotNull BlockPos mcPos, @Nullable Orientation side) {
        Level live = generating ? null : this.level;
        if (live == null || !canRead(mcPos)) {
            return 0.0F;
        }
        var signals = this.nexo.minecraft().v1211().keys().signal();
        if (type.equals(signals.analog())) {
            return MinecraftSignal.fromRedstone(live.getBlockState(mcPos).getAnalogOutputSignal(live, mcPos));
        }
        if (type.equals(signals.redstoneWeak())) {
            if (side != null) {
                Direction dir = MinecraftSignal.toDirection(side);
                return MinecraftSignal.fromRedstone(live.getSignal(mcPos.relative(dir), dir));
            }
            return MinecraftSignal.fromRedstone(live.getBestNeighborSignal(mcPos));
        }
        if (type.equals(signals.redstoneStrong())) {
            if (side != null) {
                Direction dir = MinecraftSignal.toDirection(side);
                return MinecraftSignal.fromRedstone(live.getDirectSignal(mcPos.relative(dir), dir));
            }
            return MinecraftSignal.fromRedstone(live.getDirectSignalTo(mcPos));
        }
        return 0.0F;
    }

    private @Nullable BlockUnit getBlockOnThread(@NotNull BlockPos mcPos) {
        if (!canRead(mcPos)) {
            return null;
        }
        BlockState state = accessor.getBlockState(mcPos);
        if (state.isAir() || state.getBlock() instanceof NexoLightBlock) {
            return null;
        }
        return nexo.createBlockUnit(this, mcPos, state, state.hasBlockEntity() ? accessor.getBlockEntity(mcPos) : null, null);
    }

    private @Nullable FluidUnit getFluidOnThread(@NotNull BlockPos mcPos) {
        if (!canRead(mcPos)) {
            return null;
        }
        FluidState state = accessor.getFluidState(mcPos);
        if (state.isEmpty()) {
            return null;
        }
        return this.nexo.fluidToUnit(this, mcPos, state);
    }

    private boolean canRead(@NotNull BlockPos pos) {
        return !generating || (!accessor.isOutsideBuildHeight(pos) && accessor.hasChunk(pos.getX() >> 4, pos.getZ() >> 4));
    }

    private boolean canWrite(@NotNull BlockPos pos) {
        return canRead(pos) && (bounds == null || bounds.isInside(pos));
    }
}
