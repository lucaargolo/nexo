package dev.lucaargolo.nexo.api.feature.command;

import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface Command {

    int execute(@NotNull CommandUnit unit);

}
