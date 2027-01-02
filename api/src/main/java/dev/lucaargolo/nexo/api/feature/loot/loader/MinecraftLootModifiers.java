package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootConditions.FloatProvider;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootConditions.ItemMatcher;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootConditions.LootCondition;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootLoader.Format;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootLoader.MutableStack;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Context;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.EntityLootRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;
import java.util.stream.Collectors;

final class MinecraftLootModifiers {

    private static final @NotNull StackModifier NOOP = (loot, world, random, stack) -> stack;
    private static final @NotNull Feature.Tag SMELTING_TAG = Feature.Tag.of("minecraft", "smelting");
    private static final @NotNull Map<@NotNull String, @NotNull String> SMELTING_FALLBACKS = Arrays.stream((
            "beef=cooked_beef,porkchop=cooked_porkchop,chicken=cooked_chicken,mutton=cooked_mutton,rabbit=cooked_rabbit,cod=cooked_cod,salmon=cooked_salmon,"
                    + "potato=baked_potato,kelp=dried_kelp,raw_iron=iron_ingot,raw_copper=copper_ingot,raw_gold=gold_ingot,iron_ore=iron_ingot,"
                    + "copper_ore=copper_ingot,gold_ore=gold_ingot,deepslate_iron_ore=iron_ingot,deepslate_copper_ore=copper_ingot,deepslate_gold_ore=gold_ingot,"
                    + "nether_gold_ore=gold_ingot,ancient_debris=netherite_scrap,sand=glass,red_sand=glass,cobblestone=stone,stone=smooth_stone,"
                    + "netherrack=nether_brick,clay_ball=brick,wet_sponge=sponge,chorus_fruit=popped_chorus_fruit,cactus=green_dye").split(","))
            .map(s -> s.split("=")).collect(Collectors.toUnmodifiableMap(p -> p[0], p -> p[1]));

    private MinecraftLootModifiers() {}

    static @Nullable List<@NotNull StackModifier> parseModifiers(@NotNull Context ctx, @NotNull Format format, @NotNull JsonObject container) {
        List<JsonElement> raw = new ArrayList<>();
        MinecraftLoaderSupport.collectElements(container.get("functions"), true, raw);
        if (format.atLeast(Format.V26_3)) {
            MinecraftLoaderSupport.collectElements(container.get("modifier"), true, raw);
            MinecraftLoaderSupport.collectElements(container.get("modifiers"), true, raw);
        }
        List<StackModifier> mods = new ArrayList<>(raw.size());
        for (JsonElement el : raw) {
            StackModifier m = parseModifier(ctx, format, el.getAsJsonObject());
            if (m == null) {
                return null;
            }
            mods.add(m);
        }
        return List.copyOf(mods);
    }

    static @Nullable Feature.Identity<DataBase<?>> resolveDataByName(
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable BlockUnit block,
            @Nullable Feature<?, ?> feature,
            @NotNull String raw,
            boolean blockProp
    ) {
        String name = raw.indexOf('[') >= 0 ? raw.substring(0, raw.indexOf('[')) : raw;
        if (name.isEmpty()) {
            return null;
        }
        Location blockLoc = blockProp && feature != null ? feature.location() : null;
        if (!blockProp && name.indexOf(':') >= 0) {
            Feature.Identity<DataBase<?>> direct = MinecraftLoaderSupport.tryOrNull(
                    () -> MinecraftLoaderSupport.resolveData(platform.nexo(), platform, Location.parse(name)));
            if (direct != null && direct.isPresent()) {
                return direct;
            }
        }
        if (feature instanceof DataInitializer init) {
            for (Feature.Identity<? extends DataBase<?>> rawId : init.initialData()) {
                if (matchesDataId(rawId.location(), rawId.orElse(null), blockLoc, name, raw)) {
                    return Nexo.<Feature.Identity<DataBase<?>>>type(Feature.Identity.class).cast(rawId);
                }
            }
        }
        if (block != null && !blockProp) {
            List<DataBase<?>> list = MinecraftLoaderSupport.tryOrNull(block::data);
            if (list != null) {
                for (DataBase<?> data : list) {
                    if (matchesDataId(data.location(), data, null, name, raw)) {
                        return Nexo.<Feature.Identity<DataBase<?>>>type(Feature.Identity.class).cast(data.identity());
                    }
                }
            }
        }
        List<String> nss = feature != null && !"minecraft".equals(feature.location().namespace())
                ? List.of(feature.location().namespace(), "minecraft")
                : List.of("minecraft");
        List<String> paths = blockLoc != null ? List.of(blockLoc.path() + "/" + name, blockLoc.path() + "_" + name, name) : List.of(name);
        for (String p : paths) {
            for (String ns : nss) {
                Feature.Identity<DataBase<?>> id = MinecraftLoaderSupport.tryOrNull(
                        () -> MinecraftLoaderSupport.resolveData(platform.nexo(), platform, Location.of(ns, p)));
                if (id != null && id.isPresent()
                        && (blockLoc == null || !p.equals(name) || (id.orElse(null) instanceof DataBase.Constrained<?> c && c.name().equals(name)))) {
                    return id;
                }
            }
        }
        return null;
    }

