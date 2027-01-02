package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.SimpleLoot;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.entity.PlayerRole;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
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
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.random.RandomGenerator;

public abstract class MinecraftLootLoader implements ResourceLoader.Platform<Function<Feature.@NotNull Identity<?>, @Nullable LootBase>, MinecraftPlatform.Versioned> {

    private static final @NotNull Set<@NotNull String> KNOWN_PASSTHROUGH_CONDITIONS = Set.of(
            "entity_scores",
            "damage_source_properties",
            "reference",
            "enchantment_active_check"
    );

    private static final @NotNull Set<@NotNull String> KNOWN_PASSTHROUGH_FUNCTIONS = Set.of(
            "set_nbt",
            "set_custom_data",
            "set_contents",
            "modify_contents",
            "set_attributes",
            "set_banner_pattern",
            "set_book_cover",
            "set_written_book_pages",
            "set_writable_book_pages",
            "set_fireworks",
            "set_firework_explosion",
            "enchant_randomly",
            "enchant_with_levels",
            "exploration_map",
            "fill_player_head",
            "reference",
            "toggle_tooltips",
            "set_custom_model_data"
    );

    private static final @NotNull Location ENCHANTMENTS = Location.of("minecraft", "enchantments");
    private static final @NotNull Location STORED_ENCHANTMENTS = Location.of("minecraft", "stored_enchantments");
    private static final @NotNull Location SILK_TOUCH = Location.of("minecraft", "silk_touch");
    private static final @NotNull Location LOOTING = Location.of("minecraft", "looting");
    private static final @NotNull Location PROVIDER_LINEAR = Location.of("minecraft", "linear");
    private static final @NotNull Location PROVIDER_CLAMPED = Location.of("minecraft", "clamped");
    private static final @NotNull Location PROVIDER_LOOKUP = Location.of("minecraft", "lookup");
    private static final @NotNull Location PROVIDER_LEVELS_SQUARED = Location.of("minecraft", "levels_squared");
    private static final @NotNull Location FORMULA_BINOMIAL = Location.of("minecraft", "binomial_with_bonus_count");
    private static final @NotNull Location FORMULA_UNIFORM = Location.of("minecraft", "uniform_bonus_count");
    private static final @NotNull Location FORMULA_ORE_DROPS = Location.of("minecraft", "ore_drops");
    private static final @NotNull Feature.Tag SMELTING_RECIPE_TAG = Feature.Tag.of("minecraft", "smelting");
    private static final @NotNull Feature.Tag SHEARS_TAG = Feature.Tag.of("c", "tools/shear");
    private static final @NotNull Feature.Tag VANILLA_SHEARS_TAG = Feature.Tag.of("minecraft", "shears");
    private static final @NotNull Map<@NotNull String, @NotNull String> SMELTING_FALLBACKS = Map.ofEntries(
            Map.entry("beef", "cooked_beef"),
            Map.entry("porkchop", "cooked_porkchop"),
            Map.entry("chicken", "cooked_chicken"),
            Map.entry("mutton", "cooked_mutton"),
            Map.entry("rabbit", "cooked_rabbit"),
            Map.entry("cod", "cooked_cod"),
            Map.entry("salmon", "cooked_salmon"),
            Map.entry("potato", "baked_potato"),
            Map.entry("kelp", "dried_kelp"),
            Map.entry("raw_iron", "iron_ingot"),
            Map.entry("raw_copper", "copper_ingot"),
            Map.entry("raw_gold", "gold_ingot"),
            Map.entry("iron_ore", "iron_ingot"),
            Map.entry("copper_ore", "copper_ingot"),
            Map.entry("gold_ore", "gold_ingot"),
            Map.entry("deepslate_iron_ore", "iron_ingot"),
            Map.entry("deepslate_copper_ore", "copper_ingot"),
            Map.entry("deepslate_gold_ore", "gold_ingot"),
            Map.entry("nether_gold_ore", "gold_ingot"),
            Map.entry("ancient_debris", "netherite_scrap"),
            Map.entry("sand", "glass"),
            Map.entry("red_sand", "glass"),
            Map.entry("cobblestone", "stone"),
            Map.entry("stone", "smooth_stone"),
            Map.entry("netherrack", "nether_brick"),
            Map.entry("clay_ball", "brick"),
            Map.entry("wet_sponge", "sponge"),
            Map.entry("chorus_fruit", "popped_chorus_fruit"),
            Map.entry("cactus", "green_dye")
    );

    protected static final @NotNull Location TYPE_BLOCK = Location.of("minecraft", "block");
    protected static final @NotNull Location TYPE_ENTITY = Location.of("minecraft", "entity");
    protected static final @NotNull Location TYPE_CHEST = Location.of("minecraft", "chest");
    protected static final @NotNull Location TYPE_BARTER = Location.of("minecraft", "barter");
    protected static final @NotNull Location TYPE_ARCHAEOLOGY = Location.of("minecraft", "archaeology");
    protected static final @NotNull Location TYPE_VAULT = Location.of("minecraft", "vault");

    protected static final @NotNull Location ENTRY_ITEM = Location.of("minecraft", "item");
    protected static final @NotNull Location ENTRY_EMPTY = Location.of("minecraft", "empty");
    protected static final @NotNull Location ENTRY_LOOT_TABLE = Location.of("minecraft", "loot_table");
    protected static final @NotNull Location ENTRY_TAG = Location.of("minecraft", "tag");
    protected static final @NotNull Location ENTRY_DYNAMIC = Location.of("minecraft", "dynamic");
    protected static final @NotNull Location ENTRY_ALTERNATIVES = Location.of("minecraft", "alternatives");
    protected static final @NotNull Location ENTRY_GROUP = Location.of("minecraft", "group");
    protected static final @NotNull Location ENTRY_SEQUENCE = Location.of("minecraft", "sequence");

    protected static final @NotNull Location PROVIDER_CONSTANT = Location.of("minecraft", "constant");
    protected static final @NotNull Location PROVIDER_UNIFORM = Location.of("minecraft", "uniform");
    protected static final @NotNull Location PROVIDER_BINOMIAL = Location.of("minecraft", "binomial");
    protected static final @NotNull Location PROVIDER_SUM = Location.of("minecraft", "sum");
    protected static final @NotNull Location PROVIDER_WEIGHTED_LIST = Location.of("minecraft", "weighted_list");
    protected static final @NotNull Location PROVIDER_CONTEXT_INT = Location.of("minecraft", "context_int_provider");
    protected static final @NotNull Location PROVIDER_CONTEXT_FLOAT = Location.of("minecraft", "context_float_provider");

    protected static final @NotNull Location COND_RANDOM_CHANCE = Location.of("minecraft", "random_chance");
    protected static final @NotNull Location COND_INVERTED = Location.of("minecraft", "inverted");
    protected static final @NotNull Location COND_ALTERNATIVE = Location.of("minecraft", "alternative");
    protected static final @NotNull Location COND_ANY_OF = Location.of("minecraft", "any_of");
    protected static final @NotNull Location COND_ALL_OF = Location.of("minecraft", "all_of");
    protected static final @NotNull Location COND_KILLED_BY_PLAYER = Location.of("minecraft", "killed_by_player");
    protected static final @NotNull Location COND_SURVIVES_EXPLOSION = Location.of("minecraft", "survives_explosion");
    protected static final @NotNull Location COND_MATCH_TOOL = Location.of("minecraft", "match_tool");
    protected static final @NotNull Location COND_MATCH_BLOCK = Location.of("minecraft", "match_block");
    protected static final @NotNull Location COND_TOOL_CAN_SILK_TOUCH = Location.of("minecraft", "tool/can_silk_touch");
    protected static final @NotNull Location COND_TOOL_CAN_SHEAR = Location.of("minecraft", "tool/can_shear");
    protected static final @NotNull Location COND_BLOCK_STATE_PROPERTY = Location.of("minecraft", "block_state_property");
    protected static final @NotNull Location COND_ENTITY_PROPERTIES = Location.of("minecraft", "entity_properties");
    protected static final @NotNull Location COND_RANDOM_CHANCE_WITH_LOOTING = Location.of("minecraft", "random_chance_with_looting");
    protected static final @NotNull Location COND_RANDOM_CHANCE_WITH_ENCHANTED_BONUS = Location.of("minecraft", "random_chance_with_enchanted_bonus");
    protected static final @NotNull Location COND_TABLE_BONUS = Location.of("minecraft", "table_bonus");
    protected static final @NotNull Location COND_WEATHER_CHECK = Location.of("minecraft", "weather_check");
    protected static final @NotNull Location COND_LOCATION_CHECK = Location.of("minecraft", "location_check");
    protected static final @NotNull Location COND_TIME_CHECK = Location.of("minecraft", "time_check");
    protected static final @NotNull Location COND_VALUE_CHECK = Location.of("minecraft", "value_check");

    protected static final @NotNull Location FUNC_SET_COUNT = Location.of("minecraft", "set_count");
    protected static final @NotNull Location FUNC_LIMIT_COUNT = Location.of("minecraft", "limit_count");
    protected static final @NotNull Location FUNC_SET_ITEM = Location.of("minecraft", "set_item");
    protected static final @NotNull Location FUNC_COPY_COMPONENTS = Location.of("minecraft", "copy_components");
    protected static final @NotNull Location FUNC_EXPLOSION_DECAY = Location.of("minecraft", "explosion_decay");
    protected static final @NotNull Location FUNC_COPY_NBT = Location.of("minecraft", "copy_nbt");
    protected static final @NotNull Location FUNC_COPY_CUSTOM_DATA = Location.of("minecraft", "copy_custom_data");
    protected static final @NotNull Location FUNC_COPY_NAME = Location.of("minecraft", "copy_name");
    protected static final @NotNull Location FUNC_COPY_STATE = Location.of("minecraft", "copy_state");
    protected static final @NotNull Location FUNC_SET_COMPONENTS = Location.of("minecraft", "set_components");
    protected static final @NotNull Location FUNC_SET_NAME = Location.of("minecraft", "set_name");
    protected static final @NotNull Location FUNC_SET_LORE = Location.of("minecraft", "set_lore");
    protected static final @NotNull Location FUNC_SET_DATA = Location.of("minecraft", "set_data");
    protected static final @NotNull Location FUNC_SET_POTION = Location.of("minecraft", "set_potion");
    protected static final @NotNull Location FUNC_SET_ENCHANTMENTS = Location.of("minecraft", "set_enchantments");
    protected static final @NotNull Location FUNC_SET_STEW_EFFECT = Location.of("minecraft", "set_stew_effect");
    protected static final @NotNull Location FUNC_SET_INSTRUMENT = Location.of("minecraft", "set_instrument");
    protected static final @NotNull Location FUNC_SET_OMINOUS_BOTTLE_AMPLIFIER = Location.of("minecraft", "set_ominous_bottle_amplifier");
    protected static final @NotNull Location FUNC_FURNACE_SMELT = Location.of("minecraft", "furnace_smelt");
    protected static final @NotNull Location FUNC_DISCARD = Location.of("minecraft", "discard");
    protected static final @NotNull Location FUNC_SET_DAMAGE = Location.of("minecraft", "set_damage");
    protected static final @NotNull Location FUNC_APPLY_BONUS = Location.of("minecraft", "apply_bonus");
    protected static final @NotNull Location FUNC_LOOTING_ENCHANT = Location.of("minecraft", "looting_enchant");
    protected static final @NotNull Location FUNC_ENCHANTED_COUNT_INCREASE = Location.of("minecraft", "enchanted_count_increase");
    protected static final @NotNull Location FUNC_SEQUENCE = Location.of("minecraft", "sequence");
    protected static final @NotNull Location FUNC_FILTERED = Location.of("minecraft", "filtered");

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
    public @Nullable Function<Feature.@NotNull Identity<?>, @Nullable LootBase> load(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull Resource.Policy policy
    ) {
        JsonElement parsed = JsonParser.parseString(new String(data, StandardCharsets.UTF_8));
        if (!parsed.isJsonObject()) {
            return null;
        }
        JsonObject root = parsed.getAsJsonObject();
        if (!supportsTable(root)) {
            return null;
        }
        return parseTable(nexo, platform, path, root, policy);
    }

    protected abstract boolean supportsTable(@NotNull JsonObject root);

    protected boolean supportsStreamlinedKeys() {
        return false;
    }

    protected boolean supportsInlineLootTableValue() {
        return false;
    }

    protected boolean supportsCompositeEntries() {
        return true;
    }

    protected boolean supportsTagEntries() {
        return true;
    }

    protected boolean supportsTopLevelFunctions() {
        return true;
    }

    protected boolean supportsTableType() {
        return true;
    }

    protected boolean supportsAnyAllOf() {
        return true;
    }

    protected boolean supportsSetItemFunction() {
        return false;
    }

    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable LootBase> parseTable(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy
    ) {
        Location tableType = null;
        if (supportsTableType() && root.has("type") && root.get("type").isJsonPrimitive()) {
            tableType = parseLocation(root.get("type").getAsString());
        }

        List<StackModifier> tableModifiers = supportsTopLevelFunctions()
                ? parseModifiers(nexo, platform, path, root, policy)
                : List.of();
        if (tableModifiers == null) {
            return null;
        }

        List<PoolSpec> poolSpecs = new ArrayList<>();
        if (root.has("pools")) {
            if (!root.get("pools").isJsonArray()) {
                throw new IllegalArgumentException("Loot table 'pools' must be an array: " + path);
            }
            for (JsonElement poolEl : root.getAsJsonArray("pools")) {
                if (!poolEl.isJsonObject()) {
                    throw new IllegalArgumentException("Loot pool must be an object: " + path);
                }
                PoolSpec pool = parsePool(nexo, platform, path, poolEl.getAsJsonObject(), tableModifiers, policy);
                if (pool != null) {
                    poolSpecs.add(pool);
                }
            }
        }

        Supplier<Role> roleSupplier = resolveRoleSupplier(tableType);
        Feature.Tag typeTag = tableType != null ? Feature.Tag.of(tableType) : null;
        List<PoolSpec> frozenPools = List.copyOf(poolSpecs);

        return identity -> {
            SimpleLoot.Builder builder = SimpleLoot.builder(roleSupplier);
            if (typeTag != null) {
                builder.tag(typeTag);
            }
            builder.generate((loot, world, random, simulate) -> {
                boolean generated = false;
                for (PoolSpec pool : frozenPools) {
                    if (pool.generate(loot, world, random, simulate)) {
                        generated = true;
                    }
                }
                return generated;
            });
            return builder.build(identity);
        };
    }

    private @Nullable PoolSpec parsePool(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject poolObj,
            @NotNull List<@NotNull StackModifier> tableModifiers,
            @NotNull Resource.Policy policy
    ) {
        JsonElement rollsEl = poolObj.get("rolls");
        if (rollsEl == null) {
            throw new IllegalArgumentException("Loot pool is missing 'rolls': " + path);
        }
        NumberProvider rolls = parseNumberProvider(rollsEl, path, policy);
        NumberProvider bonusRolls = poolObj.has("bonus_rolls") ? parseNumberProvider(poolObj.get("bonus_rolls"), path, policy) : random -> 0;

        LootCondition poolCondition = parseConditions(nexo, platform, path, poolObj, policy);
        if (poolCondition == null) {
            return null;
        }
        List<StackModifier> poolModifiers = parseModifiers(nexo, platform, path, poolObj, policy);
        if (poolModifiers == null) {
            return null;
        }
        List<StackModifier> combinedModifiers = new ArrayList<>(poolModifiers.size() + tableModifiers.size());
        combinedModifiers.addAll(poolModifiers);
        combinedModifiers.addAll(tableModifiers);

        JsonElement entriesEl = poolObj.get("entries");
        if (entriesEl == null || !entriesEl.isJsonArray()) {
            throw new IllegalArgumentException("Loot pool is missing 'entries' array: " + path);
        }
        List<EntrySpec> entries = new ArrayList<>();
        for (JsonElement entryEl : entriesEl.getAsJsonArray()) {
            if (!entryEl.isJsonObject()) {
                throw new IllegalArgumentException("Loot entry must be an object: " + path);
            }
            parsePoolEntry(nexo, platform, path, entryEl.getAsJsonObject(), combinedModifiers, policy, entries);
        }
        if (entries.isEmpty()) {
            return null;
        }
        return new PoolSpec(rolls, bonusRolls, poolCondition, List.copyOf(entries));
    }

    private void parsePoolEntry(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject entryObj,
            @NotNull List<@NotNull StackModifier> parentModifiers,
            @NotNull Resource.Policy policy,
            @NotNull List<@NotNull EntrySpec> out
    ) {
        parsePoolEntry(nexo, platform, path, entryObj, parentModifiers, policy, null, 1, out);
    }

    private void parsePoolEntry(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject entryObj,
            @NotNull List<@NotNull StackModifier> parentModifiers,
            @NotNull Resource.Policy policy,
            @Nullable LootCondition inheritedCondition,
            int weightMultiplier,
            @NotNull List<@NotNull EntrySpec> out
    ) {
        Location entryType = parseLocation(getRequiredString(entryObj, "type", path));
        if (entryType.equals(ENTRY_GROUP) && supportsCompositeEntries()) {
            int baseWeight = entryObj.has("weight") ? entryObj.get("weight").getAsInt() : 1;
            if (baseWeight <= 0) {
                throw new IllegalArgumentException("Loot entry weight must be positive: " + path);
            }
            LootCondition groupCondition = parseConditions(nexo, platform, path, entryObj, policy);
            if (groupCondition == null) {
                return;
            }
            LootCondition childCondition = groupCondition;
            if (inheritedCondition != null) {
                LootCondition outerCondition = inheritedCondition;
                childCondition = (loot, world, random) -> outerCondition.test(loot, world, random)
                        && groupCondition.test(loot, world, random);
            }
            List<StackModifier> groupModifiers = parseModifiers(nexo, platform, path, entryObj, policy);
            if (groupModifiers == null) {
                return;
            }
            List<StackModifier> combinedModifiers = new ArrayList<>(groupModifiers.size() + parentModifiers.size());
            combinedModifiers.addAll(groupModifiers);
            combinedModifiers.addAll(parentModifiers);
            List<StackModifier> frozenModifiers = List.copyOf(combinedModifiers);
            JsonElement childrenEl = entryObj.get("children");
            if (childrenEl == null || !childrenEl.isJsonArray()) {
                throw new IllegalArgumentException("Composite loot entry is missing 'children' array: " + path);
            }
            int childMultiplier = weightMultiplier * baseWeight;
            for (JsonElement childEl : childrenEl.getAsJsonArray()) {
                if (!childEl.isJsonObject()) {
                    throw new IllegalArgumentException("Composite loot child must be an object: " + path);
                }
                parsePoolEntry(nexo, platform, path, childEl.getAsJsonObject(), frozenModifiers, policy, childCondition, childMultiplier, out);
            }
            return;
        }
        EntrySpec entry = parseEntry(nexo, platform, path, entryObj, parentModifiers, policy, inheritedCondition, weightMultiplier);
        if (entry != null) {
            out.add(entry);
        }
    }

    private @Nullable EntrySpec parseEntry(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject entryObj,
            @NotNull List<@NotNull StackModifier> parentModifiers,
            @NotNull Resource.Policy policy
    ) {
        return parseEntry(nexo, platform, path, entryObj, parentModifiers, policy, null, 1);
    }

