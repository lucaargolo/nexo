package dev.lucaargolo.nexo.unit.command;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.commands.CommandSourceStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

@SideExclusive(Side.CLIENT)
public class ClientNeoForgeMinecraftCommandUnit extends NeoForgeMinecraftCommandUnit {

    public ClientNeoForgeMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull CommandSourceStack source,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(nexo, feature, node, source, input, arguments);
    }

    public ClientNeoForgeMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull CommandSourceStack source,
            @NotNull String input
    ) {
        super(nexo, feature, node, source, input);
    }

    @Override
    public @Nullable WorldUnit world() {
        if (this.side().isClient()) {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                return this.nexo.levelToUnit(level);
            }
        }
        return super.world();
    }

}
