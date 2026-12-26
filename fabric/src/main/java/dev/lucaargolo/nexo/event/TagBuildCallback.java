package dev.lucaargolo.nexo.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagLoader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class TagBuildCallback {

    public static final Event<Before> BEFORE = EventFactory.createArrayBacked(Before.class, callbacks -> (directory, builders) -> {
        Object result = null;
        for (Before callback : callbacks) {
            Object pending = callback.beforeBuild(directory, builders);
            if (pending != null) {
                result = pending;
            }
        }
        return result;
    });

    public static final Event<After> AFTER = EventFactory.createArrayBacked(After.class, callbacks -> (directory, built, pendingRemovals) -> {
        Map<ResourceLocation, Collection<Object>> current = built;
        for (After callback : callbacks) {
            current = callback.afterBuild(directory, current, pendingRemovals);
        }
        return current;
    });

    private TagBuildCallback() {
    }

    public interface Before {

        @Nullable Object beforeBuild(@NotNull String directory, @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders);

    }

    public interface After {

        @NotNull Map<ResourceLocation, Collection<Object>> afterBuild(
                @NotNull String directory,
                @NotNull Map<ResourceLocation, Collection<Object>> built,
                @Nullable Object pendingRemovals
        );

    }

}
