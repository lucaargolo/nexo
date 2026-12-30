package dev.lucaargolo.nexo.api.feature.command;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class SimpleCommand extends CommandBase {

    private SimpleCommand(@NotNull Identity<?> identity, @NotNull Supplier<Role> role, @NotNull Node root, @NotNull Side side) {
        super(identity, role, root, side);
    }

    public static @NotNull Builder server(@NotNull String literal) {
        return root(Side.SERVER, literal);
    }

    public static @NotNull Builder client(@NotNull String literal) {
        return root(Side.CLIENT, literal);
    }

    private static @NotNull Builder root(@NotNull Side side, @NotNull String literal) {
        return new Builder(Objects.requireNonNull(literal, "literal"), null, null, side);
    }

    public static final class Builder {

        private final @Nullable String literal;
        private final @Nullable String argumentName;
        private final @Nullable Identity<? extends DataBase<?>> argument;
        private final @Nullable Side side;
        private @Nullable Builder parent;
        private final @NotNull List<@NotNull Builder> children = new ArrayList<>();
        private @Nullable Predicate<@Nullable EntityUnit> requirement;
        private @Nullable Function<@NotNull CommandUnit, @NotNull Integer> executor;
        private @NotNull Supplier<Role> role = () -> null;

        private Builder(@Nullable String literal, @Nullable String argumentName, @Nullable Identity<? extends DataBase<?>> argument, @Nullable Side side) {
            this.literal = literal;
            this.argumentName = argumentName;
            this.argument = argument;
            this.side = side;
        }

        public @NotNull Builder literal(@NotNull String literal) {
            return child(new Builder(Objects.requireNonNull(literal, "literal"), null, null, null));
        }

        public @Nullable Builder parent() {
            return parent;
        }

        public @NotNull Builder role(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
            return this;
        }

        public @NotNull Builder literal(@NotNull String literal, @NotNull Consumer<@NotNull Builder> branch) {
            Objects.requireNonNull(branch, "branch").accept(literal(literal));
            return this;
        }

        public <T> @NotNull Builder argument(@NotNull String name, @NotNull Identity<? extends DataBase<T>> data) {
            return child(new Builder(null, Objects.requireNonNull(name, "name"), Objects.requireNonNull(data, "data"), null));
        }

        public <T> @NotNull Builder argument(@NotNull String name, @NotNull Identity<? extends DataBase<T>> data, @NotNull Consumer<@NotNull Builder> branch) {
            Objects.requireNonNull(branch, "branch").accept(argument(name, data));
            return this;
        }

        public @NotNull Builder requires(@NotNull Predicate<@Nullable EntityUnit> requirement) {
            this.requirement = Objects.requireNonNull(requirement, "requirement");
            return this;
        }

        public @NotNull Builder executes(@NotNull Function<@NotNull CommandUnit, @NotNull Integer> executor) {
            this.executor = Objects.requireNonNull(executor, "executor");
            return this;
        }

        public @NotNull Builder root() {
            Builder current = this;
            while (current.parent != null) {
                current = current.parent;
            }
            return current;
        }

        public @NotNull SimpleCommand build(@NotNull Identity<?> identity) {
            Builder root = root();
            if (root.literal == null || root.side == null) {
                throw new IllegalStateException("A command root must be created with SimpleCommand.server or SimpleCommand.client");
            }
            return new SimpleCommand(identity, root.role, root.buildNode(), root.side);
        }

        private @NotNull Builder child(@NotNull Builder child) {
            child.parent = this;
            children.add(child);
            return child;
        }

        private @NotNull Node buildNode() {
            List<Node> builtChildren = new ArrayList<>(children.size());
            for (Builder child : children) {
                builtChildren.add(child.buildNode());
            }
            return new Node(literal, argumentName, argument, requirement, executor, builtChildren);
        }

    }

}
