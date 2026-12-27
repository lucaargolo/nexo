package dev.lucaargolo.nexo.mixin.world;

import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ImposterProtoChunk;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import net.minecraft.world.level.chunk.storage.RegionStorageInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkSerializer.class)
public abstract class ChunkSerializerMixin {

    private static final String WORLDGEN_KEY = "nexo_worldgen";

    @Inject(method = "write", at = @At("RETURN"))
    private static void nexo$writeWorldGen(ServerLevel level, ChunkAccess chunk, CallbackInfoReturnable<CompoundTag> cir) {
        ChunkAccess target = chunk instanceof ImposterProtoChunk imposter ? imposter.getWrapped() : chunk;
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) target).nexo$getWorldGen();
        if (store != null && store.hasBlocks()) {
            cir.getReturnValue().put(WORLDGEN_KEY, store.toTag());
        }
    }

    @Inject(method = "read", at = @At("RETURN"))
    private static void nexo$readWorldGen(
            ServerLevel level,
            PoiManager poiManager,
            RegionStorageInfo regionStorageInfo,
            ChunkPos pos,
            CompoundTag tag,
            CallbackInfoReturnable<ProtoChunk> cir
    ) {
        if (tag.contains(WORLDGEN_KEY, Tag.TAG_COMPOUND)) {
            ChunkWorldGenStore store = ChunkWorldGenStore.fromTag(level.holderLookup(Registries.BLOCK), tag.getCompound(WORLDGEN_KEY));
            if (store != null) {
                ProtoChunk result = cir.getReturnValue();
                ChunkAccess target = result instanceof ImposterProtoChunk imposter ? imposter.getWrapped() : result;
                ((ChunkWorldGenMixed) target).nexo$setWorldGen(store);
            }
        }
    }

}
