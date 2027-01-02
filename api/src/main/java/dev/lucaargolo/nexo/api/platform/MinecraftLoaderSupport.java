package dev.lucaargolo.nexo.api.platform;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.Internal
public final class MinecraftLoaderSupport {

    private MinecraftLoaderSupport() {}

    public static @Nullable JsonObject parseJsonObject(byte @NotNull [] data) {
        JsonElement parsed = JsonParser.parseString(new String(data, StandardCharsets.UTF_8));
        return parsed.isJsonObject() ? parsed.getAsJsonObject() : null;
    }

    public static @NotNull Location parseLocation(@NotNull String raw) {
        return raw.indexOf(':') < 0 ? Location.of("minecraft", raw) : Location.parse(raw);
    }

    public static <T> @Nullable T tryOrNull(@NotNull Supplier<@Nullable T> supplier) {
        try {
            return supplier.get();
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    public static boolean isString(@Nullable JsonElement element) {
        return element instanceof JsonPrimitive primitive && primitive.isString();
    }

    public static boolean isNonEmptyElement(@Nullable JsonElement element) {
        return element != null && !element.isJsonNull()
                && !(element.isJsonObject() && element.getAsJsonObject().isEmpty())
                && !(element.isJsonArray() && element.getAsJsonArray().isEmpty());
    }

    public static @Nullable String optStr(@NotNull JsonObject obj, @NotNull String... keys) {
        for (String key : keys) {
            if (obj.get(key) instanceof JsonPrimitive p && p.isString()) {
                return p.getAsString();
            }
        }
        return null;
    }

    public static @NotNull String strOr(@NotNull JsonObject obj, @NotNull String key, @NotNull String fallback) {
        String value = optStr(obj, key);
        return value != null ? value : fallback;
    }

    public static @Nullable JsonObject optObj(@NotNull JsonObject obj, @NotNull String key) {
        return obj.get(key) instanceof JsonObject o ? o : null;
    }

    public static @Nullable Location optLoc(@NotNull JsonObject obj, @NotNull String... keys) {
        String raw = optStr(obj, keys);
        return raw == null ? null : tryOrNull(() -> parseLocation(raw));
    }

    public static boolean bool(@NotNull JsonObject obj, @NotNull String key) {
        return obj.get(key) instanceof JsonPrimitive p && p.getAsBoolean();
    }

    public static float floatVal(@Nullable JsonElement element, float fallback) {
        Float value = element != null && element.isJsonPrimitive() ? tryOrNull(element::getAsFloat) : null;
        return value != null ? value : fallback;
    }

    public static @NotNull List<@NotNull String> strings(@Nullable JsonElement element) {
        if (element instanceof JsonPrimitive p && p.isString()) {
            return List.of(p.getAsString());
        }
        if (element instanceof JsonArray arr) {
            List<String> out = new ArrayList<>();
            arr.forEach(c -> {
                if (c instanceof JsonPrimitive p && p.isString()) {
                    out.add(p.getAsString());
                }
            });
            return List.copyOf(out);
        }
        return List.of();
    }

    public static void collectElements(@Nullable JsonElement element, boolean objectsOnly, @NotNull List<@NotNull JsonElement> out) {
        if (element instanceof JsonArray arr) {
            arr.forEach(c -> collectElements(c, objectsOnly, out));
        } else if (element != null && (element.isJsonObject() || (!objectsOnly && isString(element)))) {
            out.add(element);
        }
    }

    public static <T> @NotNull List<@NotNull T> concat(@NotNull List<@NotNull T> a, @NotNull List<@NotNull T> b) {
        if (a.isEmpty() || b.isEmpty()) {
            return a.isEmpty() ? b : a;
        }
        List<T> out = new ArrayList<>(a.size() + b.size());
        out.addAll(a);
        out.addAll(b);
        return List.copyOf(out);
    }

    public static @NotNull Bounds parseBounds(@NotNull JsonElement el, @NotNull Location path) {
        if (el.isJsonPrimitive()) {
            return new Bounds(el.getAsDouble(), el.getAsDouble());
        }
        if (el instanceof JsonObject o) {
            if (o.has("min") || o.has("max")) {
                return new Bounds(
                        o.has("min") ? parseBoundValue(o.get("min"), path) : Double.NEGATIVE_INFINITY,
                        o.has("max") ? parseBoundValue(o.get("max"), path) : Double.POSITIVE_INFINITY
                );
            }
            if (o.has("value")) {
                double v = parseBoundValue(o.get("value"), path);
                return new Bounds(v, v);
            }
            if (o.isEmpty()) {
                return new Bounds(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
            }
        }
        throw new IllegalArgumentException("Invalid range in " + path);
    }

    public static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag resolveTag(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Type<T, U> type,
            @NotNull String raw
    ) {
        return platform.tag(type, parseLocation(raw.startsWith("#") ? raw.substring(1) : raw));
    }

    public static @Nullable Vault<ItemUnit> findOutputVault(@NotNull VaultProvider provider, @NotNull String preferredKey, @Nullable Vault<ItemUnit> exclude) {
        Vault<ItemUnit> direct = provider.vault(ItemUnit.class, preferredKey);
        if (direct != null && direct != exclude) {
            return direct;
        }
        for (String name : provider.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = provider.vault(ItemUnit.class, name);
            if (vault != null && vault != exclude && vault.canInsert()) {
                return vault;
            }
        }
        return null;
    }

    public static void forEachComponent(
            @NotNull Context ctx,
            @NotNull JsonObject obj,
            boolean skipIngredientKeys,
            @NotNull String label,
            @NotNull ComponentEntryConsumer consumer
    ) {
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            if (skipIngredientKeys && ("item".equals(key) || "tag".equals(key))) {
                continue;
            }
            boolean removal = key.startsWith("!");
            String rawId = removal ? key.substring(1) : key;
            if (rawId.isEmpty()) {
                throw new IllegalArgumentException(label + " key must not be empty: " + ctx.path());
            }
            Location location = parseLocation(rawId);
            Feature.Identity<DataBase<?>> identity = ctx.resolveData(location);
            if (!identity.isPresent()) {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown data component '" + location + "' in " + ctx.path());
                }
                ctx.nexo().logger().debug("Skipping unknown data component '{}' in {}", location, ctx.path());
                continue;
            }
            consumer.accept(location, identity, removal, entry.getValue());
        }
    }

    public static @NotNull ItemUnit applyComponentPatches(@NotNull ItemUnit item, @NotNull List<@NotNull ComponentPatch> patches) {
        ItemUnit current = item;
        for (ComponentPatch patch : patches) {
            current = setData(current, patch.data(), patch.value());
        }
        return current;
    }

    public static boolean matchesComponent(@NotNull Context ctx, @NotNull ItemUnit item, @NotNull String rawKey, @NotNull JsonElement value, boolean presenceOnly) {
        boolean removal = rawKey.startsWith("!");
        String rawId = removal ? rawKey.substring(1) : rawKey;
        Location loc = ctx.parseLocationOrThrow(rawId);
        if (loc == null) {
            return false;
        }
        Feature.Identity<DataBase<?>> id = ctx.resolveData(loc);
        Object actual = getDataSafe(item, id);
        if (removal || value.isJsonNull()) {
            return actual == null;
        }
        if (presenceOnly) {
            return actual != null;
        }
        DataBase<?> data = id.orNull();
        if (data == null) {
            return false;
        }
        try {
            return Objects.equals(actual, rawData(data).deserialize(value));
        } catch (RuntimeException ex) {
            if (ctx.policy() == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Failed to deserialize item predicate component '" + rawId + "'", ex);
            }
            return false;
        }
    }

    public static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> resolveFeature(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Type<T, U> type,
            @NotNull Location location
    ) {
        Feature.Identity<T> resolved = platform.feature(type, location);
        return resolved.isPresent() || !"minecraft".equals(location.namespace()) ? resolved : nexo.features().get(type, location);
    }

    public static @NotNull Feature.Identity<DataBase<?>> resolveData(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location location) {
        return resolveFeature(nexo, platform, Feature.Type.data(), location);
    }

    public static @NotNull Feature.Identity<DataBase<?>> resolveData(@NotNull MinecraftPlatform.Versioned platform, @NotNull String path) {
        return resolveData(platform.nexo(), platform, Location.of("minecraft", path));
    }

    public static <T extends Feature<T, U>, U extends Unit<T>> boolean matchesFeature(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Type<T, U> type,
            @NotNull T feature,
            @NotNull String raw
    ) {
        Boolean res = tryOrNull(() -> {
            if (raw.startsWith("#")) {
                return feature.is(platform.tag(type, parseLocation(raw.substring(1))));
            }
            Location loc = parseLocation(raw);
            Feature.Identity<T> expected = platform.feature(type, loc);
            return expected.orNull() == feature || (expected.isEmpty() && feature.location().equals(loc));
        });
        return Boolean.TRUE.equals(res);
    }

    public static @NotNull Feature.Identity<DataBase<Object>> castIdentity(@NotNull Feature.Identity<? extends DataBase<?>> identity) {
        return Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(identity);
    }

    public static @NotNull DataBase<Object> rawData(@NotNull DataBase<?> data) {
        return Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
    }

    public static @Nullable Object getData(@NotNull DataProvider<?> provider, @NotNull Feature.Identity<? extends DataBase<?>> identity) {
        return provider.getData(castIdentity(identity));
    }

    public static @Nullable Object getDataSafe(@NotNull DataProvider<?> provider, @NotNull Feature.Identity<? extends DataBase<?>> identity) {
        return tryOrNull(() -> getData(provider, identity));
    }

    public static @NotNull ItemUnit setData(@NotNull ItemUnit item, @NotNull Feature.Identity<? extends DataBase<?>> identity, @Nullable Object value) {
        return item.setData(castIdentity(identity), value);
    }

    public static @NotNull ItemUnit setDataSafe(@NotNull ItemUnit item, @NotNull Feature.Identity<? extends DataBase<?>> identity, @Nullable Object value) {
        ItemUnit res = tryOrNull(() -> setData(item, identity, value));
        return res != null ? res : item;
    }

    public static @Nullable JsonElement getDataJson(@NotNull DataProvider<?> provider, @NotNull Feature.Identity<? extends DataBase<?>> identity) {
        DataBase<?> resolved = identity.orNull();
        Object actual = getDataSafe(provider, identity);
        return resolved != null && actual != null ? tryOrNull(() -> rawData(resolved).serialize(actual)) : null;
    }

    public static @NotNull Object deserialize(
            @NotNull Feature.Identity<DataBase<?>> identity,
            @NotNull JsonElement element,
            @NotNull Location location,
            @NotNull Location path
    ) {
        DataBase<Object> data = rawData(identity.get());
        try {
            return data.deserialize(element);
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException("Invalid value for data component '" + location + "' in " + path, exception);
        }
    }

    public static @NotNull ItemUnit applyDataCandidates(
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> dataId,
            @NotNull List<@NotNull JsonElement> candidates
    ) {
        DataBase<?> data = dataId.orNull();
        if (data == null) {
            return item;
        }
        for (JsonElement candidate : candidates) {
            Object value = tryOrNull(() -> rawData(data).deserialize(candidate));
            if (value != null) {
                return setDataSafe(item, dataId, value);
            }
        }
        return item;
    }

    public static @NotNull ItemUnit applyDataCandidates(
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> dataId,
            @NotNull List<@NotNull JsonElement> candidates,
            @NotNull Resource.Policy policy,
            @NotNull Location path,
            @NotNull String label
    ) {
        DataBase<?> data = dataId.orNull();
        if (data == null) {
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unknown data component for '" + label + "' in " + path);
            }
            return item;
        }
        RuntimeException last = null;
        for (JsonElement candidate : candidates) {
            try {
                return setDataSafe(item, dataId, rawData(data).deserialize(candidate));
            } catch (RuntimeException ex) {
                last = ex;
            }
        }
        if (policy == Resource.Policy.STRICT && last != null) {
            throw new IllegalArgumentException("Failed to deserialize component for '" + label + "' in " + path, last);
        }
        return item;
    }

