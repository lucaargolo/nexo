package dev.lucaargolo.nexo.mixed;

import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ChunkWorldGenMixed {

    @Nullable ChunkWorldGenStore nexo$getWorldGen();

    @NotNull ChunkWorldGenStore nexo$getOrCreateWorldGen();

    void nexo$setWorldGen(@Nullable ChunkWorldGenStore store);

    boolean nexo$isRestoring();

    void nexo$setRestoring(boolean restoring);

}
