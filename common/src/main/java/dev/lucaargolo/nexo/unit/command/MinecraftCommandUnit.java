package dev.lucaargolo.nexo.unit.command;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public abstract class MinecraftCommandUnit<S> extends CommandUnit implements MinecraftUnit<S> {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull S source;

    public MinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(nexo.minecraft(), feature, node, input, arguments);
        this.nexo = nexo;
        this.source = source;
    }

    public MinecraftCommandUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull CommandBase feature,
            @Nullable CommandBase.Node node,
            @NotNull S source,
            @NotNull String input
    ) {
        this(nexo, feature, node, source, input, Map.of());
    }

    public MinecraftCommandUnit(@NotNull NexoMinecraft nexo, @NotNull CommandBase feature, @NotNull S source, @NotNull String input) {
        this(nexo, feature, null, source, input, Map.of());
    }

    @Override
    public @NotNull S get() {
        return this.source;
    }

}
