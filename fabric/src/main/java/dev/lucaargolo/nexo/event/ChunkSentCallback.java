package dev.lucaargolo.nexo.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ChunkSentCallback {

    Event<ChunkSentCallback> EVENT = EventFactory.createArrayBacked(ChunkSentCallback.class, listeners -> (player, chunk) -> {
        for (ChunkSentCallback listener : listeners) {
            listener.onChunkSent(player, chunk);
        }
    });

    void onChunkSent(@NotNull ServerPlayer player, @NotNull LevelChunk chunk);

}
