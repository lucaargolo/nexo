package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.loader.MinecraftLootLoader.Format;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Bounds;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Context;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.role.entity.PlayerRole;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.role.loot.EntityLootRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.random.RandomGenerator;

final class MinecraftLootConditions {

    private static final @NotNull Feature.Tag SHEARS_TAG = Feature.Tag.of("c", "tools/shear");
    private static final @NotNull Feature.Tag VANILLA_SHEARS_TAG = Feature.Tag.of("minecraft", "shears");
    static final @NotNull Location ENCHANTMENTS = Location.of("minecraft", "enchantments");
    static final @NotNull Location STORED_ENCHANTMENTS = Location.of("minecraft", "stored_enchantments");
    static final @NotNull Location SILK_TOUCH = Location.of("minecraft", "silk_touch");
    static final @NotNull Location LOOTING = Location.of("minecraft", "looting");
    static final @NotNull LootCondition ALWAYS_TRUE = (loot, world, random) -> true;

    private MinecraftLootConditions() {}

    static @Nullable LootCondition parseConditions(@NotNull Context ctx, @NotNull Format format, @NotNull JsonObject container) {
        List<JsonElement> raw = new ArrayList<>();
        MinecraftLoaderSupport.collectElements(container.get("conditions"), false, raw);
        if (format.atLeast(Format.V26_3)) {
            MinecraftLoaderSupport.collectElements(container.get("condition"), false, raw);
        }
        LootCondition combined = ALWAYS_TRUE;
        for (JsonElement el : raw) {
            LootCondition c = parseConditionElement(ctx, format, el);
            if (c == null) {
                return null;
            }
            combined = combined.and(c);
        }
        return combined;
    }