    private @Nullable EntrySpec parseEntry(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject entryObj,
            @NotNull List<@NotNull StackModifier> parentModifiers,
            @NotNull Resource.Policy policy,
            @Nullable LootCondition parentCondition,
            int weightMultiplier
    ) {
        String rawType = getRequiredString(entryObj, "type", path);
        Location entryType = parseLocation(rawType);
        int baseWeight = entryObj.has("weight") ? entryObj.get("weight").getAsInt() : 1;
        if (baseWeight <= 0) {
            throw new IllegalArgumentException("Loot entry weight must be positive: " + path);
        }
        int weight = baseWeight * weightMultiplier;
        if (weight <= 0) {
            throw new IllegalArgumentException("Loot entry weight must be positive: " + path);
        }

        LootCondition condition = parseConditions(nexo, platform, path, entryObj, policy);
        if (condition == null) {
            return null;
        }
        if (parentCondition != null) {
            LootCondition childCondition = condition;
            LootCondition inheritedCondition = parentCondition;
            condition = (loot, world, random) -> inheritedCondition.test(loot, world, random)
                    && childCondition.test(loot, world, random);
        }
        List<StackModifier> entryModifiers = parseModifiers(nexo, platform, path, entryObj, policy);
        if (entryModifiers == null) {
            return null;
        }
        List<StackModifier> allModifiers = new ArrayList<>(entryModifiers.size() + parentModifiers.size());
        allModifiers.addAll(entryModifiers);
        allModifiers.addAll(parentModifiers);
        List<StackModifier> frozenModifiers = List.copyOf(allModifiers);

        if (entryType.equals(ENTRY_ITEM)) {
            Location requested = parseLocation(getRequiredString(entryObj, "name", path));
            Feature.Identity<ItemBase> item = platform.feature(Feature.Type.ITEM, requested);
            if ("minecraft".equals(requested.namespace()) && !item.isPresent()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown Minecraft loot item '" + requested + "' in " + path);
                }
                nexo.logger().debug("Skipping unknown Minecraft loot item '{}' in {}", requested, path);
                return null;
            }
            return new EntrySpec(weight, condition, (loot, world, random, simulate) ->
                    emitItem(nexo, loot, world, random, item, frozenModifiers, simulate));
        }

        if (entryType.equals(ENTRY_EMPTY)) {
            return new EntrySpec(weight, condition, (loot, world, random, simulate) -> false);
        }

        if (entryType.equals(ENTRY_LOOT_TABLE)) {
            return parseLootTableEntry(nexo, platform, path, entryObj, weight, condition, policy);
        }

        if (entryType.equals(ENTRY_TAG)) {
            if (!supportsTagEntries()) {
                return null;
            }
            String rawTag = getOptionalString(entryObj, "name");
            if (rawTag == null) {
                rawTag = getOptionalString(entryObj, "items");
            }
            if (rawTag == null) {
                throw new IllegalArgumentException("Missing string field 'name' or 'items' in " + path);
            }
            if (rawTag.startsWith("#")) {
                rawTag = rawTag.substring(1);
            }
            Location requested = parseLocation(rawTag);
            Feature.Tag tag = platform.tag(Feature.Type.ITEM, requested);
            boolean expand = entryObj.has("expand") && entryObj.get("expand").getAsBoolean();
            SimpleLoot.GenerateAction action = (loot, world, random, simulate) -> {
                Collection<ItemBase> items = nexo.features().all(Feature.Type.ITEM, tag);
                if (items.isEmpty()) {
                    return false;
                }
                List<ItemBase> list = List.copyOf(items);
                if (expand) {
                    ItemBase picked = list.get(random.nextInt(list.size()));
                    return emitItem(nexo, loot, world, random, picked.identity(), frozenModifiers, simulate);
                }
                boolean generated = false;
                for (ItemBase item : list) {
                    if (emitItem(nexo, loot, world, random, item.identity(), frozenModifiers, simulate)) {
                        generated = true;
                    }
                }
                return generated;
            };
            if (expand) {
                return new EntrySpec(weight, condition, action, new TagExpansion(nexo, tag, frozenModifiers));
            }
            return new EntrySpec(weight, condition, action);
        }

        if (entryType.equals(ENTRY_ALTERNATIVES) || entryType.equals(ENTRY_GROUP) || entryType.equals(ENTRY_SEQUENCE)) {
            if (!supportsCompositeEntries()) {
                return null;
            }
            JsonElement childrenEl = entryObj.get("children");
            if (childrenEl == null || !childrenEl.isJsonArray()) {
                throw new IllegalArgumentException("Composite loot entry is missing 'children' array: " + path);
            }
            List<EntrySpec> children = new ArrayList<>();
            for (JsonElement childEl : childrenEl.getAsJsonArray()) {
                if (!childEl.isJsonObject()) {
                    throw new IllegalArgumentException("Composite loot child must be an object: " + path);
                }
                EntrySpec child = parseEntry(nexo, platform, path, childEl.getAsJsonObject(), frozenModifiers, policy);
                if (child != null) {
                    children.add(child);
                }
            }
            if (children.isEmpty()) {
                return null;
            }
            List<EntrySpec> frozenChildren = List.copyOf(children);
            if (entryType.equals(ENTRY_ALTERNATIVES)) {
                return new EntrySpec(weight, condition, (loot, world, random, simulate) -> {
                    for (EntrySpec child : frozenChildren) {
                        if (child.condition().test(loot, world, random)) {
                            return child.action().generate(loot, world, random, simulate);
                        }
                    }
                    return false;
                });
            }
            if (entryType.equals(ENTRY_GROUP)) {
                return new EntrySpec(weight, condition, (loot, world, random, simulate) -> {
                    boolean generated = false;
                    for (EntrySpec child : frozenChildren) {
                        if (child.condition().test(loot, world, random) && child.action().generate(loot, world, random, simulate)) {
                            generated = true;
                        }
                    }
                    return generated;
                });
            }
            return new EntrySpec(weight, condition, (loot, world, random, simulate) -> {
                boolean generated = false;
                for (EntrySpec child : frozenChildren) {
                    if (!child.condition().test(loot, world, random)) {
                        break;
                    }
                    if (child.action().generate(loot, world, random, simulate)) {
                        generated = true;
                    }
                }
                return generated;
            });
        }

