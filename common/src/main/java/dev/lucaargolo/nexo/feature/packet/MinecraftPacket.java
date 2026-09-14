package dev.lucaargolo.nexo.feature.packet;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.packet.Packet;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;

public final class MinecraftPacket {

    public static final ResourceKey<Registry<Packet<?, ?>>> REGISTRY = ResourceKey.createRegistryKey(
            NexoMinecraft.rl(Location.of(NexoMinecraft.MOD_ID, "packet"))
    );

    private MinecraftPacket() {
    }

    public static @NotNull Packet<?, ?> register(@NotNull NexoMinecraft nexo, @NotNull Packet<?, ?> packet) {
        Holder<Packet<?, ?>> holder = nexo.getRegistryHandler().registerBuiltinFeature(REGISTRY, NexoMinecraft.rl(packet.location()), () -> packet);
        identity(packet).bind(holder);
        return packet;
    }

    public static @NotNull Packet<?, ?> index(@NotNull NexoMinecraft nexo, @NotNull Holder<Packet<?, ?>> holder) {
        Packet<?, ?> packet = holder.value();
        packet.identify(nexo, new MinecraftFeature.Identity<>(nexo.getRegistryHandler(), holder));
        return packet;
    }

    public static @NotNull Packet<?, ?> craft(@NotNull NexoMinecraft nexo, @NotNull Packet<?, ?> packet) {
        return packet;
    }

    private static @NotNull MinecraftFeature.Identity<Packet<?, ?>> identity(@NotNull Packet<?, ?> packet) {
        if (!(packet.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Packet " + packet.location() + " does not have a Minecraft packet identity");
        }
        Class<MinecraftFeature.Identity<Packet<?, ?>>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
