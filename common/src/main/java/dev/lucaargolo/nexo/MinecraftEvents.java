package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.Event;
import dev.lucaargolo.nexo.api.event.Events;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;

public final class MinecraftEvents implements Events {

    private final Map<Class<?>, Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>>> listeners = new ConcurrentHashMap<>();

    @Override
    public <E extends Event<T>, T> void on(@NotNull Class<E> eventType, @NotNull Event.Priority priority, @NotNull Predicate<E> listener) {
        this.listeners.computeIfAbsent(eventType, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(priority, k -> new CopyOnWriteArrayList<>())
                .add(listener);
    }

    @Override
    public <E extends Event<T>, T> void off(@NotNull Class<E> eventType, @NotNull Predicate<E> listener) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = this.listeners.get(eventType);
        if (priorityMap != null) {
            for (CopyOnWriteArrayList<Predicate<?>> predicates : priorityMap.values()) {
                predicates.remove(listener);
            }
        }
    }

    @Override
    public <E extends Event<T>, T> @Nullable T emit(@NotNull E event) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = this.listeners.get(event.getClass());
        boolean cancel = false;
        if (priorityMap != null) {
            for (Event.Priority priority : Event.Priority.values()) {
                List<Predicate<?>> predicates = priorityMap.get(priority);
                if (predicates != null) {
                    for (Predicate<?> predicate : predicates) {
                        Class<Predicate<E>> clazz = Nexo.type(Predicate.class);
                        try {
                            cancel = cancel || !clazz.cast(predicate).test(event);
                        } catch (Exception e) {
                            NexoMinecraft.LOGGER.error("Failed to emit event {} to listener {}", event.getClass().getSimpleName(), predicate, e);
                        }
                    }
                }
            }
        }
        if (event.cancelable() && cancel) {
            return null;
        }
        return event.value();
    }

    public boolean hasListeners(@NotNull Class<? extends Event<?>> eventType) {
        Map<Event.Priority, CopyOnWriteArrayList<Predicate<?>>> priorityMap = this.listeners.get(eventType);
        if (priorityMap == null) {
            return false;
        }
        for (CopyOnWriteArrayList<Predicate<?>> predicates : priorityMap.values()) {
            if (!predicates.isEmpty()) {
                return true;
            }
        }
        return false;
    }

}
