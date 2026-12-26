package dev.lucaargolo.nexo.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagLoader;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class TagBuildEvent {

    private TagBuildEvent() {
    }

    public static final class Before extends Event {

        private final @NotNull String directory;
        private final @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders;
        private @Nullable Object pendingRemovals;

        public Before(@NotNull String directory, @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders) {
            this.directory = directory;
            this.builders = builders;
        }

        public @NotNull String directory() {
            return this.directory;
        }

        public @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders() {
            return this.builders;
        }

        public @Nullable Object pendingRemovals() {
            return this.pendingRemovals;
        }

        public void pendingRemovals(@Nullable Object pendingRemovals) {
            this.pendingRemovals = pendingRemovals;
        }

    }

    public static final class After extends Event {

        private final @NotNull String directory;
        private @NotNull Map<ResourceLocation, Collection<Object>> built;
        private final @Nullable Object pendingRemovals;

        public After(
                @NotNull String directory,
                @NotNull Map<ResourceLocation, Collection<Object>> built,
                @Nullable Object pendingRemovals
        ) {
            this.directory = directory;
            this.built = built;
            this.pendingRemovals = pendingRemovals;
        }

        public @NotNull String directory() {
            return this.directory;
        }

        public @NotNull Map<ResourceLocation, Collection<Object>> built() {
            return this.built;
        }

        public void built(@NotNull Map<ResourceLocation, Collection<Object>> built) {
            this.built = built;
        }

        public @Nullable Object pendingRemovals() {
            return this.pendingRemovals;
        }

    }

}
