package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.SimpleLoot;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Context;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.role.loot.EntityLootRole;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.random.RandomGenerator;

public abstract class MinecraftLootLoader
        implements ResourceLoader.Platform<Function<Feature.@NotNull Identity<?>, @Nullable LootBase>, MinecraftPlatform.Versioned> {

    private static final @NotNull Set<@NotNull String> V114_ENTRIES = Set.of("tag", "dynamic", "alternatives", "group", "sequence");
    private static final @NotNull Map<@NotNull String, @NotNull Format> COND_FORMATS = Map.ofEntries(
            Map.entry("inverted", Format.V1_14), Map.entry("alternative", Format.V1_14), Map.entry("survives_explosion", Format.V1_14),
            Map.entry("match_tool", Format.V1_14), Map.entry("block_state_property", Format.V1_14), Map.entry("value_check", Format.V1_17),
            Map.entry("any_of", Format.V1_20), Map.entry("all_of", Format.V1_20), Map.entry("random_chance_with_enchanted_bonus", Format.V1_20_5),
            Map.entry("enchantment_active_check", Format.V1_21_2), Map.entry("match_block", Format.V26_3),
            Map.entry("tool/can_silk_touch", Format.V26_3), Map.entry("tool/can_shear", Format.V26_3)
    );
    private static final @NotNull Map<@NotNull String, @NotNull Format> FUNC_FORMATS = Map.ofEntries(
            Map.entry("explosion_decay", Format.V1_14), Map.entry("apply_bonus", Format.V1_14), Map.entry("limit_count", Format.V1_14),
            Map.entry("copy_nbt", Format.V1_14), Map.entry("copy_state", Format.V1_14), Map.entry("sequence", Format.V1_14),
            Map.entry("set_potion", Format.V1_17), Map.entry("set_components", Format.V1_20_5), Map.entry("copy_components", Format.V1_20_5),
            Map.entry("copy_custom_data", Format.V1_20_5), Map.entry("set_custom_data", Format.V1_20_5), Map.entry("set_item", Format.V1_20_5),
            Map.entry("filtered", Format.V1_20_5), Map.entry("modify_contents", Format.V1_20_5),
            Map.entry("enchanted_count_increase", Format.V1_21_2), Map.entry("discard", Format.V26_3)
    );

    private final @NotNull Format format;

    protected MinecraftLootLoader(@NotNull Format format) {
        this.format = Objects.requireNonNull(format, "format");
    }

    @Override
    public @NotNull Class<MinecraftPlatform.Versioned> platform() {
        return MinecraftPlatform.Versioned.class;
    }

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".json");
    }

    @Override
    public final @Nullable Function<Feature.@NotNull Identity<?>, @Nullable LootBase> load(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            byte @NotNull [] data
    ) {
        return load(nexo, platform, path, data, Resource.Policy.LENIENT);
    }

    @Override
    public final @Nullable Function<Feature.@NotNull Identity<?>, @Nullable LootBase> load(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull Resource.Policy policy
    ) {
        JsonObject root = MinecraftLoaderSupport.parseJsonObject(data);
        if (root == null || !supportsTable(root)) {
            return null;
        }
        return parseTable(new Context(nexo, platform, path, policy), root);
    }

    protected boolean supportsTable(@NotNull JsonObject root) {
        return requiredFormat(root, 0).compareTo(this.format) <= 0;
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable LootBase> parseTable(@NotNull Context ctx, @NotNull JsonObject root) {
        Location tableType = this.format.atLeast(Format.V1_14) ? MinecraftLoaderSupport.optLoc(root, "type") : null;
        List<MinecraftLootModifiers.StackModifier> tableMods = this.format.atLeast(Format.V1_14)
                ? MinecraftLootModifiers.parseModifiers(ctx, this.format, root)
                : List.of();
        if (tableMods == null) {
            return null;
        }
        List<PoolSpec> pools = new ArrayList<>();
        if (root.has("pools")) {
            for (JsonElement poolEl : ctx.reqArr(root, "pools")) {
                PoolSpec pool = parsePool(ctx, ctx.reqObj(poolEl), tableMods);
                if (pool != null) {
                    pools.add(pool);
                }
            }
        }
        Supplier<Role> roleSupplier = roleFor(tableType);
        Feature.Tag typeTag = tableType != null ? Feature.Tag.of(tableType) : null;
        List<PoolSpec> frozenPools = List.copyOf(pools);
        return identity -> {
            SimpleLoot.Builder builder = SimpleLoot.builder(roleSupplier);
            if (typeTag != null) {
                builder.tag(typeTag);
            }
            return builder.generate((loot, world, random, simulate) -> {
                boolean generated = false;
                for (PoolSpec pool : frozenPools) {
                    generated |= pool.generate(loot, world, random, simulate);
                }
                return generated;
            }).build(identity);
        };
    }

    private @Nullable PoolSpec parsePool(@NotNull Context ctx, @NotNull JsonObject poolObj, @NotNull List<MinecraftLootModifiers.@NotNull StackModifier> tableMods) {
        MinecraftLootConditions.FloatProvider rolls = MinecraftLootConditions.parseProvider(ctx, ctx.req(poolObj, "rolls"), true);
        MinecraftLootConditions.FloatProvider bonus = poolObj.has("bonus_rolls")
                ? MinecraftLootConditions.parseProvider(ctx, poolObj.get("bonus_rolls"), true)
                : r -> 0.0F;
        MinecraftLootConditions.LootCondition cond = MinecraftLootConditions.parseConditions(ctx, this.format, poolObj);
        List<MinecraftLootModifiers.StackModifier> mods = cond != null ? MinecraftLootModifiers.parseModifiers(ctx, this.format, poolObj) : null;
        if (cond == null || mods == null) {
            return null;
        }
        List<MinecraftLootModifiers.StackModifier> combined = MinecraftLoaderSupport.concat(mods, tableMods);
        List<EntrySpec> entries = new ArrayList<>();
        for (JsonElement el : ctx.reqArr(poolObj, "entries")) {
            parseEntry(ctx, ctx.reqObj(el), combined, MinecraftLootConditions.ALWAYS_TRUE, 1, true, entries);
        }
        return entries.isEmpty() ? null : new PoolSpec(rolls, bonus, cond, List.copyOf(entries));
    }

    private void parseEntry(
            @NotNull Context ctx,
            @NotNull JsonObject entryObj,
            @NotNull List<MinecraftLootModifiers.@NotNull StackModifier> parentMods,
            @NotNull MinecraftLootConditions.LootCondition parentCond,
            int weightMul,
            boolean flattenGroup,
            @NotNull List<@NotNull EntrySpec> out
    ) {
        Location entryType = MinecraftLoaderSupport.parseLocation(ctx.reqStr(entryObj, "type"));
        int baseWeight = entryObj.has("weight") ? entryObj.get("weight").getAsInt() : 1;
        int weight = baseWeight * weightMul;
        if (baseWeight <= 0 || weight <= 0) {
            throw new IllegalArgumentException("Loot entry weight must be positive: " + ctx.path());
        }
        MinecraftLootConditions.LootCondition parsedCond = MinecraftLootConditions.parseConditions(ctx, this.format, entryObj);
        List<MinecraftLootModifiers.StackModifier> entryMods = parsedCond != null ? MinecraftLootModifiers.parseModifiers(ctx, this.format, entryObj) : null;
        if (parsedCond == null || entryMods == null) {
            return;
        }
        MinecraftLootConditions.LootCondition cond = parentCond.and(parsedCond);
        List<MinecraftLootModifiers.StackModifier> mods = MinecraftLoaderSupport.concat(entryMods, parentMods);
        String mcType = "minecraft".equals(entryType.namespace()) ? entryType.path() : "";
        switch (mcType) {
            case "item" -> {
                Feature.Identity<ItemBase> item = ctx.resolveItem(ctx.reqStr(entryObj, "name"), "loot item");
                if (item != null) {
                    out.add(new EntrySpec(weight, cond, (l, w, r, s) -> emitItem(ctx.nexo(), l, w, r, item, mods, s)));
                }
            }
            case "empty" -> out.add(new EntrySpec(weight, cond, (l, w, r, s) -> false));
            case "loot_table" -> {
                JsonElement tgt = this.format.atLeast(Format.V1_20_5) && entryObj.has("value") ? entryObj.get("value") : entryObj.get("name");
                if (tgt instanceof JsonPrimitive p && p.isString()) {
                    Feature.Identity<LootBase> nested = ctx.platform().feature(Feature.Type.LOOT, MinecraftLoaderSupport.parseLocation(p.getAsString()));
                    out.add(new EntrySpec(weight, cond, (l, w, r, s) -> {
                        LootBase resolved = nested.orNull();
                        return resolved != null && resolved.generate(l, w, r, s);
                    }));
                } else if (this.format.atLeast(Format.V1_20_5) && tgt instanceof JsonObject o) {
                    Function<Feature.Identity<?>, LootBase> inline = parseTable(ctx, o);
                    if (inline != null) {
                        out.add(new EntrySpec(weight, cond, (l, w, r, s) -> {
                            LootBase resolved = inline.apply(l.feature().identity());
                            return resolved != null && resolved.generate(l, w, r, s);
                        }));
                    }
                } else {
                    throw new IllegalArgumentException("Invalid loot_table entry target in " + ctx.path());
                }
            }
            case "tag" -> {
                if (!this.format.atLeast(Format.V1_14)) {
                    return;
                }
                String raw = ctx.reqStr(entryObj, "name", "items");
                Feature.Tag tag = ctx.resolveTag(Feature.Type.ITEM, raw);
                boolean expand = MinecraftLoaderSupport.bool(entryObj, "expand");
                SimpleLoot.GenerateAction action = (l, w, r, s) -> {
                    Collection<ItemBase> items = ctx.nexo().features().all(Feature.Type.ITEM, tag);
                    if (items.isEmpty()) {
                        return false;
                    }
                    List<ItemBase> list = List.copyOf(items);
                    if (expand) {
                        return emitItem(ctx.nexo(), l, w, r, list.get(r.nextInt(list.size())).identity(), mods, s);
                    }
                    boolean gen = false;
                    for (ItemBase item : list) {
                        gen |= emitItem(ctx.nexo(), l, w, r, item.identity(), mods, s);
                    }
                    return gen;
                };
                Supplier<List<EntrySpec>> expander = expand ? () -> ctx.nexo().features().all(Feature.Type.ITEM, tag).stream()
                        .map(i -> new EntrySpec(weight, cond, (l, w, r, s) -> emitItem(ctx.nexo(), l, w, r, i.identity(), mods, s))).toList() : null;
                out.add(new EntrySpec(weight, cond, action, expander));
            }
            case "alternatives", "group", "sequence" -> {
                if (!this.format.atLeast(Format.V1_14)) {
                    return;
                }
                JsonArray childrenArr = ctx.reqArr(entryObj, "children");
                if (flattenGroup && "group".equals(mcType)) {
                    childrenArr.forEach(c -> parseEntry(ctx, ctx.reqObj(c), mods, cond, weight, true, out));
                    return;
                }
                List<EntrySpec> children = new ArrayList<>();
                childrenArr.forEach(c -> parseEntry(ctx, ctx.reqObj(c), mods, MinecraftLootConditions.ALWAYS_TRUE, 1, false, children));
                if (!children.isEmpty()) {
                    List<EntrySpec> frozen = List.copyOf(children);
                    out.add(new EntrySpec(weight, cond, (l, w, r, s) -> {
                        boolean gen = false;
                        for (EntrySpec c : frozen) {
                            boolean pass = c.condition().test(l, w, r);
                            if ("sequence".equals(mcType) && !pass) {
                                break;
                            }
                            if (pass) {
                                if ("alternatives".equals(mcType)) {
                                    return c.action().generate(l, w, r, s);
                                }
                                gen |= c.action().generate(l, w, r, s);
                            }
                        }
                        return gen;
                    }));
                }
            }
            case "dynamic" -> {
                Location dyn = MinecraftLoaderSupport.optLoc(entryObj, "name", "value");
                if (dyn != null && "minecraft".equals(dyn.namespace()) && "sherds".equals(dyn.path())) {
                    out.add(new EntrySpec(weight, cond, (l, w, r, s) -> MinecraftLootModifiers.emitDynamicSherds(ctx.nexo(), ctx.platform(), l, w, r, mods, s)));
                } else if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Dynamic loot entry is not supported under STRICT policy: " + ctx.path());
                } else {
                    out.add(new EntrySpec(weight, cond, (l, w, r, s) -> false));
                }
            }
            default -> {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unsupported loot entry type '" + entryType + "' in " + ctx.path());
                }
            }
        }
    }

    static @Nullable ItemUnit materializeStack(@NotNull Nexo nexo, @NotNull MutableStack stack, int count) {
        ItemUnit unit = nexo.units().create(stack.item(), count);
        if (unit != null) {
            for (UnaryOperator<ItemUnit> t : stack.transforms()) {
                unit = t.apply(unit);
            }
        }
        return unit;
    }

    static boolean emitItem(
            @NotNull Nexo nexo,
            @NotNull LootUnit loot,
            @Nullable WorldUnit world,
            @NotNull RandomGenerator random,
            @NotNull Feature.Identity<ItemBase> item,
            @NotNull List<MinecraftLootModifiers.@NotNull StackModifier> modifiers,
            boolean simulate
    ) {
        MutableStack stack = new MutableStack(item, 1, List.of());
        for (MinecraftLootModifiers.StackModifier m : modifiers) {
            stack = m.apply(loot, world, random, stack);
            if (stack.count() <= 0) {
                return false;
            }
        }
        Vault<ItemUnit> target = MinecraftLoaderSupport.findOutputVault(loot, "drops", null);
        ItemUnit unit = target != null ? materializeStack(nexo, stack, stack.count()) : null;
        return target != null && unit != null && target.insert(unit, stack.count(), simulate) > 0;
    }

    static @Nullable ItemUnit toolOf(@NotNull LootUnit loot) {
        return switch (loot.role()) {
            case BlockLootRole b -> b.tool();
            case EntityLootRole e -> e.weapon();
            case null, default -> null;
        };
    }

    static @Nullable EntityUnit entityOf(@NotNull LootUnit loot) {
        return switch (loot.role()) {
            case EntityLootRole e -> e.target();
            case BlockLootRole b -> b.entity();
            case ContainerLootRole c -> c.opener();
            case null, default -> null;
        };
    }

    private static @NotNull Format requiredFormat(@Nullable JsonElement el, int kind) {
        if (el == null || el.isJsonNull()) {
            return Format.V1_9;
        }
        if (el.isJsonPrimitive()) {
            return kind == 2 && el.getAsJsonPrimitive().isString() ? Format.V26_3 : Format.V1_9;
        }
        if (el.isJsonArray()) {
            Format min = Format.V1_9;
            for (JsonElement child : el.getAsJsonArray()) {
                min = maxFmt(min, requiredFormat(child, kind));
            }
            return min;
        }
        JsonObject o = el.getAsJsonObject();
        Format min = Format.V1_9;
        if (kind == 0) {
            JsonObject rollsObj = MinecraftLoaderSupport.optObj(o, "rolls");
            if (o.has("type") || o.has("functions") || (rollsObj != null && rollsObj.has("type"))) {
                min = maxFmt(min, Format.V1_14);
            }
            if (o.has("random_sequence")) {
                min = maxFmt(min, Format.V1_20);
            }
            if (o.has("modifier") || o.has("modifiers") || o.has("condition")) {
                min = Format.V26_3;
            }
            min = maxFmt(min, requiredFormat(o.get("pools"), 0), requiredFormat(o.get("entries"), 1));
            return maxFmt(min, requiredFormat(o.get("conditions"), 2), requiredFormat(o.get("condition"), 2),
                    requiredFormat(o.get("functions"), 3), requiredFormat(o.get("modifier"), 3), requiredFormat(o.get("modifiers"), 3));
        }
        if (kind == 1) {
            Location t = MinecraftLoaderSupport.optLoc(o, "type");
            String p = t != null && "minecraft".equals(t.namespace()) ? t.path() : "";
            if (V114_ENTRIES.contains(p)) {
                min = maxFmt(min, Format.V1_14);
            }
            if ("loot_table".equals(p) && o.has("value")) {
                min = maxFmt(min, Format.V1_20_5, o.get("value").isJsonObject() ? requiredFormat(o.get("value"), 0) : Format.V1_9);
            }
            if (("tag".equals(p) && o.has("items")) || o.has("modifier") || o.has("modifiers") || o.has("condition")) {
                min = Format.V26_3;
            }
            return maxFmt(min, requiredFormat(o.get("children"), 1), requiredFormat(o.get("conditions"), 2), requiredFormat(o.get("condition"), 2),
                    requiredFormat(o.get("functions"), 3), requiredFormat(o.get("modifier"), 3), requiredFormat(o.get("modifiers"), 3));
        }
        if (kind == 2) {
            if (o.has("type")) {
                min = Format.V26_3;
            }
            Location id = MinecraftLoaderSupport.optLoc(o, "condition");
            if (id != null && "minecraft".equals(id.namespace())) {
                min = maxFmt(min, COND_FORMATS.getOrDefault(id.path(), Format.V1_9));
            }
            return maxFmt(min, requiredFormat(o.get("term"), 2), requiredFormat(o.get("terms"), 2));
        }
        if (o.has("on_fail") || o.has("on_pass") || o.has("condition")
                || (MinecraftLoaderSupport.optStr(o, "function") == null && MinecraftLoaderSupport.optStr(o, "type") != null)) {
            min = Format.V26_3;
        }
        Location id = MinecraftLoaderSupport.optLoc(o, "function");
        String p = id != null && "minecraft".equals(id.namespace()) ? id.path() : "";
        min = maxFmt(min, FUNC_FORMATS.getOrDefault(p, Format.V1_9));
        if ("set_count".equals(p) && o.has("add")) {
            min = maxFmt(min, Format.V1_17);
        }
        if ((!"filtered".equals(p) && o.has("modifier")) || ("sequence".equals(p) && o.has("modifiers"))) {
            min = Format.V26_3;
        }
        return maxFmt(min, requiredFormat(o.get("conditions"), 2), requiredFormat(o.get("functions"), 3),
                requiredFormat(o.get("modifier"), 3), requiredFormat(o.get("modifiers"), 3),
                requiredFormat(o.get("on_pass"), 3), requiredFormat(o.get("on_fail"), 3));
    }

    private static @NotNull Format maxFmt(@NotNull Format... formats) {
        Format best = Format.V1_9;
        for (Format f : formats) {
            if (f.compareTo(best) > 0) {
                best = f;
            }
        }
        return best;
    }

    private static @NotNull Supplier<Role> roleFor(@Nullable Location t) {
        if (t == null || !"minecraft".equals(t.namespace())) {
            return () -> null;
        }
        return switch (t.path()) {
            case "block" -> BlockLootRole::new;
            case "entity" -> EntityLootRole::new;
            case "chest", "barter", "archaeology", "vault" -> ContainerLootRole::new;
            default -> () -> null;
        };
    }

    protected enum Format {
        V1_9,
        V1_14,
        V1_17,
        V1_20,
        V1_20_5,
        V1_21_2,
        V26_3;

        boolean atLeast(@NotNull Format required) {
            return this.compareTo(required) >= 0;
        }
    }

    record MutableStack(@NotNull Feature.Identity<ItemBase> item, int count, @NotNull List<@NotNull UnaryOperator<ItemUnit>> transforms) {

        @NotNull MutableStack withItem(@NotNull Feature.Identity<ItemBase> next) {
            return new MutableStack(next, this.count, this.transforms);
        }

        @NotNull MutableStack withCount(int next) {
            return new MutableStack(this.item, next, this.transforms);
        }

        @NotNull MutableStack withTransform(@NotNull UnaryOperator<ItemUnit> transform) {
            List<UnaryOperator<ItemUnit>> next = new ArrayList<>(this.transforms.size() + 1);
            next.addAll(this.transforms);
            next.add(transform);
            return new MutableStack(this.item, this.count, List.copyOf(next));
        }

    }

    private record EntrySpec(
            int weight,
            @NotNull MinecraftLootConditions.LootCondition condition,
            @NotNull SimpleLoot.GenerateAction action,
            @Nullable Supplier<@NotNull List<@NotNull EntrySpec>> expander
    ) {

        private EntrySpec(int weight, @NotNull MinecraftLootConditions.LootCondition condition, @NotNull SimpleLoot.GenerateAction action) {
            this(weight, condition, action, null);
        }

    }

    private record PoolSpec(
            @NotNull MinecraftLootConditions.FloatProvider rolls,
            @NotNull MinecraftLootConditions.FloatProvider bonusRolls,
            @NotNull MinecraftLootConditions.LootCondition condition,
            @NotNull List<@NotNull EntrySpec> entries
    ) {

        boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
            if (!this.condition.test(loot, world, random) || this.entries.isEmpty()) {
                return false;
            }
            List<EntrySpec> eligible = new ArrayList<>();
            int totalWeight = 0;
            for (EntrySpec e : this.entries) {
                for (EntrySpec res : e.expander() == null ? List.of(e) : e.expander().get()) {
                    if (res.condition().test(loot, world, random)) {
                        eligible.add(res);
                        totalWeight += res.weight();
                    }
                }
            }
            if (eligible.isEmpty() || totalWeight <= 0) {
                return false;
            }
            int rollCount = Math.max(0, this.rolls.sampleInt(random) + this.bonusRolls.sampleInt(random));
            boolean generated = false;
            for (int i = 0; i < rollCount; i++) {
                int pick = random.nextInt(totalWeight);
                int cum = 0;
                for (EntrySpec e : eligible) {
                    cum += e.weight();
                    if (pick < cum) {
                        generated |= e.action().generate(loot, world, random, simulate);
                        break;
                    }
                }
            }
            return generated;
        }

    }

}
