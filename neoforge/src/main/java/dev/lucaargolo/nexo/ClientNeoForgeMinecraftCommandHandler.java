package dev.lucaargolo.nexo;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.unit.command.ClientNeoForgeMinecraftCommandUnit;
import net.minecraft.commands.CommandSourceStack;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public class ClientNeoForgeMinecraftCommandHandler extends NeoForgeMinecraftCommandHandler {

    private CommandDispatcher<CommandSourceStack> dispatcher;

    public ClientNeoForgeMinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public <S> void registerClient(@NotNull CommandDispatcher<S> dispatcher) {
        this.dispatcher = Nexo.<CommandDispatcher<CommandSourceStack>>type(CommandDispatcher.class).cast(dispatcher);
        super.registerClient(dispatcher);
    }

    @Override
    public int executeClient(@NotNull CommandUnit unit, @NotNull String input) {
        CommandSourceStack source = ((ClientNeoForgeMinecraftCommandUnit) unit).get();
        try {
            return this.dispatcher.execute(input, source);
        } catch (CommandSyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}
