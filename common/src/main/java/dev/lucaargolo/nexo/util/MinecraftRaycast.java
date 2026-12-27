package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.world.biome.BiomeUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.decoration.MinecraftDecoration;
import dev.lucaargolo.nexo.feature.world.structure.MinecraftStructure;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.unit.world.biome.MinecraftBiomeUnit;
import dev.lucaargolo.nexo.unit.world.decoration.MinecraftDecorationUnit;
import dev.lucaargolo.nexo.unit.world.structure.MinecraftStructureUnit;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public final class MinecraftRaycast {

    private MinecraftRaycast() {

    }

    public static @Nullable Raycast.Hit raycast(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            @NotNull Feature.Type<?, ?> @NotNull ... types
    ) {
        Level liveLevel = world.liveLevel();
        if (liveLevel instanceof ServerLevel serverLevel && !serverLevel.getServer().isSameThread()) {
            return serverLevel.getServer().submit(() -> raycast(nexo, world, start, end, filter, types)).join();
        }
        if (liveLevel == null) {
            return null;
        }

        boolean wantBlock = false;
        boolean wantFluid = false;
        boolean wantBiome = false;
        boolean wantEntity = false;
        boolean wantWorld = false;
        boolean wantParticle = false;
        boolean wantEmitter = false;
        boolean wantStructure = false;
        boolean wantDecoration = false;

        if (types.length == 0) {
            wantBlock = true;
        } else {
            for (Feature.Type<?, ?> type : types) {
                if (type == Feature.Type.BLOCK) {
                    wantBlock = true;
                } else if (type == Feature.Type.FLUID) {
                    wantFluid = true;
                } else if (type == Feature.Type.BIOME) {
                    wantBiome = true;
                } else if (type == Feature.Type.ENTITY) {
                    wantEntity = true;
                } else if (type == Feature.Type.WORLD) {
                    wantWorld = true;
                } else if (type == Feature.Type.PARTICLE) {
                    wantParticle = true;
                } else if (type == Feature.Type.EMITTER) {
                    wantEmitter = true;
                } else if (type == Feature.Type.STRUCTURE) {
                    wantStructure = true;
                } else if (type == Feature.Type.DECORATION) {
                    wantDecoration = true;
                }
            }
        }

        Raycast.Hit closest = null;
        double closestDistSq = Double.POSITIVE_INFINITY;

        if (wantWorld && filter.test(world)) {
            closest = new Raycast.WorldHit(world, start);
            closestDistSq = 0.0;
        }

        if ((wantBlock || wantFluid) && closestDistSq > 0.0) {
            Raycast.Hit hit = raycastBlocksAndFluids(nexo, world, liveLevel, start, end, filter, wantBlock, wantFluid);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantBiome && closestDistSq > 0.0) {
            Raycast.Hit hit = raycastBiomes(nexo, world, liveLevel, start, end, filter);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantEntity && closestDistSq > 0.0) {
            Raycast.Hit hit = raycastEntities(nexo, world, liveLevel, start, end, filter, closestDistSq);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantParticle && liveLevel.isClientSide() && closestDistSq > 0.0) {
            Raycast.Hit hit = nexo.getParticleHandler().raycastParticles(world, start, end, filter);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantEmitter && liveLevel.isClientSide() && closestDistSq > 0.0) {
            Raycast.Hit hit = nexo.getParticleHandler().raycastEmitters(world, start, end, filter);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantStructure && closestDistSq > 0.0) {
            Raycast.Hit hit = liveLevel instanceof ServerLevel serverLevel
                    ? raycastStructuresServer(nexo, world, serverLevel, start, end, filter, closestDistSq)
                    : raycastStructuresClient(nexo, world, liveLevel, start, end, filter, closestDistSq);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }

        if (wantDecoration && closestDistSq > 0.0) {
            Raycast.Hit hit = raycastDecorations(nexo, world, liveLevel, start, end, filter, closestDistSq);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                }
            }
        }

        return closest;
    }

    private static @Nullable Raycast.Hit raycastBlocksAndFluids(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Level level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            boolean wantBlock,
            boolean wantFluid
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        return BlockGetter.traverseBlocks(from, to, null, (ctx, pos) -> {
            BlockState blockState = level.getBlockState(pos);
            FluidState fluidState = level.getFluidState(pos);

            BlockHitResult blockClip = null;
            BlockUnit blockUnit = null;
            if (wantBlock) {
                VoxelShape shape = blockState.getShape(level, pos);
                if (!shape.isEmpty()) {
                    BlockHitResult clip = shape.clip(from, to, pos);
                    if (clip != null) {
                        BlockUnit candidate = nexo.blockToUnit(level, pos);
                        if (filter.test(candidate)) {
                            blockClip = clip;
                            blockUnit = candidate;
                        }
                    }
                }
            }

            BlockHitResult fluidClip = null;
            FluidUnit fluidUnit = null;
            if (wantFluid && !fluidState.isEmpty()) {
                VoxelShape fluidShape = fluidState.getShape(level, pos);
                if (!fluidShape.isEmpty()) {
                    BlockHitResult clip = fluidShape.clip(from, to, pos);
                    if (clip != null) {
                        FluidUnit candidate = nexo.fluidToUnit(world, pos, fluidState);
                        if (filter.test(candidate)) {
                            fluidClip = clip;
                            fluidUnit = candidate;
                        }
                    }
                }
            }

            if (blockClip == null && fluidClip == null) {
                return null;
            }
            if (fluidClip != null && (blockClip == null || from.distanceToSqr(fluidClip.getLocation()) <= from.distanceToSqr(blockClip.getLocation()))) {
                BlockUnit ownerBlock = blockUnit != null ? blockUnit : nexo.blockToUnit(level, pos);
                Vec3 loc = fluidClip.getLocation();
                return new Raycast.FluidHit(world, ownerBlock, fluidUnit, new Vector3d(loc.x, loc.y, loc.z), toOrientation(fluidClip.getDirection()), fluidClip.isInside());
            }
            Vec3 loc = blockClip.getLocation();
            return new Raycast.BlockHit(world, blockUnit, new Vector3d(loc.x, loc.y, loc.z), toOrientation(blockClip.getDirection()), blockClip.isInside());
        }, ctx -> null);
    }

    private static @Nullable Raycast.BiomeHit raycastBiomes(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Level level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        BlockPos startPos = BlockPos.containing(from);
        Holder<Biome> startBiome = level.getBiome(startPos);

        return BlockGetter.traverseBlocks(from, to, null, (ctx, pos) -> {
            Holder<Biome> current = level.getBiome(pos);
            if (current.equals(startBiome)) {
                return null;
            }
            BiomeBase biomeFeature = MinecraftFeature.BIOME.index(nexo, current);
            Vector3i vecPos = new Vector3i(pos.getX(), pos.getY(), pos.getZ());
            BiomeUnit biomeUnit = new MinecraftBiomeUnit(nexo, biomeFeature, biomeFeature.role(), world, vecPos);
            if (!filter.test(biomeUnit)) {
                return null;
            }
            AABB cell = new AABB(pos);
            BlockHitResult clip = AABB.clip(List.of(cell), from, to, BlockPos.ZERO);
            Vec3 hitLoc = clip != null ? clip.getLocation() : Vec3.atCenterOf(pos);
            Orientation face = clip != null ? toOrientation(clip.getDirection()) : Orientation.UP;
            return new Raycast.BiomeHit(world, biomeUnit, new Vector3d(hitLoc.x, hitLoc.y, hitLoc.z), face);
        }, ctx -> null);
    }

    private static @Nullable Raycast.EntityHit raycastEntities(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Level level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            double maxDistSq
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        AABB searchBox = new AABB(from, to).inflate(1.0);
        Raycast.EntityHit closest = null;
        double closestDistSq = maxDistSq;

        for (Entity entity : level.getEntities((Entity) null, searchBox, e -> !e.isSpectator() && e.isAlive())) {
            AABB bb = entity.getBoundingBox().inflate(entity.getPickRadius());
            Optional<Vec3> hit = bb.contains(from) ? Optional.of(from) : bb.clip(from, to);
            if (hit.isPresent()) {
                Vec3 loc = hit.get();
                double distSq = from.distanceToSqr(loc);
                if (distSq < closestDistSq) {
                    EntityUnit unit = nexo.entityToUnit(entity);
                    if (filter.test(unit)) {
                        closestDistSq = distSq;
                        closest = new Raycast.EntityHit(world, unit, new Vector3d(loc.x, loc.y, loc.z));
                    }
                }
            }
        }
        return closest;
    }

    private static @Nullable Raycast.StructureHit raycastStructuresServer(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull ServerLevel level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            double maxDistSq
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        StructureManager structureManager = level.structureManager();
        Registry<Structure> structureRegistry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);

        Set<ChunkPos> chunks = collectRayChunks(from, to);
        Set<StructureStart> starts = new LinkedHashSet<>();
        for (ChunkPos chunkPos : chunks) {
            if (!level.hasChunk(chunkPos.x, chunkPos.z)) {
                continue;
            }
            ChunkAccess chunk = level.getChunk(chunkPos.x, chunkPos.z);
            for (Map.Entry<Structure, LongSet> entry : chunk.getAllReferences().entrySet()) {
                structureManager.fillStartsForStructure(entry.getKey(), entry.getValue(), starts::add);
            }
        }

        Raycast.StructureHit closest = null;
        double closestDistSq = maxDistSq;

        for (StructureStart structureStart : starts) {
            if (!structureStart.isValid()) {
                continue;
            }
            Holder<Structure> holder = structureRegistry.wrapAsHolder(structureStart.getStructure());
            if (holder.unwrapKey().isEmpty()) {
                continue;
            }
            ChunkWorldGenStore.StructureEntry entry = ChunkWorldGenStore.StructureEntry.fromStart(holder.unwrapKey().get().location(), structureStart);
            if (entry == null) {
                continue;
            }
            Raycast.StructureHit hit = testStructureEntry(nexo, world, entry, from, to, filter, closestDistSq);
            if (hit != null) {
                closestDistSq = start.distanceSquared(hit.location());
                closest = hit;
            }
        }

        return closest;
    }

    private static @Nullable Raycast.StructureHit raycastStructuresClient(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Level level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            double maxDistSq
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        Set<ChunkPos> chunks = collectRayChunks(from, to);
        Set<ChunkWorldGenStore.StructureEntry> entries = new LinkedHashSet<>();
        for (ChunkPos chunkPos : chunks) {
            if (!level.hasChunk(chunkPos.x, chunkPos.z)) {
                continue;
            }
            LevelChunk chunk = level.getChunk(chunkPos.x, chunkPos.z);
            ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
            if (store != null) {
                entries.addAll(store.structures());
            }
        }

        Raycast.StructureHit closest = null;
        double closestDistSq = maxDistSq;
        for (ChunkWorldGenStore.StructureEntry entry : entries) {
            Raycast.StructureHit hit = testStructureEntry(nexo, world, entry, from, to, filter, closestDistSq);
            if (hit != null) {
                closestDistSq = start.distanceSquared(hit.location());
                closest = hit;
            }
        }
        return closest;
    }

    private static @Nullable Raycast.StructureHit testStructureEntry(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull ChunkWorldGenStore.StructureEntry entry,
            @NotNull Vec3 from,
            @NotNull Vec3 to,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            double maxDistSq
    ) {
        AABB totalAabb = toAabb(entry.min(), entry.max());
        if (!new AABB(from, to).intersects(totalAabb)) {
            return null;
        }
        Vec3 bestLoc = null;
        Orientation bestFace = Orientation.UP;
        double bestDistSq = maxDistSq;

        for (StructureUnit.Piece piece : entry.pieces()) {
            BlockHitResult clip = clipAabb(toAabb(piece.min(), piece.max()), from, to);
            if (clip != null) {
                double distSq = from.distanceToSqr(clip.getLocation());
                if (distSq < bestDistSq) {
                    bestDistSq = distSq;
                    bestLoc = clip.getLocation();
                    bestFace = toOrientation(clip.getDirection());
                }
            }
        }

        if (bestLoc == null) {
            return null;
        }
        StructureBase structureFeature = MinecraftStructure.wrapById(nexo, entry.id());
        StructureUnit unit = new MinecraftStructureUnit(
                nexo,
                structureFeature,
                structureFeature.role(),
                world,
                entry.min(),
                entry.max(),
                entry.pieces()
        );
        if (!filter.test(unit)) {
            return null;
        }
        return new Raycast.StructureHit(world, unit, new Vector3d(bestLoc.x, bestLoc.y, bestLoc.z), bestFace);
    }

    private static @Nullable Raycast.DecorationHit raycastDecorations(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftWorldUnit world,
            @NotNull Level level,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            double maxDistSq
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        DecorationChunkCache cache = new DecorationChunkCache();
        return BlockGetter.traverseBlocks(from, to, null, (ctx, pos) -> {
            int cx = SectionPos.blockToSectionCoord(pos.getX());
            int cz = SectionPos.blockToSectionCoord(pos.getZ());
            if (cx != cache.cx || cz != cache.cz) {
                cache.cx = cx;
                cache.cz = cz;
                if (level.hasChunk(cx, cz)) {
                    cache.chunk = level.getChunk(cx, cz);
                    cache.store = ((ChunkWorldGenMixed) cache.chunk).nexo$getWorldGen();
                } else {
                    cache.chunk = null;
                    cache.store = null;
                }
            }
            if (cache.chunk == null || cache.store == null) {
                return null;
            }
            int palIdx = cache.store.paletteIndex(pos);
            if (palIdx < 0) {
                return null;
            }
            BlockState state = cache.chunk.getBlockState(pos);
            VoxelShape shape = state.getShape(level, pos);
            if (shape.isEmpty() && !state.getFluidState().isEmpty()) {
                shape = state.getFluidState().getShape(level, pos);
            }
            BlockHitResult clip = shape.isEmpty() ? null : shape.clip(from, to, pos);
            if (clip == null) {
                return null;
            }
            Vec3 loc = clip.getLocation();
            if (from.distanceToSqr(loc) >= maxDistSq) {
                return null;
            }
            DecorationBase feature = MinecraftDecoration.wrapById(nexo, cache.store.featureId(palIdx), cache.store.stage(palIdx));
            Vector3i vecPos = new Vector3i(pos.getX(), pos.getY(), pos.getZ());
            DecorationUnit unit = new MinecraftDecorationUnit(
                    nexo,
                    feature,
                    feature.role(),
                    world,
                    vecPos
            );
            if (!filter.test(unit)) {
                return null;
            }
            return new Raycast.DecorationHit(
                    world,
                    unit,
                    new Vector3d(loc.x, loc.y, loc.z),
                    toOrientation(clip.getDirection())
            );
        }, ctx -> null);
    }

    private static @NotNull Set<ChunkPos> collectRayChunks(@NotNull Vec3 from, @NotNull Vec3 to) {
        Set<ChunkPos> chunks = new LinkedHashSet<>();
        int[] last = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        BlockGetter.traverseBlocks(from, to, null, (ctx, pos) -> {
            int cx = SectionPos.blockToSectionCoord(pos.getX());
            int cz = SectionPos.blockToSectionCoord(pos.getZ());
            if (cx != last[0] || cz != last[1]) {
                last[0] = cx;
                last[1] = cz;
                chunks.add(new ChunkPos(cx, cz));
            }
            return null;
        }, ctx -> null);
        return chunks;
    }

    private static @Nullable BlockHitResult clipAabb(@NotNull AABB aabb, @NotNull Vec3 from, @NotNull Vec3 to) {
        if (aabb.contains(from)) {
            return new BlockHitResult(from, Direction.UP, BlockPos.containing(from), true);
        }
        return AABB.clip(List.of(aabb), from, to, BlockPos.ZERO);
    }

    private static @NotNull AABB toAabb(@NotNull Vector3i min, @NotNull Vector3i max) {
        return new AABB(min.x, min.y, min.z, max.x + 1.0, max.y + 1.0, max.z + 1.0);
    }

    private static @NotNull Orientation toOrientation(@NotNull Direction direction) {
        return switch (direction) {
            case UP -> Orientation.UP;
            case DOWN -> Orientation.DOWN;
            case NORTH -> Orientation.NORTH;
            case SOUTH -> Orientation.SOUTH;
            case EAST -> Orientation.EAST;
            case WEST -> Orientation.WEST;
        };
    }

    private static final class DecorationChunkCache {

        private int cx = Integer.MIN_VALUE;
        private int cz = Integer.MIN_VALUE;
        private @Nullable LevelChunk chunk;
        private @Nullable ChunkWorldGenStore store;

        private DecorationChunkCache() {

        }

    }

}
