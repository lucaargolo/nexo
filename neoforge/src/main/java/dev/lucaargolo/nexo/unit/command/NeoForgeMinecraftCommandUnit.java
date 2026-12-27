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
        if (this.source instanceof CommandSourceStack stack) {
            Entity entity = stack.getEntity();
            return entity != null ? this.nexo.entityToUnit(entity) : null;
        }
        return null;
    }

    @Override
    public @Nullable WorldUnit world() {
        if (this.source instanceof CommandSourceStack stack) {
            return this.nexo.levelToUnit(stack.getLevel());
        }
        return null;
    }

    @Override
    public void send(@NotNull Text text) {
        if (this.source instanceof CommandSourceStack stack) {
            stack.sendSystemMessage(MinecraftText.component(this.nexo, text));
        }
    }

}
