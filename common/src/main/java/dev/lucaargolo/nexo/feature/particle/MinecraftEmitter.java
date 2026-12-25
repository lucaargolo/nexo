package dev.lucaargolo.nexo.feature.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import org.jetbrains.annotations.NotNull;

public final class MinecraftEmitter {

    private MinecraftEmitter() {
    }

    public static @NotNull EmitterBase register(@NotNull NexoMinecraft nexo, @NotNull EmitterBase emitter) {
        nexo.getParticleHandler().registerEmitter(emitter);
        return emitter;
    }

}
