package dev.lucaargolo.nexo;

import com.mojang.brigadier.CommandDispatcher;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.util.Side;
import net.minecraft.commands.CommandSourceStack;
import org.jetbrains.annotations.NotNull;

public class NeoForgeMinecraftCommandHandler extends MinecraftCommandHandler<CommandSourceStack> {

    public NeoForgeMinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    public void registerClient(@NotNull CommandDispatcher<CommandSourceStack> dispatcher) {
        register(dispatcher, Side.CLIENT);
    };

    public int executeClient(@NotNull CommandUnit unit, @NotNull String input) {
        throw new IllegalStateException("Cannot execute client Minecraft command '" + input + "' without a running client");
    };

}
