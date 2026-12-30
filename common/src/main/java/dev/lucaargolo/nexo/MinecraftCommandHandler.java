package dev.lucaargolo.nexo;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ParsedCommandNode;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.command.MinecraftCommand;
import dev.lucaargolo.nexo.unit.command.MinecraftCommandUnit;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.MinecraftServer;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public abstract class MinecraftCommandHandler {

    private final @NotNull NexoMinecraft nexo;

    private final @NotNull Set<String> roots = ConcurrentHashMap.newKeySet();

    public MinecraftCommandHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public final int execute(@NotNull MinecraftCommand command, @NotNull CommandUnit unit) {
        String input = unit.input().trim();
        if (input.startsWith("/")) {
            input = input.substring(1).trim();
        }
        String rootLiteral = command.root().literal();
        if (rootLiteral != null && !input.startsWith(rootLiteral + " ") && !input.equals(rootLiteral)) {
            input = rootLiteral + " " + input;
        }
        if (command.side().isClient()) {
            return this.executeClient(unit, input);
        } else {
            return this.executeServer(unit, input);
        }
    }

    public final void registerServer(@NotNull CommandDispatcher<CommandSourceStack> dispatcher) {
        register(dispatcher, Side.SERVER);
    }

    public <S> void registerClient(@NotNull CommandDispatcher<S> dispatcher) {
        register(dispatcher, Side.CLIENT);
    }

    public final int executeServer(@NotNull CommandUnit unit, @NotNull String input) {
        MinecraftServer server = this.nexo.getServer();
        if (server == null) {
            throw new IllegalStateException("Cannot execute server Minecraft command '" + input + "' without a running server");
        }
        CommandDispatcher<CommandSourceStack> dispatcher = server.getCommands().getDispatcher();
        CommandSourceStack source = ((CommandSourceStack) ((MinecraftCommandUnit<?>) unit).get());
        try {
            return dispatcher.execute(input, source);
        } catch (CommandSyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract int executeClient(@NotNull CommandUnit unit, @NotNull String input);

    protected <S> void register(@NotNull CommandDispatcher<S> dispatcher, @NotNull Side side) {
        for (CommandNode<S> node : dispatcher.getRoot().getChildren()) {
            String name = node.getName();
            if (this.roots.contains(name)) {
                continue;
            }
            Location location;
            try {
                location = Location.parse(name);
            } catch (IllegalArgumentException exception) {
                location = Location.of("minecraft", name);
            }
            CommandBase existing = MinecraftFeature.COMMAND.lookup(location);
            if (existing != null) {
                continue;
            }
            MinecraftCommand command = new MinecraftCommand(this.nexo, location, node, side);
            MinecraftFeature.COMMAND.index(command);
            this.nexo.getRegistryHandler().emitFeatureRegistered(command);
        }
        List<CommandBase> commands = new ArrayList<>(MinecraftFeature.COMMAND.values());
        commands.sort(Comparator
                .<CommandBase, Integer>comparing(command -> (command.root().requirement() != null || command.root().executor() != null) ? 0 : 1)
                .thenComparing(command -> command.location().toString()));
        for (CommandBase command : commands) {
            if (MinecraftFeature.isMinecraft(command)) {
                continue;
            }
            if (command.side() != side) {
                continue;
            }
            String root = Objects.requireNonNull(command.root().literal(), "Command root is not a literal");
            LiteralArgumentBuilder<S> builder = compileRoot(command, command.root());
            CommandNode<S> existing = dispatcher.getRoot().getChild(root);
            if (existing == null) {
                dispatcher.register(builder);
                this.roots.add(root);
                continue;
            }
            if (!(existing instanceof LiteralCommandNode<?>)) {
                throw new IllegalStateException("Cannot merge " + command.location() + ": command root '" + root + "' is not a literal");
            }
            if (command.root().requirement() != null || command.root().executor() != null) {
                throw new IllegalStateException("Cannot merge " + command.location() + ": existing command root '" + root + "' cannot be reconfigured");
            }
            LiteralCommandNode<S> extension = builder.build();
            boolean hasArgument = existing.getChildren().stream().anyMatch(ArgumentCommandNode.class::isInstance);
            for (CommandNode<S> child : extension.getChildren()) {
                if (existing.getChild(child.getName()) != null) {
                    throw new IllegalStateException("Cannot merge " + command + ": command path '" + existing.getName() + " " + child.getName() + "' already exists");
                }
                if (hasArgument && child instanceof ArgumentCommandNode<?, ?>) {
                    throw new IllegalStateException("Cannot merge " + command + ": command root '" + existing.getName() + "' already has an argument branch");
                }
            }
            for (CommandNode<S> child : extension.getChildren()) {
                existing.addChild(child);
            }
        }
    }

    private <S> @NotNull LiteralArgumentBuilder<S> compileRoot(@NotNull CommandBase command, @NotNull CommandBase.Node node) {
        LiteralArgumentBuilder<S> builder = LiteralArgumentBuilder.literal(Objects.requireNonNull(node.literal(), "Command root is not a literal"));
        compileNode(command, node, builder);
        return builder;
    }

    private <S> @NotNull ArgumentBuilder<S, ?> compile(@NotNull CommandBase command, @NotNull CommandBase.Node node) {
        ArgumentBuilder<S, ?> builder;
        if (node.isLiteral()) {
            builder = LiteralArgumentBuilder.literal(Objects.requireNonNull(node.literal()));
        } else {
            String name = Objects.requireNonNull(node.argumentName(), "Command argument has no name");
            var argumentIdentity = Objects.requireNonNull(node.argument(), "Command node is neither a literal nor an argument");
            DataBase<?> argument = argumentIdentity.orElse(null);
            RequiredArgumentBuilder<S, String> required = RequiredArgumentBuilder.argument(name, StringArgumentType.string());
            if (argument instanceof DataBase.Constrained<?> constrained) {
                required.suggests((context, suggestions) -> {
                    List<String> values = constrained.stringValues().toList();
                    return SharedSuggestionProvider.suggest(values, suggestions);
                });
            }
            builder = required;
        }
        compileNode(command, node, builder);
        return builder;
    }

    private <S> void compileNode(@NotNull CommandBase command, @NotNull CommandBase.Node node, @NotNull ArgumentBuilder<S, ?> builder) {
        if (node.requirement() != null) {
            builder.requires(source -> Objects.requireNonNull(node.requirement()).test(this.nexo.commandToUnit(command, node, source, "").entity()));
        }
        if (node.executor() != null) {
            builder.executes(context -> {
                Map<String, Object> arguments = new LinkedHashMap<>();
                CommandContext<S> current = context;
                while (current != null) {
                    for (ParsedCommandNode<S> parsedNode : current.getNodes()) {
                        if (parsedNode.getNode() instanceof ArgumentCommandNode<S, ?> argumentNode) {
                            String name = argumentNode.getName();
                            try {
                                arguments.put(name, current.getArgument(name, Object.class));
                            } catch (IllegalArgumentException ignored) {}
                        }
                    }
                    current = current.getChild();
                }
                S source = Objects.requireNonNull(context.getSource(), "Command source");
                CommandUnit unit = this.nexo.commandToUnit(command, node, source, context.getInput(), arguments);
                return command.execute(unit);
            });
        }
        for (CommandBase.Node child : node.children()) {
            builder.then(compile(command, child));
        }
    }

}
