package dev.lucaargolo.nexo.api.unit.command;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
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
            @NotNull Nexo.Platform platform,
            @NotNull CommandBase feature,
            @Nullable Node node,
            @NotNull String input,
            @NotNull Map<@NotNull String, ?> arguments
    ) {
        super(platform, feature, feature.role());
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

    protected CommandUnit(@NotNull Nexo.Platform platform, @NotNull CommandBase feature, @Nullable Node node, @NotNull String input) {
        this(platform, feature, node, input, Map.of());
    }

    protected CommandUnit(@NotNull Nexo.Platform platform, @NotNull CommandBase feature, @NotNull String input) {
        this(platform, feature, null, input, Map.of());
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

    public <T> @Nullable T argument(@NotNull String name, @NotNull Feature.Identity<? extends DataBase<T>> data) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(data, "data");
        DataBase<T> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        Object argument = arguments.get(name);
        if (argument == null) {
            return null;
        }
        String text = argument instanceof String string ? string : argument.toString();
        return resolved.fromString(text).orElse(null);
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
