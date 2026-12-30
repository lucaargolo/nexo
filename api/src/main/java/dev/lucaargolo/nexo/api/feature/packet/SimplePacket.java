package dev.lucaargolo.nexo.api.feature.packet;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class SimplePacket<D, R extends PacketReceiver> extends PacketBase<D, R> {

    private final @NotNull BiConsumer<@NotNull PacketUnit<D, R>, @NotNull R> handler;
    private final @NotNull List<@NotNull Tag> tags;

    protected SimplePacket(
            @NotNull Identity<?> identity,
            @NotNull Supplier<Role> role,
            @NotNull Identity<? extends DataBase<D>> data,
            @NotNull Class<R> receiverType,
            @NotNull BiConsumer<@NotNull PacketUnit<D, R>, @NotNull R> handler,
            @NotNull List<@NotNull Tag> tags
    ) {
        super(identity, role, data, receiverType);
        this.handler = Objects.requireNonNull(handler, "handler");
        this.tags = List.copyOf(Objects.requireNonNull(tags, "tags"));
    }

    @Override
    public void handle(@NotNull PacketUnit<D, R> unit, @NotNull R receiver) {
        this.handler.accept(unit, receiver);
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    public static <D, R extends PacketReceiver> @NotNull SimplePacket<D, R> of(
            @NotNull Identity<?> identity,
            @NotNull Identity<? extends DataBase<D>> data,
            @NotNull Class<R> receiverType,
            @NotNull BiConsumer<@NotNull PacketUnit<D, R>, @NotNull R> handler
    ) {
        return builder(data, receiverType).handler(handler).build(identity);
    }

    public static <D, R extends PacketReceiver> @NotNull Builder<D, R> builder(@NotNull Identity<? extends DataBase<D>> data, @NotNull Class<R> receiverType) {
        return new Builder<>(data, receiverType);
    }

    public static <D> @NotNull Builder<D, PacketReceiver> builder(@NotNull Identity<? extends DataBase<D>> data) {
        return new Builder<>(data, PacketReceiver.class);
    }

    public static final class Builder<D, R extends PacketReceiver> {

        private final @NotNull Identity<? extends DataBase<D>> data;
        private final @NotNull Class<R> receiverType;
        private @NotNull Supplier<Role> role = () -> null;
        private @Nullable BiConsumer<@NotNull PacketUnit<D, R>, @NotNull R> handler;
        private final @NotNull List<@NotNull Tag> tags = new ArrayList<>();

        private Builder(@NotNull Identity<? extends DataBase<D>> data, @NotNull Class<R> receiverType) {
            this.data = Objects.requireNonNull(data, "data");
            this.receiverType = Objects.requireNonNull(receiverType, "receiverType");
        }

        public @NotNull Builder<D, R> role(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
            return this;
        }

        public @NotNull Builder<D, R> role(@NotNull Role role) {
            Objects.requireNonNull(role, "role");
            this.role = () -> role;
            return this;
        }

        public @NotNull Builder<D, R> handler(@NotNull BiConsumer<@NotNull PacketUnit<D, R>, @NotNull R> handler) {
            this.handler = Objects.requireNonNull(handler, "handler");
            return this;
        }

        public @NotNull Builder<D, R> tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimplePacket<D, R> build(@NotNull Identity<?> identity) {
            if (this.handler == null) {
                throw new IllegalStateException("Packet handler must be configured");
            }
            return new SimplePacket<>(identity, this.role, this.data, this.receiverType, this.handler, this.tags);
        }

    }

}
