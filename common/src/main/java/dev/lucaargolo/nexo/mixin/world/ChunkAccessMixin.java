package dev.lucaargolo.nexo.mixin.world;

import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ChunkAccess.class)
public abstract class ChunkAccessMixin implements ChunkWorldGenMixed {

    @Unique
    private @Nullable ChunkWorldGenStore nexo$worldGen;
    @Unique
    private boolean nexo$restoring;

    @Override
    public @Nullable ChunkWorldGenStore nexo$getWorldGen() {
        return this.nexo$worldGen;
    }

    @Override
    public @NotNull ChunkWorldGenStore nexo$getOrCreateWorldGen() {
        if (this.nexo$worldGen == null) {
            this.nexo$worldGen = new ChunkWorldGenStore();
        }
        return this.nexo$worldGen;
    }

    @Override
    public void nexo$setWorldGen(@Nullable ChunkWorldGenStore store) {
        this.nexo$worldGen = store;
    }

    @Override
    public boolean nexo$isRestoring() {
        return this.nexo$restoring;
    }

    @Override
    public void nexo$setRestoring(boolean restoring) {
        this.nexo$restoring = restoring;
    }

}