    public static @NotNull ItemUnit copyData(@NotNull DataProvider<?> source, @NotNull ItemUnit target) {
        ItemUnit current = target;
        for (DataBase<?> data : source.data()) {
            Object value = getDataSafe(source, data.identity());
            if (value != null) {
                current = setDataSafe(current, data.identity(), value);
            }
        }
        return current;
    }

    private static double parseBoundValue(@NotNull JsonElement el, @NotNull Location path) {
        if (el.isJsonPrimitive()) {
            return el.getAsDouble();
        }
        if (el instanceof JsonObject o && o.has("value")) {
            return parseBoundValue(o.get("value"), path);
        }
        throw new IllegalArgumentException("Invalid range bound in " + path);
    }

    @FunctionalInterface
    public interface ComponentEntryConsumer {

        void accept(@NotNull Location location, @NotNull Feature.Identity<DataBase<?>> identity, boolean removal, @NotNull JsonElement value);

    }

    public record Bounds(double min, double max) {

        public boolean contains(double value) {
            return value >= this.min && value <= this.max;
        }

    }

    public record ComponentPatch(@NotNull Feature.Identity<DataBase<?>> data, @Nullable Object value) {}

    public record Context(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location path, @NotNull Resource.Policy policy) {

        public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag resolveTag(@NotNull Feature.Type<T, U> type, @NotNull String raw) {
            return MinecraftLoaderSupport.resolveTag(this.platform, type, raw);
        }

