package dev.lucaargolo.nexo.mixin.world;

import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.mixed.ExtendedLightMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.ProtoChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {

    @Inject(method = "<init>(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/chunk/ProtoChunk;Lnet/minecraft/world/level/chunk/LevelChunk$PostLoadProcessor;)V", at = @At("TAIL"))
    private void nexo$copyWorldGenFromProto(ServerLevel level, ProtoChunk chunk, LevelChunk.PostLoadProcessor postLoad, CallbackInfo ci) {
        ((ChunkWorldGenMixed) this).nexo$setWorldGen(((ChunkWorldGenMixed) chunk).nexo$getWorldGen());
    }

    @Inject(method = "setBlockState", at = @At("HEAD"))
    private void nexo$invalidateWorldGenBlock(BlockPos pos, BlockState state, boolean isMoving, CallbackInfoReturnable<BlockState> cir) {
        ChunkWorldGenMixed mixed = (ChunkWorldGenMixed) this;
        if (mixed.nexo$isRestoring()) {
            return;
        }
        ChunkWorldGenStore store = mixed.nexo$getWorldGen();
        if (store != null && store.contains(pos)) {
            BlockState previous = ((LevelChunk) (Object) this).getBlockState(pos);
            if (!previous.is(state.getBlock())) {
                store.remove(pos);
            }
        }
    }

    @Inject(method = "setBlockState", at = @At("RETURN"))
    private void nexo$notifyExtendedLightChange(BlockPos pos, BlockState state, boolean isMoving, CallbackInfoReturnable<BlockState> cir) {
        if (cir.getReturnValue() != null && ((LevelChunk) (Object) this).getLevel() instanceof ServerLevel serverLevel) {
            ((ExtendedLightMixed) serverLevel).nexo$lightTracker().onBlockChanged(pos);
        }
    }

}
