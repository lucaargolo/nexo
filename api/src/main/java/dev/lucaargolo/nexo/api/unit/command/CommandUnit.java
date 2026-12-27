package dev.lucaargolo.nexo.api.unit.command;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase.Node;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@ApiStatus.NonExtendable
public abstract class CommandUnit extends Unit<CommandBase> implements SideProvider {

    private final @Nullable Node node;
    private final @NotNull List<@NotNull Node> path = new ArrayList<>();
    private final @NotNull String input;
    private final @NotNull Map<@NotNull String, @NotNull Object> arguments = new LinkedHashMap<>();

    @ApiStatus.Internal
    protected CommandUnit(
            @NotNull Nexo nexo,
            @NotNull CommandBase feature,
            @Nullable Node node,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(nexo, feature, feature.role());
        this.node = node;
        this.input = Objects.requireNonNull(input, "input");
        this.arguments.putAll(Objects.requireNonNull(arguments, "arguments"));
        if (node != null) {
            if (!findPath(feature.root(), node, this.path)) {
                this.path.add(node);
            }
        } else {
            this.path.add(feature.root());
        }
    }

    protected CommandUnit(@NotNull Nexo nexo, @NotNull CommandBase feature, @Nullable Node node, @NotNull String input) {
        this(nexo, feature, node, input, Map.of());
    }

    protected CommandUnit(@NotNull Nexo nexo, @NotNull CommandBase feature, @NotNull String input) {
        this(nexo, feature, null, input, Map.of());
    }

    public @Nullable Node node() {
        return node;
    }

    public @NotNull List<@NotNull Node> path() {
        return Collections.unmodifiableList(path);
    }

    public @NotNull String input() {
        return input;
    }

    @Override
    public @NotNull Side side() {
        return feature.side();
    }

    public abstract @Nullable EntityUnit entity();

    public abstract @Nullable WorldUnit world();

    public <T> @NotNull T argument(@NotNull String name, @NotNull DataBase<T> data) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(data, "data");
        Object argument = arguments.get(name);
        if (argument == null) {
            throw new IllegalArgumentException("Argument '" + name + "' is not available in this command");
        }
        String text = argument instanceof String string ? string : argument.toString();
        return data.fromString(text).orElseThrow(() -> new IllegalStateException("Invalid value for argument '" + name + "': " + text));
    }

    public abstract void send(@NotNull Text text);

    private static boolean findPath(@NotNull Node current, @NotNull Node target, @NotNull List<@NotNull Node> path) {
        path.add(current);
        if (current.equals(target)) {
            return true;
        }
        for (Node child : current.children()) {
            if (findPath(child, target, path)) {
                return true;
            }
        }
        path.removeLast();
        return false;
    }

}