        public @Nullable Feature.Identity<ItemBase> resolveItem(@NotNull String raw, @NotNull String role) {
            Location requested = parseLocation(raw);
            Feature.Identity<ItemBase> identity = this.platform.feature(Feature.Type.ITEM, requested);
            if ("minecraft".equals(requested.namespace()) && !identity.isPresent()) {
                if (this.policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown Minecraft " + role + " '" + requested + "' in " + this.path);
                }
                this.nexo.logger().debug("Skipping unknown Minecraft {} '{}' in {}", role, requested, this.path);
                return null;
            }
            return identity;
        }

        public @NotNull Feature.Identity<DataBase<?>> resolveData(@NotNull Location location) {
            return MinecraftLoaderSupport.resolveData(this.nexo, this.platform, location);
        }

        public @NotNull Feature.Identity<DataBase<?>> resolveData(@NotNull String path) {
            return MinecraftLoaderSupport.resolveData(this.nexo, this.platform, Location.of("minecraft", path));
        }

        public @Nullable Location parseLocationOrThrow(@NotNull String raw) {
            try {
                return parseLocation(raw);
            } catch (IllegalArgumentException ex) {
                if (this.policy == Resource.Policy.STRICT) {
                    throw ex;
                }
                return null;
            }
        }

        public @NotNull JsonElement req(@NotNull JsonObject obj, @NotNull String key) {
            JsonElement el = obj.get(key);
            if (el == null) {
                throw new IllegalArgumentException("Missing '" + key + "' in " + this.path);
            }
            return el;
        }

        public @NotNull String reqStr(@NotNull JsonObject obj, @NotNull String... keys) {
            String value = optStr(obj, keys);
            if (value == null) {
                throw new IllegalArgumentException("Missing string field '" + keys[0] + "' in " + this.path);
            }
            return value;
        }

        public @NotNull JsonArray reqArr(@NotNull JsonObject obj, @NotNull String key) {
            if (!(obj.get(key) instanceof JsonArray arr)) {
                throw new IllegalArgumentException("Missing array field '" + key + "' in " + this.path);
            }
            return arr;
        }

        public @NotNull JsonObject reqObj(@NotNull JsonElement element) {
            if (!(element instanceof JsonObject obj)) {
                throw new IllegalArgumentException("Expected object in " + this.path);
            }
            return obj;
        }

        public @NotNull JsonObject reqObj(@NotNull JsonObject obj, @NotNull String key) {
            if (!(obj.get(key) instanceof JsonObject child)) {
                throw new IllegalArgumentException("Missing object field '" + key + "' in " + this.path);
            }
            return child;
        }

    }

}
