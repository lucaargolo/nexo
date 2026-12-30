package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.NotNull;

public final class FabricMinecraftPlatformImpl extends MinecraftPlatformImpl {

    public FabricMinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public @NotNull String loader() {
        return "Fabric";
    }

    @Override
    public @NotNull String loaderVersion() {
        return FabricLoader.getInstance().getModContainer("fabricloader")
                .map(container -> container.getMetadata().getVersion().getFriendlyString())
                .orElse("unknown");
    }

}