        if (entryType.equals(ENTRY_DYNAMIC)) {
            String rawName = getOptionalString(entryObj, "name");
            if (rawName == null) {
                rawName = getOptionalString(entryObj, "value");
            }
            Location dynamicName = null;
            if (rawName != null) {
                try {
                    dynamicName = parseLocation(rawName);
                } catch (IllegalArgumentException ignored) {
                    // Ignore malformed dynamic loot ids.
                }
            }
            if (dynamicName != null && "minecraft".equals(dynamicName.namespace()) && "sherds".equals(dynamicName.path())) {
                return new EntrySpec(weight, condition, (loot, world, random, simulate) ->
                        emitDynamicSherds(nexo, platform, loot, world, random, frozenModifiers, simulate));
            }
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Dynamic loot entry is not supported under STRICT policy: " + path);
            }
            return new EntrySpec(weight, condition, (loot, world, random, simulate) -> false);
        }

        if (policy == Resource.Policy.STRICT) {
            throw new IllegalArgumentException("Unsupported loot entry type '" + entryType + "' in " + path);
        }
        return null;
    }

    private @Nullable EntrySpec parseLootTableEntry(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject entryObj,
            int weight,
            @NotNull LootCondition condition,
            @NotNull Resource.Policy policy
    ) {
        JsonElement targetEl = supportsInlineLootTableValue() && entryObj.has("value")
                ? entryObj.get("value")
                : entryObj.get("name");
        if (targetEl == null) {
            throw new IllegalArgumentException("Loot table entry is missing 'value'/'name': " + path);
        }
        if (targetEl.isJsonPrimitive() && targetEl.getAsJsonPrimitive().isString()) {
            Location nestedId = parseLocation(targetEl.getAsString());
            Feature.Identity<LootBase> nested = platform.feature(Feature.Type.LOOT, nestedId);
            return new EntrySpec(weight, condition, (loot, world, random, simulate) -> {
                LootBase resolved = nested.orNull();
                return resolved != null && resolved.generate(loot, world, random, simulate);
            });
        }
        if (supportsInlineLootTableValue() && targetEl.isJsonObject()) {
            Function<Feature.Identity<?>, LootBase> inlineFactory = parseTable(nexo, platform, path, targetEl.getAsJsonObject(), policy);
            if (inlineFactory == null) {
                return null;
            }
            return new EntrySpec(weight, condition, (loot, world, random, simulate) -> {
                LootBase inline = inlineFactory.apply(loot.feature().identity());
                return inline != null && inline.generate(loot, world, random, simulate);
            });
        }
        throw new IllegalArgumentException("Invalid loot_table entry target in " + path);
    }

    private @Nullable LootCondition parseConditions(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject container,
            @NotNull Resource.Policy policy
    ) {
        List<JsonElement> rawConditions = new ArrayList<>();
        collectConditionElements(container.get("conditions"), rawConditions);
        if (supportsStreamlinedKeys()) {
            collectConditionElements(container.get("condition"), rawConditions);
        }
        if (rawConditions.isEmpty()) {
            return (loot, world, random) -> true;
        }
        List<LootCondition> parsed = new ArrayList<>(rawConditions.size());
        for (JsonElement condEl : rawConditions) {
            LootCondition cond = parseConditionElement(nexo, platform, path, condEl, policy);
            if (cond == null) {
                return null;
            }
            parsed.add(cond);
        }
        List<LootCondition> frozen = List.copyOf(parsed);
        return (loot, world, random) -> {
            for (LootCondition cond : frozen) {
                if (!cond.test(loot, world, random)) {
                    return false;
                }
            }
            return true;
        };
    }

    private @Nullable LootCondition parseConditionElement(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonElement element,
            @NotNull Resource.Policy policy
    ) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            JsonObject wrapper = new JsonObject();
            wrapper.addProperty("condition", element.getAsString());
            return parseCondition(nexo, platform, path, wrapper, policy);
        }
        if (element.isJsonObject()) {
            return parseCondition(nexo, platform, path, element.getAsJsonObject(), policy);
        }
        throw new IllegalArgumentException("Loot condition must be an object or string: " + path);
    }

    private @Nullable LootCondition parseCondition(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject condObj,
            @NotNull Resource.Policy policy
    ) {
        String rawType = getOptionalString(condObj, "condition");
        if (rawType == null) {
            rawType = getOptionalString(condObj, "type");
        }
        if (rawType == null) {
            throw new IllegalArgumentException("Missing string field 'condition' in " + path);
        }
        Location type = parseLocation(rawType);

        if (type.equals(COND_RANDOM_CHANCE)) {
            JsonElement chanceEl = condObj.get("chance");
            if (chanceEl == null) {
                throw new IllegalArgumentException("random_chance condition is missing 'chance': " + path);
            }
            FloatProvider chance = parseFloatProvider(chanceEl, path, policy);
            return (loot, world, random) -> random.nextFloat() < chance.sample(random);
        }

        if (type.equals(COND_INVERTED)) {
            JsonElement termEl = condObj.get("term");
            if (termEl == null || (!termEl.isJsonObject() && !(termEl.isJsonPrimitive() && termEl.getAsJsonPrimitive().isString()))) {
                throw new IllegalArgumentException("inverted condition is missing 'term' condition: " + path);
            }
            LootCondition inner = parseConditionElement(nexo, platform, path, termEl, policy);
            return inner == null ? null : (loot, world, random) -> !inner.test(loot, world, random);
        }

        if (type.equals(COND_ALTERNATIVE) || type.equals(COND_ANY_OF)) {
            if (type.equals(COND_ANY_OF) && !supportsAnyAllOf()) {
                return null;
            }
            List<LootCondition> terms = parseTermList(nexo, platform, path, condObj, policy);
            if (terms == null) {
                return null;
            }
            return (loot, world, random) -> {
                for (LootCondition term : terms) {
                    if (term.test(loot, world, random)) {
                        return true;
                    }
                }
                return false;
            };
        }

        if (type.equals(COND_ALL_OF)) {
            if (!supportsAnyAllOf()) {
                return null;
            }
            List<LootCondition> terms = parseTermList(nexo, platform, path, condObj, policy);
            if (terms == null) {
                return null;
            }
            return (loot, world, random) -> {
                for (LootCondition term : terms) {
                    if (!term.test(loot, world, random)) {
                        return false;
                    }
                }
                return true;
            };
        }

        if (type.equals(COND_KILLED_BY_PLAYER)) {
            boolean inverse = condObj.has("inverse") && condObj.get("inverse").getAsBoolean();
            return (loot, world, random) -> {
                boolean byPlayer = false;
                if (loot.role() instanceof EntityLootRole role && role.attacker() != null) {
                    EntityUnit attacker = role.attacker();
                    byPlayer = attacker.feature().has(PlayerRole.class) || attacker.role() instanceof PlayerRole;
                }
                return inverse != byPlayer;
            };
        }

        if (type.equals(COND_SURVIVES_EXPLOSION)) {
            return (loot, world, random) -> true;
        }

        if (type.equals(COND_MATCH_TOOL)) {
            JsonObject predicate = condObj.has("predicate") && condObj.get("predicate").isJsonObject()
                    ? condObj.getAsJsonObject("predicate")
                    : null;
            ItemMatcher matcher = parseItemMatcher(nexo, platform, predicate, path, policy);
            return (loot, world, random) -> {
                ItemUnit tool = toolOf(loot);
                return tool != null && matcher.test(tool, tool.amount());
            };
        }

        if (type.equals(COND_TOOL_CAN_SILK_TOUCH)) {
            return (loot, world, random) -> enchantmentLevel(platform, toolOf(loot), SILK_TOUCH) > 0;
        }

        if (type.equals(COND_TOOL_CAN_SHEAR)) {
            Feature.Identity<ItemBase> shears = platform.feature(Feature.Type.ITEM, Location.of("minecraft", "shears"));
            return (loot, world, random) -> {
                ItemUnit tool = toolOf(loot);
                if (tool == null) {
                    return false;
                }
                ItemBase item = tool.feature();
                if (shears.isPresent() && (shears.orNull() == item || shears.equals(item.identity()))) {
                    return true;
                }
                return item.is(SHEARS_TAG) || item.is(VANILLA_SHEARS_TAG);
            };
        }

        if (type.equals(COND_MATCH_BLOCK)) {
            List<String> blocks = new ArrayList<>();
            parseStringList(condObj.get("blocks"), blocks);
            if (blocks.isEmpty() && condObj.has("block")) {
                parseStringList(condObj.get("block"), blocks);
            }
            List<String> frozenBlocks = List.copyOf(blocks);
            Map<String, JsonElement> frozenState = parsePropertyMap(condObj.has("state") ? condObj.get("state") : condObj.get("properties"));
            return (loot, world, random) -> {
                if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
                    return false;
                }
                BlockUnit block = role.block();
                if (!frozenBlocks.isEmpty() && !matchesBlockSpecs(platform, block, frozenBlocks)) {
                    return false;
                }
                return frozenState.isEmpty() || matchesBlockProperties(platform, block, frozenState);
            };
        }

        if (type.equals(COND_BLOCK_STATE_PROPERTY)) {
            Location blockId = parseLocation(getRequiredString(condObj, "block", path));
            Feature.Identity<BlockBase> expected = platform.feature(Feature.Type.BLOCK, blockId);
            Map<String, JsonElement> frozenProperties = parsePropertyMap(condObj.get("properties"));
            return (loot, world, random) -> {
                if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
                    return false;
                }
                BlockUnit block = role.block();
                BlockBase actualBlock = block.feature();
                boolean blockMatches = expected.orNull() == actualBlock
                        || (expected.isEmpty() && actualBlock.location().equals(blockId));
                if (!blockMatches) {
                    return false;
                }
                return matchesBlockProperties(platform, block, frozenProperties);
            };
        }

        if (type.equals(COND_ENTITY_PROPERTIES)) {
            return (loot, world, random) -> entityOf(loot) != null;
        }

        if (type.equals(COND_VALUE_CHECK)) {
            JsonElement valueEl = condObj.get("value");
            if (valueEl == null) {
                throw new IllegalArgumentException("value_check condition is missing 'value': " + path);
            }
            JsonElement rangeEl = condObj.get("range");
            if (rangeEl == null) {
                throw new IllegalArgumentException("value_check condition is missing 'range': " + path);
            }
            NumberProvider provider = parseNumberProvider(valueEl, path, policy);
            Bounds range = parseBounds(rangeEl, path);
            return (loot, world, random) -> range.contains(provider.sample(random));
        }

        if (type.equals(COND_RANDOM_CHANCE_WITH_LOOTING)) {
            JsonElement chanceEl = condObj.has("chance") ? condObj.get("chance") : condObj.get("unenchanted_chance");
            if (chanceEl == null) {
                throw new IllegalArgumentException("random_chance_with_looting condition is missing 'chance': " + path);
            }
            FloatProvider chance = parseFloatProvider(chanceEl, path, policy);
            float multiplier = condObj.has("looting_multiplier") ? condObj.get("looting_multiplier").getAsFloat() : 0.0F;
            return (loot, world, random) -> {
                int level = enchantmentLevel(platform, loot, LOOTING);
                float value = chance.sample(random) + level * multiplier;
                return random.nextFloat() < value;
            };
        }

        if (type.equals(COND_RANDOM_CHANCE_WITH_ENCHANTED_BONUS)) {
            Location enchantment = getOptionalLocation(condObj, "enchantment");
            JsonElement chanceEl = condObj.has("unenchanted_chance")
                    ? condObj.get("unenchanted_chance")
                    : condObj.get("chance");
            JsonElement enchantedEl = condObj.get("enchanted_chance");
            if (chanceEl == null && enchantedEl == null) {
                throw new IllegalArgumentException("random_chance_with_enchanted_bonus condition is missing 'unenchanted_chance': " + path);
            }
            LevelChance parsedUnenchanted = chanceEl != null ? parseLevelChance(chanceEl, path, policy) : null;
            LevelChance enchantedChance = enchantedEl != null && !enchantedEl.isJsonNull() ? parseLevelChance(enchantedEl, path, policy) : null;
            LevelChance finalUnenchantedChance = parsedUnenchanted != null ? parsedUnenchanted : (level, random) -> 0.0F;
            return (loot, world, random) -> {
                int level = enchantment != null ? enchantmentLevel(platform, loot, enchantment) : 0;
                float chance = level > 0 && enchantedChance != null
                        ? enchantedChance.sample(level, random)
                        : finalUnenchantedChance.sample(0, random);
                return random.nextFloat() < chance;
            };
        }

        if (type.equals(COND_TABLE_BONUS)) {
            JsonElement chancesEl = condObj.get("chances");
            if (chancesEl == null || !chancesEl.isJsonArray()) {
                throw new IllegalArgumentException("table_bonus condition is missing 'chances': " + path);
            }
            List<Float> chances = new ArrayList<>();
            for (JsonElement chanceEl : chancesEl.getAsJsonArray()) {
                if (chanceEl.isJsonPrimitive()) {
                    chances.add(chanceEl.getAsFloat());
                }
            }
            if (chances.isEmpty()) {
                return (loot, world, random) -> false;
            }
            List<Float> frozenChances = List.copyOf(chances);
            Location enchantment = condObj.has("enchantment") && condObj.get("enchantment").isJsonPrimitive()
                    ? parseLocation(condObj.get("enchantment").getAsString())
                    : null;
            return (loot, world, random) -> {
                int level = enchantment != null ? enchantmentLevel(platform, loot, enchantment) : 0;
                int index = Math.min(Math.max(0, level), frozenChances.size() - 1);
                return random.nextFloat() < frozenChances.get(index);
            };
        }

        if (type.equals(COND_WEATHER_CHECK)) {
            Boolean raining = (condObj.has("raining") && condObj.get("raining").isJsonPrimitive())
                    ? condObj.get("raining").getAsBoolean()
                    : null;
            Boolean thundering = (condObj.has("thundering") && condObj.get("thundering").isJsonPrimitive())
                    ? condObj.get("thundering").getAsBoolean()
                    : null;
            return (loot, world, random) -> {
                boolean actuallyRaining = false;
                boolean actuallyThundering = false;
                if (raining != null && raining != actuallyRaining) {
                    return false;
                }
                return thundering == null || thundering == actuallyThundering;
            };
        }

        if (type.equals(COND_TIME_CHECK)) {
            JsonElement valueEl = condObj.get("value");
            if (valueEl == null) {
                throw new IllegalArgumentException("time_check condition is missing 'value': " + path);
            }
            Bounds valueRange = parseBounds(valueEl, path);
            Long period = condObj.has("period") && condObj.get("period").isJsonPrimitive()
                    ? condObj.get("period").getAsLong()
                    : null;
            return (loot, world, random) -> {
                long time = resolveWorldTime(world);
                if (period != null && period != 0L) {
                    time = Math.floorMod(time, period);
                }
                return valueRange.contains((double) time);
            };
        }

        if (type.equals(COND_LOCATION_CHECK)) {
            double offsetX = condObj.has("offsetX") ? condObj.get("offsetX").getAsDouble() : 0.0;
            double offsetY = condObj.has("offsetY") ? condObj.get("offsetY").getAsDouble() : 0.0;
            double offsetZ = condObj.has("offsetZ") ? condObj.get("offsetZ").getAsDouble() : 0.0;
            JsonObject predicate = condObj.has("predicate") && condObj.get("predicate").isJsonObject()
                    ? condObj.getAsJsonObject("predicate")
                    : null;
            Bounds xBounds = null;
            Bounds yBounds = null;
            Bounds zBounds = null;
            List<String> biomes = new ArrayList<>();
            List<String> dimensions = new ArrayList<>();
            List<String> blockSpecs = new ArrayList<>();
            Map<String, JsonElement> blockState = Map.of();
            boolean hasBlockPredicate = false;
            if (predicate != null) {
                if (predicate.has("position") && predicate.get("position").isJsonObject()) {
                    JsonObject position = predicate.getAsJsonObject("position");
                    if (position.has("x")) {
                        xBounds = parseBounds(position.get("x"), path);
                    }
                    if (position.has("y")) {
                        yBounds = parseBounds(position.get("y"), path);
                    }
                    if (position.has("z")) {
                        zBounds = parseBounds(position.get("z"), path);
                    }
                }
                parseStringList(predicate.get("biome"), biomes);
                parseStringList(predicate.get("biomes"), biomes);
                parseStringList(predicate.get("dimension"), dimensions);
                if (predicate.has("block") && predicate.get("block").isJsonObject()) {
                    hasBlockPredicate = true;
                    JsonObject blockPredicate = predicate.getAsJsonObject("block");
                    parseStringList(blockPredicate.get("blocks"), blockSpecs);
                    if (blockSpecs.isEmpty() && blockPredicate.has("block")) {
                        parseStringList(blockPredicate.get("block"), blockSpecs);
                    }
                    blockState = parsePropertyMap(blockPredicate.has("state") ? blockPredicate.get("state") : blockPredicate.get("properties"));
                }
            }
            if (condObj.has("dimension")) {
                parseStringList(condObj.get("dimension"), dimensions);
            }
            Bounds frozenX = xBounds;
            Bounds frozenY = yBounds;
            Bounds frozenZ = zBounds;
            List<String> frozenBiomes = List.copyOf(biomes);
            List<String> frozenDimensions = List.copyOf(dimensions);
            List<String> frozenBlockSpecs = List.copyOf(blockSpecs);
            Map<String, JsonElement> frozenBlockState = blockState;
            boolean frozenHasBlockPredicate = hasBlockPredicate;
            return (loot, world, random) -> {
                Vector3d origin = lootPosition(loot);
                if (origin == null) {
                    return frozenX == null && frozenY == null && frozenZ == null
                            && frozenBiomes.isEmpty() && frozenDimensions.isEmpty() && !frozenHasBlockPredicate;
                }
                double x = origin.x + offsetX;
                double y = origin.y + offsetY;
                double z = origin.z + offsetZ;
                if (frozenX != null && !frozenX.contains(x)) {
                    return false;
                }
                if (frozenY != null && !frozenY.contains(y)) {
                    return false;
                }
                if (frozenZ != null && !frozenZ.contains(z)) {
                    return false;
                }
                if (!frozenDimensions.isEmpty()) {
                    if (world == null) {
                        return false;
                    }
                    Location dimension = world.feature().location();
                    boolean matched = false;
                    for (String rawDimension : frozenDimensions) {
                        if (parseLocation(rawDimension).equals(dimension)) {
                            matched = true;
                            break;
                        }
                    }
                    if (!matched) {
                        return false;
                    }
                }
                Vector3i pos = new Vector3i((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
                if (frozenHasBlockPredicate) {
                    if (world == null) {
                        return false;
                    }
                    BlockUnit block = world.getBlock(pos);
                    if (block == null) {
                        return false;
                    }
                    if (!frozenBlockSpecs.isEmpty() && !matchesBlockSpecs(platform, block, frozenBlockSpecs)) {
                        return false;
                    }
                    if (!frozenBlockState.isEmpty() && !matchesBlockProperties(platform, block, frozenBlockState)) {
                        return false;
                    }
                }
                if (!frozenBiomes.isEmpty()) {
                    if (world == null) {
                        return false;
                    }
                    BiomeBase biome = world.getBiome(pos);
                    if (biome == null) {
                        return false;
                    }
                    boolean matched = false;
                    for (String rawBiome : frozenBiomes) {
                        if (matchesBiome(platform, biome, rawBiome)) {
                            matched = true;
                            break;
                        }
                    }
                    if (!matched) {
                        return false;
                    }
                }
                return true;
            };
        }

        if ("minecraft".equals(type.namespace()) && KNOWN_PASSTHROUGH_CONDITIONS.contains(type.path())) {
            return (loot, world, random) -> true;
        }
        if (policy == Resource.Policy.STRICT) {
            throw new IllegalArgumentException("Unsupported loot condition '" + type + "' in " + path);
        }
        return (loot, world, random) -> true;
    }

    private @Nullable List<@NotNull LootCondition> parseTermList(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject condObj,
            @NotNull Resource.Policy policy
    ) {
        JsonElement termsEl = condObj.get("terms");
        if (termsEl == null || !termsEl.isJsonArray()) {
            throw new IllegalArgumentException("Composite condition is missing 'terms' array: " + path);
        }
        List<LootCondition> terms = new ArrayList<>();
        for (JsonElement termEl : termsEl.getAsJsonArray()) {
            if (!termEl.isJsonObject() && !(termEl.isJsonPrimitive() && termEl.getAsJsonPrimitive().isString())) {
                throw new IllegalArgumentException("Condition term must be an object or string: " + path);
            }
            LootCondition parsed = parseConditionElement(nexo, platform, path, termEl, policy);
            if (parsed == null) {
                return null;
            }
            terms.add(parsed);
        }
        return List.copyOf(terms);
    }

    private @Nullable List<@NotNull StackModifier> parseModifiers(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject container,
            @NotNull Resource.Policy policy
    ) {
        List<JsonObject> rawFunctions = new ArrayList<>();
        collectObjects(container.get("functions"), rawFunctions);
        if (supportsStreamlinedKeys()) {
            collectObjects(container.get("modifier"), rawFunctions);
            collectObjects(container.get("modifiers"), rawFunctions);
        }
        if (rawFunctions.isEmpty()) {
            return List.of();
        }
        List<StackModifier> modifiers = new ArrayList<>(rawFunctions.size());
        for (JsonObject funcObj : rawFunctions) {
            StackModifier modifier = parseModifier(nexo, platform, path, funcObj, policy);
            if (modifier == null) {
                return null;
            }
            modifiers.add(modifier);
        }
        return List.copyOf(modifiers);
    }

    private @Nullable StackModifier parseModifier(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject funcObj,
            @NotNull Resource.Policy policy
    ) {
        String rawType = getOptionalString(funcObj, "function");
        if (rawType == null) {
            rawType = getOptionalString(funcObj, "type");
        }
        if (rawType == null) {
            throw new IllegalArgumentException("Missing string field 'function' in " + path);
        }
        Location type = parseLocation(rawType);
        LootCondition condition = parseConditions(nexo, platform, path, funcObj, policy);
        if (condition == null) {
            return null;
        }

        if (type.equals(FUNC_SET_COUNT)) {
            JsonElement countEl = funcObj.get("count");
            if (countEl == null) {
                throw new IllegalArgumentException("set_count function is missing 'count': " + path);
            }
            NumberProvider countProvider = parseNumberProvider(countEl, path, policy);
            boolean add = funcObj.has("add") && funcObj.get("add").getAsBoolean();
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                int value = countProvider.sample(random);
                int next = add ? stack.count() + value : value;
                return stack.withCount(Math.max(0, next));
            };
        }

        if (type.equals(FUNC_LIMIT_COUNT)) {
            JsonElement limitEl = funcObj.get("limit");
            if (limitEl == null) {
                throw new IllegalArgumentException("limit_count function is missing 'limit': " + path);
            }
            NumberProvider minProvider;
            NumberProvider maxProvider;
            if (limitEl.isJsonPrimitive()) {
                int cap = limitEl.getAsInt();
                minProvider = null;
                maxProvider = random -> cap;
            } else if (limitEl.isJsonObject()) {
                JsonObject obj = limitEl.getAsJsonObject();
                minProvider = obj.has("min") ? parseNumberProvider(obj.get("min"), path, policy) : null;
                maxProvider = obj.has("max") ? parseNumberProvider(obj.get("max"), path, policy) : null;
            } else {
                throw new IllegalArgumentException("Invalid limit_count 'limit' in " + path);
            }
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                int count = stack.count();
                if (minProvider != null) {
                    count = Math.max(count, minProvider.sample(random));
                }
                if (maxProvider != null) {
                    count = Math.min(count, maxProvider.sample(random));
                }
                return stack.withCount(Math.max(0, count));
            };
        }

        if (type.equals(FUNC_SET_ITEM)) {
            if (!supportsSetItemFunction()) {
                return null;
            }
            Location requested = parseLocation(getRequiredString(funcObj, "item", path));
            Feature.Identity<ItemBase> replacement = platform.feature(Feature.Type.ITEM, requested);
            if ("minecraft".equals(requested.namespace()) && !replacement.isPresent()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown Minecraft item '" + requested + "' in set_item of " + path);
                }
                return null;
            }
            return (loot, world, random, stack) -> condition.test(loot, world, random)
                    ? stack.withItem(replacement)
                    : stack;
        }

        if (type.equals(FUNC_COPY_COMPONENTS)) {
            String source = funcObj.has("source") && funcObj.get("source").isJsonPrimitive()
                    ? funcObj.get("source").getAsString()
                    : "block_entity";
            List<Location> include = parseLocationList(funcObj.get("include"));
            List<Location> exclude = parseLocationList(funcObj.get("exclude"));
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random) || !"block_entity".equals(source)) {
                    return stack;
                }
                if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
                    return stack;
                }
                BlockUnit block = role.block();
                return stack.withTransform(item -> copyBlockData(platform, block, item, include, exclude));
            };
        }

        if (type.equals(FUNC_COPY_NBT) || type.equals(FUNC_COPY_CUSTOM_DATA)) {
            String source = funcObj.has("source") && funcObj.get("source").isJsonPrimitive()
                    ? funcObj.get("source").getAsString()
                    : "block_entity";
            List<CopyOperation> operations = new ArrayList<>();
            JsonElement opsEl = funcObj.get("ops");
            if (opsEl != null && opsEl.isJsonArray()) {
                for (JsonElement opEl : opsEl.getAsJsonArray()) {
                    if (!opEl.isJsonObject()) {
                        continue;
                    }
                    JsonObject opObj = opEl.getAsJsonObject();
                    String sourcePath = opObj.has("source") && opObj.get("source").isJsonPrimitive()
                            ? opObj.get("source").getAsString()
                            : null;
                    String targetPath = opObj.has("target") && opObj.get("target").isJsonPrimitive()
                            ? opObj.get("target").getAsString()
                            : sourcePath;
                    String operation = opObj.has("op") && opObj.get("op").isJsonPrimitive()
                            ? opObj.get("op").getAsString()
                            : "replace";
                    if (sourcePath != null && targetPath != null) {
                        operations.add(new CopyOperation(sourcePath, targetPath, operation));
                    }
                }
            }
            if (!"block_entity".equals(source)) {
                return (loot, world, random, stack) -> stack;
            }
            List<CopyOperation> frozenOperations = List.copyOf(operations);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
                    return stack;
                }
                BlockUnit block = role.block();
                if (frozenOperations.isEmpty()) {
                    return stack.withTransform(item -> {
                        ItemUnit current = copyBlockData(platform, block, item, List.of(), List.of());
                        for (Feature.Identity<? extends DataBase<?>> rawId : block.feature().initialData()) {
                            DataBase<?> data = rawId.orElse(null);
                            if (!(data instanceof DataBase.Constrained<?>)) {
                                continue;
                            }
                            Feature.Identity<DataBase<?>> dataId = asDataIdentity(rawId);
                            Object value = getRawDataSafe(block, dataId);
                            if (value != null) {
                                current = setRawDataSafely(current, dataId, value);
                            }
                        }
                        return current;
                    });
                }
                return stack.withTransform(item -> {
                    ItemUnit current = item;
                    for (CopyOperation operation : frozenOperations) {
                        Feature.Identity<DataBase<?>> sourceId = resolveBlockData(platform, block, operation.source());
                        if (sourceId == null) {
                            continue;
                        }
                        Object value = getRawDataSafe(block, sourceId);
                        if (value == null) {
                            continue;
                        }
                        Feature.Identity<DataBase<?>> targetId = operation.target().equals(operation.source())
                                ? sourceId
                                : resolveItemData(platform, current.feature(), operation.target());
                        if (targetId == null) {
                            continue;
                        }
                        Object nextValue = value;
                        if (!"replace".equals(operation.op())) {
                            Object existing = getRawDataSafe(current, targetId);
                            if (existing != null) {
                                nextValue = mergeDataValues(existing, value, operation.op());
                            }
                        }
                        current = setRawDataSafely(current, targetId, nextValue);
                    }
                    return current;
                });
            };
        }

        if (type.equals(FUNC_COPY_STATE)) {
            Location blockLocation = funcObj.has("block") && funcObj.get("block").isJsonPrimitive()
                    ? parseLocation(funcObj.get("block").getAsString())
                    : null;
            List<String> properties = new ArrayList<>();
            JsonElement propertiesEl = funcObj.get("properties");
            if (propertiesEl != null && propertiesEl.isJsonArray()) {
                for (JsonElement propertyEl : propertiesEl.getAsJsonArray()) {
                    if (propertyEl.isJsonPrimitive()) {
                        properties.add(propertyEl.getAsString());
                    }
                }
            }
            List<String> frozenProperties = List.copyOf(properties);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
                    return stack;
                }
                BlockUnit block = role.block();
                BlockBase blockFeature = block.feature();
                Location effectiveBlock = blockFeature.location();
                if (blockLocation != null) {
                    Feature.Identity<BlockBase> expected = platform.feature(Feature.Type.BLOCK, blockLocation);
                    if (expected.isPresent() && expected.orNull() != blockFeature) {
                        return stack;
                    }
                }
                return stack.withTransform(item -> {
                    ItemUnit current = item;
                    if (!frozenProperties.isEmpty()) {
                        for (String property : frozenProperties) {
                            Feature.Identity<DataBase<?>> dataId = resolvePropertyData(platform, blockFeature, effectiveBlock, property);
                            if (dataId == null) {
                                continue;
                            }
                            Object value = getRawDataSafe(block, dataId);
                            if (value != null) {
                                current = setRawDataSafely(current, dataId, value);
                            }
                        }
                        return current;
                    }
                    for (Feature.Identity<? extends DataBase<?>> rawId : blockFeature.initialData()) {
                        DataBase<?> data = rawId.orElse(null);
                        if (!(data instanceof DataBase.Constrained<?>)) {
                            continue;
                        }
                        Feature.Identity<DataBase<?>> dataId = asDataIdentity(rawId);
                        Object value = getRawDataSafe(block, dataId);
                        if (value != null) {
                            current = setRawDataSafely(current, dataId, value);
                        }
                    }
                    return current;
                });
            };
        }

        if (type.equals(FUNC_SET_COMPONENTS)) {
            JsonElement componentsEl = funcObj.get("components");
            List<Map.Entry<String, JsonElement>> components = new ArrayList<>();
            if (componentsEl != null && componentsEl.isJsonObject()) {
                for (Map.Entry<String, JsonElement> entry : componentsEl.getAsJsonObject().entrySet()) {
                    components.add(Map.entry(entry.getKey(), entry.getValue()));
                }
            } else if (componentsEl != null && !componentsEl.isJsonNull()) {
                throw new IllegalArgumentException("set_components 'components' must be an object in " + path);
            }
            List<Map.Entry<String, JsonElement>> frozenComponents = List.copyOf(components);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random) || frozenComponents.isEmpty()) {
                    return stack;
                }
                return stack.withTransform(item -> applyComponents(platform, item, frozenComponents, policy));
            };
        }

        if (type.equals(FUNC_SET_NAME)) {
            boolean itemName = funcObj.has("target") && funcObj.get("target").isJsonPrimitive()
                    && "item_name".equals(funcObj.get("target").getAsString());
            JsonElement nameEl = funcObj.get("name");
            Feature.Identity<DataBase<?>> nameId = itemName
                    ? resolveData(platform, "item_name")
                    : resolveData(platform, "custom_name");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                if (nameEl != null && !nameEl.isJsonNull()) {
                    return stack.withTransform(item -> applyName(nexo, item, nameId, nameEl));
                }
                EntityUnit entity = entityOf(loot);
                if (entity == null) {
                    return stack;
                }
                Object inherited = getRawDataSafe(entity, nameId);
                if (inherited == null) {
                    return stack;
                }
                return stack.withTransform(item -> setRawDataSafely(item, nameId, inherited));
            };
        }

        if (type.equals(FUNC_COPY_NAME)) {
            String source = getOptionalString(funcObj, "source");
            String frozenSource = source != null ? source : "block_entity";
            Feature.Identity<DataBase<?>> nameId = resolveData(platform, "custom_name");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                DataProvider<?> provider = resolveNameSource(loot, frozenSource);
                if (provider == null) {
                    return stack;
                }
                Object inherited = getRawDataSafe(provider, nameId);
                if (inherited == null) {
                    return stack;
                }
                return stack.withTransform(item -> setRawDataSafely(item, nameId, inherited));
            };
        }

        if (type.equals(FUNC_SET_LORE)) {
            JsonElement loreEl = funcObj.get("lore");
            String mode = "replace";
            if (funcObj.has("mode")) {
                JsonElement modeEl = funcObj.get("mode");
                if (modeEl.isJsonPrimitive()) {
                    mode = modeEl.getAsString();
                } else if (modeEl.isJsonObject() && modeEl.getAsJsonObject().has("type") && modeEl.getAsJsonObject().get("type").isJsonPrimitive()) {
                    mode = modeEl.getAsJsonObject().get("type").getAsString();
                }
            }
            boolean append = "append".equals(mode);
            Feature.Identity<DataBase<?>> loreId = resolveData(platform, "lore");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random) || loreEl == null || loreEl.isJsonNull()) {
                    return stack;
                }
                return stack.withTransform(item -> applyLore(item, loreId, loreEl, append));
            };
        }

        if (type.equals(FUNC_SET_DAMAGE)) {
            JsonElement damageEl = funcObj.get("damage");
            if (damageEl == null) {
                throw new IllegalArgumentException("set_damage function is missing 'damage': " + path);
            }
            FloatProvider damage = parseFloatProvider(damageEl, path, policy);
            boolean add = funcObj.has("add") && funcObj.get("add").getAsBoolean();
            Feature.Identity<DataBase<?>> damageId = resolveData(platform, "damage");
            Feature.Identity<DataBase<?>> maxDamageId = resolveData(platform, "max_damage");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                float sampled = damage.sample(random);
                return stack.withTransform(item -> applyDamage(item, damageId, maxDamageId, sampled, add));
            };
        }

        if (type.equals(FUNC_SET_DATA)) {
            JsonElement dataEl = funcObj.get("data");
            if (dataEl == null) {
                throw new IllegalArgumentException("set_data function is missing 'data': " + path);
            }
            parseNumberProvider(dataEl, path, policy);
            return (loot, world, random, stack) -> stack;
        }

        if (type.equals(FUNC_SET_POTION)) {
            String rawId = getOptionalString(funcObj, "id");
            if (rawId == null) {
                rawId = getOptionalString(funcObj, "potion");
            }
            if (rawId == null) {
                throw new IllegalArgumentException("set_potion function is missing 'id': " + path);
            }
            String potionId = normalizeId(rawId);
            Feature.Identity<DataBase<?>> potionData = resolveData(platform, "potion_contents");
            List<JsonElement> candidates = buildPotionCandidates(funcObj, potionId);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                return stack.withTransform(item ->
                        applyDataJsonCandidates(item, potionData, candidates, policy, path, "set_potion"));
            };
        }

        if (type.equals(FUNC_SET_ENCHANTMENTS)) {
            JsonElement enchantmentsEl = funcObj.get("enchantments");
            if (enchantmentsEl == null || !enchantmentsEl.isJsonObject()) {
                throw new IllegalArgumentException("set_enchantments function is missing 'enchantments': " + path);
            }
            List<Map.Entry<Location, NumberProvider>> levels = new ArrayList<>();
            for (Map.Entry<String, JsonElement> entry : enchantmentsEl.getAsJsonObject().entrySet()) {
                levels.add(Map.entry(parseLocation(entry.getKey()), parseNumberProvider(entry.getValue(), path, policy)));
            }
            List<Map.Entry<Location, NumberProvider>> frozenLevels = List.copyOf(levels);
            boolean add = funcObj.has("add") && funcObj.get("add").getAsBoolean();
            Feature.Identity<DataBase<?>> enchantmentsData = resolveData(platform, "enchantments");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                Map<Location, Integer> sampled = new LinkedHashMap<>();
                for (Map.Entry<Location, NumberProvider> entry : frozenLevels) {
                    sampled.put(entry.getKey(), Math.max(0, entry.getValue().sample(random)));
                }
                return stack.withTransform(item -> applyEnchantments(platform, item, enchantmentsData, sampled, add, policy, path));
            };
        }

        if (type.equals(FUNC_SET_STEW_EFFECT)) {
            List<StewEffectEntry> effects = parseStewEffects(funcObj, path, policy);
            Feature.Identity<DataBase<?>> stewData = resolveData(platform, "suspicious_stew_effects");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                List<JsonElement> candidates = buildStewEffectCandidates(effects, random);
                return stack.withTransform(item ->
                        applyDataJsonCandidates(item, stewData, candidates, policy, path, "set_stew_effect"));
            };
        }

        if (type.equals(FUNC_SET_INSTRUMENT)) {
            String rawInstrument = getOptionalString(funcObj, "instrument");
            if (rawInstrument == null) {
                rawInstrument = getOptionalString(funcObj, "id");
            }
            if (rawInstrument == null) {
                rawInstrument = parseInstrumentOption(funcObj.get("options"));
            }
            if (rawInstrument == null) {
                throw new IllegalArgumentException("set_instrument function is missing 'instrument': " + path);
            }
            String instrumentId = resolveInstrumentId(rawInstrument);
            Feature.Identity<DataBase<?>> instrumentData = resolveData(platform, "instrument");
            JsonObject instrumentObject = new JsonObject();
            instrumentObject.addProperty("instrument", instrumentId);
            List<JsonElement> candidates = List.of(new JsonPrimitive(instrumentId), instrumentObject);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                return stack.withTransform(item ->
                        applyDataJsonCandidates(item, instrumentData, candidates, policy, path, "set_instrument"));
            };
        }

        if (type.equals(FUNC_SET_OMINOUS_BOTTLE_AMPLIFIER)) {
            JsonElement amplifierEl = funcObj.get("amplifier");
            NumberProvider amplifier = amplifierEl != null ? parseNumberProvider(amplifierEl, path, policy) : random -> 0;
            Feature.Identity<DataBase<?>> amplifierData = resolveData(platform, "ominous_bottle_amplifier");
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                int value = Math.max(0, amplifier.sample(random));
                List<JsonElement> candidates = List.of(new JsonPrimitive(value));
                return stack.withTransform(item -> applyDataJsonCandidates(item, amplifierData, candidates, policy, path,
                        "set_ominous_bottle_amplifier"));
            };
        }

        if (type.equals(FUNC_FURNACE_SMELT)) {
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                Feature.Identity<ItemBase> smelted = findSmeltingResult(nexo, platform, stack.item());
                return smelted != null ? stack.withItem(smelted) : stack;
            };
        }

        if (type.equals(FUNC_DISCARD)) {
            return (loot, world, random, stack) -> condition.test(loot, world, random) ? stack.withCount(0) : stack;
        }

        if (type.equals(FUNC_APPLY_BONUS)) {
            JsonObject params = funcObj.has("parameters") && funcObj.get("parameters").isJsonObject()
                    ? funcObj.getAsJsonObject("parameters")
                    : funcObj;
            Location formula = funcObj.has("formula") && funcObj.get("formula").isJsonPrimitive()
                    ? parseLocation(funcObj.get("formula").getAsString())
                    : FORMULA_BINOMIAL;
            Location enchantment = funcObj.has("enchantment") && funcObj.get("enchantment").isJsonPrimitive()
                    ? parseLocation(funcObj.get("enchantment").getAsString())
                    : null;
            if (formula.equals(FORMULA_BINOMIAL)) {
                int extra = params.has("extra") ? Math.max(0, params.get("extra").getAsInt()) : 1;
                float probability = params.has("probability") ? params.get("probability").getAsFloat() : 0.5F;
                return (loot, world, random, stack) -> {
                    if (!condition.test(loot, world, random)) {
                        return stack;
                    }
                    int rounds = Math.max(0, extra + enchantmentLevel(platform, loot, enchantment));
                    int added = 0;
                    for (int index = 0; index < rounds; index++) {
                        if (random.nextFloat() < probability) {
                            added++;
                        }
                    }
                    return stack.withCount(Math.max(0, stack.count() + added));
                };
            }
            if (formula.equals(FORMULA_UNIFORM)) {
                int multiplier = params.has("bonusMultiplier") ? Math.max(0, params.get("bonusMultiplier").getAsInt()) : 1;
                return (loot, world, random, stack) -> {
                    if (!condition.test(loot, world, random)) {
                        return stack;
                    }
                    int bonus = enchantmentLevel(platform, loot, enchantment);
                    if (bonus <= 0 || multiplier <= 0) {
                        return stack;
                    }
                    int added = random.nextInt(multiplier * bonus + 1);
                    return stack.withCount(Math.max(0, stack.count() + added));
                };
            }
            if (formula.equals(FORMULA_ORE_DROPS)) {
                return (loot, world, random, stack) -> {
                    if (!condition.test(loot, world, random)) {
                        return stack;
                    }
                    int bonus = enchantmentLevel(platform, loot, enchantment);
                    if (bonus <= 0) {
                        return stack;
                    }
                    int roll = random.nextInt(bonus + 2) - 1;
                    if (roll < 0) {
                        roll = 0;
                    }
                    return stack.withCount(Math.max(0, stack.count() * (roll + 1)));
                };
            }
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unsupported apply_bonus formula '" + formula + "' in " + path);
            }
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                return stack;
            };
        }

        if (type.equals(FUNC_LOOTING_ENCHANT)) {
            JsonElement countEl = funcObj.has("count") ? funcObj.get("count") : funcObj.get("value");
            FloatProvider countProvider = countEl != null
                    ? parseFloatProvider(countEl, path, policy)
                    : random -> 1.0F;
            int limit = funcObj.has("limit") ? funcObj.get("limit").getAsInt() : 0;
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                int level = enchantmentLevel(platform, loot, LOOTING);
                if (level <= 0) {
                    return stack;
                }
                int added = Math.round(countProvider.sample(random) * level);
                if (limit > 0) {
                    added = Math.min(added, limit);
                }
                return stack.withCount(Math.max(0, stack.count() + added));
            };
        }

        if (type.equals(FUNC_ENCHANTED_COUNT_INCREASE)) {
            JsonElement countEl = funcObj.has("count") ? funcObj.get("count") : funcObj.get("value");
            if (countEl == null) {
                throw new IllegalArgumentException("enchanted_count_increase function is missing 'count': " + path);
            }
            FloatProvider countProvider = parseFloatProvider(countEl, path, policy);
            Location enchantment = funcObj.has("enchantment") && funcObj.get("enchantment").isJsonPrimitive()
                    ? parseLocation(funcObj.get("enchantment").getAsString())
                    : LOOTING;
            int limit = funcObj.has("limit") ? funcObj.get("limit").getAsInt() : 0;
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                int level = enchantmentLevel(platform, loot, enchantment);
                if (level <= 0) {
                    return stack;
                }
                int added = Math.round(countProvider.sample(random) * level);
                int next = stack.count() + added;
                if (limit > 0) {
                    next = Math.min(next, limit);
                }
                return stack.withCount(Math.max(0, next));
            };
        }

        if (type.equals(FUNC_SEQUENCE)) {
            List<StackModifier> sequence = parseModifiers(nexo, platform, path, funcObj, policy);
            if (sequence == null) {
                return null;
            }
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                MutableStack current = stack;
                for (StackModifier modifier : sequence) {
                    current = modifier.apply(loot, world, random, current);
                }
                return current;
            };
        }

        if (type.equals(FUNC_FILTERED)) {
            JsonObject filterObj = funcObj.has("item_filter") && funcObj.get("item_filter").isJsonObject()
                    ? funcObj.getAsJsonObject("item_filter")
                    : null;
            ItemMatcher matcher = parseItemMatcher(nexo, platform, filterObj, path, policy);
            JsonElement onPassEl = funcObj.has("modifier") ? funcObj.get("modifier") : funcObj.get("on_pass");
            JsonElement onFailEl = funcObj.get("on_fail");
            List<StackModifier> onPass = onPassEl != null && !onPassEl.isJsonNull()
                    ? parseNestedModifiers(nexo, platform, path, onPassEl, policy)
                    : List.of();
            if (onPass == null) {
                return null;
            }
            List<StackModifier> onFail = onFailEl != null && !onFailEl.isJsonNull()
                    ? parseNestedModifiers(nexo, platform, path, onFailEl, policy)
                    : List.of();
            if (onFail == null) {
                return null;
            }
            List<StackModifier> frozenOnPass = List.copyOf(onPass);
            List<StackModifier> frozenOnFail = List.copyOf(onFail);
            return (loot, world, random, stack) -> {
                if (!condition.test(loot, world, random)) {
                    return stack;
                }
                ItemUnit probe = materializeStack(nexo, stack);
                boolean matched = probe != null && matcher.test(probe, stack.count());
                List<StackModifier> modifiers = matched ? frozenOnPass : frozenOnFail;
                MutableStack current = stack;
                for (StackModifier modifier : modifiers) {
                    current = modifier.apply(loot, world, random, current);
                }
                return current;
            };
        }

        if (type.equals(FUNC_EXPLOSION_DECAY) || ("minecraft".equals(type.namespace()) && KNOWN_PASSTHROUGH_FUNCTIONS.contains(type.path()))) {
            return (loot, world, random, stack) -> stack;
        }

        if (policy == Resource.Policy.STRICT) {
            throw new IllegalArgumentException("Unsupported loot function '" + type + "' in " + path);
        }
        return (loot, world, random, stack) -> stack;
    }

    private @Nullable List<@NotNull StackModifier> parseNestedModifiers(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonElement element,
            @NotNull Resource.Policy policy
    ) {
        JsonObject wrapper = new JsonObject();
        wrapper.add("functions", element);
        return parseModifiers(nexo, platform, path, wrapper, policy);
    }

    protected static boolean hasTopLevelType(@NotNull JsonObject root) {
        return root.has("type");
    }

    protected static boolean hasTopLevelFunctions(@NotNull JsonObject root) {
        return root.has("functions") || root.has("modifier");
    }

    protected static boolean hasRandomSequence(@NotNull JsonObject root) {
        return root.has("random_sequence");
    }

    protected static boolean hasStreamlinedKeys(@NotNull JsonObject root) {
        return has263Features(root);
    }

    protected static boolean has263Features(@NotNull JsonObject root) {
        return has263Table(root);
    }

    protected static boolean has1205Features(@NotNull JsonObject root) {
        if (hasFunctionNamed(root, "set_components")
                || hasFunctionNamed(root, "copy_components")
                || hasFunctionNamed(root, "copy_custom_data")
                || hasFunctionNamed(root, "set_custom_data")
                || hasFunctionNamed(root, "set_item")
                || hasFunctionNamed(root, "filtered")
                || hasFunctionNamed(root, "modify_contents")
                || hasConditionNamed(root, "random_chance_with_enchanted_bonus")) {
            return true;
        }
        if (!root.has("pools") || !root.get("pools").isJsonArray()) {
            return false;
        }
        for (JsonElement poolEl : root.getAsJsonArray("pools")) {
            if (!poolEl.isJsonObject()) {
                continue;
            }
            JsonObject pool = poolEl.getAsJsonObject();
            if (pool.has("entries") && pool.get("entries").isJsonArray()) {
                for (JsonElement entryEl : pool.getAsJsonArray("entries")) {
                    if (entryEl.isJsonObject() && hasLootTableValueEntry(entryEl.getAsJsonObject())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    protected static boolean has1212Features(@NotNull JsonObject root) {
        return hasFunctionNamed(root, "enchanted_count_increase") || hasConditionNamed(root, "enchantment_active_check");
    }

    protected static boolean has120Features(@NotNull JsonObject root) {
        return hasRandomSequence(root) || hasConditionNamed(root, "any_of") || hasConditionNamed(root, "all_of");
    }

    protected static boolean has117Features(@NotNull JsonObject root) {
        if (hasConditionNamed(root, "value_check") || hasFunctionNamed(root, "set_potion")) {
            return true;
        }
        if (!root.has("pools") || !root.get("pools").isJsonArray()) {
            return false;
        }
        for (JsonElement poolEl : root.getAsJsonArray("pools")) {
            if (!poolEl.isJsonObject()) {
                continue;
            }
            JsonObject pool = poolEl.getAsJsonObject();
            if (hasSetCountAdd(pool)) {
                return true;
            }
            if (pool.has("entries") && pool.get("entries").isJsonArray()) {
                for (JsonElement entryEl : pool.getAsJsonArray("entries")) {
                    if (entryEl.isJsonObject() && hasSetCountAdd(entryEl.getAsJsonObject())) {
                        return true;
                    }
                }
            }
        }
        return hasSetCountAdd(root);
    }

    protected static boolean has114Features(@NotNull JsonObject root) {
        if (hasTopLevelType(root) || hasTopLevelFunctions(root)) {
            return true;
        }
        if (!root.has("pools") || !root.get("pools").isJsonArray()) {
            return false;
        }
        for (JsonElement poolEl : root.getAsJsonArray("pools")) {
            if (!poolEl.isJsonObject()) {
                continue;
            }
            JsonObject pool = poolEl.getAsJsonObject();
            if (pool.has("rolls") && pool.get("rolls").isJsonObject() && pool.getAsJsonObject("rolls").has("type")) {
                return true;
            }
            if (pool.has("entries") && pool.get("entries").isJsonArray()) {
                for (JsonElement entryEl : pool.getAsJsonArray("entries")) {
                    if (!entryEl.isJsonObject()) {
                        continue;
                    }
                    JsonObject entry = entryEl.getAsJsonObject();
                    if (entry.has("type") && entry.get("type").isJsonPrimitive()) {
                        Location type = parseLocation(entry.get("type").getAsString());
                        if (type.equals(ENTRY_TAG)
                                || type.equals(ENTRY_DYNAMIC)
                                || type.equals(ENTRY_ALTERNATIVES)
                                || type.equals(ENTRY_GROUP)
                                || type.equals(ENTRY_SEQUENCE)) {
                            return true;
                        }
                    }
                }
            }
        }
        return hasConditionNamed(root, "inverted")
                || hasConditionNamed(root, "alternative")
                || hasConditionNamed(root, "survives_explosion")
                || hasConditionNamed(root, "match_tool")
                || hasConditionNamed(root, "block_state_property")
                || hasFunctionNamed(root, "explosion_decay")
                || hasFunctionNamed(root, "apply_bonus")
                || hasFunctionNamed(root, "limit_count")
                || hasFunctionNamed(root, "copy_nbt")
                || hasFunctionNamed(root, "copy_state")
                || hasFunctionNamed(root, "sequence");
    }

    protected static @NotNull Location parseLocation(@NotNull String raw) {
        if (raw.indexOf(':') < 0) {
            return Location.of("minecraft", raw);
        }
        return Location.parse(raw);
    }

    protected static @NotNull String getRequiredString(@NotNull JsonObject obj, @NotNull String member, @NotNull Location path) {
        JsonElement element = obj.get(member);
        if (element instanceof JsonPrimitive primitive && primitive.isString()) {
            return primitive.getAsString();
        }
        throw new IllegalArgumentException("Missing string field '" + member + "' in " + path);
    }

    protected static @Nullable String getOptionalString(@NotNull JsonObject obj, @NotNull String member) {
        JsonElement element = obj.get(member);
        if (element instanceof JsonPrimitive primitive && primitive.isString()) {
            return primitive.getAsString();
        }
        return null;
    }

    protected static @Nullable Location getOptionalLocation(@NotNull JsonObject obj, @NotNull String member) {
        String raw = getOptionalString(obj, member);
        if (raw == null) {
            return null;
        }
        try {
            return parseLocation(raw);
        } catch (IllegalArgumentException ignored) {
            return null;
        }
    }

    private static @NotNull NumberProvider parseNumberProvider(@NotNull JsonElement element, @NotNull Location path, @NotNull Resource.Policy policy) {
        if (element.isJsonPrimitive()) {
            int fixed = Math.round(parseFloatValue(element, 1.0F));
            return random -> fixed;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            Location type = obj.has("type") && obj.get("type").isJsonPrimitive()
                    ? parseLocation(obj.get("type").getAsString())
                    : PROVIDER_UNIFORM;
            if (type.equals(PROVIDER_CONTEXT_INT) || type.equals(PROVIDER_CONTEXT_FLOAT)) {
                if (obj.has("provider")) {
                    return parseNumberProvider(obj.get("provider"), path, policy);
                }
                if (obj.has("value")) {
                    return parseNumberProvider(obj.get("value"), path, policy);
                }
            }
            if (type.equals(PROVIDER_CONSTANT)) {
                int value = Math.round(obj.has("value") ? parseFloatValue(obj.get("value"), 0.0F) : 0.0F);
                return random -> value;
            }
            if (type.equals(PROVIDER_UNIFORM)) {
                NumberProvider min = obj.has("min") ? parseNumberProvider(obj.get("min"), path, policy) : random -> 0;
                NumberProvider max = obj.has("max") ? parseNumberProvider(obj.get("max"), path, policy) : min;
                return random -> {
                    int lo = min.sample(random);
                    int hi = max.sample(random);
                    if (hi <= lo) {
                        return lo;
                    }
                    return random.nextInt(lo, hi + 1);
                };
            }
            if (type.equals(PROVIDER_BINOMIAL)) {
                NumberProvider nProvider = parseNumberProvider(obj.get("n"), path, policy);
                FloatProvider pProvider = parseFloatProvider(obj.get("p"), path, policy);
                return random -> {
                    int n = Math.max(0, nProvider.sample(random));
                    float p = Math.max(0.0F, Math.min(1.0F, pProvider.sample(random)));
                    int successes = 0;
                    for (int i = 0; i < n; i++) {
                        if (random.nextFloat() < p) {
                            successes++;
                        }
                    }
                    return successes;
                };
            }
            if (type.equals(PROVIDER_SUM)) {
                List<NumberProvider> values = parseProviderList(
                        obj.get("values"), path, policy, MinecraftLootLoader::parseNumberProvider);
                return random -> {
                    int total = 0;
                    for (NumberProvider value : values) {
                        total += value.sample(random);
                    }
                    return total;
                };
            }
            if (type.equals(PROVIDER_WEIGHTED_LIST)) {
                List<WeightedProvider<NumberProvider>> distribution = parseWeightedProviders(
                        obj, path, policy, MinecraftLootLoader::parseNumberProvider);
                int totalWeight = 0;
                for (WeightedProvider<NumberProvider> entry : distribution) {
                    totalWeight += entry.weight();
                }
                int frozenTotalWeight = totalWeight;
                return random -> {
                    if (distribution.isEmpty() || frozenTotalWeight <= 0) {
                        return 0;
                    }
                    int pick = random.nextInt(frozenTotalWeight);
                    int cumulative = 0;
                    for (WeightedProvider<NumberProvider> entry : distribution) {
                        cumulative += entry.weight();
                        if (pick < cumulative) {
                            return entry.provider().sample(random);
                        }
                    }
                    return distribution.get(distribution.size() - 1).provider().sample(random);
                };
            }
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unsupported number provider '" + type + "' in " + path);
            }
            return random -> 1;
        }
        throw new IllegalArgumentException("Invalid number provider in " + path);
    }

    private static @NotNull FloatProvider parseFloatProvider(@NotNull JsonElement element, @NotNull Location path, @NotNull Resource.Policy policy) {
        if (element.isJsonPrimitive()) {
            float fixed = parseFloatValue(element, 1.0F);
            return random -> fixed;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            Location type = obj.has("type") && obj.get("type").isJsonPrimitive()
                    ? parseLocation(obj.get("type").getAsString())
                    : PROVIDER_UNIFORM;
            if (type.equals(PROVIDER_CONTEXT_INT) || type.equals(PROVIDER_CONTEXT_FLOAT)) {
                if (obj.has("provider")) {
                    return parseFloatProvider(obj.get("provider"), path, policy);
                }
                if (obj.has("value")) {
                    return parseFloatProvider(obj.get("value"), path, policy);
                }
            }
            if (type.equals(PROVIDER_CONSTANT)) {
                float value = obj.has("value") ? parseFloatValue(obj.get("value"), 0.0F) : 0.0F;
                return random -> value;
            }
            if (type.equals(PROVIDER_UNIFORM)) {
                FloatProvider min = obj.has("min") ? parseFloatProvider(obj.get("min"), path, policy) : random -> 0.0F;
                FloatProvider max = obj.has("max") ? parseFloatProvider(obj.get("max"), path, policy) : min;
                return random -> {
                    float lo = min.sample(random);
                    float hi = max.sample(random);
                    return hi <= lo ? lo : lo + random.nextFloat() * (hi - lo);
                };
            }
            if (type.equals(PROVIDER_BINOMIAL)) {
                NumberProvider nProvider = parseNumberProvider(obj.get("n"), path, policy);
                FloatProvider pProvider = parseFloatProvider(obj.get("p"), path, policy);
                return random -> {
                    int n = Math.max(0, nProvider.sample(random));
                    float p = Math.max(0.0F, Math.min(1.0F, pProvider.sample(random)));
                    int successes = 0;
                    for (int i = 0; i < n; i++) {
                        if (random.nextFloat() < p) {
                            successes++;
                        }
                    }
                    return (float) successes;
                };
            }
            if (type.equals(PROVIDER_SUM)) {
                List<FloatProvider> values = parseProviderList(
                        obj.get("values"), path, policy, MinecraftLootLoader::parseFloatProvider);
                return random -> {
                    float total = 0.0F;
                    for (FloatProvider value : values) {
                        total += value.sample(random);
                    }
                    return total;
                };
            }
            if (type.equals(PROVIDER_WEIGHTED_LIST)) {
                List<WeightedProvider<FloatProvider>> distribution = parseWeightedProviders(
                        obj, path, policy, MinecraftLootLoader::parseFloatProvider);
                int totalWeight = 0;
                for (WeightedProvider<FloatProvider> entry : distribution) {
                    totalWeight += entry.weight();
                }
                int frozenTotalWeight = totalWeight;
                return random -> {
                    if (distribution.isEmpty() || frozenTotalWeight <= 0) {
                        return 0.0F;
                    }
                    int pick = random.nextInt(frozenTotalWeight);
                    int cumulative = 0;
                    for (WeightedProvider<FloatProvider> entry : distribution) {
                        cumulative += entry.weight();
                        if (pick < cumulative) {
                            return entry.provider().sample(random);
                        }
                    }
                    return distribution.get(distribution.size() - 1).provider().sample(random);
                };
            }
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unsupported float provider '" + type + "' in " + path);
            }
            return random -> 1.0F;
        }
        throw new IllegalArgumentException("Invalid float provider in " + path);
    }

    private static <P> @NotNull List<@NotNull P> parseProviderList(
            @Nullable JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            @NotNull ProviderParser<P> parser
    ) {
        if (element == null || !element.isJsonArray()) {
            return List.of();
        }
        List<P> values = new ArrayList<>();
        for (JsonElement valueEl : element.getAsJsonArray()) {
            values.add(parser.parse(valueEl, path, policy));
        }
        return List.copyOf(values);
    }

    private static <P> @NotNull List<@NotNull WeightedProvider<P>> parseWeightedProviders(
            @NotNull JsonObject obj,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            @NotNull ProviderParser<P> parser
    ) {
        JsonElement distributionEl = obj.has("distribution") ? obj.get("distribution") : obj.get("values");
        if (distributionEl == null || !distributionEl.isJsonArray()) {
            return List.of();
        }
        List<WeightedProvider<P>> distribution = new ArrayList<>();
        for (JsonElement entryEl : distributionEl.getAsJsonArray()) {
            if (!entryEl.isJsonObject()) {
                continue;
            }
            JsonObject entryObj = entryEl.getAsJsonObject();
            int weight = entryObj.has("weight") ? entryObj.get("weight").getAsInt() : 1;
            if (weight <= 0) {
                continue;
            }
            JsonElement valueEl = entryObj.has("data") ? entryObj.get("data") : entryObj.get("value");
            if (valueEl == null || valueEl.isJsonNull()) {
                continue;
            }
            distribution.add(new WeightedProvider<>(weight, parser.parse(valueEl, path, policy)));
        }
        return List.copyOf(distribution);
    }

    private static float parseFloatValue(@NotNull JsonElement element, float fallback) {
        if (!element.isJsonPrimitive()) {
            return fallback;
        }
        try {
            return element.getAsFloat();
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    private static void parseItemPredicate(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement itemsEl,
            @NotNull List<Feature.@NotNull Identity<ItemBase>> items,
            @NotNull List<Feature.@NotNull Tag> tags
    ) {
        if (itemsEl.isJsonPrimitive() && itemsEl.getAsJsonPrimitive().isString()) {
            String raw = itemsEl.getAsString();
            if (raw.startsWith("#")) {
                tags.add(platform.tag(Feature.Type.ITEM, parseLocation(raw.substring(1))));
            } else {
                items.add(platform.feature(Feature.Type.ITEM, parseLocation(raw)));
            }
        } else if (itemsEl.isJsonArray()) {
            for (JsonElement entry : itemsEl.getAsJsonArray()) {
                parseItemPredicate(nexo, platform, entry, items, tags);
            }
        }
    }

    private static void parseTagPredicate(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement tagEl,
            @NotNull List<Feature.@NotNull Tag> tags
    ) {
        if (tagEl.isJsonPrimitive() && tagEl.getAsJsonPrimitive().isString()) {
            String raw = tagEl.getAsString();
            if (raw.startsWith("#")) {
                raw = raw.substring(1);
            }
            tags.add(platform.tag(Feature.Type.ITEM, parseLocation(raw)));
        } else if (tagEl.isJsonArray()) {
            for (JsonElement entry : tagEl.getAsJsonArray()) {
                parseTagPredicate(nexo, platform, entry, tags);
            }
        }
    }

    private static boolean emitItem(
            @NotNull Nexo nexo,
            @NotNull LootUnit loot,
            @Nullable WorldUnit world,
            @NotNull RandomGenerator random,
            @NotNull Feature.Identity<ItemBase> item,
            @NotNull List<@NotNull StackModifier> modifiers,
            boolean simulate
    ) {
        MutableStack stack = new MutableStack(item, 1, List.of());
        for (StackModifier modifier : modifiers) {
            stack = modifier.apply(loot, world, random, stack);
            if (stack.count() <= 0) {
                return false;
            }
        }
        Vault<ItemUnit> target = findDropsVault(loot);
        if (target == null) {
            return false;
        }
        ItemUnit unit = nexo.units().create(stack.item(), stack.count());
        if (unit == null) {
            return false;
        }
        for (UnaryOperator<ItemUnit> transform : stack.transforms()) {
            unit = transform.apply(unit);
        }
        return target.insert(unit, stack.count(), simulate) > 0;
    }

    private static @NotNull List<@NotNull Location> parseLocationList(@Nullable JsonElement element) {
        if (element == null || !element.isJsonArray()) {
            return List.of();
        }
        List<Location> list = new ArrayList<>();
        for (JsonElement entry : element.getAsJsonArray()) {
            if (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString()) {
                list.add(parseLocation(entry.getAsString()));
            }
        }
        return List.copyOf(list);
    }

    private static @NotNull ItemUnit copyBlockData(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull BlockUnit block,
            @NotNull ItemUnit item,
            @NotNull List<@NotNull Location> include,
            @NotNull List<@NotNull Location> exclude
    ) {
        ItemUnit current = item;
        if (!include.isEmpty()) {
            for (Location loc : include) {
                if (exclude.contains(loc)) {
                    continue;
                }
                Feature.Identity<DataBase<?>> dataId = resolveFeature(platform, Feature.Type.data(), loc);
                current = copySingleData(block, current, dataId);
            }
            return current;
        }
        for (DataBase<?> data : block.data()) {
            if (!exclude.contains(data.location())) {
                current = copySingleData(block, current, data.identity());
            }
        }
        return current;
    }

    private static <D> @NotNull ItemUnit copySingleData(@NotNull BlockUnit block, @NotNull ItemUnit item, @NotNull Feature.Identity<?> rawDataId) {
        Feature.Identity<DataBase<D>> typed = Nexo.<Feature.Identity<DataBase<D>>>type(Feature.Identity.class).cast(rawDataId);
        D value = block.getData(typed);
        if (value == null) {
            return item;
        }
        return item.setData(typed, value);
    }

    private static @Nullable Vault<ItemUnit> findDropsVault(@NotNull LootUnit loot) {
        Vault<ItemUnit> drops = loot.vault(ItemUnit.class, "drops");
        if (drops != null) {
            return drops;
        }
        for (String key : loot.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = loot.vault(ItemUnit.class, key);
            if (vault != null && vault.canInsert()) {
                return vault;
            }
        }
        return null;
    }

    private static @Nullable ItemUnit toolOf(@NotNull LootUnit loot) {
        if (loot.role() instanceof BlockLootRole block) {
            return block.tool();
        }
        if (loot.role() instanceof EntityLootRole entity) {
            return entity.weapon();
        }
        return null;
    }

    private static @Nullable EntityUnit entityOf(@NotNull LootUnit loot) {
        if (loot.role() instanceof EntityLootRole entity) {
            return entity.target();
        }
        if (loot.role() instanceof BlockLootRole block) {
            return block.entity();
        }
        if (loot.role() instanceof ContainerLootRole container) {
            return container.opener();
        }
        return null;
    }

    private static @NotNull Supplier<Role> resolveRoleSupplier(@Nullable Location tableType) {
        if (tableType == null) {
            return () -> null;
        }
        if (tableType.equals(TYPE_BLOCK)) {
            return BlockLootRole::new;
        }
        if (tableType.equals(TYPE_ENTITY)) {
            return EntityLootRole::new;
        }
        if (tableType.equals(TYPE_CHEST) || tableType.equals(TYPE_BARTER) || tableType.equals(TYPE_ARCHAEOLOGY) || tableType.equals(TYPE_VAULT)) {
            return ContainerLootRole::new;
        }
        return () -> null;
    }

    private static void collectObjects(@Nullable JsonElement element, @NotNull List<@NotNull JsonObject> out) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonObject()) {
            out.add(element.getAsJsonObject());
        } else if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (entry.isJsonObject()) {
                    out.add(entry.getAsJsonObject());
                }
            }
        }
    }

    private static void collectConditionElements(@Nullable JsonElement element, @NotNull List<@NotNull JsonElement> out) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonObject() || (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString())) {
            out.add(element);
        } else if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (entry.isJsonObject() || (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString())) {
                    out.add(entry);
                }
            }
        }
    }

    private static boolean has263Table(@NotNull JsonObject root) {
        if (root.has("modifier") || root.has("modifiers") || root.has("condition")) {
            return true;
        }
        if (has263Conditions(root.get("conditions")) || has263Conditions(root.get("condition"))) {
            return true;
        }
        if (has263Modifiers(root.get("functions")) || has263Modifiers(root.get("modifier")) || has263Modifiers(root.get("modifiers"))) {
            return true;
        }
        if (root.has("pools") && root.get("pools").isJsonArray()) {
            for (JsonElement poolEl : root.getAsJsonArray("pools")) {
                if (!poolEl.isJsonObject()) {
                    continue;
                }
                JsonObject pool = poolEl.getAsJsonObject();
                if (pool.has("modifier") || pool.has("modifiers") || pool.has("condition")) {
                    return true;
                }
                if (has263Conditions(pool.get("conditions")) || has263Conditions(pool.get("condition"))) {
                    return true;
                }
                if (has263Modifiers(pool.get("functions")) || has263Modifiers(pool.get("modifier")) || has263Modifiers(pool.get("modifiers"))) {
                    return true;
                }
                if (pool.has("entries") && pool.get("entries").isJsonArray()) {
                    for (JsonElement entryEl : pool.getAsJsonArray("entries")) {
                        if (entryEl.isJsonObject() && has263Entry(entryEl.getAsJsonObject())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (root.has("entries") && root.get("entries").isJsonArray()) {
            for (JsonElement entryEl : root.getAsJsonArray("entries")) {
                if (entryEl.isJsonObject() && has263Entry(entryEl.getAsJsonObject())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean has263Entry(@NotNull JsonObject entry) {
        if (entry.has("modifier") || entry.has("modifiers") || entry.has("condition")) {
            return true;
        }
        if (has263Conditions(entry.get("conditions")) || has263Conditions(entry.get("condition"))) {
            return true;
        }
        if (has263Modifiers(entry.get("functions")) || has263Modifiers(entry.get("modifier")) || has263Modifiers(entry.get("modifiers"))) {
            return true;
        }
        if (isEntryType(entry, ENTRY_TAG) && entry.has("items")) {
            return true;
        }
        if (entry.has("children") && entry.get("children").isJsonArray()) {
            for (JsonElement child : entry.getAsJsonArray("children")) {
                if (child.isJsonObject() && has263Entry(child.getAsJsonObject())) {
                    return true;
                }
            }
        }
        if (isLootTableEntry(entry) && entry.has("value") && entry.get("value").isJsonObject()) {
            return has263Table(entry.getAsJsonObject("value"));
        }
        return false;
    }

    private static boolean has263Conditions(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return false;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            return true;
        }
        if (element.isJsonObject()) {
            return has263ConditionObject(element.getAsJsonObject());
        }
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                if (has263Conditions(child)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean has263ConditionObject(@NotNull JsonObject condObj) {
        if (condObj.has("type")) {
            return true;
        }
        if (condObj.has("condition")) {
            JsonElement conditionEl = condObj.get("condition");
            if (conditionEl.isJsonPrimitive() && conditionEl.getAsJsonPrimitive().isString()) {
                try {
                    if (is263ConditionId(parseLocation(conditionEl.getAsString()))) {
                        return true;
                    }
                } catch (IllegalArgumentException ignored) {
                    // Ignore malformed condition ids.
                }
            }
        }
        if (has263Conditions(condObj.get("term")) || has263Conditions(condObj.get("terms"))) {
            return true;
        }
        return false;
    }

    private static boolean is263ConditionId(@NotNull Location id) {
        return "minecraft".equals(id.namespace())
                && (id.path().equals("match_block") || id.path().equals("tool/can_silk_touch") || id.path().equals("tool/can_shear"));
    }

    private static boolean has263Modifiers(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return false;
        }
        if (element.isJsonObject()) {
            return has263ModifierObject(element.getAsJsonObject());
        }
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                if (has263Modifiers(child)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean has263ModifierObject(@NotNull JsonObject funcObj) {
        if (funcObj.has("on_fail")) {
            return true;
        }
        String functionId = getOptionalString(funcObj, "function");
        if (functionId == null && getOptionalString(funcObj, "type") != null) {
            return true;
        }
        Location functionLocation = null;
        if (functionId != null) {
            try {
                functionLocation = parseLocation(functionId);
            } catch (IllegalArgumentException ignored) {
                // Ignore malformed function ids.
            }
        }
        if (functionLocation != null && "minecraft".equals(functionLocation.namespace()) && functionLocation.path().equals("discard")) {
            return true;
        }
        if (funcObj.has("condition")) {
            return true;
        }
        if (has263Conditions(funcObj.get("conditions"))) {
            return true;
        }
        if (has263Modifiers(funcObj.get("functions"))) {
            return true;
        }
        boolean filtered = functionLocation != null && functionLocation.path().equals("filtered");
        if (!filtered && funcObj.has("modifier")) {
            return true;
        }
        if (has263Modifiers(funcObj.get("modifier"))) {
            return true;
        }
        if (functionLocation != null && functionLocation.path().equals("sequence") && funcObj.has("modifiers")) {
            return true;
        }
        if (functionLocation != null && functionLocation.path().equals("sequence") && has263Modifiers(funcObj.get("modifiers"))) {
            return true;
        }
        if (has263Modifiers(funcObj.get("on_pass")) || has263Modifiers(funcObj.get("on_fail"))) {
            return true;
        }
        return false;
    }

    private static boolean isLootTableEntry(@NotNull JsonObject entry) {
        return isEntryType(entry, ENTRY_LOOT_TABLE);
    }

    private static boolean isEntryType(@NotNull JsonObject entry, @NotNull Location type) {
        if (!entry.has("type") || !entry.get("type").isJsonPrimitive()) {
            return false;
        }
        try {
            return parseLocation(entry.get("type").getAsString()).equals(type);
        } catch (IllegalArgumentException ignored) {
            return false;
        }
    }

    private static boolean hasLootTableValueEntry(@NotNull JsonObject entry) {
        if (isLootTableEntry(entry) && entry.has("value")) {
            return true;
        }
        if (entry.has("children") && entry.get("children").isJsonArray()) {
            for (JsonElement child : entry.getAsJsonArray("children")) {
                if (child.isJsonObject() && hasLootTableValueEntry(child.getAsJsonObject())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasConditionNamed(@NotNull JsonElement root, @NotNull String name) {
        if (root.isJsonObject()) {
            JsonObject obj = root.getAsJsonObject();
            if (obj.has("condition") && obj.get("condition").isJsonPrimitive()) {
                Location id = parseLocation(obj.get("condition").getAsString());
                if (id.path().equals(name)) {
                    return true;
                }
            }
            for (var entry : obj.entrySet()) {
                if (hasConditionNamed(entry.getValue(), name)) {
                    return true;
                }
            }
        } else if (root.isJsonArray()) {
            for (JsonElement child : root.getAsJsonArray()) {
                if (hasConditionNamed(child, name)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasFunctionNamed(@NotNull JsonElement root, @NotNull String name) {
        if (root.isJsonObject()) {
            JsonObject obj = root.getAsJsonObject();
            if (obj.has("function") && obj.get("function").isJsonPrimitive()) {
                Location id = parseLocation(obj.get("function").getAsString());
                if (id.path().equals(name)) {
                    return true;
                }
            }
            for (var entry : obj.entrySet()) {
                if (hasFunctionNamed(entry.getValue(), name)) {
                    return true;
                }
            }
        } else if (root.isJsonArray()) {
            for (JsonElement child : root.getAsJsonArray()) {
                if (hasFunctionNamed(child, name)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasSetCountAdd(@NotNull JsonObject obj) {
        List<JsonObject> functions = new ArrayList<>();
        collectObjects(obj.get("functions"), functions);
        collectObjects(obj.get("modifier"), functions);
        for (JsonObject fn : functions) {
            if (fn.has("function") && fn.get("function").isJsonPrimitive()) {
                if (parseLocation(fn.get("function").getAsString()).equals(FUNC_SET_COUNT) && fn.has("add")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static @NotNull Feature.Identity<DataBase<?>> asDataIdentity(@NotNull Feature.Identity<?> rawId) {
        return Nexo.<Feature.Identity<DataBase<?>>>type(Feature.Identity.class).cast(rawId);
    }

    private static @Nullable Feature.Identity<DataBase<?>> resolvePropertyData(
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable BlockBase block,
            @NotNull Location blockLocation,
            @NotNull String property
    ) {
        if (block != null) {
            for (Feature.Identity<? extends DataBase<?>> rawId : block.initialData()) {
                Location location = rawId.location();
                if (matchesPropertyLocation(location, blockLocation, property)) {
                    return asDataIdentity(rawId);
                }
                DataBase<?> data = rawId.orElse(null);
                if (data instanceof DataBase.Constrained<?> constrained
                        && constrained.name().equals(property)
                        && location.namespace().equals(blockLocation.namespace())
                        && (location.path().equals(blockLocation.path())
                        || location.path().startsWith(blockLocation.path() + "/"))) {
                    return asDataIdentity(rawId);
                }
            }
        }
        for (Location candidate : propertyCandidates(blockLocation, property)) {
            Feature.Identity<DataBase<?>> id = resolveFeature(platform, Feature.Type.data(), candidate);
            if (!id.isPresent()) {
                continue;
            }
            DataBase<?> data = id.orElse(null);
            if (candidate.path().equals(property)) {
                if (data instanceof DataBase.Constrained<?> constrained && constrained.name().equals(property)) {
                    return id;
                }
            } else {
                return id;
            }
        }
        return null;
    }

    private static boolean matchesPropertyLocation(@NotNull Location location, @NotNull Location blockLocation, @NotNull String property) {
        if (!location.namespace().equals(blockLocation.namespace()) && !"minecraft".equals(location.namespace())) {
            return false;
        }
        String path = location.path();
        String blockPath = blockLocation.path();
        return path.equals(blockPath + "/" + property)
                || path.equals(blockPath + "_" + property)
                || path.equals(property);
    }

    private static @NotNull List<@NotNull Location> propertyCandidates(@NotNull Location blockLocation, @NotNull String property) {
        List<@NotNull Location> candidates = new ArrayList<>();
        candidates.add(Location.of(blockLocation.namespace(), blockLocation.path() + "/" + property));
        if (!"minecraft".equals(blockLocation.namespace())) {
            candidates.add(Location.of("minecraft", blockLocation.path() + "/" + property));
        }
        candidates.add(Location.of(blockLocation.namespace(), blockLocation.path() + "_" + property));
        if (!"minecraft".equals(blockLocation.namespace())) {
            candidates.add(Location.of("minecraft", blockLocation.path() + "_" + property));
        }
        candidates.add(Location.of(blockLocation.namespace(), property));
        if (!"minecraft".equals(blockLocation.namespace())) {
            candidates.add(Location.of("minecraft", property));
        }
        return candidates;
    }

    private static boolean matchesPropertyValue(@NotNull String actual, @NotNull JsonElement expected) {
        if (expected.isJsonObject()) {
            JsonObject obj = expected.getAsJsonObject();
            if (obj.has("min") || obj.has("max")) {
                Double numeric = parseDoubleOrNull(actual);
                if (numeric == null) {
                    return false;
                }
                return parseBounds(obj, Location.of("minecraft", "property")).contains(numeric);
            }
            if (obj.has("value")) {
                JsonElement value = obj.get("value");
                String text = value.isJsonPrimitive() ? value.getAsString() : value.toString();
                return actual.equals(text);
            }
            return actual.equals(obj.toString());
        }
        if (expected.isJsonPrimitive()) {
            return actual.equals(expected.getAsString());
        }
        return actual.equals(expected.toString());
    }

    private static @NotNull String stringifyDataValue(@NotNull DataBase<?> data, @NotNull Object value) {
        try {
            JsonElement serialized = serializeRaw(data, value);
            if (serialized.isJsonPrimitive()) {
                return serialized.getAsString();
            }
            return String.valueOf(value);
        } catch (RuntimeException ignored) {
            return String.valueOf(value);
        }
    }

    private static @Nullable Double parseDoubleOrNull(@NotNull String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static @NotNull Bounds parseBounds(@NotNull JsonElement element, @NotNull Location path) {
        if (element.isJsonPrimitive()) {
            return new Bounds(element.getAsDouble(), element.getAsDouble());
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("min") || obj.has("max")) {
                double min = obj.has("min") ? parseBoundValue(obj.get("min"), path) : Double.NEGATIVE_INFINITY;
                double max = obj.has("max") ? parseBoundValue(obj.get("max"), path) : Double.POSITIVE_INFINITY;
                return new Bounds(min, max);
            }
            if (obj.has("value")) {
                double value = parseBoundValue(obj.get("value"), path);
                return new Bounds(value, value);
            }
            if (obj.isEmpty()) {
                return new Bounds(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY);
            }
        }
        throw new IllegalArgumentException("Invalid range in " + path);
    }

    private static double parseBoundValue(@NotNull JsonElement element, @NotNull Location path) {
        if (element.isJsonPrimitive()) {
            return element.getAsDouble();
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("value")) {
                return parseBoundValue(obj.get("value"), path);
            }
        }
        throw new IllegalArgumentException("Invalid range bound in " + path);
    }

    private static @Nullable Object getRawData(@NotNull DataProvider<?> provider, @NotNull Feature.Identity<? extends DataBase<?>> rawId) {
        Feature.Identity<DataBase<Object>> typed = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(rawId);
        return provider.getData(typed);
    }

    private static @Nullable Object getRawDataSafe(@NotNull DataProvider<?> provider, @NotNull Feature.Identity<? extends DataBase<?>> rawId) {
        try {
            return getRawData(provider, rawId);
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    private static @NotNull ItemUnit setRawData(@NotNull ItemUnit item, @NotNull Feature.Identity<? extends DataBase<?>> rawId, @Nullable Object value) {
        Feature.Identity<DataBase<Object>> typed = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(rawId);
        return item.setData(typed, value);
    }

    private static @NotNull ItemUnit setRawDataSafely(@NotNull ItemUnit item, @NotNull Feature.Identity<? extends DataBase<?>> rawId, @Nullable Object value) {
        try {
            return setRawData(item, rawId, value);
        } catch (RuntimeException ignored) {
            return item;
        }
    }

    private static @NotNull Object deserializeRaw(@NotNull DataBase<?> data, @NotNull JsonElement element) {
        DataBase<Object> typed = Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
        return typed.deserialize(element);
    }

    private static @NotNull JsonElement serializeRaw(@NotNull DataBase<?> data, @NotNull Object value) {
        DataBase<Object> typed = Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
        return typed.serialize(value);
    }

    private static @Nullable Feature.Identity<DataBase<?>> resolveNamedData(
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable Feature<?, ?> feature,
            @NotNull String raw
    ) {
        String normalized = raw;
        int bracket = normalized.indexOf('[');
        if (bracket >= 0) {
            normalized = normalized.substring(0, bracket);
        }
        if (normalized.isEmpty()) {
            return null;
        }
        if (normalized.indexOf(':') >= 0) {
            try {
                Location parsed = Location.parse(normalized);
                Feature.Identity<DataBase<?>> direct = resolveFeature(platform, Feature.Type.data(), parsed);
                if (direct.isPresent()) {
                    return direct;
                }
            } catch (IllegalArgumentException ignored) {
                // Fall through to name matching.
            }
        }
        if (feature instanceof DataInitializer initializer) {
            for (Feature.Identity<? extends DataBase<?>> rawId : initializer.initialData()) {
                Location location = rawId.location();
                if (location.toString().equals(normalized) || location.path().equals(normalized) || location.path().endsWith("/" + normalized)) {
                    return asDataIdentity(rawId);
                }
                DataBase<?> data = rawId.orElse(null);
                if (data instanceof DataBase.Constrained<?> constrained && constrained.name().equals(normalized)) {
                    return asDataIdentity(rawId);
                }
            }
        }
        List<String> namespaces = new ArrayList<>();
        if (feature != null) {
            namespaces.add(feature.location().namespace());
        }
        if (!namespaces.contains("minecraft")) {
            namespaces.add("minecraft");
        }
        for (String namespace : namespaces) {
            try {
                Location candidate = Location.of(namespace, normalized);
                Feature.Identity<DataBase<?>> id = resolveFeature(platform, Feature.Type.data(), candidate);
                if (id.isPresent()) {
                    return id;
                }
            } catch (IllegalArgumentException ignored) {
                // Try the next namespace.
            }
        }
        return null;
    }

    private static @Nullable Feature.Identity<DataBase<?>> resolveBlockData(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull BlockUnit block,
            @NotNull String raw
    ) {
        Feature.Identity<DataBase<?>> resolved = resolveNamedData(platform, block.feature(), raw);
        if (resolved != null) {
            return resolved;
        }
        String normalized = raw;
        int bracket = normalized.indexOf('[');
        if (bracket >= 0) {
            normalized = normalized.substring(0, bracket);
        }
        List<DataBase<?>> dataList;
        try {
            dataList = block.data();
        } catch (RuntimeException ignored) {
            dataList = List.of();
        }
        for (DataBase<?> data : dataList) {
            Location location = data.location();
            if (location.toString().equals(raw)
                    || location.path().equals(normalized)
                    || location.path().endsWith("/" + normalized)
                    || (data instanceof DataBase.Constrained<?> constrained && constrained.name().equals(normalized))) {
                return asDataIdentity(data.identity());
            }
        }
        return null;
    }

    private static @Nullable Feature.Identity<DataBase<?>> resolveItemData(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemBase item,
            @NotNull String raw
    ) {
        return resolveNamedData(platform, item, raw);
    }

    private static @NotNull Object mergeDataValues(@NotNull Object existing, @NotNull Object incoming, @NotNull String operation) {
        if ("merge".equals(operation) && existing instanceof Map<?, ?> existingMap && incoming instanceof Map<?, ?> incomingMap) {
            Map<Object, Object> merged = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : existingMap.entrySet()) {
                merged.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry<?, ?> entry : incomingMap.entrySet()) {
                merged.put(entry.getKey(), entry.getValue());
            }
            return merged;
        }
        if (("append".equals(operation) || "merge".equals(operation)) && existing instanceof List<?> existingList && incoming instanceof List<?> incomingList) {
            List<Object> merged = new ArrayList<>(existingList.size() + incomingList.size());
            for (Object element : existingList) {
                merged.add(element);
            }
            for (Object element : incomingList) {
                merged.add(element);
            }
            return merged;
        }
        if (("append".equals(operation) || "merge".equals(operation)) && existing instanceof Set<?> existingSet && incoming instanceof Set<?> incomingSet) {
            Set<Object> merged = new LinkedHashSet<>();
            for (Object element : existingSet) {
                merged.add(element);
            }
            for (Object element : incomingSet) {
                merged.add(element);
            }
            return merged;
        }
        return incoming;
    }

    private static @NotNull ItemUnit applyComponents(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit item,
            @NotNull List<Map.Entry<String, JsonElement>> components,
            @NotNull Resource.Policy policy
    ) {
        ItemUnit current = item;
        for (Map.Entry<String, JsonElement> entry : components) {
            String rawKey = entry.getKey();
            boolean remove = rawKey.startsWith("!");
            String rawId = remove ? rawKey.substring(1) : rawKey;
            Location location;
            try {
                location = parseLocation(rawId);
            } catch (IllegalArgumentException e) {
                if (policy == Resource.Policy.STRICT) {
                    throw e;
                }
                continue;
            }
            Feature.Identity<DataBase<?>> dataId = resolveFeature(platform, Feature.Type.data(), location);
            DataBase<?> data = dataId.orNull();
            if (data == null) {
                continue;
            }
            if (remove || entry.getValue().isJsonNull()) {
                current = setRawDataSafely(current, dataId, null);
                continue;
            }
            try {
                Object value = deserializeRaw(data, entry.getValue());
                current = setRawDataSafely(current, dataId, value);
            } catch (RuntimeException e) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Failed to deserialize component '" + rawId + "'", e);
                }
            }
        }
        return current;
    }

    private static @NotNull ItemUnit applyName(
            @NotNull Nexo nexo,
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> nameId,
            @NotNull JsonElement nameEl
    ) {
        DataBase<?> data = nameId.orNull();
        if (data != null) {
            try {
                Object value = deserializeRaw(data, nameEl);
                return setRawDataSafely(item, nameId, value);
            } catch (RuntimeException ignored) {
                // Try the generic TextData fallback below.
            }
        }
        Feature.Identity<TextData> textId = TextData.get(nexo);
        DataBase<?> textData = textId.orNull();
        if (textData == null) {
            return item;
        }
        try {
            Object value = deserializeRaw(textData, nameEl);
            return setRawDataSafely(item, asDataIdentity(textId), value);
        } catch (RuntimeException ignored) {
            return item;
        }
    }

    private static @NotNull ItemUnit applyLore(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> loreId, @NotNull JsonElement loreEl, boolean append) {
        DataBase<?> data = loreId.orNull();
        if (data == null) {
            return item;
        }
        try {
            if (!append) {
                Object value = deserializeRaw(data, loreEl);
                return setRawDataSafely(item, loreId, value);
            }
            Object existing = getRawDataSafe(item, loreId);
            Object incoming = deserializeRaw(data, loreEl);
            if (existing == null) {
                return setRawDataSafely(item, loreId, incoming);
            }
            JsonElement existingJson = serializeRaw(data, existing);
            if (existingJson.isJsonArray() && loreEl.isJsonArray()) {
                JsonArray merged = new JsonArray();
                for (JsonElement element : existingJson.getAsJsonArray()) {
                    merged.add(element);
                }
                for (JsonElement element : loreEl.getAsJsonArray()) {
                    merged.add(element);
                }
                return setRawDataSafely(item, loreId, deserializeRaw(data, merged));
            }
            if (existing instanceof List<?> existingList && incoming instanceof List<?> incomingList) {
                List<Object> merged = new ArrayList<>(existingList.size() + incomingList.size());
                for (Object element : existingList) {
                    merged.add(element);
                }
                for (Object element : incomingList) {
                    merged.add(element);
                }
                return setRawDataSafely(item, loreId, merged);
            }
            return setRawDataSafely(item, loreId, incoming);
        } catch (RuntimeException ignored) {
            return item;
        }
    }

    private static @NotNull ItemUnit applyDamage(
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> damageId,
            @NotNull Feature.Identity<DataBase<?>> maxDamageId,
            float damageFraction,
            boolean add
    ) {
        Object maxValue = getRawDataSafe(item, maxDamageId);
        if (!(maxValue instanceof Number maxNumber)) {
            return item;
        }
        int maxDamage = maxNumber.intValue();
        if (maxDamage <= 0) {
            return item;
        }
        float base = 0.0F;
        if (add) {
            Object currentValue = getRawDataSafe(item, damageId);
            int currentDamage = currentValue instanceof Number currentNumber ? currentNumber.intValue() : 0;
            base = 1.0F - (float) currentDamage / (float) maxDamage;
        }
        float clamped = Math.max(0.0F, Math.min(1.0F, damageFraction + base));
        int damage = (int) Math.floor((1.0F - clamped) * (float) maxDamage);
        return setRawDataSafely(item, damageId, damage);
    }

    private static int enchantmentLevel(@NotNull MinecraftPlatform.Versioned platform, @NotNull LootUnit loot, @Nullable Location enchantment) {
        return enchantmentLevel(platform, toolOf(loot), enchantment);
    }

    private static int enchantmentLevel(@NotNull MinecraftPlatform.Versioned platform, @Nullable ItemUnit item, @Nullable Location enchantment) {
        if (item == null || enchantment == null) {
            return 0;
        }
        Map<Location, Integer> levels = readEnchantmentLevels(platform, item, ENCHANTMENTS);
        return findEnchantmentLevel(levels, enchantment);
    }

    private static @NotNull Map<@NotNull Location, @NotNull Integer> readEnchantmentLevels(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit item,
            @NotNull Location dataLocation
    ) {
        Feature.Identity<DataBase<?>> dataId = resolveFeature(platform, Feature.Type.data(), dataLocation);
        DataBase<?> data = dataId.orNull();
        if (data == null) {
            return Map.of();
        }
        Object value = getRawDataSafe(item, dataId);
        if (value == null) {
            return Map.of();
        }
        try {
            JsonElement serialized = serializeRaw(data, value);
            Map<Location, Integer> levels = new LinkedHashMap<>();
            collectEnchantmentLevels(serialized, levels);
            return levels.isEmpty() ? Map.of() : Map.copyOf(levels);
        } catch (RuntimeException ignored) {
            return Map.of();
        }
    }

    private static void collectEnchantmentLevels(@NotNull JsonElement element, @NotNull Map<@NotNull Location, @NotNull Integer> out) {
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("levels") && obj.get("levels").isJsonObject()) {
                collectEnchantmentLevelMap(obj.getAsJsonObject("levels"), out);
                return;
            }
            if (obj.has("enchantments") && obj.get("enchantments").isJsonObject()) {
                collectEnchantmentLevelMap(obj.getAsJsonObject("enchantments"), out);
                return;
            }
            collectEnchantmentLevelMap(obj, out);
            return;
        }
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (!entry.isJsonObject()) {
                    continue;
                }
                JsonObject obj = entry.getAsJsonObject();
                String id = getOptionalString(obj, "id");
                if (id == null) {
                    id = getOptionalString(obj, "enchantment");
                }
                JsonElement levelEl = obj.has("level") ? obj.get("level") : obj.get("lvl");
                if (id == null || levelEl == null || !levelEl.isJsonPrimitive() || !levelEl.getAsJsonPrimitive().isNumber()) {
                    continue;
                }
                try {
                    Location location = parseLocation(id);
                    int level = levelEl.getAsInt();
                    out.merge(location, level, Math::max);
                } catch (RuntimeException ignored) {
                    // Ignore malformed enchantment entries.
                }
            }
        }
    }

    private static void collectEnchantmentLevelMap(@NotNull JsonObject levels, @NotNull Map<@NotNull Location, @NotNull Integer> out) {
        for (Map.Entry<String, JsonElement> entry : levels.entrySet()) {
            JsonElement value = entry.getValue();
            if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
                continue;
            }
            try {
                Location location = parseLocation(entry.getKey());
                int level = value.getAsInt();
                out.merge(location, level, Math::max);
            } catch (RuntimeException ignored) {
                // Ignore malformed enchantment keys.
            }
        }
    }

    private static int findEnchantmentLevel(@NotNull Map<@NotNull Location, @NotNull Integer> levels, @NotNull Location enchantment) {
        Integer direct = levels.get(enchantment);
        if (direct != null) {
            return direct;
        }
        int best = 0;
        for (Map.Entry<Location, Integer> entry : levels.entrySet()) {
            Location key = entry.getKey();
            if (key.path().equals(enchantment.path())
                    && (key.namespace().equals(enchantment.namespace())
                    || "minecraft".equals(key.namespace())
                    || "minecraft".equals(enchantment.namespace()))) {
                best = Math.max(best, entry.getValue());
            }
        }
        return best;
    }

    private static boolean matchesEnchantmentRequirement(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit item,
            @NotNull EnchantmentRequirement requirement,
            @NotNull Resource.Policy policy
    ) {
        Map<Location, Integer> levels = readEnchantmentLevels(platform, item, requirement.data());
        if (levels.isEmpty()) {
            return false;
        }
        for (String raw : requirement.enchantments()) {
            if (raw.startsWith("#")) {
                continue;
            }
            Location enchantment;
            try {
                enchantment = parseLocation(raw);
            } catch (IllegalArgumentException exception) {
                if (policy == Resource.Policy.STRICT) {
                    throw exception;
                }
                continue;
            }
            int level = findEnchantmentLevel(levels, enchantment);
            if (requirement.levels() == null) {
                if (level > 0) {
                    return true;
                }
            } else if (requirement.levels().contains(level)) {
                return true;
            }
        }
        return false;
    }

    private static void parseLegacyEnchantmentPredicates(
            @Nullable JsonElement element,
            @NotNull Location data,
            @NotNull List<@NotNull EnchantmentRequirement> out,
            @NotNull Location path
    ) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (entry.isJsonObject()) {
                    parseModernEnchantmentPredicate(entry.getAsJsonObject(), data, out, path);
                } else if (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString()) {
                    out.add(new EnchantmentRequirement(data, List.of(entry.getAsString()), null));
                }
            }
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("enchantment") || obj.has("enchantments") || obj.has("id")) {
                parseModernEnchantmentPredicate(obj, data, out, path);
                return;
            }
            for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                Bounds bounds = entry.getValue().isJsonNull() ? null : parseBounds(entry.getValue(), path);
                out.add(new EnchantmentRequirement(data, List.of(entry.getKey()), bounds));
            }
        }
    }

    private static void parseModernEnchantmentPredicates(
            @Nullable JsonElement element,
            @NotNull Location data,
            @NotNull List<@NotNull EnchantmentRequirement> out,
            @NotNull Location path
    ) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (entry.isJsonObject()) {
                    parseModernEnchantmentPredicate(entry.getAsJsonObject(), data, out, path);
                }
            }
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("enchantments") || obj.has("enchantment")) {
                parseModernEnchantmentPredicate(obj, data, out, path);
                return;
            }
            for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                if ("levels".equals(entry.getKey()) || "show_in_tooltip".equals(entry.getKey())) {
                    continue;
                }
                Bounds bounds = entry.getValue().isJsonNull() ? null : parseBounds(entry.getValue(), path);
                out.add(new EnchantmentRequirement(data, List.of(entry.getKey()), bounds));
            }
        }
    }

    private static void parseModernEnchantmentPredicate(
            @NotNull JsonObject obj,
            @NotNull Location data,
            @NotNull List<@NotNull EnchantmentRequirement> out,
            @NotNull Location path
    ) {
        JsonElement namesEl = obj.has("enchantments") ? obj.get("enchantments") : obj.get("enchantment");
        if (namesEl == null) {
            namesEl = obj.get("id");
        }
        List<String> names = new ArrayList<>();
        parseStringList(namesEl, names);
        if (names.isEmpty()) {
            return;
        }
        Bounds levels = obj.has("levels") && !obj.get("levels").isJsonNull() ? parseBounds(obj.get("levels"), path) : null;
        out.add(new EnchantmentRequirement(data, List.copyOf(names), levels));
    }

    private static @Nullable ItemUnit materializeStack(@NotNull Nexo nexo, @NotNull MutableStack stack) {
        ItemUnit unit = nexo.units().create(stack.item(), Math.max(1, stack.count()));
        if (unit == null) {
            return null;
        }
        for (UnaryOperator<ItemUnit> transform : stack.transforms()) {
            unit = transform.apply(unit);
        }
        return unit;
    }

    private static @NotNull ItemMatcher parseItemMatcher(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable JsonObject predicate,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (predicate == null) {
            return (item, count) -> true;
        }
        List<Feature.Identity<ItemBase>> allowedItems = new ArrayList<>();
        List<Feature.Tag> allowedTags = new ArrayList<>();
        boolean hasItems = predicate.has("items") || predicate.has("item") || predicate.has("tag");
        if (predicate.has("items")) {
            parseItemPredicate(nexo, platform, predicate.get("items"), allowedItems, allowedTags);
        }
        if (predicate.has("item")) {
            parseItemPredicate(nexo, platform, predicate.get("item"), allowedItems, allowedTags);
        }
        if (predicate.has("tag")) {
            parseTagPredicate(nexo, platform, predicate.get("tag"), allowedTags);
        }
        Bounds countBounds = predicate.has("count") ? parseBounds(predicate.get("count"), path) : null;
        List<ComponentCheck> componentChecks = new ArrayList<>();
        if (predicate.has("components") && predicate.get("components").isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : predicate.getAsJsonObject("components").entrySet()) {
                componentChecks.add(new ComponentCheck(entry.getKey(), entry.getValue(), false));
            }
        }
        List<EnchantmentRequirement> enchantmentRequirements = new ArrayList<>();
        parseLegacyEnchantmentPredicates(predicate.get("enchantments"), ENCHANTMENTS, enchantmentRequirements, path);
        parseLegacyEnchantmentPredicates(predicate.get("stored_enchantments"), STORED_ENCHANTMENTS, enchantmentRequirements, path);
        if (predicate.has("predicates") && predicate.get("predicates").isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : predicate.getAsJsonObject("predicates").entrySet()) {
                String rawKey = entry.getKey();
                boolean negated = rawKey.startsWith("!");
                String rawId = negated ? rawKey.substring(1) : rawKey;
                Location location;
                try {
                    location = parseLocation(rawId);
                } catch (IllegalArgumentException e) {
                    if (policy == Resource.Policy.STRICT) {
                        throw e;
                    }
                    continue;
                }
                boolean enchantmentPredicate = location.equals(ENCHANTMENTS)
                        || location.equals(STORED_ENCHANTMENTS)
                        || location.path().equals("enchantments")
                        || location.path().equals("stored_enchantments");
                if (!negated && enchantmentPredicate) {
                    Location dataLocation = location.path().equals("stored_enchantments") ? STORED_ENCHANTMENTS : ENCHANTMENTS;
                    parseModernEnchantmentPredicates(entry.getValue(), dataLocation, enchantmentRequirements, path);
                } else {
                    boolean presenceOnly = entry.getValue().isJsonObject() && entry.getValue().getAsJsonObject().isEmpty();
                    componentChecks.add(new ComponentCheck(rawKey, entry.getValue(), presenceOnly));
                }
            }
        }
        List<Feature.Identity<ItemBase>> frozenItems = List.copyOf(allowedItems);
        List<Feature.Tag> frozenTags = List.copyOf(allowedTags);
        List<ComponentCheck> frozenComponents = List.copyOf(componentChecks);
        List<EnchantmentRequirement> frozenEnchantments = List.copyOf(enchantmentRequirements);
        return (item, count) -> {
            if (hasItems) {
                boolean matched = false;
                for (Feature.Identity<ItemBase> allowed : frozenItems) {
                    if (allowed.orNull() == item.feature() || allowed.equals(item.feature().identity())) {
                        matched = true;
                        break;
                    }
                }
                if (!matched) {
                    for (Feature.Tag tag : frozenTags) {
                        if (item.feature().is(tag)) {
                            matched = true;
                            break;
                        }
                    }
                }
                if (!matched) {
                    return false;
                }
            }
            if (countBounds != null && !countBounds.contains(count)) {
                return false;
            }
            for (ComponentCheck check : frozenComponents) {
                String rawKey = check.key();
                boolean negated = rawKey.startsWith("!");
                String rawId = negated ? rawKey.substring(1) : rawKey;
                Location location;
                try {
                    location = parseLocation(rawId);
                } catch (IllegalArgumentException e) {
                    if (policy == Resource.Policy.STRICT) {
                        throw e;
                    }
                    return false;
                }
                Feature.Identity<DataBase<?>> dataId = resolveFeature(platform, Feature.Type.data(), location);
                Object actual = getRawDataSafe(item, dataId);
                if (negated || check.value().isJsonNull()) {
                    if (actual != null) {
                        return false;
                    }
                    continue;
                }
                if (check.presenceOnly()) {
                    if (actual == null) {
                        return false;
                    }
                    continue;
                }
                DataBase<?> data = dataId.orNull();
                if (data == null) {
                    return false;
                }
                try {
                    Object expected = deserializeRaw(data, check.value());
                    if (!Objects.equals(actual, expected)) {
                        return false;
                    }
                } catch (RuntimeException e) {
                    if (policy == Resource.Policy.STRICT) {
                        throw new IllegalArgumentException("Failed to deserialize item predicate component '" + rawId + "'", e);
                    }
                    return false;
                }
            }
            for (EnchantmentRequirement requirement : frozenEnchantments) {
                if (!matchesEnchantmentRequirement(platform, item, requirement, policy)) {
                    return false;
                }
            }
            return true;
        };
    }

    private static @Nullable LevelChance parseLevelChance(@NotNull JsonElement element, @NotNull Location path, @NotNull Resource.Policy policy) {
        if (element.isJsonPrimitive()) {
            float fixed = parseFloatValue(element, 1.0F);
            return (level, random) -> fixed;
        }
        if (!element.isJsonObject()) {
            return null;
        }
        JsonObject obj = element.getAsJsonObject();
        Location type = getOptionalLocation(obj, "type");
        boolean levelBasedFields = obj.has("base")
                || obj.has("per_level_above_first")
                || obj.has("values")
                || obj.has("added")
                || obj.has("min")
                || obj.has("max");
        if (isLevelBasedType(type) || (type == null && levelBasedFields)) {
            LevelValue value = parseLevelBasedValue(obj, path, policy);
            return (level, random) -> value.calculate(level);
        }
        if (type == null && obj.has("value") && obj.size() == 1) {
            LevelValue value = parseLevelField(obj.get("value"), path, policy);
            return (level, random) -> value.calculate(level);
        }
        FloatProvider provider = parseFloatProvider(element, path, policy);
        return (level, random) -> provider.sample(random);
    }

    private static boolean isLevelBasedType(@Nullable Location type) {
        if (type == null || !"minecraft".equals(type.namespace())) {
            return false;
        }
        return type.equals(PROVIDER_CONSTANT)
                || type.equals(PROVIDER_LINEAR)
                || type.equals(PROVIDER_CLAMPED)
                || type.equals(PROVIDER_LOOKUP)
                || type.equals(PROVIDER_LEVELS_SQUARED);
    }

    private static @NotNull LevelValue parseLevelBasedValue(@NotNull JsonObject obj, @NotNull Location path, @NotNull Resource.Policy policy) {
        Location type = getOptionalLocation(obj, "type");
        if (type == null) {
            if (obj.has("per_level_above_first") || obj.has("base")) {
                type = PROVIDER_LINEAR;
            } else if (obj.has("values")) {
                type = PROVIDER_LOOKUP;
            } else if (obj.has("added")) {
                type = PROVIDER_LEVELS_SQUARED;
            } else {
                type = PROVIDER_CONSTANT;
            }
        }
        if (type.equals(PROVIDER_LINEAR)) {
            LevelValue base = parseLevelField(obj.get("base"), path, policy);
            LevelValue perLevel = parseLevelField(obj.get("per_level_above_first"), path, policy);
            return level -> base.calculate(level) + perLevel.calculate(level) * Math.max(0, level - 1);
        }
        if (type.equals(PROVIDER_CLAMPED)) {
            LevelValue value = parseLevelField(obj.get("value"), path, policy);
            LevelValue min = parseLevelField(obj.get("min"), path, policy);
            LevelValue max = parseLevelField(obj.get("max"), path, policy);
            return level -> Math.max(min.calculate(level), Math.min(max.calculate(level), value.calculate(level)));
        }
        if (type.equals(PROVIDER_LOOKUP)) {
            List<LevelValue> values = new ArrayList<>();
            JsonElement valuesEl = obj.get("values");
            if (valuesEl != null && valuesEl.isJsonArray()) {
                for (JsonElement valueEl : valuesEl.getAsJsonArray()) {
                    values.add(parseLevelField(valueEl, path, policy));
                }
            }
            LevelValue fallback = parseLevelField(obj.get("fallback"), path, policy);
            List<LevelValue> frozenValues = List.copyOf(values);
            return level -> {
                if (level >= 1 && level <= frozenValues.size()) {
                    return frozenValues.get(level - 1).calculate(level);
                }
                return fallback.calculate(level);
            };
        }
        if (type.equals(PROVIDER_LEVELS_SQUARED)) {
            LevelValue added = parseLevelField(obj.get("added"), path, policy);
            return level -> (float) (level * level) + added.calculate(level);
        }
        if (type.equals(PROVIDER_CONSTANT)) {
            return parseLevelField(obj.get("value"), path, policy);
        }
        if (policy == Resource.Policy.STRICT) {
            throw new IllegalArgumentException("Unsupported level-based value '" + type + "' in " + path);
        }
        return parseLevelField(obj.get("value"), path, policy);
    }

    private static @NotNull LevelValue parseLevelField(@Nullable JsonElement element, @NotNull Location path, @NotNull Resource.Policy policy) {
        if (element == null || element.isJsonNull()) {
            return level -> 0.0F;
        }
        if (element.isJsonPrimitive()) {
            float fixed = parseFloatValue(element, 0.0F);
            return level -> fixed;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("type") || obj.has("per_level_above_first") || obj.has("values") || obj.has("added") || obj.has("min") || obj.has("max")) {
                return parseLevelBasedValue(obj, path, policy);
            }
            if (obj.has("value")) {
                return parseLevelField(obj.get("value"), path, policy);
            }
        }
        return level -> 0.0F;
    }

    private static @NotNull Feature.Identity<DataBase<?>> resolveData(@NotNull MinecraftPlatform.Versioned platform, @NotNull String path) {
        return resolveFeature(platform, Feature.Type.data(), Location.of("minecraft", path));
    }

    private static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> resolveFeature(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Type<T, U> type,
            @NotNull Location location
    ) {
        Feature.Identity<T> resolved = platform.feature(type, location);
        if (resolved.isPresent() || !"minecraft".equals(location.namespace())) {
            return resolved;
        }
        return platform.nexo().features().get(type, location);
    }

    private static @NotNull String normalizeId(@NotNull String raw) {
        if (raw.startsWith("#")) {
            return raw;
        }
        try {
            return parseLocation(raw).toString();
        } catch (IllegalArgumentException ignored) {
            return raw;
        }
    }

    private static @NotNull List<@NotNull JsonElement> buildPotionCandidates(@NotNull JsonObject funcObj, @NotNull String potionId) {
        JsonObject candidate = new JsonObject();
        candidate.addProperty("potion", potionId);
        for (String field : List.of("custom_color", "custom_effects", "custom_name")) {
            if (funcObj.has(field) && !funcObj.get(field).isJsonNull()) {
                candidate.add(field, funcObj.get(field));
            }
        }
        return List.of(candidate, new JsonPrimitive(potionId));
    }

    private static @NotNull List<@NotNull StewEffectEntry> parseStewEffects(@NotNull JsonObject funcObj, @NotNull Location path, @NotNull Resource.Policy policy) {
        JsonElement effectsEl = funcObj.get("effects");
        if (effectsEl == null) {
            effectsEl = funcObj.get("effect");
        }
        if (effectsEl == null) {
            throw new IllegalArgumentException("set_stew_effect function is missing 'effects': " + path);
        }
        List<StewEffectEntry> entries = new ArrayList<>();
        collectStewEffects(effectsEl, entries, path, policy);
        if (entries.isEmpty()) {
            throw new IllegalArgumentException("set_stew_effect function has no effects: " + path);
        }
        return List.copyOf(entries);
    }

    private static @NotNull List<@NotNull JsonElement> buildStewEffectCandidates(@NotNull List<@NotNull StewEffectEntry> entries, @NotNull RandomGenerator random) {
        JsonArray typedEffects = new JsonArray();
        JsonArray idEffects = new JsonArray();
        for (StewEffectEntry entry : entries) {
            int duration = Math.max(0, entry.duration().sample(random));
            JsonObject typed = new JsonObject();
            typed.addProperty("effect", entry.effect());
            typed.addProperty("duration", duration);
            typedEffects.add(typed);
            JsonObject byId = new JsonObject();
            byId.addProperty("id", entry.effect());
            byId.addProperty("duration", duration);
            idEffects.add(byId);
        }
        return List.of(typedEffects, idEffects);
    }

    private static void collectStewEffects(
            @Nullable JsonElement element,
            @NotNull List<@NotNull StewEffectEntry> out,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                collectStewEffects(entry, out, path, policy);
            }
            return;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            out.add(new StewEffectEntry(normalizeId(element.getAsString()), random -> 160));
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            String rawId = getOptionalString(obj, "type");
            if (rawId == null) {
                rawId = getOptionalString(obj, "effect");
            }
            if (rawId == null) {
                rawId = getOptionalString(obj, "id");
            }
            if (rawId == null) {
                return;
            }
            JsonElement durationEl = obj.get("duration");
            NumberProvider duration;
            if (durationEl != null && !durationEl.isJsonNull()) {
                duration = parseNumberProvider(durationEl, path, policy);
            } else {
                duration = random -> 160;
            }
            out.add(new StewEffectEntry(normalizeId(rawId), duration));
        }
    }

    private static @Nullable String parseInstrumentOption(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            return element.getAsString();
        }
        if (element.isJsonArray() && !element.getAsJsonArray().isEmpty()) {
            JsonElement first = element.getAsJsonArray().get(0);
            if (first.isJsonPrimitive() && first.getAsJsonPrimitive().isString()) {
                return first.getAsString();
            }
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            String id = getOptionalString(obj, "instrument");
            if (id == null) {
                id = getOptionalString(obj, "id");
            }
            return id;
        }
        return null;
    }

    private static @NotNull String resolveInstrumentId(@NotNull String raw) {
        if (raw.startsWith("#")) {
            try {
                Location tag = parseLocation(raw.substring(1));
                if (tag.path().endsWith("goat_horns") || tag.path().endsWith("goat_horn")) {
                    return "minecraft:ponder_goat_horn";
                }
            } catch (IllegalArgumentException ignored) {
                // Fall back to the default goat horn instrument.
            }
            return "minecraft:ponder_goat_horn";
        }
        Location location = parseLocation(raw);
        if ("minecraft".equals(location.namespace()) && location.path().equals("goat_horn")) {
            return "minecraft:ponder_goat_horn";
        }
        return location.toString();
    }

    private static @NotNull ItemUnit applyDataJsonCandidates(
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> dataId,
            @NotNull List<@NotNull JsonElement> candidates,
            @NotNull Resource.Policy policy,
            @NotNull Location path,
            @NotNull String functionName
    ) {
        DataBase<?> data = dataId.orNull();
        if (data == null) {
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unknown data component for '" + functionName + "' in " + path);
            }
            return item;
        }
        RuntimeException last = null;
        for (JsonElement candidate : candidates) {
            try {
                Object value = deserializeRaw(data, candidate);
                return setRawDataSafely(item, dataId, value);
            } catch (RuntimeException exception) {
                last = exception;
            }
        }
        if (policy == Resource.Policy.STRICT && last != null) {
            throw new IllegalArgumentException("Failed to deserialize component for '" + functionName + "' in " + path, last);
        }
        return item;
    }

    private static @NotNull ItemUnit applyEnchantments(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit item,
            @NotNull Feature.Identity<DataBase<?>> enchantmentsData,
            @NotNull Map<@NotNull Location, @NotNull Integer> sampled,
            boolean add,
            @NotNull Resource.Policy policy,
            @NotNull Location path
    ) {
        Map<Location, Integer> merged = new LinkedHashMap<>();
        if (add) {
            merged.putAll(readEnchantmentLevels(platform, item, ENCHANTMENTS));
        }
        for (Map.Entry<Location, Integer> entry : sampled.entrySet()) {
            Location key = entry.getKey();
            int value = entry.getValue();
            if (value <= 0 && !add) {
                continue;
            }
            Location existingKey = matchingEnchantmentKey(merged, key);
            int base = existingKey != null ? merged.get(existingKey) : 0;
            int next = add ? base + value : value;
            if (existingKey != null) {
                merged.remove(existingKey);
            }
            if (next > 0) {
                merged.put(key, next);
            }
        }
        JsonObject levels = new JsonObject();
        JsonObject flat = new JsonObject();
        for (Map.Entry<Location, Integer> entry : merged.entrySet()) {
            String id = entry.getKey().toString();
            levels.addProperty(id, entry.getValue());
            flat.addProperty(id, entry.getValue());
        }
        JsonObject withLevels = new JsonObject();
        withLevels.add("levels", levels);
        JsonObject withTooltip = new JsonObject();
        withTooltip.add("levels", levels.deepCopy());
        withTooltip.addProperty("show_in_tooltip", true);
        return applyDataJsonCandidates(item, enchantmentsData, List.of(withLevels, withTooltip, flat), policy, path, "set_enchantments");
    }

    private static @Nullable Location matchingEnchantmentKey(@NotNull Map<@NotNull Location, @NotNull Integer> map, @NotNull Location enchantment) {
        if (map.containsKey(enchantment)) {
            return enchantment;
        }
        for (Location key : map.keySet()) {
            if (key.path().equals(enchantment.path())
                    && (key.namespace().equals(enchantment.namespace())
                    || "minecraft".equals(key.namespace())
                    || "minecraft".equals(enchantment.namespace()))) {
                return key;
            }
        }
        return null;
    }

    private static @NotNull Map<@NotNull String, @NotNull JsonElement> parsePropertyMap(@Nullable JsonElement element) {
        if (element == null || !element.isJsonObject()) {
            return Map.of();
        }
        Map<String, JsonElement> properties = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            properties.put(entry.getKey(), entry.getValue());
        }
        return Map.copyOf(properties);
    }

    private static boolean matchesBlockSpecs(@NotNull MinecraftPlatform.Versioned platform, @NotNull BlockUnit block, @NotNull List<@NotNull String> specs) {
        BlockBase feature = block.feature();
        for (String raw : specs) {
            try {
                if (raw.startsWith("#")) {
                    Feature.Tag tag = platform.tag(Feature.Type.BLOCK, parseLocation(raw.substring(1)));
                    if (feature.is(tag)) {
                        return true;
                    }
                    continue;
                }
                Location location = parseLocation(raw);
                Feature.Identity<BlockBase> expected = platform.feature(Feature.Type.BLOCK, location);
                if (expected.orNull() == feature || (expected.isEmpty() && feature.location().equals(location))) {
                    return true;
                }
            } catch (IllegalArgumentException ignored) {
                // Ignore malformed block predicates.
            }
        }
        return false;
    }

    private static boolean matchesBlockProperties(
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull BlockUnit block,
            @NotNull Map<@NotNull String, @NotNull JsonElement> properties
    ) {
        BlockBase actualBlock = block.feature();
        for (Map.Entry<String, JsonElement> entry : properties.entrySet()) {
            Feature.Identity<DataBase<?>> dataId = resolvePropertyData(platform, actualBlock, actualBlock.location(), entry.getKey());
            if (dataId == null) {
                return false;
            }
            Object value = getRawDataSafe(block, dataId);
            if (value == null) {
                return false;
            }
            DataBase<?> data = dataId.orNull();
            String actualValue = data != null ? stringifyDataValue(data, value) : String.valueOf(value);
            if (!matchesPropertyValue(actualValue, entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    private static @Nullable DataProvider<?> resolveNameSource(@NotNull LootUnit loot, @NotNull String source) {
        if ("this".equals(source)) {
            if (loot.role() instanceof EntityLootRole entity && entity.target() != null) {
                return entity.target();
            }
            if (loot.role() instanceof BlockLootRole block) {
                if (block.block() != null) {
                    return block.block();
                }
                if (block.entity() != null) {
                    return block.entity();
                }
            }
            return entityOf(loot);
        }
        if (loot.role() instanceof BlockLootRole block) {
            if (block.block() != null) {
                return block.block();
            }
            if (block.entity() != null) {
                return block.entity();
            }
        }
        if (loot.role() instanceof EntityLootRole entity && entity.target() != null) {
            return entity.target();
        }
        if (loot.role() instanceof ContainerLootRole container && container.opener() != null) {
            return container.opener();
        }
        return null;
    }

    private static boolean emitDynamicSherds(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull LootUnit loot,
            @Nullable WorldUnit world,
            @NotNull RandomGenerator random,
            @NotNull List<@NotNull StackModifier> modifiers,
            boolean simulate
    ) {
        if (!(loot.role() instanceof BlockLootRole role) || role.block() == null) {
            return false;
        }
        BlockUnit block = role.block();
        Feature.Identity<DataBase<?>> potDataId = resolveData(platform, "pot_decorations");
        DataBase<?> potData = potDataId.orNull();
        if (potData == null) {
            return false;
        }
        Object raw = getRawDataSafe(block, potDataId);
        if (raw == null) {
            return false;
        }
        JsonElement serialized;
        try {
            serialized = serializeRaw(potData, raw);
        } catch (RuntimeException ignored) {
            return false;
        }
        List<String> items = new ArrayList<>();
        collectDecorativeItems(serialized, items);
        boolean generated = false;
        for (String rawItem : items) {
            Location location;
            try {
                location = parseLocation(rawItem);
            } catch (IllegalArgumentException ignored) {
                continue;
            }
            if ("minecraft".equals(location.namespace()) && (location.path().equals("brick") || location.path().equals("air"))) {
                continue;
            }
            Feature.Identity<ItemBase> item = resolveFeature(platform, Feature.Type.ITEM, location);
            if (!item.isPresent()) {
                continue;
            }
            if (emitItem(nexo, loot, world, random, item, modifiers, simulate)) {
                generated = true;
            }
        }
        return generated;
    }

    private static void collectDecorativeItems(@Nullable JsonElement element, @NotNull List<@NotNull String> out) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            out.add(element.getAsString());
            return;
        }
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                collectDecorativeItems(child, out);
            }
            return;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("items")) {
                collectDecorativeItems(obj.get("items"), out);
                return;
            }
            String item = getOptionalString(obj, "item");
            if (item == null) {
                item = getOptionalString(obj, "id");
            }
            if (item != null) {
                out.add(item);
                return;
            }
            for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
                collectDecorativeItems(entry.getValue(), out);
            }
        }
    }

    private static @Nullable Feature.Identity<ItemBase> findSmeltingResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Identity<ItemBase> source
    ) {
        ItemBase sourceFeature = source.orNull();
        if (sourceFeature == null) {
            return null;
        }
        ItemUnit empty = nexo.units().create(platform.feature(Feature.Type.ITEM, Location.of("minecraft", "air")), 0);
        if (empty != null) {
            ItemUnit input = nexo.units().create(sourceFeature.identity(), 1);
            if (input != null) {
                for (RecipeBase recipe : nexo.features().all(Feature.Type.RECIPE)) {
                    if (!recipe.has(SmeltingRole.class) && !recipe.is(SMELTING_RECIPE_TAG)) {
                        continue;
                    }
                    SmeltVaults vaults = new SmeltVaults(empty, input);
                    RecipeUnit unit = nexo.units().create(recipe.identity(), vaults);
                    if (unit == null) {
                        continue;
                    }
                    try {
                        if (unit.matches() && unit.craft(false)) {
                            ItemUnit result = vaults.output();
                            if (result != null) {
                                return result.feature().identity();
                            }
                        }
                    } catch (RuntimeException ignored) {
                        // Try the next registered smelting recipe.
                    }
                }
            }
        }
        return smeltFallback(platform, sourceFeature.location());
    }

    private static @Nullable Feature.Identity<ItemBase> smeltFallback(@NotNull MinecraftPlatform.Versioned platform, @NotNull Location source) {
        if (!"minecraft".equals(source.namespace())) {
            return null;
        }
        String result = SMELTING_FALLBACKS.get(source.path());
        if (result == null) {
            return null;
        }
        Feature.Identity<ItemBase> identity = platform.feature(Feature.Type.ITEM, Location.of("minecraft", result));
        return identity.isPresent() ? identity : null;
    }

    private static void parseStringList(@Nullable JsonElement element, @NotNull List<String> out) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            out.add(element.getAsString());
        } else if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) {
                if (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString()) {
                    out.add(entry.getAsString());
                }
            }
        }
    }

    private static long resolveWorldTime(@Nullable WorldUnit world) {
        if (world != null) {
            Long fixedTime = world.feature().fixedTime();
            if (fixedTime != null) {
                return fixedTime;
            }
        }
        return 0L;
    }

    private static @Nullable Vector3d lootPosition(@NotNull LootUnit loot) {
        if (loot.role() instanceof BlockLootRole block) {
            Vector3i position = block.position();
            if (position == null) {
                BlockUnit blockUnit = block.block();
                if (blockUnit != null) {
                    position = blockUnit.position();
                }
            }
            return position != null ? new Vector3d(position.x, position.y, position.z) : null;
        }
        if (loot.role() instanceof ContainerLootRole container) {
            Vector3i position = container.position();
            return position != null ? new Vector3d(position.x, position.y, position.z) : null;
        }
        if (loot.role() instanceof EntityLootRole entity) {
            EntityUnit target = entity.target();
            if (target != null) {
                return new Vector3d(target.position());
            }
        }
        return null;
    }

    private static boolean matchesBiome(@NotNull MinecraftPlatform.Versioned platform, @NotNull BiomeBase biome, @NotNull String raw) {
        try {
            if (raw.startsWith("#")) {
                Feature.Tag tag = platform.tag(Feature.Type.BIOME, parseLocation(raw.substring(1)));
                return biome.is(tag);
            }
            Location location = parseLocation(raw);
            Feature.Identity<BiomeBase> expected = platform.feature(Feature.Type.BIOME, location);
            return expected.orNull() == biome || (expected.isEmpty() && biome.location().equals(location));
        } catch (IllegalArgumentException ignored) {
            return false;
        }
    }

    @FunctionalInterface
    private interface NumberProvider {

        int sample(@NotNull RandomGenerator random);

    }

    @FunctionalInterface
    private interface FloatProvider {

        float sample(@NotNull RandomGenerator random);

    }

    @FunctionalInterface
    private interface LootCondition {

        boolean test(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random);

    }

    @FunctionalInterface
    private interface StackModifier {

        @NotNull MutableStack apply(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, @NotNull MutableStack stack);

    }

    @FunctionalInterface
    private interface ItemMatcher {

        boolean test(@NotNull ItemUnit item, int count);

    }

    @FunctionalInterface
    private interface LevelValue {

        float calculate(int level);

    }

    @FunctionalInterface
    private interface LevelChance {

        float sample(int level, @NotNull RandomGenerator random);

    }

    @FunctionalInterface
    private interface ProviderParser<P> {

        @NotNull P parse(@NotNull JsonElement element, @NotNull Location path, @NotNull Resource.Policy policy);

    }

    private record EnchantmentRequirement(@NotNull Location data, @NotNull List<@NotNull String> enchantments, @Nullable Bounds levels) {}

    private record StewEffectEntry(@NotNull String effect, @NotNull NumberProvider duration) {}

    private record Bounds(double min, double max) {

        boolean contains(double value) {
            return value >= this.min && value <= this.max;
        }

    }

    private record CopyOperation(@NotNull String source, @NotNull String target, @NotNull String op) {}

    private record ComponentCheck(@NotNull String key, @NotNull JsonElement value, boolean presenceOnly) {}

    private record WeightedProvider<P>(int weight, @NotNull P provider) {}

    private record TagExpansion(@NotNull Nexo nexo, @NotNull Feature.Tag tag, @NotNull List<@NotNull StackModifier> modifiers) {

        private @NotNull List<@NotNull EntrySpec> expand(int weight, @NotNull LootCondition condition) {
            Nexo resolvedNexo = this.nexo;
            List<StackModifier> resolvedModifiers = this.modifiers;
            Collection<ItemBase> items = resolvedNexo.features().all(Feature.Type.ITEM, this.tag);
            if (items.isEmpty()) {
                return List.of();
            }
            List<EntrySpec> expanded = new ArrayList<>(items.size());
            for (ItemBase item : items) {
                Feature.Identity<ItemBase> identity = item.identity();
                expanded.add(new EntrySpec(weight, condition, (loot, world, random, simulate) ->
                        emitItem(resolvedNexo, loot, world, random, identity, resolvedModifiers, simulate)));
            }
            return List.copyOf(expanded);
        }

    }

    private record MutableStack(@NotNull Feature.Identity<ItemBase> item, int count, @NotNull List<@NotNull UnaryOperator<ItemUnit>> transforms) {

        @NotNull MutableStack withItem(@NotNull Feature.Identity<ItemBase> nextItem) {
            return new MutableStack(nextItem, this.count, this.transforms);
        }

        @NotNull MutableStack withCount(int nextCount) {
            return new MutableStack(this.item, nextCount, this.transforms);
        }

        @NotNull MutableStack withTransform(@NotNull UnaryOperator<ItemUnit> transform) {
            List<UnaryOperator<ItemUnit>> next = new ArrayList<>(this.transforms.size() + 1);
            next.addAll(this.transforms);
            next.add(transform);
            return new MutableStack(this.item, this.count, List.copyOf(next));
        }

    }

    private record EntrySpec(int weight, @NotNull LootCondition condition, @NotNull SimpleLoot.GenerateAction action, @Nullable TagExpansion expansion) {

        private EntrySpec(int weight, @NotNull LootCondition condition, @NotNull SimpleLoot.GenerateAction action) {
            this(weight, condition, action, null);
        }

        private @NotNull List<@NotNull EntrySpec> resolve() {
            if (this.expansion == null) {
                return List.of(this);
            }
            return this.expansion.expand(this.weight, this.condition);
        }

    }

    private record PoolSpec(
            @NotNull NumberProvider rolls,
            @NotNull NumberProvider bonusRolls,
            @NotNull LootCondition condition,
            @NotNull List<@NotNull EntrySpec> entries
    ) {

        boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
            if (!this.condition.test(loot, world, random) || this.entries.isEmpty()) {
                return false;
            }
            List<EntrySpec> eligible = new ArrayList<>();
            int totalWeight = 0;
            for (EntrySpec entry : this.entries) {
                for (EntrySpec resolved : entry.resolve()) {
                    if (resolved.condition().test(loot, world, random)) {
                        eligible.add(resolved);
                        totalWeight += resolved.weight();
                    }
                }
            }
            if (eligible.isEmpty() || totalWeight <= 0) {
                return false;
            }
            int rollCount = Math.max(0, this.rolls.sample(random) + this.bonusRolls.sample(random));
            boolean generated = false;
            for (int i = 0; i < rollCount; i++) {
                int pick = random.nextInt(totalWeight);
                int cumulative = 0;
                for (EntrySpec entry : eligible) {
                    cumulative += entry.weight();
                    if (pick < cumulative) {
                        if (entry.action().generate(loot, world, random, simulate)) {
                            generated = true;
                        }
                        break;
                    }
                }
            }
            return generated;
        }

    }

    private static final class SmeltVaults implements VaultProvider {

        private final @NotNull Vault.Slotted<ItemUnit> input;
        private final @NotNull Vault.Slotted<ItemUnit> output;
        private final @NotNull ItemUnit empty;

        private SmeltVaults(@NotNull ItemUnit empty, @NotNull ItemUnit input) {
            this.empty = empty;
            this.input = new SingleSlotVault(empty, input);
            this.output = new SingleSlotVault(empty, empty);
        }

        private @Nullable ItemUnit output() {
            ItemUnit value = this.output.get(0);
            return Objects.equals(value, this.empty) ? null : value;
        }

        @Override
        public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
            return type == ItemUnit.class ? Set.of("input", "output") : Set.of();
        }

        @Override
        public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
            if (type != ItemUnit.class) {
                return null;
            }
            if ("input".equals(key)) {
                return Nexo.<Vault<U>>type(Vault.class).cast(this.input);
            }
            if ("output".equals(key)) {
                return Nexo.<Vault<U>>type(Vault.class).cast(this.output);
            }
            return null;
        }

    }

    private static final class SingleSlotVault implements Vault.Slotted<ItemUnit> {

        private final @NotNull ItemUnit empty;
        private @NotNull ItemUnit value;

        private SingleSlotVault(@NotNull ItemUnit empty, @NotNull ItemUnit value) {
            this.empty = empty;
            this.value = value;
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty;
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
            return this.value;
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, 1);
            ItemUnit previous = this.value;
            this.value = value;
            return previous;
        }

    }

}
