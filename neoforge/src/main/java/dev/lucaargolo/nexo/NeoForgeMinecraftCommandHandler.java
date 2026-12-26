package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import org.jetbrains.annotations.NotNull;

public class NeoForgeMinecraftCommandHandler extends MinecraftCommandHandler {

    public NeoForgeMinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public int executeClient(@NotNull CommandUnit unit, @NotNull String input) {
        throw new IllegalStateException("Cannot execute client Minecraft command '" + input + "' without a running client");
    }

}
