package dev.lucaargolo.nexo.feature.packet;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;

public final class MinecraftPacket {

    public static final ResourceKey<Registry<PacketBase<?, ?>>> REGISTRY = ResourceKey.createRegistryKey(
            NexoMinecraft.rl(Location.of(Nexo.MOD_ID, "packet"))
    );

    private MinecraftPacket() {
    }

    public static @NotNull PacketBase<?, ?> register(@NotNull NexoMinecraft nexo, @NotNull PacketBase<?, ?> packet) {
        Holder<PacketBase<?, ?>> holder = nexo.getRegistryHandler().registerBuiltinFeature(REGISTRY, NexoMinecraft.rl(packet.location()), () -> packet);
        identity(packet).bind(holder);
        return packet;
    }

    public static @NotNull PacketBase<?, ?> index(@NotNull NexoMinecraft nexo, @NotNull Holder<PacketBase<?, ?>> holder) {
        PacketBase<?, ?> packet = holder.value();
        MinecraftFeature.PACKET.identifyMinecraft(nexo, packet, holder);
        return packet;
    }

    public static @NotNull PacketBase<?, ?> craft(@NotNull NexoMinecraft nexo, @NotNull PacketBase<?, ?> packet) {
        return packet;
    }

    private static @NotNull MinecraftFeature.Identity<PacketBase<?, ?>> identity(@NotNull PacketBase<?, ?> packet) {
        if (!(packet.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Packet " + packet.location() + " does not have a valid packet identity");
        }
        Class<MinecraftFeature.Identity<PacketBase<?, ?>>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
