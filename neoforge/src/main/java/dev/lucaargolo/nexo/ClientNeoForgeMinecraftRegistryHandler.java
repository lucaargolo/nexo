package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;

@SideExclusive(Side.CLIENT)
public class ClientNeoForgeMinecraftRegistryHandler extends NeoForgeMinecraftRegistryHandler {

    public ClientNeoForgeMinecraftRegistryHandler(NeoForgeNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public RegistryAccess localAccess() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.isSameThread()) {
            Level level = minecraft.level;
            if (level != null) {
                return level.registryAccess();
            } else {
                return RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
            }
        }
        return null;
    }
}
