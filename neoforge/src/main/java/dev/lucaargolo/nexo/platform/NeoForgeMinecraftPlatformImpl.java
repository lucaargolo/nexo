package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import net.neoforged.fml.ModList;
import org.jetbrains.annotations.NotNull;

public final class NeoForgeMinecraftPlatformImpl extends MinecraftPlatformImpl {

    public NeoForgeMinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public @NotNull String loader() {
        return "NeoForge";
    }

    @Override
    public @NotNull String loaderVersion() {
        return ModList.get().getModContainerById("neoforge")
                .map(container -> container.getModInfo().getVersion().toString())
                .orElse("unknown");
    }

}