    static boolean emitDynamicSherds(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull LootUnit loot,
            @Nullable WorldUnit world,
            @NotNull RandomGenerator random,
            @NotNull List<@NotNull StackModifier> modifiers,
            boolean simulate
    ) {
        BlockUnit block = loot.role() instanceof BlockLootRole role ? role.block() : null;
        JsonElement ser = block != null ? MinecraftLoaderSupport.getDataJson(block, MinecraftLoaderSupport.resolveData(platform, "pot_decorations")) : null;
        if (ser == null) {
            return false;
        }
        List<String> items = new ArrayList<>();
        collectDecorativeItems(ser, items);
        boolean generated = false;
        for (String rawItem : items) {
            Location loc = MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(rawItem));
            if (loc != null && !("minecraft".equals(loc.namespace()) && ("brick".equals(loc.path()) || "air".equals(loc.path())))) {
                Feature.Identity<ItemBase> item = MinecraftLoaderSupport.resolveFeature(nexo, platform, Feature.Type.ITEM, loc);
                if (item.isPresent() && MinecraftLootLoader.emitItem(nexo, loot, world, random, item, modifiers, simulate)) {
                    generated = true;
                }
            }
        }
        return generated;
    }

    private static @Nullable List<@NotNull StackModifier> parseNestedModifiers(@NotNull Context ctx, @NotNull Format format, @Nullable JsonElement el) {
        if (el == null || el.isJsonNull()) {
            return List.of();
        }
        JsonObject w = new JsonObject();
        w.add("functions", el);
        return parseModifiers(ctx, format, w);
    }

    private static @Nullable StackModifier parseModifier(@NotNull Context ctx, @NotNull Format format, @NotNull JsonObject o) {
        Location type = MinecraftLoaderSupport.parseLocation(ctx.reqStr(o, "function", "type"));
        LootCondition cond = MinecraftLootConditions.parseConditions(ctx, format, o);
        if (cond == null) {
            return null;
        }
        String mcType = "minecraft".equals(type.namespace()) ? type.path() : "";
        StackModifier fn = switch (mcType) {
            case "set_count" -> {
                FloatProvider count = MinecraftLootConditions.parseProvider(ctx, ctx.req(o, "count"), true);
                boolean add = MinecraftLoaderSupport.bool(o, "add");
                yield (l, w, r, s) -> s.withCount(Math.max(0, add ? s.count() + count.sampleInt(r) : count.sampleInt(r)));
            }
            case "limit_count" -> {
                JsonElement lim = ctx.req(o, "limit");
                FloatProvider minP = lim instanceof JsonObject lo && lo.has("min") ? MinecraftLootConditions.parseProvider(ctx, lo.get("min"), true) : null;
                FloatProvider maxP = lim.isJsonPrimitive() ? r -> lim.getAsInt()
                        : lim instanceof JsonObject lo ? (lo.has("max") ? MinecraftLootConditions.parseProvider(ctx, lo.get("max"), true) : null) : null;
                if (!lim.isJsonPrimitive() && !lim.isJsonObject()) {
                    throw new IllegalArgumentException("Invalid limit_count 'limit' in " + ctx.path());
                }
                yield (l, w, r, s) -> {
                    int c = minP != null ? Math.max(s.count(), minP.sampleInt(r)) : s.count();
                    return s.withCount(Math.max(0, maxP != null ? Math.min(c, maxP.sampleInt(r)) : c));
                };
            }
            case "set_item" -> {
                if (!format.atLeast(Format.V1_20_5)) {
                    yield null;
                }
                Feature.Identity<ItemBase> repl = ctx.resolveItem(ctx.reqStr(o, "item"), "set_item");
                yield repl == null ? null : (l, w, r, s) -> s.withItem(repl);
            }
            case "copy_components" -> {
                if (!"block_entity".equals(MinecraftLoaderSupport.strOr(o, "source", "block_entity"))) {
                    yield NOOP;
                }
                List<Location> inc = MinecraftLoaderSupport.strings(o.get("include")).stream().map(MinecraftLoaderSupport::parseLocation).toList();
                List<Location> exc = MinecraftLoaderSupport.strings(o.get("exclude")).stream().map(MinecraftLoaderSupport::parseLocation).toList();
                yield (l, w, r, s) -> {
                    BlockUnit block = l.role() instanceof BlockLootRole role ? role.block() : null;
                    return block != null ? s.withTransform(item -> copyBlockData(ctx.platform(), block, item, inc, exc, false)) : s;
                };
            }
            case "copy_nbt", "copy_custom_data" -> {
                if (!"block_entity".equals(MinecraftLoaderSupport.strOr(o, "source", "block_entity"))) {
                    yield NOOP;
                }
                List<CopyOp> ops = new ArrayList<>();
                if (o.get("ops") instanceof JsonArray arr) {
                    arr.forEach(e -> {
                        if (e instanceof JsonObject opObj) {
                            String src = MinecraftLoaderSupport.optStr(opObj, "source");
                            String tgt = MinecraftLoaderSupport.optStr(opObj, "target", "source");
                            if (src != null && tgt != null) {
                                ops.add(new CopyOp(src, tgt, MinecraftLoaderSupport.strOr(opObj, "op", "replace")));
                            }
                        }
                    });
                }
                yield (l, w, r, s) -> {
                    BlockUnit block = l.role() instanceof BlockLootRole role ? role.block() : null;
                    if (block == null) {
                        return s;
                    }
                    return s.withTransform(item -> {
                        if (ops.isEmpty()) {
                            return copyBlockData(ctx.platform(), block, item, List.of(), List.of(), true);
                        }
                        ItemUnit cur = item;
                        for (CopyOp op : ops) {
                            Feature.Identity<DataBase<?>> sId = resolveDataByName(ctx.platform(), block, block.feature(), op.source(), false);
                            Object val = sId != null ? MinecraftLoaderSupport.getDataSafe(block, sId) : null;
                            Feature.Identity<DataBase<?>> tId = val == null ? null : op.target().equals(op.source()) ? sId
                                    : resolveDataByName(ctx.platform(), null, cur.feature(), op.target(), false);
                            if (val != null && tId != null) {
                                Object ex = !"replace".equals(op.op()) ? MinecraftLoaderSupport.getDataSafe(cur, tId) : null;
                                cur = MinecraftLoaderSupport.setDataSafe(cur, tId, ex != null ? mergeValues(ex, val, op.op()) : val);
                            }
                        }
                        return cur;
                    });
                };
            }
            case "copy_state" -> {
                Location bLoc = MinecraftLoaderSupport.optLoc(o, "block");
                List<String> props = MinecraftLoaderSupport.strings(o.get("properties"));
                yield (l, w, r, s) -> {
                    BlockUnit block = l.role() instanceof BlockLootRole role ? role.block() : null;
                    if (block == null || (bLoc != null && ctx.platform().feature(Feature.Type.BLOCK, bLoc).isPresent()
                            && ctx.platform().feature(Feature.Type.BLOCK, bLoc).orNull() != block.feature())) {
                        return s;
                    }
                    return s.withTransform(item -> {
                        if (props.isEmpty()) {
                            return copyConstrainedData(block, item);
                        }
                        ItemUnit cur = item;
                        for (String prop : props) {
                            Feature.Identity<DataBase<?>> id = resolveDataByName(ctx.platform(), block, block.feature(), prop, true);
                            Object val = id != null ? MinecraftLoaderSupport.getDataSafe(block, id) : null;
                            cur = id != null && val != null ? MinecraftLoaderSupport.setDataSafe(cur, id, val) : cur;
                        }
                        return cur;
                    });
                };
            }
            case "set_components" -> {
                JsonElement ce = o.get("components");
                if (ce != null && !ce.isJsonNull() && !ce.isJsonObject()) {
                    throw new IllegalArgumentException("set_components 'components' must be an object in " + ctx.path());
                }
                List<Map.Entry<String, JsonElement>> entries = ce instanceof JsonObject co ? List.copyOf(co.entrySet()) : List.of();
                yield entries.isEmpty() ? NOOP : (l, w, r, s) -> s.withTransform(item -> {
                    ItemUnit cur = item;
                    for (var e : entries) {
                        boolean rem = e.getKey().startsWith("!");
                        String rawId = rem ? e.getKey().substring(1) : e.getKey();
                        Location loc = ctx.parseLocationOrThrow(rawId);
                        Feature.Identity<DataBase<?>> id = loc != null ? ctx.resolveData(loc) : null;
                        DataBase<?> data = id != null ? id.orNull() : null;
                        if (id == null || data == null) {
                            continue;
                        }
                        cur = rem || e.getValue().isJsonNull()
                                ? MinecraftLoaderSupport.setDataSafe(cur, id, null)
                                : MinecraftLoaderSupport.applyDataCandidates(cur, id, List.of(e.getValue()), ctx.policy(), ctx.path(), "set_components");
                    }
                    return cur;
                });
            }
            case "set_name" -> {
                Feature.Identity<DataBase<?>> nameId = ctx.resolveData("item_name".equals(MinecraftLoaderSupport.optStr(o, "target")) ? "item_name" : "custom_name");
                JsonElement nameEl = o.get("name");
                yield (l, w, r, s) -> {
                    if (nameEl != null && !nameEl.isJsonNull()) {
                        return s.withTransform(item -> {
                            DataBase<?> d = nameId.orNull();
                            Object v = d != null ? MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.rawData(d).deserialize(nameEl)) : null;
                            if (v != null) {
                                return MinecraftLoaderSupport.setDataSafe(item, nameId, v);
                            }
                            Feature.Identity<TextData> tdId = TextData.get(ctx.nexo());
                            DataBase<?> td = tdId.orNull();
                            Object tv = td != null ? MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.rawData(td).deserialize(nameEl)) : null;
                            return tv != null ? MinecraftLoaderSupport.setDataSafe(item, tdId, tv) : item;
                        });
                    }
                    EntityUnit ent = MinecraftLootLoader.entityOf(l);
                    Object inh = ent != null ? MinecraftLoaderSupport.getDataSafe(ent, nameId) : null;
                    return inh != null ? s.withTransform(item -> MinecraftLoaderSupport.setDataSafe(item, nameId, inh)) : s;
                };
            }
            case "copy_name" -> {
                String src = MinecraftLoaderSupport.strOr(o, "source", "block_entity");
                Feature.Identity<DataBase<?>> nameId = ctx.resolveData("custom_name");
                yield (l, w, r, s) -> {
                    DataProvider<?> prov = "this".equals(src) && l.role() instanceof EntityLootRole e && e.target() != null ? e.target()
                            : l.role() instanceof BlockLootRole b ? (b.block() != null ? b.block() : b.entity()) : MinecraftLootLoader.entityOf(l);
                    Object inh = prov != null ? MinecraftLoaderSupport.getDataSafe(prov, nameId) : null;
                    return inh != null ? s.withTransform(item -> MinecraftLoaderSupport.setDataSafe(item, nameId, inh)) : s;
                };
            }
            case "set_lore" -> {
                JsonElement loreEl = o.get("lore");
                JsonElement modeEl = o.get("mode");
                boolean append = "append".equals(modeEl instanceof JsonPrimitive p ? p.getAsString()
                        : modeEl instanceof JsonObject mo ? MinecraftLoaderSupport.strOr(mo, "type", "replace") : "replace");
                Feature.Identity<DataBase<?>> loreId = ctx.resolveData("lore");
                yield loreEl == null || loreEl.isJsonNull() ? NOOP : (l, w, r, s) -> s.withTransform(item -> {
                    DataBase<?> data = loreId.orNull();
                    if (data == null) {
                        return item;
                    }
                    ItemUnit updated = MinecraftLoaderSupport.tryOrNull(() -> {
                        Object inc = MinecraftLoaderSupport.rawData(data).deserialize(loreEl);
                        Object ex = append ? MinecraftLoaderSupport.getDataSafe(item, loreId) : null;
                        if (ex == null) {
                            return MinecraftLoaderSupport.setDataSafe(item, loreId, inc);
                        }
                        JsonElement exJ = MinecraftLoaderSupport.rawData(data).serialize(ex);
                        if (exJ instanceof JsonArray a1 && loreEl instanceof JsonArray a2) {
                            JsonArray merged = new JsonArray();
                            a1.forEach(merged::add);
                            a2.forEach(merged::add);
                            return MinecraftLoaderSupport.setDataSafe(item, loreId, MinecraftLoaderSupport.rawData(data).deserialize(merged));
                        }
                        return MinecraftLoaderSupport.setDataSafe(item, loreId, mergeValues(ex, inc, "append"));
                    });
                    return updated != null ? updated : item;
                });
            }
            case "set_damage" -> {
                FloatProvider dmg = MinecraftLootConditions.parseProvider(ctx, ctx.req(o, "damage"), false);
                boolean add = MinecraftLoaderSupport.bool(o, "add");
                Feature.Identity<DataBase<?>> dmgId = ctx.resolveData("damage");
                Feature.Identity<DataBase<?>> maxId = ctx.resolveData("max_damage");
                yield (l, w, r, s) -> {
                    float sampled = dmg.sample(r);
                    return s.withTransform(item -> {
                        if (!(MinecraftLoaderSupport.getDataSafe(item, maxId) instanceof Number maxN) || maxN.intValue() <= 0) {
                            return item;
                        }
                        int max = maxN.intValue();
                        float base = add && MinecraftLoaderSupport.getDataSafe(item, dmgId) instanceof Number cur
                                ? 1.0F - (float) cur.intValue() / (float) max
                                : 0.0F;
                        return MinecraftLoaderSupport.setDataSafe(item, dmgId, (int) Math.floor((1.0F - Math.max(0.0F, Math.min(1.0F, sampled + base))) * (float) max));
                    });
                };
            }
            case "set_data" -> {
                MinecraftLootConditions.parseProvider(ctx, ctx.req(o, "data"), true);
                yield NOOP;
            }
            case "set_potion" -> {
                String raw = ctx.reqStr(o, "id", "potion");
                Location parsedLoc = raw.startsWith("#") ? null : MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(raw));
                String potionId = parsedLoc != null ? parsedLoc.toString() : raw;
                JsonObject po = new JsonObject();
                po.addProperty("potion", potionId);
                List.of("custom_color", "custom_effects", "custom_name").forEach(f -> {
                    if (o.has(f) && !o.get(f).isJsonNull()) {
                        po.add(f, o.get(f));
                    }
                });
                List<JsonElement> cands = List.of(po, new JsonPrimitive(potionId));
                Feature.Identity<DataBase<?>> pData = ctx.resolveData("potion_contents");
                yield (l, w, r, s) -> s.withTransform(item -> MinecraftLoaderSupport.applyDataCandidates(item, pData, cands, ctx.policy(), ctx.path(), "set_potion"));
            }
            case "set_enchantments" -> {
                JsonObject enchObj = ctx.reqObj(ctx.req(o, "enchantments"));
                List<Map.Entry<Location, FloatProvider>> lvls = enchObj.entrySet().stream()
                        .map(e -> Map.entry(MinecraftLoaderSupport.parseLocation(e.getKey()), MinecraftLootConditions.parseProvider(ctx, e.getValue(), true))).toList();
                boolean add = MinecraftLoaderSupport.bool(o, "add");
                Feature.Identity<DataBase<?>> eData = ctx.resolveData("enchantments");
                yield (l, w, r, s) -> {
                    Map<Location, Integer> sampled = new LinkedHashMap<>();
                    lvls.forEach(e -> sampled.put(e.getKey(), Math.max(0, e.getValue().sampleInt(r))));
                    return s.withTransform(item -> {
                        Map<Location, Integer> merged = new LinkedHashMap<>(
                                add ? MinecraftLootConditions.readEnchantments(ctx.platform(), item, MinecraftLootConditions.ENCHANTMENTS) : Map.of());
                        sampled.forEach((k, v) -> {
                            if (v > 0 || add) {
                                Location ex = MinecraftLootConditions.matchingEnchantKey(merged, k);
                                int next = add ? (ex != null ? merged.get(ex) : 0) + v : v;
                                if (ex != null) {
                                    merged.remove(ex);
                                }
                                if (next > 0) {
                                    merged.put(k, next);
                                }
                            }
                        });
                        JsonObject flat = new JsonObject();
                        merged.forEach((k, v) -> flat.addProperty(k.toString(), v));
                        JsonObject wl = new JsonObject();
                        wl.add("levels", flat.deepCopy());
                        JsonObject wt = wl.deepCopy();
                        wt.addProperty("show_in_tooltip", true);
                        return MinecraftLoaderSupport.applyDataCandidates(item, eData, List.of(wl, wt, flat), ctx.policy(), ctx.path(), "set_enchantments");
                    });
                };
            }
            case "set_stew_effect" -> {
                List<StewEffect> effects = new ArrayList<>();
                collectStewEffects(ctx, o.has("effects") ? o.get("effects") : ctx.req(o, "effect"), effects);
                if (effects.isEmpty()) {
                    throw new IllegalArgumentException("set_stew_effect function has no effects: " + ctx.path());
                }
                Feature.Identity<DataBase<?>> sData = ctx.resolveData("suspicious_stew_effects");
                yield (l, w, r, s) -> {
                    JsonArray byEff = new JsonArray();
                    JsonArray byId = new JsonArray();
                    for (StewEffect e : effects) {
                        int dur = Math.max(0, e.duration().sampleInt(r));
                        JsonObject a = new JsonObject();
                        a.addProperty("effect", e.effect());
                        a.addProperty("duration", dur);
                        byEff.add(a);
                        JsonObject b = new JsonObject();
                        b.addProperty("id", e.effect());
                        b.addProperty("duration", dur);
                        byId.add(b);
                    }
                    List<JsonElement> cands = List.of(byEff, byId);
                    return s.withTransform(item -> MinecraftLoaderSupport.applyDataCandidates(item, sData, cands, ctx.policy(), ctx.path(), "set_stew_effect"));
                };
            }
            case "set_instrument" -> {
                JsonElement opt = o.get("options");
                String raw = MinecraftLoaderSupport.optStr(o, "instrument", "id");
                if (raw == null) {
                    List<String> optStrings = MinecraftLoaderSupport.strings(opt);
                    raw = !optStrings.isEmpty() ? optStrings.get(0) : opt instanceof JsonObject oo ? MinecraftLoaderSupport.optStr(oo, "instrument", "id") : null;
                }
                if (raw == null) {
                    throw new IllegalArgumentException("set_instrument function is missing 'instrument': " + ctx.path());
                }
                String instId = raw.startsWith("#") || "minecraft:goat_horn".equals(MinecraftLoaderSupport.parseLocation(raw).toString())
                        ? "minecraft:ponder_goat_horn" : MinecraftLoaderSupport.parseLocation(raw).toString();
                JsonObject io = new JsonObject();
                io.addProperty("instrument", instId);
                List<JsonElement> cands = List.of(new JsonPrimitive(instId), io);
                Feature.Identity<DataBase<?>> iData = ctx.resolveData("instrument");
                yield (l, w, r, s) -> s.withTransform(item -> MinecraftLoaderSupport.applyDataCandidates(item, iData, cands, ctx.policy(), ctx.path(), "set_instrument"));
            }
            case "set_ominous_bottle_amplifier" -> {
                FloatProvider amp = o.has("amplifier") ? MinecraftLootConditions.parseProvider(ctx, o.get("amplifier"), true) : r -> 0.0F;
                Feature.Identity<DataBase<?>> aData = ctx.resolveData("ominous_bottle_amplifier");
                yield (l, w, r, s) -> {
                    List<JsonElement> cands = List.of(new JsonPrimitive(Math.max(0, amp.sampleInt(r))));
                    return s.withTransform(item -> MinecraftLoaderSupport.applyDataCandidates(item, aData, cands, ctx.policy(), ctx.path(), "set_ominous_bottle_amplifier"));
                };
            }
            case "furnace_smelt" -> (l, w, r, s) -> {
                Feature.Identity<ItemBase> smelted = findSmeltingResult(ctx.nexo(), ctx.platform(), s.item());
                return smelted != null ? s.withItem(smelted) : s;
            };
            case "discard" -> (l, w, r, s) -> s.withCount(0);
            case "apply_bonus" -> parseApplyBonus(ctx, o);
            case "looting_enchant", "enchanted_count_increase" -> {
                boolean capTotal = "enchanted_count_increase".equals(mcType);
                JsonElement cEl = o.has("count") ? o.get("count") : o.get("value");
                FloatProvider cP = cEl != null ? MinecraftLootConditions.parseProvider(ctx, cEl, false)
                        : capTotal ? MinecraftLootConditions.parseProvider(ctx, ctx.req(o, "count"), false) : r -> 1.0F;
                Location parsedEnch = capTotal ? MinecraftLoaderSupport.optLoc(o, "enchantment") : null;
                Location ench = parsedEnch != null ? parsedEnch : MinecraftLootConditions.LOOTING;
                int limit = o.has("limit") ? o.get("limit").getAsInt() : 0;
                yield (l, w, r, s) -> {
                    int lvl = MinecraftLootConditions.enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench);
                    if (lvl <= 0) {
                        return s;
                    }
                    int added = Math.round(cP.sample(r) * lvl);
                    int next = capTotal ? (limit > 0 ? Math.min(s.count() + added, limit) : s.count() + added)
                            : s.count() + (limit > 0 ? Math.min(added, limit) : added);
                    return s.withCount(Math.max(0, next));
                };
            }
            case "sequence" -> {
                List<StackModifier> seq = parseModifiers(ctx, format, o);
                yield seq == null ? null : (l, w, r, s) -> applyAll(l, w, r, s, seq);
            }
            case "filtered" -> {
                ItemMatcher m = MinecraftLootConditions.parseItemMatcher(ctx, MinecraftLoaderSupport.optObj(o, "item_filter"));
                List<StackModifier> onPass = parseNestedModifiers(ctx, format, o.has("modifier") ? o.get("modifier") : o.get("on_pass"));
                List<StackModifier> onFail = onPass != null ? parseNestedModifiers(ctx, format, o.get("on_fail")) : null;
                yield onPass == null || onFail == null ? null : (l, w, r, s) -> {
                    ItemUnit probe = MinecraftLootLoader.materializeStack(ctx.nexo(), s, Math.max(1, s.count()));
                    return applyAll(l, w, r, s, probe != null && m.test(probe, s.count()) ? onPass : onFail);
                };
            }
            case "explosion_decay", "set_nbt", "set_custom_data", "set_contents", "modify_contents", "set_attributes",
                    "set_banner_pattern", "set_book_cover", "set_written_book_pages", "set_writable_book_pages",
                    "set_fireworks", "set_firework_explosion", "enchant_randomly", "enchant_with_levels",
                    "exploration_map", "fill_player_head", "reference", "toggle_tooltips", "set_custom_model_data" -> NOOP;
            default -> {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unsupported loot function '" + type + "' in " + ctx.path());
                }
                yield NOOP;
            }
        };
        return fn == null ? null : cond == MinecraftLootConditions.ALWAYS_TRUE ? fn : (l, w, r, s) -> cond.test(l, w, r) ? fn.apply(l, w, r, s) : s;
    }

    private static @NotNull StackModifier parseApplyBonus(@NotNull Context ctx, @NotNull JsonObject o) {
        JsonObject paramsObj = MinecraftLoaderSupport.optObj(o, "parameters");
        JsonObject p = paramsObj != null ? paramsObj : o;
        Location fLoc = MinecraftLoaderSupport.optLoc(o, "formula");
        Location formula = fLoc != null ? fLoc : Location.of("minecraft", "binomial_with_bonus_count");
        Location ench = MinecraftLoaderSupport.optLoc(o, "enchantment");
        return switch ("minecraft".equals(formula.namespace()) ? formula.path() : "") {
            case "binomial_with_bonus_count" -> {
                int extra = p.has("extra") ? Math.max(0, p.get("extra").getAsInt()) : 1;
                float prob = MinecraftLoaderSupport.floatVal(p.get("probability"), 0.5F);
                yield (l, w, r, s) -> {
                    int rounds = Math.max(0, extra + MinecraftLootConditions.enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench));
                    int added = 0;
                    for (int i = 0; i < rounds; i++) {
                        added += r.nextFloat() < prob ? 1 : 0;
                    }
                    return s.withCount(Math.max(0, s.count() + added));
                };
            }
            case "uniform_bonus_count" -> {
                int mult = p.has("bonusMultiplier") ? Math.max(0, p.get("bonusMultiplier").getAsInt()) : 1;
                yield (l, w, r, s) -> {
                    int b = MinecraftLootConditions.enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench);
                    return b > 0 && mult > 0 ? s.withCount(Math.max(0, s.count() + r.nextInt(mult * b + 1))) : s;
                };
            }
            case "ore_drops" -> (l, w, r, s) -> {
                int b = MinecraftLootConditions.enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench);
                return b > 0 ? s.withCount(Math.max(0, s.count() * (Math.max(0, r.nextInt(b + 2) - 1) + 1))) : s;
            };
            default -> {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unsupported apply_bonus formula '" + formula + "' in " + ctx.path());
                }
                yield NOOP;
            }
        };
    }

    private static void collectStewEffects(@NotNull Context ctx, @Nullable JsonElement el, @NotNull List<@NotNull StewEffect> out) {
        if (el instanceof JsonArray arr) {
            arr.forEach(c -> collectStewEffects(ctx, c, out));
        } else if (el instanceof JsonPrimitive p && p.isString()) {
            Location loc = MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(p.getAsString()));
            out.add(new StewEffect(loc != null ? loc.toString() : p.getAsString(), r -> 160.0F));
        } else if (el instanceof JsonObject o) {
            String id = MinecraftLoaderSupport.optStr(o, "type", "effect", "id");
            if (id != null) {
                Location loc = MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(id));
                JsonElement d = o.get("duration");
                out.add(new StewEffect(loc != null ? loc.toString() : id,
                        d != null && !d.isJsonNull() ? MinecraftLootConditions.parseProvider(ctx, d, true) : r -> 160.0F));
            }
        }
    }

    private static boolean matchesDataId(@NotNull Location loc, @Nullable DataBase<?> data, @Nullable Location blockLoc, @NotNull String name, @NotNull String raw) {
        if (blockLoc != null) {
            if ((loc.namespace().equals(blockLoc.namespace()) || "minecraft".equals(loc.namespace()))
                    && (loc.path().equals(blockLoc.path() + "/" + name) || loc.path().equals(blockLoc.path() + "_" + name) || loc.path().equals(name))) {
                return true;
            }
            return data instanceof DataBase.Constrained<?> c && c.name().equals(name) && loc.namespace().equals(blockLoc.namespace())
                    && (loc.path().equals(blockLoc.path()) || loc.path().startsWith(blockLoc.path() + "/"));
        }
        return loc.toString().equals(raw) || loc.toString().equals(name) || loc.path().equals(name) || loc.path().endsWith("/" + name)
                || (data instanceof DataBase.Constrained<?> c && c.name().equals(name));
    }

    private static @NotNull ItemUnit copyBlockData(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull BlockUnit block,
            @NotNull ItemUnit item,
            @NotNull List<@NotNull Location> include,
            @NotNull List<@NotNull Location> exclude,
            boolean constrained
    ) {
        ItemUnit cur = item;
        if (!include.isEmpty()) {
            for (Location loc : include) {
                if (!exclude.contains(loc)) {
                    Feature.Identity<DataBase<?>> id = MinecraftLoaderSupport.resolveData(platform.nexo(), platform, loc);
                    Object v = MinecraftLoaderSupport.getDataSafe(block, id);
                    cur = v != null ? MinecraftLoaderSupport.setDataSafe(cur, id, v) : cur;
                }
            }
            return cur;
        }
        if (exclude.isEmpty()) {
            cur = MinecraftLoaderSupport.copyData(block, cur);
        } else {
            for (DataBase<?> data : block.data()) {
                if (!exclude.contains(data.location())) {
                    Object v = MinecraftLoaderSupport.getDataSafe(block, data.identity());
                    cur = v != null ? MinecraftLoaderSupport.setDataSafe(cur, data.identity(), v) : cur;
                }
            }
        }
        return constrained ? copyConstrainedData(block, cur) : cur;
    }

    private static @NotNull ItemUnit copyConstrainedData(@NotNull BlockUnit block, @NotNull ItemUnit item) {
        ItemUnit cur = item;
        for (Feature.Identity<? extends DataBase<?>> rawId : block.feature().initialData()) {
            if (rawId.orElse(null) instanceof DataBase.Constrained<?>) {
                Object v = MinecraftLoaderSupport.getDataSafe(block, rawId);
                cur = v != null ? MinecraftLoaderSupport.setDataSafe(cur, rawId, v) : cur;
            }
        }
        return cur;
    }

    private static @NotNull Object mergeValues(@NotNull Object existing, @NotNull Object incoming, @NotNull String op) {
        if ("merge".equals(op) && existing instanceof Map<?, ?> a && incoming instanceof Map<?, ?> b) {
            Map<Object, Object> m = new LinkedHashMap<>(a);
            m.putAll(b);
            return m;
        }
        if (("append".equals(op) || "merge".equals(op)) && existing instanceof List<?> a && incoming instanceof List<?> b) {
            List<Object> m = new ArrayList<>(a.size() + b.size());
            m.addAll(a);
            m.addAll(b);
            return m;
        }
        if (("append".equals(op) || "merge".equals(op)) && existing instanceof Set<?> a && incoming instanceof Set<?> b) {
            Set<Object> m = new LinkedHashSet<>(a);
            m.addAll(b);
            return m;
        }
        return incoming;
    }

    private static void collectDecorativeItems(@Nullable JsonElement el, @NotNull List<@NotNull String> out) {
        if (el instanceof JsonPrimitive p && p.isString()) {
            out.add(p.getAsString());
        } else if (el instanceof JsonArray arr) {
            arr.forEach(c -> collectDecorativeItems(c, out));
        } else if (el instanceof JsonObject o) {
            String item = MinecraftLoaderSupport.optStr(o, "item", "id");
            if (o.has("items")) {
                collectDecorativeItems(o.get("items"), out);
            } else if (item != null) {
                out.add(item);
            } else {
                o.entrySet().forEach(e -> collectDecorativeItems(e.getValue(), out));
            }
        }
    }

    private static @Nullable Feature.Identity<ItemBase> findSmeltingResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Identity<ItemBase> source
    ) {
        ItemBase src = source.orNull();
        if (src == null) {
            return null;
        }
        ItemUnit empty = nexo.units().create(platform.feature(Feature.Type.ITEM, Location.of("minecraft", "air")), 0);
        ItemUnit input = empty != null ? nexo.units().create(src.identity(), 1) : null;
        if (empty != null && input != null) {
            for (RecipeBase recipe : nexo.features().all(Feature.Type.RECIPE)) {
                if (!recipe.has(SmeltingRole.class) && !recipe.is(SMELTING_TAG)) {
                    continue;
                }
                SmeltVaults vaults = new SmeltVaults(empty, input);
                RecipeUnit unit = nexo.units().create(recipe.identity(), vaults);
                ItemUnit out = unit != null ? MinecraftLoaderSupport.tryOrNull(() -> unit.matches() && unit.craft(false) ? vaults.output() : null) : null;
                if (out != null) {
                    return out.feature().identity();
                }
            }
        }
        String fb = "minecraft".equals(src.location().namespace()) ? SMELTING_FALLBACKS.get(src.location().path()) : null;
        Feature.Identity<ItemBase> id = fb != null ? platform.feature(Feature.Type.ITEM, Location.of("minecraft", fb)) : null;
        return id != null && id.isPresent() ? id : null;
    }

    private static @NotNull MutableStack applyAll(
            @NotNull LootUnit loot,
            @Nullable WorldUnit world,
            @NotNull RandomGenerator random,
            @NotNull MutableStack stack,
            @NotNull List<@NotNull StackModifier> modifiers
    ) {
        MutableStack cur = stack;
        for (StackModifier m : modifiers) {
            cur = m.apply(loot, world, random, cur);
        }
        return cur;
    }

    @FunctionalInterface
    interface StackModifier {

        @NotNull MutableStack apply(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, @NotNull MutableStack stack);

    }

    private record CopyOp(@NotNull String source, @NotNull String target, @NotNull String op) {}

    private record StewEffect(@NotNull String effect, @NotNull FloatProvider duration) {}

    private static final class SmeltVaults implements VaultProvider {

        private final @NotNull ItemUnit empty;
        private final @NotNull Vault.Slotted<ItemUnit> input;
        private final @NotNull Vault.Slotted<ItemUnit> output;

        private SmeltVaults(@NotNull ItemUnit empty, @NotNull ItemUnit input) {
            this.empty = empty;
            this.input = singleSlot(empty, input);
            this.output = singleSlot(empty, empty);
        }

        private @Nullable ItemUnit output() {
            ItemUnit v = this.output.get(0);
            return Objects.equals(v, this.empty) ? null : v;
        }

        @Override
        public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
            return type == ItemUnit.class ? Set.of("input", "output") : Set.of();
        }

        @Override
        public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
            Vault.Slotted<ItemUnit> s = type != ItemUnit.class ? null : "input".equals(key) ? this.input : "output".equals(key) ? this.output : null;
            return s == null ? null : Nexo.<Vault<U>>type(Vault.class).cast(s);
        }

        private static @NotNull Vault.Slotted<ItemUnit> singleSlot(@NotNull ItemUnit empty, @NotNull ItemUnit initial) {
            ItemUnit[] ref = {initial};
            return new Vault.Slotted<>() {
                @Override
                public @NotNull ItemUnit empty() {
                    return empty;
                }

                @Override
                public int maxStackAmount() {
                    return 64;
                }

                @Override
                public int slots() {
                    return 1;
                }

                @Override
                public @NotNull ItemUnit get(int slot) {
                    Objects.checkIndex(slot, 1);
                    return ref[0];
                }

                @Override
                public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
                    Objects.checkIndex(slot, 1);
                    ItemUnit prev = ref[0];
                    ref[0] = value;
                    return prev;
                }
            };
        }

    }

}
