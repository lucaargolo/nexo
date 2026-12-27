package dev.lucaargolo.nexo.mixin.world;

import dev.lucaargolo.nexo.mixed.WorldGenCaptureMixed;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BulkSectionAccess.class)
public abstract class BulkSectionAccessMixin {

    @Shadow
    @Final
    private LevelAccessor level;

    @Inject(method = "getSection", at = @At("RETURN"))
    private void nexo$trackSection(BlockPos pos, CallbackInfoReturnable<LevelChunkSection> cir) {
        LevelChunkSection section = cir.getReturnValue();
        if (section != null && this.level instanceof WorldGenCaptureMixed mixed && mixed.nexo$capture().isActive()) {
            ChunkAccess chunk = this.level.getChunk(pos);
            mixed.nexo$capture().trackSection(section, chunk, SectionPos.of(pos));
        }
    }

}
