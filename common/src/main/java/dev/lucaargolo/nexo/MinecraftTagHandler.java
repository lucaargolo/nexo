package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.event.TagLoadEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;

public final class MinecraftTagHandler {

    private static final String NEXO_SOURCE = "nexo";

    private static volatile @Nullable MinecraftTagHandler active;

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Map<String, MinecraftFeature.Type<?, ?>> directoryToType;
    private final @NotNull Map<Feature.Type<?, ?>, Map<Feature.Tag, List<Consumer<Feature.Tag.Builder<?>>>>> mutations = new ConcurrentHashMap<>();
    private final @NotNull Set<Feature.Type<?, ?>> loadedRegistryTypes = ConcurrentHashMap.newKeySet();
    private final @NotNull Map<Feature.Type<?, ?>, Map<Feature.Tag, LocalBucket<?>>> localCache = new ConcurrentHashMap<>();

    public MinecraftTagHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
        Map<String, MinecraftFeature.Type<?, ?>> dirs = new HashMap<>();
        for (MinecraftFeature.Type<?, ?> type : MinecraftFeature.values()) {
            if (type.registryType() == MinecraftFeature.RegistryType.BUILTIN && type.registry() != null) {
                dirs.put(Registries.tagsDirPath(type.registry()), type);
            }
        }
        this.directoryToType = Map.copyOf(dirs);
        active = this;
    }

    public static @Nullable MinecraftTagHandler active() {
        return active;
    }

    public void recordInitialTags(@NotNull Feature<?, ?> feature) {
        List<Feature.Tag> initial = feature.initialTags();
        if (initial.isEmpty()) {
            return;
        }
        Location location = feature.location();
        for (Feature.Tag tag : initial) {
            addMutation(feature.type(), tag, b -> b.add(location));
        }
    }

    @SuppressWarnings("unchecked")
    public <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            Feature.@NotNull Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> consumer
    ) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(consumer, "consumer");
        addMutation(type, tag, (Consumer<Feature.Tag.Builder<?>>) (Consumer<?>) consumer);
    }

    private void addMutation(@NotNull Feature.Type<?, ?> type, Feature.@NotNull Tag tag, @NotNull Consumer<Feature.Tag.Builder<?>> consumer) {
        this.mutations
                .computeIfAbsent(type, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(tag, k -> Collections.synchronizedList(new ArrayList<>()))
                .add(consumer);
        this.localCache.remove(type);
    }

    public @NotNull Set<Feature.@NotNull Tag> getTags(@NotNull Feature<?, ?> feature) {
        Objects.requireNonNull(feature, "feature");
        MinecraftFeature.Type<?, ?> mcType = MinecraftFeature.of(feature.type());
        if (useRegistryTags(mcType)) {
            Holder<?> holder = holderOf(mcType, feature);
            if (holder != null) {
                Set<Feature.Tag> tags = new LinkedHashSet<>();
                holder.tags().forEach(key -> tags.add(Feature.Tag.of(NexoMinecraft.id(key.location()))));
                return Collections.unmodifiableSet(tags);
            }
        }
        Map<Feature.Tag, LocalBucket<?>> buckets = resolveLocal(feature.type());
        Set<Feature.Tag> result = new LinkedHashSet<>(feature.initialTags());
        for (Map.Entry<Feature.Tag, LocalBucket<?>> entry : buckets.entrySet()) {
            if (matchesLocal(feature, entry.getKey(), buckets, new HashSet<>())) {
                result.add(entry.getKey());
            } else {
                result.remove(entry.getKey());
            }
        }
        return Collections.unmodifiableSet(result);
    }

    @SuppressWarnings("unchecked")
    public boolean isTagged(@NotNull Feature<?, ?> feature, Feature.@NotNull Tag tag) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(tag, "tag");
        MinecraftFeature.Type<?, ?> mcType = MinecraftFeature.of(feature.type());
        if (useRegistryTags(mcType)) {
            Holder<?> holder = holderOf(mcType, feature);
            ResourceKey<? extends Registry<?>> registryKey = mcType.registry();
            if (holder != null && registryKey != null) {
                return ((Holder<Object>) holder).is(TagKey.create((ResourceKey<Registry<Object>>) registryKey, NexoMinecraft.rl(tag.location())));
            }
        }
        return matchesLocal(feature, tag, resolveLocal(feature.type()), new HashSet<>());
    }

    public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Set<Feature.@NotNull Tag> getTags(@NotNull Feature.Type<T, U> type) {
        Objects.requireNonNull(type, "type");
        MinecraftFeature.Type<T, ?> mcType = MinecraftFeature.of(type);
        if (useRegistryTags(mcType)) {
            Registry<?> registry = lookupRegistry(mcType.registry());
            if (registry != null) {
                Set<Feature.Tag> tags = new LinkedHashSet<>();
                registry.getTagNames().forEach(key -> tags.add(Feature.Tag.of(NexoMinecraft.id(key.location()))));
                return Collections.unmodifiableSet(tags);
            }
        }
        return Collections.unmodifiableSet(resolveLocal(type).keySet());
    }

    @SuppressWarnings("unchecked")
    public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Collection<@NotNull T> getFeatures(
            @NotNull Feature.Type<T, U> type,
            Feature.@NotNull Tag tag
    ) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(tag, "tag");
        MinecraftFeature.Type<T, Object> mcType = (MinecraftFeature.Type<T, Object>) MinecraftFeature.of(type);
        if (useRegistryTags(mcType)) {
            Registry<Object> registry = (Registry<Object>) lookupRegistry(mcType.registry());
            if (registry != null) {
                Optional<HolderSet.Named<Object>> named = registry.getTag(TagKey.create(mcType.registry(), NexoMinecraft.rl(tag.location())));
                if (named.isEmpty()) {
                    return List.of();
                }
                List<T> features = new ArrayList<>();
                for (Holder<Object> holder : named.get()) {
                    features.add(mcType.index(this.nexo, holder));
                }
                features.sort(Comparator.comparing(f -> f.location().toString()));
                return List.copyOf(features);
            }
        }
        Map<Feature.Tag, LocalBucket<?>> buckets = resolveLocal(type);
        List<T> result = new ArrayList<>();
        for (T feature : mcType.values()) {
            if (matchesLocal(feature, tag, buckets, new HashSet<>())) {
                result.add(feature);
            }
        }
        return List.copyOf(result);
    }

    // --- TagLoaderMixin Bridge ---

    public @Nullable Object beforeTagLoaderBuild(
            @NotNull String directory,
            @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders
    ) {
        MinecraftFeature.Type<?, ?> mcType = this.directoryToType.get(directory);
        if (mcType == null) {
            return null;
        }
        this.localCache.clear();

        Map<ResourceLocation, LoaderBucket<?>> buckets = new HashMap<>();
        replay(mcType.featureType(), tag -> buckets.computeIfAbsent(
                NexoMinecraft.rl(tag.location()),
                rl -> new LoaderBucket<>(mutableEntries(builders, rl))
        ));
        buckets.values().removeIf(b -> b.removedElements.isEmpty() && b.removedTags.isEmpty());
        return buckets.isEmpty() ? null : buckets;
    }

    @SuppressWarnings("unchecked")
    public <T> @NotNull Map<ResourceLocation, Collection<T>> afterTagLoaderBuild(
            @NotNull String directory,
            @NotNull Map<ResourceLocation, Collection<T>> built,
            @Nullable Object pending
    ) {
        MinecraftFeature.Type<?, ?> mcType = this.directoryToType.get(directory);
        if (mcType != null) {
            this.loadedRegistryTypes.add(mcType.featureType());
        }
        if (!(pending instanceof Map<?, ?> raw) || raw.isEmpty()) {
            return built;
        }

        Map<ResourceLocation, LoaderBucket<?>> removals = (Map<ResourceLocation, LoaderBucket<?>>) raw;
        Map<ResourceLocation, Collection<T>> updated = new HashMap<>(built);
        for (Map.Entry<ResourceLocation, LoaderBucket<?>> entry : removals.entrySet()) {
            Collection<T> members = updated.get(entry.getKey());
            if (members == null || members.isEmpty()) {
                continue;
            }
            LoaderBucket<?> bucket = entry.getValue();
            Set<T> blocked = new HashSet<>();
            for (ResourceLocation removedTag : bucket.removedTags) {
                Collection<T> removedMembers = built.get(removedTag);
                if (removedMembers != null) {
                    blocked.addAll(removedMembers);
                }
            }
            Set<T> filtered = new LinkedHashSet<>();
            for (T member : members) {
                if (blocked.contains(member)) {
                    continue;
                }
                ResourceLocation rl = member instanceof Holder<?> h ? h.unwrapKey().map(ResourceKey::location).orElse(null) : null;
                if (rl != null && bucket.removedElements.contains(rl)) {
                    continue;
                }
                filtered.add(member);
            }
            if (filtered.size() != members.size()) {
                updated.put(entry.getKey(), Collections.unmodifiableSet(filtered));
            }
        }
        return Collections.unmodifiableMap(updated);
    }

    private static @NotNull List<TagLoader.EntryWithSource> mutableEntries(
            @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders,
            @NotNull ResourceLocation key
    ) {
        List<TagLoader.EntryWithSource> list = builders.get(key);
        if (list instanceof ArrayList<TagLoader.EntryWithSource>) {
            return list;
        }
        List<TagLoader.EntryWithSource> mutable = list == null ? new ArrayList<>() : new ArrayList<>(list);
        builders.put(key, mutable);
        return mutable;
    }

    // --- Helpers ---

    private void replay(@NotNull Feature.Type<?, ?> type, @NotNull Function<Feature.Tag, Feature.Tag.Builder<?>> builderFor) {
        Map<Feature.Tag, List<Consumer<Feature.Tag.Builder<?>>>> stored = this.mutations.get(type);
        if (stored != null) {
            stored.forEach((tag, list) -> {
                Feature.Tag.Builder<?> builder = builderFor.apply(tag);
                synchronized (list) {
                    for (Consumer<Feature.Tag.Builder<?>> consumer : list) {
                        consumer.accept(builder);
                    }
                }
            });
        }
        this.nexo.emit(new TagLoadEvent(type, (tag, consumer) -> consumer.accept(builderFor.apply(tag))));
    }

    private @NotNull Map<Feature.Tag, LocalBucket<?>> resolveLocal(@NotNull Feature.Type<?, ?> type) {
        return this.localCache.computeIfAbsent(type, t -> {
            Map<Feature.Tag, LocalBucket<?>> buckets = new LinkedHashMap<>();
            replay(t, tag -> buckets.computeIfAbsent(tag, k -> new LocalBucket<>()));
            return buckets;
        });
    }

    private static boolean matchesLocal(
            @NotNull Feature<?, ?> feature,
            Feature.@NotNull Tag tag,
            @NotNull Map<Feature.Tag, LocalBucket<?>> buckets,
            @NotNull Set<Feature.Tag> visiting
    ) {
        if (!visiting.add(tag)) {
            return false;
        }
        LocalBucket<?> bucket = buckets.get(tag);
        if (bucket == null) {
            return feature.initialTags().contains(tag);
        }
        if (bucket.removes.contains(feature.location())) {
            return false;
        }
        for (Feature.Tag removedChild : bucket.removedChildren) {
            if (matchesLocal(feature, removedChild, buckets, new HashSet<>(visiting))) {
                return false;
            }
        }
        if (bucket.adds.contains(feature.location()) || feature.initialTags().contains(tag)) {
            return true;
        }
        for (Feature.Tag child : bucket.children) {
            if (matchesLocal(feature, child, buckets, new HashSet<>(visiting))) {
                return true;
            }
        }
        return false;
    }

    private boolean useRegistryTags(@NotNull MinecraftFeature.Type<?, ?> mcType) {
        if (mcType.registryType() != MinecraftFeature.RegistryType.BUILTIN || mcType.registry() == null) {
            return false;
        }
        if (this.loadedRegistryTypes.contains(mcType.featureType())) {
            return true;
        }
        Registry<?> registry = lookupRegistry(mcType.registry());
        return registry != null && registry.getTagNames().findAny().isPresent();
    }

    private @Nullable Registry<?> lookupRegistry(@Nullable ResourceKey<? extends Registry<?>> key) {
        if (key == null) {
            return null;
        }
        try {
            return this.nexo.getRegistryHandler().access().registry(key).orElse(null);
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Feature<?, ?>, M> @Nullable Holder<M> holderOf(
            @NotNull MinecraftFeature.Type<T, M> mcType,
            @NotNull Feature<?, ?> feature
    ) {
        return mcType.holderOrNull((T) feature);
    }

    private static final class LoaderBucket<T extends Feature<T, ?>> implements Feature.Tag.Builder<T> {
        final List<TagLoader.EntryWithSource> entries;
        final Set<ResourceLocation> removedElements = new HashSet<>();
        final Set<ResourceLocation> removedTags = new HashSet<>();

        LoaderBucket(@NotNull List<TagLoader.EntryWithSource> entries) {
            this.entries = entries;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> add(@NotNull T feature) {
            return add(feature.location());
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> add(@NotNull Location location) {
            return addEntry(location, false);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addOptional(@NotNull Location location) {
            return addEntry(location, true);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addTag(Feature.@NotNull Tag tag) {
            return addTagEntry(tag, false);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addOptionalTag(Feature.@NotNull Tag tag) {
            return addTagEntry(tag, true);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> remove(@NotNull T feature) {
            return remove(feature.location());
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> remove(@NotNull Location location) {
            removedElements.add(NexoMinecraft.rl(location));
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> removeTag(Feature.@NotNull Tag tag) {
            removedTags.add(NexoMinecraft.rl(tag.location()));
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> replace() {
            entries.clear();
            removedElements.clear();
            removedTags.clear();
            return this;
        }

        private Feature.Tag.@NotNull Builder<T> addEntry(@NotNull Location location, boolean optional) {
            ResourceLocation rl = NexoMinecraft.rl(location);
            entries.add(new TagLoader.EntryWithSource(optional ? TagEntry.optionalElement(rl) : TagEntry.element(rl), NEXO_SOURCE));
            removedElements.remove(rl);
            return this;
        }

        private Feature.Tag.@NotNull Builder<T> addTagEntry(Feature.@NotNull Tag tag, boolean optional) {
            ResourceLocation rl = NexoMinecraft.rl(tag.location());
            entries.add(new TagLoader.EntryWithSource(optional ? TagEntry.optionalTag(rl) : TagEntry.tag(rl), NEXO_SOURCE));
            removedTags.remove(rl);
            return this;
        }
    }

    private static final class LocalBucket<T extends Feature<T, ?>> implements Feature.Tag.Builder<T> {
        final Set<Location> adds = new LinkedHashSet<>();
        final Set<Feature.Tag> children = new LinkedHashSet<>();
        final Set<Location> removes = new HashSet<>();
        final Set<Feature.Tag> removedChildren = new HashSet<>();

        @Override
        public Feature.Tag.@NotNull Builder<T> add(@NotNull T feature) {
            return add(feature.location());
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> add(@NotNull Location location) {
            adds.add(location);
            removes.remove(location);
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addOptional(@NotNull Location location) {
            return add(location);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addTag(Feature.@NotNull Tag tag) {
            children.add(tag);
            removedChildren.remove(tag);
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> addOptionalTag(Feature.@NotNull Tag tag) {
            return addTag(tag);
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> remove(@NotNull T feature) {
            return remove(feature.location());
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> remove(@NotNull Location location) {
            adds.remove(location);
            removes.add(location);
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> removeTag(Feature.@NotNull Tag tag) {
            children.remove(tag);
            removedChildren.add(tag);
            return this;
        }

        @Override
        public Feature.Tag.@NotNull Builder<T> replace() {
            adds.clear();
            children.clear();
            removes.clear();
            removedChildren.clear();
            return this;
        }
    }

}
