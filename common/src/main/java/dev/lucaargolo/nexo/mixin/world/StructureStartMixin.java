package dev.lucaargolo.nexo.mixin.world;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lucaargolo.nexo.mixed.WorldGenCaptureMixed;
import dev.lucaargolo.nexo.unit.world.WorldGenCapture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.PiecesContainer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(StructureStart.class)
public abstract class StructureStartMixin {

    @Shadow
    @Final
    private Structure structure;

    @WrapOperation(
            method = "placeInChunk",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/structure/StructurePiece;postProcess(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/core/BlockPos;)V"
            )
    )
    private void nexo$captureStructurePiece(
            StructurePiece piece,
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox box,
            ChunkPos chunkPos,
            BlockPos pos,
            Operation<Void> original
    ) {
        if (!(level instanceof WorldGenCaptureMixed mixed)) {
            original.call(piece, level, structureManager, generator, random, box, chunkPos, pos);
            return;
        }
        ResourceLocation id = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(this.structure);
        if (id == null) {
            original.call(piece, level, structureManager, generator, random, box, chunkPos, pos);
            return;
        }
        WorldGenCapture capture = mixed.nexo$capture();
        capture.beginStructure(id);
        try {
            original.call(piece, level, structureManager, generator, random, box, chunkPos, pos);
        } finally {
            capture.end();
        }
    }

    @WrapOperation(
            method = "placeInChunk",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/structure/Structure;afterPlace(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/StructureManager;Lnet/minecraft/world/level/chunk/ChunkGenerator;Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/ChunkPos;Lnet/minecraft/world/level/levelgen/structure/pieces/PiecesContainer;)V"
            )
    )
    private void nexo$captureStructureAfterPlace(
            Structure structure,
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox box,
            ChunkPos chunkPos,
            PiecesContainer pieces,
            Operation<Void> original
    ) {
        if (!(level instanceof WorldGenCaptureMixed mixed)) {
            original.call(structure, level, structureManager, generator, random, box, chunkPos, pieces);
            return;
        }
        ResourceLocation id = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(structure);
        if (id == null) {
            original.call(structure, level, structureManager, generator, random, box, chunkPos, pieces);
            return;
        }
        WorldGenCapture capture = mixed.nexo$capture();
        capture.beginStructure(id);
        try {
            original.call(structure, level, structureManager, generator, random, box, chunkPos, pieces);
        } finally {
            capture.end();
        }
    }

}
