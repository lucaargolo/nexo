package dev.lucaargolo.nexo.feature.world.structure;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.util.Orientation;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.SplittableRandom;

public final class NexoStructurePiece extends StructurePiece {

    private final @NotNull NexoMinecraft nexo;
    private final ResourceLocation id;
    private final BlockPos origin;
    private final Orientation rotation;
    private final long seed;

    public NexoStructurePiece(
            @NotNull NexoMinecraft nexo,
            ResourceLocation id,
            BlockPos origin,
            Vector3i size,
            Orientation rotation,
            long seed
    ) {
        super(nexo.getBuiltinHandler().structurePieceType(), 0, bounds(origin, size, rotation));
        this.nexo = nexo;
        this.id = id;
        this.origin = origin;
        this.rotation = rotation;
        this.seed = seed;
    }

    private NexoStructurePiece(@NotNull NexoMinecraft nexo, CompoundTag tag) {
        super(nexo.getBuiltinHandler().structurePieceType(), tag);
        this.nexo = nexo;
        this.id = ResourceLocation.parse(tag.getString("Definition"));
        this.origin = BlockPos.of(tag.getLong("Origin"));
        this.rotation = Orientation.valueOf(tag.getString("Rotation"));
        this.seed = tag.getLong("Seed");
    }

    @Override
    public void postProcess(
            WorldGenLevel level,
            StructureManager manager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox chunkBounds,
            ChunkPos chunk,
            BlockPos pos
    ) {
        if (!boundingBox.intersects(chunkBounds)) {
            return;
        }
        BoundingBox clip = new BoundingBox(
                Math.max(boundingBox.minX(), chunkBounds.minX()),
                Math.max(boundingBox.minY(), chunkBounds.minY()),
                Math.max(boundingBox.minZ(), chunkBounds.minZ()),
                Math.min(boundingBox.maxX(), chunkBounds.maxX()),
                Math.min(boundingBox.maxY(), chunkBounds.maxY()),
                Math.min(boundingBox.maxZ(), chunkBounds.maxZ())
        );
        var world = this.nexo.generationToUnit(level, clip);
        MinecraftStructure.resolve(id).generate(world, new Vector3i(origin.getX(), origin.getY(), origin.getZ()), rotation, new SplittableRandom(seed));
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putString("Definition", id.toString());
        tag.putLong("Origin", origin.asLong());
        tag.putString("Rotation", rotation.name());
        tag.putLong("Seed", seed);
    }

    public static @NotNull StructurePieceType type(@NotNull NexoMinecraft nexo) {
        return (context, tag) -> new NexoStructurePiece(nexo, tag);
    }

    private static BoundingBox bounds(BlockPos origin, Vector3i size, Orientation rotation) {
        Vector3i end = StructureBase.offset(new Vector3i(origin.getX(), origin.getY(), origin.getZ()), size.x - 1, size.y - 1, size.z - 1, rotation);
        return BoundingBox.fromCorners(origin, new BlockPos(end.x, end.y, end.z));
    }

}
