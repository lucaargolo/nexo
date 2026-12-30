package dev.lucaargolo.nexo.api.feature.command;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public abstract class CommandBase extends Feature<CommandBase, CommandUnit> implements SideProvider, Command {

    private final @NotNull Node root;
    private final @NotNull Side side;

    protected CommandBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role, @NotNull Node root, @NotNull Side side) {
        super(identity, role);
        this.root = Objects.requireNonNull(root, "root");
        this.side = Objects.requireNonNull(side, "side");
        if (!root.isLiteral()) {
            throw new IllegalArgumentException("Command root must be a literal");
        }
        validate(root, Set.of());
    }

    protected CommandBase(@NotNull Feature.Identity<?> identity, @NotNull Node root, @NotNull Side side) {
        this(identity, () -> null, root, side);
    }

    public @NotNull Node root() {
        return root;
    }

    @Override
    public @NotNull Side side() {
        return side;
    }

    @Override
    public final @NotNull Type<CommandBase, CommandUnit> type() {
        return Type.COMMAND;
    }

    @Override
    public int execute(@NotNull CommandUnit command) {
        Objects.requireNonNull(command, "command");
        if (command.feature() != this) {
            throw new IllegalArgumentException("Command unit belongs to " + command.feature() + ", not " + this);
        }
        Node node = command.node();
        if (node == null) {
            throw new IllegalArgumentException("Command input '" + command.input() + "' does not match command '" + root.literal() + "'");
        }
        for (Node step : command.path()) {
            if (step.requirement() != null && !step.requirement().test(command.entity())) {
                throw new IllegalStateException("Command requirement was not met for entity: " + command.entity());
            }
        }
        Function<@NotNull CommandUnit, @NotNull Integer> executor = node.executor();
        if (executor == null) {
            throw new IllegalStateException("Command node is not executable");
        }
        return executor.apply(command);
    }

    private static void validate(@NotNull Node node, @NotNull Set<@NotNull String> inheritedArguments) {
        Set<String> arguments = inheritedArguments;
        if (!node.isLiteral()) {
            String name = Objects.requireNonNull(node.argumentName());
            Set<String> extended = new HashSet<>(inheritedArguments);
            if (!extended.add(name)) {
                throw new IllegalArgumentException("Command argument name '" + name + "' is already used in this command path");
            }
            arguments = Set.copyOf(extended);
        }
        for (Node child : node.children()) {
            validate(child, arguments);
        }
    }

    private static void validateName(@NotNull String name, @NotNull String description) {
        if (name.isBlank() || name.chars().anyMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException(description + " must be non-empty and contain no whitespace: '" + name + "'");
        }
    }

    public record Node(
            @Nullable String literal,
            @Nullable String argumentName,
            @Nullable Feature.Identity<? extends DataBase<?>> argument,
            @Nullable Predicate<@Nullable EntityUnit> requirement,
            @Nullable Function<@NotNull CommandUnit, @NotNull Integer> executor,
            @NotNull List<@NotNull Node> children
    ) {

        public Node {
            children = List.copyOf(Objects.requireNonNull(children, "children"));
            if ((literal == null) == (argument == null)) {
                throw new IllegalArgumentException("Command node must be either a literal or an argument");
            }
            if (literal != null) {
                if (argumentName != null) {
                    throw new IllegalArgumentException("Literal command node cannot have an argument name");
                }
                validateName(literal, "Command literals");
            } else {
                validateName(Objects.requireNonNull(argumentName, "Command argument has no name"), "Command argument names");
            }
            int argumentChildren = 0;
            Set<String> literalNames = new HashSet<>();
            for (Node child : children) {
                if (!child.isLiteral() && ++argumentChildren > 1) {
                    throw new IllegalArgumentException("Command node cannot have multiple argument children");
                }
                if (child.isLiteral() && !literalNames.add(child.literal())) {
                    throw new IllegalArgumentException("Duplicate literal child '" + child.literal() + "' in command node");
                }
            }
        }

        public boolean isLiteral() {
            return literal != null;
        }

    }

}
