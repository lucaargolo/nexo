package dev.lucaargolo.nexo.unit.command;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.render.font.MinecraftText;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class NeoForgeMinecraftCommandUnit extends MinecraftCommandUnit<CommandSourceStack> {

    public NeoForgeMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull CommandSourceStack source,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(nexo, feature, node, source, input, arguments);
    }

    public NeoForgeMinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull CommandSourceStack source,
            @NotNull String input
    ) {
        super(nexo, feature, node, source, input);
    }

    @Override
    public @Nullable EntityUnit entity() {
        Entity entity = this.source.getEntity();
        return entity != null ? this.nexo.entityToUnit(entity) : null;
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.nexo.levelToUnit(this.source.getLevel());
    }

    @Override
    public void send(@NotNull Text text) {
        this.source.sendSystemMessage(MinecraftText.component(this.nexo, text));
    }

}