    static @NotNull FloatProvider parseProvider(@NotNull Context ctx, @NotNull JsonElement el, boolean integer) {
        if (el.isJsonPrimitive()) {
            float v = integer ? Math.round(MinecraftLoaderSupport.floatVal(el, 1.0F)) : MinecraftLoaderSupport.floatVal(el, 1.0F);
            return r -> v;
        }
        JsonObject o = ctx.reqObj(el);
        Location parsedType = MinecraftLoaderSupport.optLoc(o, "type");
        Location type = parsedType != null ? parsedType : Location.of("minecraft", "uniform");
        return switch ("minecraft".equals(type.namespace()) ? type.path() : "") {
            case "context_int_provider", "context_float_provider" -> o.has("provider") ? parseProvider(ctx, o.get("provider"), integer)
                    : o.has("value") ? parseProvider(ctx, o.get("value"), integer) : r -> 1.0F;
            case "constant" -> {
                float v = integer ? Math.round(MinecraftLoaderSupport.floatVal(o.get("value"), 0.0F)) : MinecraftLoaderSupport.floatVal(o.get("value"), 0.0F);
                yield r -> v;
            }
            case "uniform" -> {
                FloatProvider min = o.has("min") ? parseProvider(ctx, o.get("min"), integer) : r -> 0.0F;
                FloatProvider max = o.has("max") ? parseProvider(ctx, o.get("max"), integer) : min;
                yield integer ? r -> {
                    int lo = min.sampleInt(r);
                    int hi = max.sampleInt(r);
                    return hi <= lo ? lo : r.nextInt(lo, hi + 1);
                } : r -> {
                    float lo = min.sample(r);
                    float hi = max.sample(r);
                    return hi <= lo ? lo : lo + r.nextFloat() * (hi - lo);
                };
            }
            case "binomial" -> {
                FloatProvider nP = parseProvider(ctx, ctx.req(o, "n"), true);
                FloatProvider pP = parseProvider(ctx, ctx.req(o, "p"), false);
                yield r -> {
                    int n = Math.max(0, nP.sampleInt(r));
                    float p = Math.max(0.0F, Math.min(1.0F, pP.sample(r)));
                    int ok = 0;
                    for (int i = 0; i < n; i++) {
                        ok += r.nextFloat() < p ? 1 : 0;
                    }
                    return (float) ok;
                };
            }
            case "sum" -> {
                List<FloatProvider> vals = new ArrayList<>();
                if (o.get("values") instanceof JsonArray arr) {
                    arr.forEach(v -> vals.add(parseProvider(ctx, v, integer)));
                }
                yield r -> {
                    float total = 0.0F;
                    for (FloatProvider v : vals) {
                        total += integer ? v.sampleInt(r) : v.sample(r);
                    }
                    return total;
                };
            }
            case "weighted_list" -> {
                JsonElement dEl = o.has("distribution") ? o.get("distribution") : o.get("values");
                List<Map.Entry<Integer, FloatProvider>> dist = new ArrayList<>();
                int totalW = 0;
                if (dEl instanceof JsonArray arr) {
                    for (JsonElement e : arr) {
                        if (e instanceof JsonObject eo) {
                            int w = eo.has("weight") ? eo.get("weight").getAsInt() : 1;
                            JsonElement vEl = eo.has("data") ? eo.get("data") : eo.get("value");
                            if (w > 0 && vEl != null && !vEl.isJsonNull()) {
                                dist.add(Map.entry(w, parseProvider(ctx, vEl, integer)));
                                totalW += w;
                            }
                        }
                    }
                }
                int frozenTotal = totalW;
                yield r -> {
                    if (dist.isEmpty() || frozenTotal <= 0) {
                        return 0.0F;
                    }
                    int pick = r.nextInt(frozenTotal);
                    int cum = 0;
                    for (var e : dist) {
                        cum += e.getKey();
                        if (pick < cum) {
                            return integer ? e.getValue().sampleInt(r) : e.getValue().sample(r);
                        }
                    }
                    FloatProvider last = dist.get(dist.size() - 1).getValue();
                    return integer ? last.sampleInt(r) : last.sample(r);
                };
            }
            default -> {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unsupported number provider '" + type + "' in " + ctx.path());
                }
                yield r -> 1.0F;
            }
        };
    }

    static @NotNull ItemMatcher parseItemMatcher(@NotNull Context ctx, @Nullable JsonObject pred) {
        if (pred == null) {
            return (item, count) -> true;
        }
        List<String> specs = new ArrayList<>(MinecraftLoaderSupport.strings(pred.get("items")));
        specs.addAll(MinecraftLoaderSupport.strings(pred.get("item")));
        MinecraftLoaderSupport.strings(pred.get("tag")).forEach(t -> specs.add(t.startsWith("#") ? t : "#" + t));
        boolean hasItems = pred.has("items") || pred.has("item") || pred.has("tag");
        Bounds countBounds = pred.has("count") ? MinecraftLoaderSupport.parseBounds(pred.get("count"), ctx.path()) : null;
        List<Predicate<ItemUnit>> compChecks = new ArrayList<>();
        if (pred.get("components") instanceof JsonObject co) {
            co.entrySet().forEach(e -> compChecks.add(item -> MinecraftLoaderSupport.matchesComponent(ctx, item, e.getKey(), e.getValue(), false)));
        }
        List<EnchantReq> enchReqs = new ArrayList<>();
        parseEnchantPredicates(pred.get("enchantments"), ENCHANTMENTS, enchReqs, ctx.path());
        parseEnchantPredicates(pred.get("stored_enchantments"), STORED_ENCHANTMENTS, enchReqs, ctx.path());
        if (pred.get("predicates") instanceof JsonObject po) {
            for (var e : po.entrySet()) {
                boolean neg = e.getKey().startsWith("!");
                Location loc = ctx.parseLocationOrThrow(neg ? e.getKey().substring(1) : e.getKey());
                if (loc == null) {
                    continue;
                }
                if (!neg && ("enchantments".equals(loc.path()) || "stored_enchantments".equals(loc.path()))) {
                    parseEnchantPredicates(e.getValue(), "stored_enchantments".equals(loc.path()) ? STORED_ENCHANTMENTS : ENCHANTMENTS, enchReqs, ctx.path());
                } else {
                    boolean presenceOnly = e.getValue() instanceof JsonObject vo && vo.isEmpty();
                    compChecks.add(item -> MinecraftLoaderSupport.matchesComponent(ctx, item, e.getKey(), e.getValue(), presenceOnly));
                }
            }
        }
        return (item, count) -> {
            if ((hasItems && specs.stream().noneMatch(s -> MinecraftLoaderSupport.matchesFeature(ctx.platform(), Feature.Type.ITEM, item.feature(), s)))
                    || (countBounds != null && !countBounds.contains(count))
                    || compChecks.stream().anyMatch(c -> !c.test(item))) {
                return false;
            }
            for (EnchantReq req : enchReqs) {
                Map<Location, Integer> lvls = readEnchantments(ctx.platform(), item, req.data());
                boolean ok = false;
                for (String raw : req.enchantments()) {
                    Location ench = raw.startsWith("#") ? null : ctx.parseLocationOrThrow(raw);
                    Location key = ench != null ? matchingEnchantKey(lvls, ench) : null;
                    int lvl = key != null ? lvls.get(key) : 0;
                    if (ench != null && (req.levels() == null ? lvl > 0 : req.levels().contains(lvl))) {
                        ok = true;
                        break;
                    }
                }
                if (!ok) {
                    return false;
                }
            }
            return true;
        };
    }

    static @NotNull Map<@NotNull Location, @NotNull Integer> readEnchantments(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit item,
            @NotNull Location dataLoc
    ) {
        JsonElement ser = MinecraftLoaderSupport.getDataJson(item, MinecraftLoaderSupport.resolveData(platform.nexo(), platform, dataLoc));
        if (ser == null) {
            return Map.of();
        }
        Map<Location, Integer> out = new LinkedHashMap<>();
        if (ser instanceof JsonObject obj) {
            JsonObject levelsObj = MinecraftLoaderSupport.optObj(obj, "levels");
            JsonObject enchObj = MinecraftLoaderSupport.optObj(obj, "enchantments");
            JsonObject map = levelsObj != null ? levelsObj : enchObj != null ? enchObj : obj;
            map.entrySet().forEach(e -> {
                Location loc = e.getValue() instanceof JsonPrimitive p && p.isNumber()
                        ? MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(e.getKey()))
                        : null;
                if (loc != null) {
                    out.merge(loc, e.getValue().getAsInt(), Math::max);
                }
            });
        } else if (ser instanceof JsonArray arr) {
            for (JsonElement entry : arr) {
                if (entry instanceof JsonObject o) {
                    Location loc = MinecraftLoaderSupport.optLoc(o, "id", "enchantment");
                    JsonElement lvl = o.has("level") ? o.get("level") : o.get("lvl");
                    if (loc != null && lvl instanceof JsonPrimitive p && p.isNumber()) {
                        out.merge(loc, p.getAsInt(), Math::max);
                    }
                }
            }
        }
        return out.isEmpty() ? Map.of() : Map.copyOf(out);
    }

    static @Nullable Location matchingEnchantKey(@NotNull Map<@NotNull Location, @NotNull Integer> map, @NotNull Location target) {
        if (map.containsKey(target)) {
            return target;
        }
        Location bestKey = null;
        int best = -1;
        for (var e : map.entrySet()) {
            Location k = e.getKey();
            if (k.path().equals(target.path())
                    && (k.namespace().equals(target.namespace()) || "minecraft".equals(k.namespace()) || "minecraft".equals(target.namespace()))
                    && e.getValue() > best) {
                bestKey = k;
                best = e.getValue();
            }
        }
        return bestKey;
    }

    static int enchantmentLevel(@NotNull MinecraftPlatform.Versioned platform, @Nullable ItemUnit item, @Nullable Location ench) {
        if (item == null || ench == null) {
            return 0;
        }
        Map<Location, Integer> lvls = readEnchantments(platform, item, ENCHANTMENTS);
        Location key = matchingEnchantKey(lvls, ench);
        return key != null ? lvls.get(key) : 0;
    }

    private static @Nullable LootCondition parseConditionElement(@NotNull Context ctx, @NotNull Format format, @NotNull JsonElement el) {
        if (el instanceof JsonPrimitive p && p.isString()) {
            JsonObject w = new JsonObject();
            w.addProperty("condition", p.getAsString());
            return parseCondition(ctx, format, w);
        }
        return parseCondition(ctx, format, ctx.reqObj(el));
    }

    private static @Nullable LootCondition parseCondition(@NotNull Context ctx, @NotNull Format format, @NotNull JsonObject o) {
        Location type = MinecraftLoaderSupport.parseLocation(ctx.reqStr(o, "condition", "type"));
        String mcType = "minecraft".equals(type.namespace()) ? type.path() : "";
        return switch (mcType) {
            case "random_chance" -> {
                FloatProvider chance = parseProvider(ctx, ctx.req(o, "chance"), false);
                yield (l, w, r) -> r.nextFloat() < chance.sample(r);
            }
            case "inverted" -> {
                LootCondition inner = parseConditionElement(ctx, format, ctx.req(o, "term"));
                yield inner == null ? null : (l, w, r) -> !inner.test(l, w, r);
            }
            case "alternative", "any_of", "all_of" -> {
                if (!"alternative".equals(mcType) && !format.atLeast(Format.V1_20)) {
                    yield null;
                }
                List<LootCondition> terms = new ArrayList<>();
                for (JsonElement t : ctx.reqArr(o, "terms")) {
                    LootCondition c = parseConditionElement(ctx, format, t);
                    if (c == null) {
                        yield null;
                    }
                    terms.add(c);
                }
                boolean all = "all_of".equals(mcType);
                yield (l, w, r) -> all ? terms.stream().allMatch(t -> t.test(l, w, r)) : terms.stream().anyMatch(t -> t.test(l, w, r));
            }
            case "killed_by_player" -> {
                boolean inv = MinecraftLoaderSupport.bool(o, "inverse");
                yield (l, w, r) -> {
                    EntityUnit atk = l.role() instanceof EntityLootRole role ? role.attacker() : null;
                    return inv != (atk != null && (atk.feature().has(PlayerRole.class) || atk.role() instanceof PlayerRole));
                };
            }
            case "match_tool" -> {
                ItemMatcher m = parseItemMatcher(ctx, MinecraftLoaderSupport.optObj(o, "predicate"));
                yield (l, w, r) -> {
                    ItemUnit tool = MinecraftLootLoader.toolOf(l);
                    return tool != null && m.test(tool, tool.amount());
                };
            }
            case "tool/can_silk_touch" -> (l, w, r) -> enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), SILK_TOUCH) > 0;
            case "tool/can_shear" -> {
                Feature.Identity<ItemBase> shears = ctx.platform().feature(Feature.Type.ITEM, Location.of("minecraft", "shears"));
                yield (l, w, r) -> {
                    ItemUnit tool = MinecraftLootLoader.toolOf(l);
                    return tool != null && ((shears.isPresent() && (shears.orNull() == tool.feature() || shears.equals(tool.feature().identity())))
                            || tool.feature().is(SHEARS_TAG) || tool.feature().is(VANILLA_SHEARS_TAG));
                };
            }
            case "match_block", "block_state_property" -> {
                List<String> blocks = "block_state_property".equals(mcType) ? List.of(ctx.reqStr(o, "block"))
                        : !MinecraftLoaderSupport.strings(o.get("blocks")).isEmpty()
                        ? MinecraftLoaderSupport.strings(o.get("blocks"))
                        : MinecraftLoaderSupport.strings(o.get("block"));
                JsonObject propObj = MinecraftLoaderSupport.optObj(o, "state") != null
                        ? MinecraftLoaderSupport.optObj(o, "state")
                        : MinecraftLoaderSupport.optObj(o, "properties");
                Map<String, JsonElement> props = propObj != null ? Map.copyOf(propObj.asMap()) : Map.of();
                yield (l, w, r) -> {
                    BlockUnit block = l.role() instanceof BlockLootRole role ? role.block() : null;
                    return block != null
                            && (blocks.isEmpty() || blocks.stream().anyMatch(s -> MinecraftLoaderSupport.matchesFeature(ctx.platform(), Feature.Type.BLOCK, block.feature(), s)))
                            && (props.isEmpty() || matchesBlockProperties(ctx.platform(), block, props));
                };
            }
            case "entity_properties" -> (l, w, r) -> MinecraftLootLoader.entityOf(l) != null;
            case "value_check" -> {
                FloatProvider p = parseProvider(ctx, ctx.req(o, "value"), true);
                Bounds range = MinecraftLoaderSupport.parseBounds(ctx.req(o, "range"), ctx.path());
                yield (l, w, r) -> range.contains(p.sampleInt(r));
            }
            case "random_chance_with_looting" -> {
                FloatProvider c = parseProvider(ctx, o.has("chance") ? o.get("chance") : ctx.req(o, "unenchanted_chance"), false);
                float mult = MinecraftLoaderSupport.floatVal(o.get("looting_multiplier"), 0.0F);
                yield (l, w, r) -> r.nextFloat() < c.sample(r) + enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), LOOTING) * mult;
            }
            case "random_chance_with_enchanted_bonus" -> {
                Location ench = MinecraftLoaderSupport.optLoc(o, "enchantment");
                JsonElement unench = o.has("unenchanted_chance") ? o.get("unenchanted_chance") : o.get("chance");
                JsonElement enchEl = o.get("enchanted_chance");
                if (unench == null && enchEl == null) {
                    throw new IllegalArgumentException("random_chance_with_enchanted_bonus missing chance in " + ctx.path());
                }
                LevelChance baseC = parseLevelChance(ctx, unench);
                LevelChance enchC = enchEl != null && !enchEl.isJsonNull() ? parseLevelChance(ctx, enchEl) : null;
                yield (l, w, r) -> {
                    int lvl = enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench);
                    return r.nextFloat() < (lvl > 0 && enchC != null ? enchC.sample(lvl, r) : baseC.sample(0, r));
                };
            }
            case "table_bonus" -> {
                List<Float> chances = new ArrayList<>();
                ctx.reqArr(o, "chances").forEach(c -> {
                    if (c.isJsonPrimitive()) {
                        chances.add(c.getAsFloat());
                    }
                });
                Location ench = MinecraftLoaderSupport.optLoc(o, "enchantment");
                yield chances.isEmpty() ? (l, w, r) -> false : (l, w, r) -> r.nextFloat()
                        < chances.get(Math.min(Math.max(0, enchantmentLevel(ctx.platform(), MinecraftLootLoader.toolOf(l), ench)), chances.size() - 1));
            }
            case "weather_check" -> {
                boolean no = MinecraftLoaderSupport.bool(o, "raining") || MinecraftLoaderSupport.bool(o, "thundering");
                yield (l, w, r) -> !no;
            }
            case "time_check" -> {
                Bounds range = MinecraftLoaderSupport.parseBounds(ctx.req(o, "value"), ctx.path());
                Long period = o.get("period") instanceof JsonPrimitive p ? p.getAsLong() : null;
                yield (l, w, r) -> {
                    long t = w != null && w.feature().fixedTime() != null ? w.feature().fixedTime() : 0L;
                    return range.contains((double) (period != null && period != 0L ? Math.floorMod(t, period) : t));
                };
            }
            case "location_check" -> parseLocationCheck(ctx, o);
            case "survives_explosion", "entity_scores", "damage_source_properties", "reference", "enchantment_active_check" -> ALWAYS_TRUE;
            default -> {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unsupported loot condition '" + type + "' in " + ctx.path());
                }
                yield ALWAYS_TRUE;
            }
        };
    }

    private static @NotNull LootCondition parseLocationCheck(@NotNull Context ctx, @NotNull JsonObject o) {
        double ox = MinecraftLoaderSupport.floatVal(o.get("offsetX"), 0.0F);
        double oy = MinecraftLoaderSupport.floatVal(o.get("offsetY"), 0.0F);
        double oz = MinecraftLoaderSupport.floatVal(o.get("offsetZ"), 0.0F);
        JsonObject pred = MinecraftLoaderSupport.optObj(o, "predicate");
        JsonObject posObj = pred != null ? MinecraftLoaderSupport.optObj(pred, "position") : null;
        Bounds bx = posObj != null && posObj.has("x") ? MinecraftLoaderSupport.parseBounds(posObj.get("x"), ctx.path()) : null;
        Bounds by = posObj != null && posObj.has("y") ? MinecraftLoaderSupport.parseBounds(posObj.get("y"), ctx.path()) : null;
        Bounds bz = posObj != null && posObj.has("z") ? MinecraftLoaderSupport.parseBounds(posObj.get("z"), ctx.path()) : null;
        List<String> biomes = pred != null
                ? MinecraftLoaderSupport.concat(MinecraftLoaderSupport.strings(pred.get("biome")), MinecraftLoaderSupport.strings(pred.get("biomes")))
                : List.of();
        List<String> dims = MinecraftLoaderSupport.concat(
                pred != null ? MinecraftLoaderSupport.strings(pred.get("dimension")) : List.of(),
                MinecraftLoaderSupport.strings(o.get("dimension"))
        );
        JsonObject bp = pred != null ? MinecraftLoaderSupport.optObj(pred, "block") : null;
        List<String> bSpecs = bp == null ? List.of()
                : !MinecraftLoaderSupport.strings(bp.get("blocks")).isEmpty()
                ? MinecraftLoaderSupport.strings(bp.get("blocks"))
                : MinecraftLoaderSupport.strings(bp.get("block"));
        JsonObject bsObj = bp != null ? (MinecraftLoaderSupport.optObj(bp, "state") != null
                ? MinecraftLoaderSupport.optObj(bp, "state")
                : MinecraftLoaderSupport.optObj(bp, "properties")) : null;
        Map<String, JsonElement> bState = bsObj != null ? Map.copyOf(bsObj.asMap()) : Map.of();
        return (l, w, r) -> {
            Vector3d orig = lootPosition(l);
            if (orig == null) {
                return bx == null && by == null && bz == null && biomes.isEmpty() && dims.isEmpty() && bp == null;
            }
            double x = orig.x + ox;
            double y = orig.y + oy;
            double z = orig.z + oz;
            if ((bx != null && !bx.contains(x)) || (by != null && !by.contains(y)) || (bz != null && !bz.contains(z))
                    || (!dims.isEmpty() && (w == null || dims.stream().noneMatch(d -> MinecraftLoaderSupport.parseLocation(d).equals(w.feature().location()))))) {
                return false;
            }
            Vector3i pos = new Vector3i((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
            if (bp != null) {
                BlockUnit b = w != null ? w.getBlock(pos) : null;
                if (b == null
                        || (!bSpecs.isEmpty() && bSpecs.stream().noneMatch(s -> MinecraftLoaderSupport.matchesFeature(ctx.platform(), Feature.Type.BLOCK, b.feature(), s)))
                        || (!bState.isEmpty() && !matchesBlockProperties(ctx.platform(), b, bState))) {
                    return false;
                }
            }
            if (!biomes.isEmpty()) {
                BiomeBase bio = w != null ? w.getBiome(pos) : null;
                return bio != null && biomes.stream().anyMatch(b -> MinecraftLoaderSupport.matchesFeature(ctx.platform(), Feature.Type.BIOME, bio, b));
            }
            return true;
        };
    }

    private static @NotNull LevelChance parseLevelChance(@NotNull Context ctx, @Nullable JsonElement el) {
        if (el == null || el.isJsonNull()) {
            return (lvl, r) -> 0.0F;
        }
        if (el.isJsonPrimitive()) {
            float v = MinecraftLoaderSupport.floatVal(el, 1.0F);
            return (lvl, r) -> v;
        }
        if (!(el instanceof JsonObject o)) {
            return (lvl, r) -> 0.0F;
        }
        Location type = MinecraftLoaderSupport.optLoc(o, "type");
        String mcType = type != null && "minecraft".equals(type.namespace()) ? type.path()
                : o.has("per_level_above_first") || o.has("base") ? "linear"
                : o.has("values") ? "lookup"
                : o.has("added") ? "levels_squared"
                : o.has("min") || o.has("max") ? "clamped"
                : o.has("value") && o.size() == 1 ? "constant" : "";
        return switch (mcType) {
            case "linear" -> {
                LevelChance base = parseLevelChance(ctx, o.get("base"));
                LevelChance per = parseLevelChance(ctx, o.get("per_level_above_first"));
                yield (lvl, r) -> base.sample(lvl, r) + per.sample(lvl, r) * Math.max(0, lvl - 1);
            }
            case "clamped" -> {
                LevelChance val = parseLevelChance(ctx, o.get("value"));
                LevelChance min = parseLevelChance(ctx, o.get("min"));
                LevelChance max = parseLevelChance(ctx, o.get("max"));
                yield (lvl, r) -> Math.max(min.sample(lvl, r), Math.min(max.sample(lvl, r), val.sample(lvl, r)));
            }
            case "lookup" -> {
                List<LevelChance> vals = new ArrayList<>();
                if (o.get("values") instanceof JsonArray arr) {
                    arr.forEach(v -> vals.add(parseLevelChance(ctx, v)));
                }
                LevelChance fb = parseLevelChance(ctx, o.get("fallback"));
                yield (lvl, r) -> (lvl >= 1 && lvl <= vals.size() ? vals.get(lvl - 1) : fb).sample(lvl, r);
            }
            case "levels_squared" -> {
                LevelChance added = parseLevelChance(ctx, o.get("added"));
                yield (lvl, r) -> (float) (lvl * lvl) + added.sample(lvl, r);
            }
            case "constant" -> parseLevelChance(ctx, o.get("value"));
            default -> {
                FloatProvider p = parseProvider(ctx, el, false);
                yield (lvl, r) -> p.sample(r);
            }
        };
    }

    private static void parseEnchantPredicates(@Nullable JsonElement el, @NotNull Location data, @NotNull List<@NotNull EnchantReq> out, @NotNull Location path) {
        if (el instanceof JsonArray arr) {
            arr.forEach(c -> {
                if (c.isJsonObject()) {
                    parseEnchantPredicates(c, data, out, path);
                } else if (c instanceof JsonPrimitive p && p.isString()) {
                    out.add(new EnchantReq(data, List.of(p.getAsString()), null));
                }
            });
        } else if (el instanceof JsonObject o) {
            JsonElement namesEl = o.has("enchantments") ? o.get("enchantments") : o.has("enchantment") ? o.get("enchantment") : o.get("id");
            if (namesEl != null) {
                List<String> names = MinecraftLoaderSupport.strings(namesEl);
                if (!names.isEmpty()) {
                    out.add(new EnchantReq(
                            data,
                            names,
                            o.has("levels") && !o.get("levels").isJsonNull() ? MinecraftLoaderSupport.parseBounds(o.get("levels"), path) : null
                    ));
                }
            } else {
                o.entrySet().forEach(e -> {
                    if (!"levels".equals(e.getKey()) && !"show_in_tooltip".equals(e.getKey())) {
                        out.add(new EnchantReq(
                                data,
                                List.of(e.getKey()),
                                e.getValue().isJsonNull() ? null : MinecraftLoaderSupport.parseBounds(e.getValue(), path)
                        ));
                    }
                });
            }
        }
    }

    private static boolean matchesBlockProperties(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull BlockUnit block,
            @NotNull Map<@NotNull String, @NotNull JsonElement> props
    ) {
        for (var e : props.entrySet()) {
            Feature.Identity<DataBase<?>> id = MinecraftLootModifiers.resolveDataByName(platform, block, block.feature(), e.getKey(), true);
            Object val = id != null ? MinecraftLoaderSupport.getDataSafe(block, id) : null;
            if (id == null || val == null) {
                return false;
            }
            JsonElement ser = MinecraftLoaderSupport.getDataJson(block, id);
            String actual = ser != null && ser.isJsonPrimitive() ? ser.getAsString() : String.valueOf(val);
            JsonElement exp = e.getValue();
            boolean ok;
            if (exp instanceof JsonObject o && (o.has("min") || o.has("max"))) {
                Double num = MinecraftLoaderSupport.tryOrNull(() -> Double.parseDouble(actual));
                ok = num != null && MinecraftLoaderSupport.parseBounds(o, Location.of("minecraft", "property")).contains(num);
            } else {
                JsonElement v = exp instanceof JsonObject o && o.has("value") ? o.get("value") : exp;
                ok = actual.equals(v.isJsonPrimitive() ? v.getAsString() : v.toString());
            }
            if (!ok) {
                return false;
            }
        }
        return true;
    }

    private static @Nullable Vector3d lootPosition(@NotNull LootUnit loot) {
        return switch (loot.role()) {
            case BlockLootRole b -> {
                Vector3i pos = b.position() != null ? b.position() : (b.block() != null ? b.block().position() : null);
                yield pos != null ? new Vector3d(pos.x, pos.y, pos.z) : null;
            }
            case ContainerLootRole c -> c.position() != null ? new Vector3d(c.position().x, c.position().y, c.position().z) : null;
            case EntityLootRole e -> e.target() != null ? new Vector3d(e.target().position()) : null;
            case null, default -> null;
        };
    }

    @FunctionalInterface
    interface FloatProvider {

        float sample(@NotNull RandomGenerator random);

        default int sampleInt(@NotNull RandomGenerator random) {
            return Math.round(sample(random));
        }

    }

    @FunctionalInterface
    interface LootCondition {

        boolean test(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random);

        default @NotNull LootCondition and(@NotNull LootCondition other) {
            return this == ALWAYS_TRUE ? other : other == ALWAYS_TRUE ? this : (l, w, r) -> this.test(l, w, r) && other.test(l, w, r);
        }

    }

    @FunctionalInterface
    interface ItemMatcher {

        boolean test(@NotNull ItemUnit item, int count);

    }

    @FunctionalInterface
    private interface LevelChance {

        float sample(int level, @NotNull RandomGenerator random);

    }

    private record EnchantReq(@NotNull Location data, @NotNull List<@NotNull String> enchantments, @Nullable Bounds levels) {}

}
