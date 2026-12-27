package dev.lucaargolo.nexo.unit.command;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.render.font.MinecraftText;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

@SideExclusive(Side.CLIENT)
public class ClientFabricMinecraftCommandUnit<S> extends FabricMinecraftCommandUnit<S> {

    public ClientFabricMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(nexo, feature, node, source, input, arguments);
    }

    public ClientFabricMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input
    ) {
        super(nexo, feature, node, source, input);
    }

    @Override
    public @Nullable EntityUnit entity() {
        if (this.source instanceof FabricClientCommandSource clientSource) {
            Entity entity = clientSource.getEntity();
            return entity != null ? this.nexo.entityToUnit(entity) : null;
        }
        return super.entity();
    }

    @Override
    public @Nullable WorldUnit world() {
        if (this.source instanceof FabricClientCommandSource clientSource) {
            return this.nexo.levelToUnit(clientSource.getWorld());
        }
        return super.world();
    }

    @Override
    public void send(@NotNull Text text) {
        if (this.source instanceof FabricClientCommandSource clientSource) {
            clientSource.sendFeedback(MinecraftText.component(this.nexo, text));
            return;
        }
        super.send(text);
    }

}
