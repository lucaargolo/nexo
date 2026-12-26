package dev.lucaargolo.nexo;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.unit.command.ClientFabricMinecraftCommandUnit;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public class ClientFabricMinecraftCommandHandler extends FabricMinecraftCommandHandler {

    private CommandDispatcher<FabricClientCommandSource> dispatcher;

    public ClientFabricMinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public <S> void registerClient(@NotNull CommandDispatcher<S> dispatcher) {
        this.dispatcher = Nexo.<CommandDispatcher<FabricClientCommandSource>>type(CommandDispatcher.class).cast(dispatcher);
        super.registerClient(dispatcher);
    }

    @Override
    public int executeClient(@NotNull CommandUnit unit, @NotNull String input) {
        FabricClientCommandSource source = ((FabricClientCommandSource) ((ClientFabricMinecraftCommandUnit<?>) unit).get());
        try {
            return this.dispatcher.execute(input, source);
        } catch (CommandSyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}
