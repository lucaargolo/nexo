package dev.lucaargolo.nexo.api.feature.packet;

import org.jetbrains.annotations.NotNull;


public interface PacketReceiver {

    static @NotNull PacketReceiver server() {
        return Endpoint.SERVER;
    }

    enum Endpoint implements PacketReceiver {
        SERVER
    }

}
