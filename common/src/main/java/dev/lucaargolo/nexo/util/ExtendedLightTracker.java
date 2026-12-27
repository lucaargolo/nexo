package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.feature.block.NexoLightBlock;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ExtendedLightTracker {

    public static final int MAX_RADIUS = 32;

    private final @NotNull Map<BlockPos, Source> sources = new HashMap<>();
    private final @NotNull Long2ObjectMap<List<Source>> chunkBuckets = new Long2ObjectOpenHashMap<>();
    private final @NotNull Map<BlockPos, Map<BlockPos, Integer>> nodeOwners = new HashMap<>();
    private final @NotNull Set<BlockPos> dirtySources = new LinkedHashSet<>();
    private boolean updating;

    public ExtendedLightTracker() {

    }

    public boolean isUpdating() {
        return this.updating;
    }

    public boolean isOwnedNode(@NotNull BlockPos pos) {
        return this.nodeOwners.containsKey(pos);
    }

    public void updateSource(
            @NotNull ServerLevel level,
            @NotNull BlockPos pos,
            @NotNull Block block,
            @NotNull NexoLightBlock lightBlock,
            @NotNull Light light
    ) {
        BlockPos immutablePos = pos.immutable();
        if (!MinecraftLight.needsExtendedLight(light)) {
            this.removeSource(level, immutablePos);
            return;
        }
        Source existing = this.sources.get(immutablePos);
        if (existing != null && existing.block == block && existing.light.equals(light) && !this.dirtySources.contains(immutablePos)) {
            return;
        }
        BoundingBox box = computeBoundingBox(immutablePos, light);
        if (existing == null) {
            existing = new Source(immutablePos, block, lightBlock, light, box);
            this.sources.put(immutablePos, existing);
            this.addToChunkBuckets(existing);
        } else {
            existing.block = block;
            existing.lightBlock = lightBlock;
            existing.light = light;
            if (!existing.box.equals(box)) {
                this.removeFromChunkBuckets(existing);
                existing.box = box;
                this.addToChunkBuckets(existing);
            }
        }
        this.dirtySources.remove(immutablePos);
        this.reconcileNodes(level, existing);
    }

    public void removeSource(@NotNull ServerLevel level, @NotNull BlockPos pos) {
        Source source = this.sources.remove(pos);
        if (source == null) {
            return;
        }
        this.dirtySources.remove(source.pos);
        this.removeFromChunkBuckets(source);
        boolean wasUpdating = this.updating;
        this.updating = true;
        try {
            for (BlockPos nodePos : source.nodes.keySet()) {
                this.releaseNode(level, source.pos, nodePos, source.lightBlock);
            }
            source.nodes.clear();
        } finally {
            this.updating = wasUpdating;
        }
    }

    public void onBlockChanged(@NotNull BlockPos pos) {
        if (this.updating || this.chunkBuckets.isEmpty()) {
            return;
        }
        long chunkKey = ChunkPos.asLong(pos.getX() >> 4, pos.getZ() >> 4);
        List<Source> bucket = this.chunkBuckets.get(chunkKey);
        if (bucket == null) {
            return;
        }
        for (Source source : bucket) {
            if (source.box.isInside(pos)) {
                this.dirtySources.add(source.pos);
            }
        }
    }

    public void tickDirty(@NotNull ServerLevel level) {
        if (this.dirtySources.isEmpty()) {
            return;
        }
        List<BlockPos> pending = new ArrayList<>(this.dirtySources);
        this.dirtySources.clear();
        for (BlockPos sourcePos : pending) {
            Source source = this.sources.get(sourcePos);
            if (source == null) {
                continue;
            }
            if (!level.isLoaded(sourcePos)) {
                continue;
            }
            if (level.getBlockState(sourcePos).getBlock() != source.block) {
                this.removeSource(level, sourcePos);
                continue;
            }
            this.reconcileNodes(level, source);
        }
    }

    private void reconcileNodes(@NotNull ServerLevel level, @NotNull Source source) {
        Map<BlockPos, Integer> desired = computeNodes(level, source.pos, source.light);
        boolean wasUpdating = this.updating;
        this.updating = true;
        try {
            for (BlockPos oldNode : List.copyOf(source.nodes.keySet())) {
                if (!desired.containsKey(oldNode)) {
                    source.nodes.remove(oldNode);
                    this.releaseNode(level, source.pos, oldNode, source.lightBlock);
                }
            }
            for (Map.Entry<BlockPos, Integer> entry : desired.entrySet()) {
                BlockPos nodePos = entry.getKey();
                int nodeLevel = entry.getValue();
                source.nodes.put(nodePos, nodeLevel);
                this.claimNode(level, source.pos, nodePos, nodeLevel, source.lightBlock);
            }
        } finally {
            this.updating = wasUpdating;
        }
    }

    private void claimNode(
            @NotNull ServerLevel level,
            @NotNull BlockPos sourcePos,
            @NotNull BlockPos nodePos,
            int nodeLevel,
            @NotNull NexoLightBlock lightBlock
    ) {
        Map<BlockPos, Integer> owners = this.nodeOwners.computeIfAbsent(nodePos, p -> new HashMap<>());
        owners.put(sourcePos, nodeLevel);
        int maxLevel = maxOwnedLevel(owners);
        this.placeOrUpdateNode(level, nodePos, maxLevel, lightBlock);
    }

    private void releaseNode(
            @NotNull ServerLevel level,
            @NotNull BlockPos sourcePos,
            @NotNull BlockPos nodePos,
            @NotNull NexoLightBlock lightBlock
    ) {
        Map<BlockPos, Integer> owners = this.nodeOwners.get(nodePos);
        if (owners == null) {
            return;
        }
        owners.remove(sourcePos);
        if (owners.isEmpty()) {
            this.nodeOwners.remove(nodePos);
            this.removeNode(level, nodePos, lightBlock);
        } else {
            this.placeOrUpdateNode(level, nodePos, maxOwnedLevel(owners), lightBlock);
        }
    }

    private void placeOrUpdateNode(
            @NotNull ServerLevel level,
            @NotNull BlockPos nodePos,
            int targetLevel,
            @NotNull NexoLightBlock lightBlock
    ) {
        if (!level.isLoaded(nodePos) || level.isOutsideBuildHeight(nodePos)) {
            return;
        }
        BlockState current = level.getBlockState(nodePos);
        if (current.is(lightBlock)) {
            if (current.getValue(NexoLightBlock.LEVEL) != targetLevel) {
                level.setBlock(nodePos, current.setValue(NexoLightBlock.LEVEL, targetLevel), Block.UPDATE_ALL);
            }
        } else if (current.isAir()) {
            level.setBlock(
                    nodePos,
                    lightBlock.defaultBlockState()
                            .setValue(NexoLightBlock.LEVEL, targetLevel)
                            .setValue(NexoLightBlock.WATERLOGGED, false),
                    Block.UPDATE_ALL
            );
        } else if (current.is(Blocks.WATER) && current.getFluidState().isSource()) {
            level.setBlock(
                    nodePos,
                    lightBlock.defaultBlockState()
                            .setValue(NexoLightBlock.LEVEL, targetLevel)
                            .setValue(NexoLightBlock.WATERLOGGED, true),
                    Block.UPDATE_ALL
            );
        }
    }

    private void removeNode(@NotNull ServerLevel level, @NotNull BlockPos nodePos, @NotNull NexoLightBlock lightBlock) {
        if (!level.isLoaded(nodePos) || level.isOutsideBuildHeight(nodePos)) {
            return;
        }
        BlockState current = level.getBlockState(nodePos);
        if (current.is(lightBlock)) {
            BlockState replacement = current.getValue(NexoLightBlock.WATERLOGGED)
                    ? Blocks.WATER.defaultBlockState()
                    : Blocks.AIR.defaultBlockState();
            level.setBlock(nodePos, replacement, Block.UPDATE_ALL);
        }
    }

    private void addToChunkBuckets(@NotNull Source source) {
        int minCx = source.box.minX() >> 4;
        int maxCx = source.box.maxX() >> 4;
        int minCz = source.box.minZ() >> 4;
        int maxCz = source.box.maxZ() >> 4;
        for (int cx = minCx; cx <= maxCx; cx++) {
            for (int cz = minCz; cz <= maxCz; cz++) {
                long key = ChunkPos.asLong(cx, cz);
                this.chunkBuckets.computeIfAbsent(key, k -> new ArrayList<>()).add(source);
            }
        }
    }

    private void removeFromChunkBuckets(@NotNull Source source) {
        int minCx = source.box.minX() >> 4;
        int maxCx = source.box.maxX() >> 4;
        int minCz = source.box.minZ() >> 4;
        int maxCz = source.box.maxZ() >> 4;
        for (int cx = minCx; cx <= maxCx; cx++) {
            for (int cz = minCz; cz <= maxCz; cz++) {
                long key = ChunkPos.asLong(cx, cz);
                List<Source> bucket = this.chunkBuckets.get(key);
                if (bucket != null) {
                    bucket.remove(source);
                    if (bucket.isEmpty()) {
                        this.chunkBuckets.remove(key);
                    }
                }
            }
        }
    }

    private static int maxOwnedLevel(@NotNull Map<BlockPos, Integer> owners) {
        int max = 0;
        for (int level : owners.values()) {
            if (level > max) {
                max = level;
            }
        }
        return max;
    }

    private static @NotNull BoundingBox computeBoundingBox(@NotNull BlockPos origin, @NotNull Light light) {
        int r = (int) Math.ceil(Math.min(light.radius(), MAX_RADIUS));
        int hx = r;
        int hy = r;
        int hz = r;
        if (light.area() != null) {
            hx = Math.max(hx, (int) Math.ceil(light.area().width() * 0.5));
            hy = Math.max(hy, (int) Math.ceil(light.area().height() * 0.5));
            hz = Math.max(hz, (int) Math.ceil(light.area().depth() * 0.5));
        }
        hx = Math.min(hx, MAX_RADIUS);
        hy = Math.min(hy, MAX_RADIUS);
        hz = Math.min(hz, MAX_RADIUS);
        return new BoundingBox(
                origin.getX() - hx,
                origin.getY() - hy,
                origin.getZ() - hz,
                origin.getX() + hx,
                origin.getY() + hy,
                origin.getZ() + hz
        );
    }

    private static @NotNull Map<BlockPos, Integer> computeNodes(
            @NotNull ServerLevel level,
            @NotNull BlockPos origin,
            @NotNull Light light
    ) {
        int maxEmission = MinecraftLight.toIntensityEmission(light);
        if (maxEmission <= 0) {
            return Map.of();
        }
        double effectiveRadius = Math.min(light.radius(), MAX_RADIUS);
        Map<BlockPos, Integer> nodes = new HashMap<>();

        if (light.cone() != null) {
            computeConeNodes(level, origin, light, light.cone(), maxEmission, effectiveRadius, nodes);
        } else if (light.area() != null) {
            computeAreaNodes(level, origin, light, light.area(), maxEmission, effectiveRadius, nodes);
        } else {
            computePointNodes(level, origin, light, maxEmission, effectiveRadius, nodes);
        }
        return nodes;
    }

    private static void computeConeNodes(
            @NotNull ServerLevel level,
            @NotNull BlockPos origin,
            @NotNull Light light,
            @NotNull Light.Cone cone,
            int maxEmission,
            double effectiveRadius,
            @NotNull Map<BlockPos, Integer> nodes
    ) {
        int r = (int) Math.ceil(effectiveRadius);
        double cosOuter = Math.cos(cone.outerAngle());
        double cosInner = Math.cos(cone.innerAngle());
        int step = r <= 12 ? 2 : 3;

        // Place a primary node along the cone axis so the beam starts immediately in front of the source.
        int leadX = Math.round(cone.dirX());
        int leadY = Math.round(cone.dirY());
        int leadZ = Math.round(cone.dirZ());
        if (leadX != 0 || leadY != 0 || leadZ != 0) {
            BlockPos lead = origin.offset(leadX, leadY, leadZ);
            if (canPlaceNode(level, lead) && (!light.shadows() || hasLineOfSight(level, origin, lead))) {
                int leadLevel = targetLevel(1.0, effectiveRadius, maxEmission, light.falloff());
                if (leadLevel > 0) {
                    nodes.put(lead, leadLevel);
                }
            }
        }

        for (int dx = -r; dx <= r; dx += step) {
            for (int dy = -r; dy <= r; dy += step) {
                for (int dz = -r; dz <= r; dz += step) {
                    if (dx == 0 && dy == 0 && dz == 0) {
                        continue;
                    }
                    double dist = Math.sqrt((double) dx * dx + (double) dy * dy + (double) dz * dz);
                    if (dist > effectiveRadius) {
                        continue;
                    }
                    double dot = (dx * cone.dirX() + dy * cone.dirY() + dz * cone.dirZ()) / dist;
                    if (dot < cosOuter) {
                        continue;
                    }
                    double angleFactor = 1.0;
                    if (cosInner > cosOuter && dot < cosInner) {
                        angleFactor = (dot - cosOuter) / (cosInner - cosOuter);
                    }
                    int base = targetLevel(dist, effectiveRadius, maxEmission, light.falloff());
                    int nodeLevel = Math.clamp((int) Math.round(base * angleFactor), 0, 15);
                    if (nodeLevel <= 0) {
                        continue;
                    }
                    BlockPos pos = origin.offset(dx, dy, dz);
                    if (!canPlaceNode(level, pos)) {
                        continue;
                    }
                    if (light.shadows() && !hasLineOfSight(level, origin, pos)) {
                        continue;
                    }
                    nodes.merge(pos, nodeLevel, Math::max);
                }
            }
        }
    }

    private static void computeAreaNodes(
            @NotNull ServerLevel level,
            @NotNull BlockPos origin,
            @NotNull Light light,
            @NotNull Light.Area area,
            int maxEmission,
            double effectiveRadius,
            @NotNull Map<BlockPos, Integer> nodes
    ) {
        int hx = Math.min(MAX_RADIUS, (int) Math.floor(area.width() * 0.5));
        int hy = Math.min(MAX_RADIUS, (int) Math.floor(area.height() * 0.5));
        int hz = Math.min(MAX_RADIUS, (int) Math.floor(area.depth() * 0.5));
        int areaStep = Math.max(1, Math.min(3, maxEmission / 4));

        for (int dx = -hx; dx <= hx; dx += areaStep) {
            for (int dy = -hy; dy <= hy; dy += areaStep) {
                for (int dz = -hz; dz <= hz; dz += areaStep) {
                    if (dx == 0 && dy == 0 && dz == 0) {
                        continue;
                    }
                    BlockPos pos = origin.offset(dx, dy, dz);
                    if (!canPlaceNode(level, pos)) {
                        continue;
                    }
                    if (light.shadows() && !hasLineOfSight(level, origin, pos)) {
                        continue;
                    }
                    nodes.put(pos, maxEmission);
                }
            }
        }
        if (effectiveRadius > maxEmission || !light.falloff().equals(FloatCurve.linear(1.0F, 0.0F)) || !light.shadows()) {
            computePointNodes(level, origin, light, maxEmission, effectiveRadius, nodes);
        }
    }

    private static void computePointNodes(
            @NotNull ServerLevel level,
            @NotNull BlockPos origin,
            @NotNull Light light,
            int maxEmission,
            double effectiveRadius,
            @NotNull Map<BlockPos, Integer> nodes
    ) {
        int r = (int) Math.ceil(effectiveRadius);
        int step = light.falloff().keys().size() == 1
                ? Math.max(3, Math.min(6, maxEmission / 2))
                : Math.max(3, Math.min(8, (int) Math.ceil(effectiveRadius / 4.0)));

        for (int dx = -r; dx <= r; dx += step) {
            for (int dy = -r; dy <= r; dy += step) {
                for (int dz = -r; dz <= r; dz += step) {
                    if (dx == 0 && dy == 0 && dz == 0) {
                        continue;
                    }
                    double dist = Math.sqrt((double) dx * dx + (double) dy * dy + (double) dz * dz);
                    if (dist > effectiveRadius) {
                        continue;
                    }
                    int nodeLevel = targetLevel(dist, effectiveRadius, maxEmission, light.falloff());
                    if (nodeLevel <= 0) {
                        continue;
                    }
                    BlockPos pos = origin.offset(dx, dy, dz);
                    if (!canPlaceNode(level, pos)) {
                        continue;
                    }
                    if (light.shadows() && !hasLineOfSight(level, origin, pos)) {
                        continue;
                    }
                    nodes.merge(pos, nodeLevel, Math::max);
                }
            }
        }
    }

    private static int targetLevel(double dist, double radius, int maxEmission, @NotNull FloatCurve falloff) {
        if (dist > radius) {
            return 0;
        }
        float factor = falloff.sample((float) (dist / (radius + 1.0)));
        return Math.clamp(Math.round(maxEmission * factor), 0, maxEmission);
    }

    private static boolean canPlaceNode(@NotNull ServerLevel level, @NotNull BlockPos pos) {
        if (!level.isLoaded(pos) || level.isOutsideBuildHeight(pos)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        return state.isAir()
                || state.getBlock() instanceof NexoLightBlock
                || (state.is(Blocks.WATER) && state.getFluidState().isSource());
    }

    private static boolean hasLineOfSight(@NotNull ServerLevel level, @NotNull BlockPos origin, @NotNull BlockPos target) {
        int dx = target.getX() - origin.getX();
        int dy = target.getY() - origin.getY();
        int dz = target.getZ() - origin.getZ();
        int steps = Math.max(Math.abs(dx), Math.max(Math.abs(dy), Math.abs(dz))) * 2;
        if (steps <= 1) {
            return true;
        }
        double sx = origin.getX() + 0.5;
        double sy = origin.getY() + 0.5;
        double sz = origin.getZ() + 0.5;
        double stepX = (double) dx / steps;
        double stepY = (double) dy / steps;
        double stepZ = (double) dz / steps;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int i = 1; i < steps; i++) {
            int x = (int) Math.floor(sx + stepX * i);
            int y = (int) Math.floor(sy + stepY * i);
            int z = (int) Math.floor(sz + stepZ * i);
            if ((x == origin.getX() && y == origin.getY() && z == origin.getZ())
                    || (x == target.getX() && y == target.getY() && z == target.getZ())) {
                continue;
            }
            cursor.set(x, y, z);
            if (!level.isLoaded(cursor)) {
                return false;
            }
            BlockState state = level.getBlockState(cursor);
            if (state.getLightBlock(level, cursor) >= 15) {
                return false;
            }
        }
        return true;
    }

    private static final class Source {

        private final @NotNull BlockPos pos;
        private @NotNull Block block;
        private @NotNull NexoLightBlock lightBlock;
        private @NotNull Light light;
        private @NotNull BoundingBox box;
        private final @NotNull Map<BlockPos, Integer> nodes = new HashMap<>();

        private Source(
                @NotNull BlockPos pos,
                @NotNull Block block,
                @NotNull NexoLightBlock lightBlock,
                @NotNull Light light,
                @NotNull BoundingBox box
        ) {
            this.pos = pos;
            this.block = block;
            this.lightBlock = lightBlock;
            this.light = light;
            this.box = box;
        }

    }

}
