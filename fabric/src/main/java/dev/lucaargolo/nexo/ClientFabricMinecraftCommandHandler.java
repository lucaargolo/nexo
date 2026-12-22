package dev.lucaargolo.nexo;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.unit.command.ClientFabricMinecraftCommandUnit;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public class ClientFabricMinecraftCommandHandler extends FabricMinecraftCommandHandler<FabricClientCommandSource> {

    private CommandDispatcher<FabricClientCommandSource> dispatcher;

    public ClientFabricMinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    public void registerClient(@NotNull CommandDispatcher<FabricClientCommandSource> dispatcher) {
        this.dispatcher = dispatcher;
        super.registerClient(dispatcher);
    };

    public int executeClient(@NotNull CommandUnit unit, @NotNull String input) {
        FabricClientCommandSource source = ((FabricClientCommandSource) ((ClientFabricMinecraftCommandUnit<?>) unit).get());
        try {
            return this.dispatcher.execute(input, source);
        } catch (CommandSyntaxException e) {
            throw new RuntimeException(e);
        }
    };

}
