package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.TagLoadEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.block.MinecraftBlock;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.world.level.block.Block;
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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;

public final class MinecraftTagHandler {

    private static final String NEXO_SOURCE = "nexo";

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Map<String, MinecraftFeature.Type<?, ?>> directoryToType;
    private final @NotNull Map<Feature.Type<?, ?>, Map<Feature.Tag, List<Consumer<Feature.Tag.Builder<?>>>>> mutations = new ConcurrentHashMap<>();
    private final @NotNull Set<Feature.Type<?, ?>> loadedRegistryTypes = ConcurrentHashMap.newKeySet();
    private final @NotNull Map<Feature.Type<?, ?>, Map<Feature.Tag, LocalBucket<?>>> localCache = new ConcurrentHashMap<>();
    private @Nullable Map<ResourceLocation, Collection<?>> buildingBlockTags;

    public MinecraftTagHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
        Map<String, MinecraftFeature.Type<?, ?>> dirs = new HashMap<>();
        for (MinecraftFeature.Type<?, ?> type : MinecraftFeature.values()) {
            if (type.registryType() == MinecraftFeature.RegistryType.BUILTIN && type.registry() != null) {
                dirs.put(Registries.tagsDirPath(type.registry()), type);
            }
        }
        this.directoryToType = Map.copyOf(dirs);
    }

    public boolean isBuildingBlockTags() {
        return this.buildingBlockTags != null;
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

    public <T extends Feature<T, U>, U extends Unit<T>> void tag(
            @NotNull Feature.Type<T, U> type,
            @NotNull Feature.Tag tag,
            @NotNull Consumer<Feature.Tag.@NotNull Builder<T>> consumer
    ) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(tag, "tag");
        Objects.requireNonNull(consumer, "consumer");
        addMutation(type, tag, Nexo.<Consumer<Feature.Tag.Builder<?>>>type(Consumer.class).cast(consumer));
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

    public boolean isTagged(@NotNull Feature<?, ?> feature, @NotNull Feature.Tag tag) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(tag, "tag");
        MinecraftFeature.Type<?, ?> mcType = MinecraftFeature.of(feature.type());
        if (useRegistryTags(mcType)) {
            Holder<?> holder = holderOf(mcType, feature);
            ResourceKey<? extends Registry<?>> registryKey = mcType.registry();
            if (holder != null && registryKey != null) {
                Holder<Object> typedHolder = Nexo.<Holder<Object>>type(Holder.class).cast(holder);
                ResourceKey<Registry<Object>> typedKey = Nexo.<ResourceKey<Registry<Object>>>type(ResourceKey.class).cast(registryKey);
                return typedHolder.is(TagKey.create(typedKey, NexoMinecraft.rl(tag.location())));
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

    public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Collection<@NotNull T> getFeatures(@NotNull Feature.Type<T, U> type, @NotNull Feature.Tag tag) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(tag, "tag");
        MinecraftFeature.Type<T, Object> mcType = Nexo.<MinecraftFeature.Type<T, Object>>type(MinecraftFeature.Type.class).cast(MinecraftFeature.of(type));
        if (useRegistryTags(mcType)) {
            Registry<Object> registry = Nexo.<Registry<Object>>type(Registry.class).cast(lookupRegistry(mcType.registry()));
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

    public @Nullable Object beforeTagLoaderBuild(@NotNull String directory, @NotNull Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders) {
        MinecraftFeature.Type<?, ?> mcType = this.directoryToType.get(directory);
        if (mcType == null) {
            return null;
        }
        this.localCache.clear();

        Map<ResourceLocation, LoaderBucket<?>> buckets = new HashMap<>();
        replay(mcType.featureType(), tag -> buckets.computeIfAbsent(NexoMinecraft.rl(tag.location()), rl -> new LoaderBucket<>(mutableEntries(builders, rl))));
        buckets.values().removeIf(b -> b.removedElements.isEmpty() && b.removedTags.isEmpty());
        return buckets.isEmpty() ? null : buckets;
    }

    public boolean isInBuildingBlockTag(@NotNull ResourceLocation tagId, @NotNull Holder<Block> holder) {
        Map<ResourceLocation, Collection<?>> tags = this.buildingBlockTags;
        if (tags == null) {
            return false;
        }
        Collection<?> members = tags.get(tagId);
        return members != null && members.contains(holder);
    }

    public <T> @NotNull Map<ResourceLocation, Collection<T>> afterTagLoaderBuild(
            @NotNull String directory,
            @NotNull Map<ResourceLocation, Collection<T>> built,
            @Nullable Object pending
    ) {
        MinecraftFeature.Type<?, ?> mcType = this.directoryToType.get(directory);
        if (mcType != null) {
            this.loadedRegistryTypes.add(mcType.featureType());
        }
        Map<ResourceLocation, Collection<T>> updated = new HashMap<>(built);
        boolean modified = false;
        if (pending instanceof Map<?, ?> raw && !raw.isEmpty()) {
            for (Map.Entry<?, ?> entry : raw.entrySet()) {
                if (!(entry.getKey() instanceof ResourceLocation tagKey) || !(entry.getValue() instanceof LoaderBucket<?> bucket)) {
                    continue;
                }
                Collection<T> members = updated.get(tagKey);
                if (members == null || members.isEmpty()) {
                    continue;
                }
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
                    updated.put(tagKey, Collections.unmodifiableSet(filtered));
                    modified = true;
                }
            }
        }
        if (mcType != null && mcType.featureType() == Feature.Type.BLOCK) {
            Map<ResourceLocation, Collection<?>> snapshot = new HashMap<>(updated);
            this.buildingBlockTags = snapshot;
            try {
                if (this.injectExtractabilityTags(updated)) {
                    modified = true;
                }
            } finally {
                this.buildingBlockTags = null;
            }
        }
        return modified ? Collections.unmodifiableMap(updated) : built;
    }

    private <T> boolean injectExtractabilityTags(@NotNull Map<ResourceLocation, Collection<T>> updated) {
        var items = this.nexo.minecraft().items();
        ToolProbe[] probes = {
            new ToolProbe(
                    BlockTags.MINEABLE_WITH_PICKAXE.location(),
                    items.woodenPickaxe(),
                    items.stonePickaxe(),
                    items.ironPickaxe(),
                    items.diamondPickaxe(),
                    items.netheritePickaxe()
            ),
            new ToolProbe(BlockTags.MINEABLE_WITH_AXE.location(), items.woodenAxe(), items.stoneAxe(), items.ironAxe(), items.diamondAxe(), items.netheriteAxe()),
            new ToolProbe(
                    BlockTags.MINEABLE_WITH_SHOVEL.location(),
                    items.woodenShovel(),
                    items.stoneShovel(),
                    items.ironShovel(),
                    items.diamondShovel(),
                    items.netheriteShovel()
            ),
            new ToolProbe(BlockTags.MINEABLE_WITH_HOE.location(), items.woodenHoe(), items.stoneHoe(), items.ironHoe(), items.diamondHoe(), items.netheriteHoe())
        };
        Class<T> elementType = Nexo.type(Object.class);
        boolean modified = false;
        for (BlockBase block : MinecraftFeature.BLOCK.values()) {
            if (block instanceof MinecraftBlock || !MinecraftBlock.hasExtractability(block)) {
                continue;
            }
            Block mcBlock = MinecraftFeature.BLOCK.convert(block);
            Holder<Block> holder = BuiltInRegistries.BLOCK.wrapAsHolder(mcBlock);
            T entry = elementType.cast(holder);
            BlockUnit unit = this.nexo.unit(block);
            float bare = block.extractability(unit, null, null);
            float effectiveThreshold = bare <= 0.0F ? 0.0F : Math.max(bare, 1.0F);
            int minRequiredTier = Integer.MAX_VALUE;
            for (ToolProbe probe : probes) {
                ItemUnit netherite = probe.netherite != null ? this.nexo.unit(probe.netherite) : null;
                if (netherite == null || block.extractability(unit, null, netherite) <= effectiveThreshold) {
                    continue;
                }
                if (addTagMember(updated, probe.mineableTag, entry)) {
                    modified = true;
                }
                if (bare <= 0.0F) {
                    int tier = probeMinimumTier(this.nexo, block, unit, probe);
                    minRequiredTier = Math.min(minRequiredTier, tier);
                }
            }
            if (bare <= 0.0F) {
                ResourceLocation needsTag = switch (minRequiredTier) {
                    case 1 -> BlockTags.NEEDS_STONE_TOOL.location();
                    case 2 -> BlockTags.NEEDS_IRON_TOOL.location();
                    case 3 -> BlockTags.NEEDS_DIAMOND_TOOL.location();
                    default -> null;
                };
                if (needsTag != null && addTagMember(updated, needsTag, entry)) {
                    modified = true;
                }
            }
        }
        return modified;
    }

    private void addMutation(@NotNull Feature.Type<?, ?> type, @NotNull Feature.Tag tag, @NotNull Consumer<Feature.Tag.Builder<?>> consumer) {
        this.mutations
                .computeIfAbsent(type, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(tag, k -> new CopyOnWriteArrayList<>())
                .add(consumer);
        this.localCache.remove(type);
    }

    private void replay(@NotNull Feature.Type<?, ?> type, @NotNull Function<Feature.Tag, Feature.Tag.Builder<?>> builderFor) {
        Map<Feature.Tag, List<Consumer<Feature.Tag.Builder<?>>>> stored = this.mutations.get(type);
        if (stored != null) {
            stored.forEach((tag, list) -> {
                Feature.Tag.Builder<?> builder = builderFor.apply(tag);
                for (Consumer<Feature.Tag.Builder<?>> consumer : list) {
                    consumer.accept(builder);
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

    private static boolean matchesLocal(
            @NotNull Feature<?, ?> feature,
            @NotNull Feature.Tag tag,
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

    private static <T> boolean addTagMember(@NotNull Map<ResourceLocation, Collection<T>> updated, @NotNull ResourceLocation tagId, @NotNull T member) {
        Collection<T> existing = updated.get(tagId);
        if (existing != null && existing.contains(member)) {
            return false;
        }
        Set<T> next = existing != null ? new LinkedHashSet<>(existing) : new LinkedHashSet<>();
        next.add(member);
        updated.put(tagId, Collections.unmodifiableSet(next));
        return true;
    }

    private static int probeMinimumTier(@NotNull NexoMinecraft nexo, @NotNull BlockBase block, @NotNull BlockUnit unit, @NotNull ToolProbe probe) {
        if (probe.wooden != null && block.extractability(unit, null, nexo.unit(probe.wooden)) > 0.0F) {
            return 0;
        }
        if (probe.stone != null && block.extractability(unit, null, nexo.unit(probe.stone)) > 0.0F) {
            return 1;
        }
        if (probe.iron != null && block.extractability(unit, null, nexo.unit(probe.iron)) > 0.0F) {
            return 2;
        }
        if (probe.diamond != null && block.extractability(unit, null, nexo.unit(probe.diamond)) > 0.0F) {
            return 3;
        }
        return Integer.MAX_VALUE;
    }

    private static <T extends Feature<?, ?>, M> @Nullable Holder<M> holderOf(@NotNull MinecraftFeature.Type<T, M> mcType, @NotNull Feature<?, ?> feature) {
        return mcType.holderOrNull(Nexo.<T>type(Feature.class).cast(feature));
    }

    private record ToolProbe(
            @NotNull ResourceLocation mineableTag,
            @Nullable ItemBase wooden,
            @Nullable ItemBase stone,
            @Nullable ItemBase iron,
            @Nullable ItemBase diamond,
            @Nullable ItemBase netherite
    ) {}

    private static final class LoaderBucket<T extends Feature<T, ?>> implements Feature.Tag.Builder<T> {
        final List<TagLoader.EntryWithSource> entries;
        final Set<ResourceLocation> removedElements = new HashSet<>();
        final Set<ResourceLocation> removedTags = new HashSet<>();

        LoaderBucket(@NotNull List<TagLoader.EntryWithSource> entries) {
            this.entries = entries;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> add(@NotNull T feature) {
            return add(feature.location());
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> add(@NotNull Location location) {
            return addEntry(location, false);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addOptional(@NotNull Location location) {
            return addEntry(location, true);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addTag(@NotNull Feature.Tag tag) {
            return addTagEntry(tag, false);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addOptionalTag(@NotNull Feature.Tag tag) {
            return addTagEntry(tag, true);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> remove(@NotNull T feature) {
            return remove(feature.location());
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> remove(@NotNull Location location) {
            removedElements.add(NexoMinecraft.rl(location));
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> removeTag(@NotNull Feature.Tag tag) {
            removedTags.add(NexoMinecraft.rl(tag.location()));
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> replace() {
            entries.clear();
            removedElements.clear();
            removedTags.clear();
            return this;
        }

        private @NotNull Feature.Tag.Builder<T> addEntry(@NotNull Location location, boolean optional) {
            ResourceLocation rl = NexoMinecraft.rl(location);
            entries.add(new TagLoader.EntryWithSource(optional ? TagEntry.optionalElement(rl) : TagEntry.element(rl), NEXO_SOURCE));
            removedElements.remove(rl);
            return this;
        }

        private @NotNull Feature.Tag.Builder<T> addTagEntry(@NotNull Feature.Tag tag, boolean optional) {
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
        public @NotNull Feature.Tag.Builder<T> add(@NotNull T feature) {
            return add(feature.location());
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> add(@NotNull Location location) {
            adds.add(location);
            removes.remove(location);
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addOptional(@NotNull Location location) {
            return add(location);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addTag(@NotNull Feature.Tag tag) {
            children.add(tag);
            removedChildren.remove(tag);
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> addOptionalTag(@NotNull Feature.Tag tag) {
            return addTag(tag);
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> remove(@NotNull T feature) {
            return remove(feature.location());
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> remove(@NotNull Location location) {
            adds.remove(location);
            removes.add(location);
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> removeTag(@NotNull Feature.Tag tag) {
            children.remove(tag);
            removedChildren.add(tag);
            return this;
        }

        @Override
        public @NotNull Feature.Tag.Builder<T> replace() {
            adds.clear();
            children.clear();
            removes.clear();
            removedChildren.clear();
            return this;
        }
    }

}
