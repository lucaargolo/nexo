package dev.lucaargolo.nexo.feature.command;

import com.mojang.brigadier.tree.CommandNode;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MinecraftCommand extends CommandBase {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftCommand(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            @NotNull CommandNode<?> commandNode,
            @NotNull Side side
    ) {
        super(new Node(commandNode.getName(), null, null, null, null, List.of()), side);
        this.nexo = nexo;
        MinecraftFeature.COMMAND.identify(nexo, this, location, true);
    }

    @Override
    public int execute(@NotNull CommandUnit command) {
        return this.nexo.getCommandHandler().execute(this, command);
    }

}
