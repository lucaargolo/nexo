package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.SimpleRecipe;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.recipe.CuttingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmithingRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

public abstract class MinecraftRecipeLoader
        implements ResourceLoader.Platform<Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase>, MinecraftPlatform.Versioned> {

    private static final @NotNull Location DYED_COLOR = Location.of("minecraft", "dyed_color");
    private static final @NotNull Location DYE = Location.of("minecraft", "dye");
    private static final @NotNull Location POTION_CONTENTS = Location.of("minecraft", "potion_contents");
    private static final @NotNull Location TRIM = Location.of("minecraft", "trim");
    private static final @NotNull Location PROVIDES_TRIM_MATERIAL = Location.of("minecraft", "provides_trim_material");
    private static final @NotNull List<@NotNull String> DYE_NAMES = List.of(
            "white", "orange", "magenta", "light_blue",
            "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue",
            "brown", "green", "red", "black"
    );
    private static final int @NotNull [] DYE_RGB = {
        0xF9FFFE, 0xF9801D, 0xC74EBD, 0x3AB3DA,
        0xFED83D, 0x80C71F, 0xF38BAA, 0x474F52,
        0x9D9D97, 0x169C9C, 0x8932B8, 0x3C44AA,
        0x835432, 0x5E7C16, 0xB02E26, 0x1D1D21
    };

    protected static final @NotNull Location CRAFTING_SHAPED = Location.of("minecraft", "crafting_shaped");
    protected static final @NotNull Location CRAFTING_SHAPELESS = Location.of("minecraft", "crafting_shapeless");
    protected static final @NotNull Location CRAFTING_TRANSMUTE = Location.of("minecraft", "crafting_transmute");
    protected static final @NotNull Location CRAFTING_DYE = Location.of("minecraft", "crafting_dye");
    protected static final @NotNull Location CRAFTING_IMBUE = Location.of("minecraft", "crafting_imbue");
    protected static final @NotNull Location SMELTING = Location.of("minecraft", "smelting");
    protected static final @NotNull Location BLASTING = Location.of("minecraft", "blasting");
    protected static final @NotNull Location SMOKING = Location.of("minecraft", "smoking");
    protected static final @NotNull Location CAMPFIRE_COOKING = Location.of("minecraft", "campfire_cooking");
    protected static final @NotNull Location STONECUTTING = Location.of("minecraft", "stonecutting");
    protected static final @NotNull Location SMITHING = Location.of("minecraft", "smithing");
    protected static final @NotNull Location SMITHING_TRANSFORM = Location.of("minecraft", "smithing_transform");
    protected static final @NotNull Location SMITHING_TRIM = Location.of("minecraft", "smithing_trim");
    protected static final @NotNull Location BREWING = Location.of("minecraft", "brewing");

    protected static final @NotNull Feature.Tag TAG_CRAFTING = Feature.Tag.of("minecraft", "crafting");
    protected static final @NotNull Feature.Tag TAG_SMELTING = Feature.Tag.of("minecraft", "smelting");
    protected static final @NotNull Feature.Tag TAG_BLASTING = Feature.Tag.of("minecraft", "blasting");
    protected static final @NotNull Feature.Tag TAG_SMOKING = Feature.Tag.of("minecraft", "smoking");
    protected static final @NotNull Feature.Tag TAG_CAMPFIRE_COOKING = Feature.Tag.of("minecraft", "campfire_cooking");
    protected static final @NotNull Feature.Tag TAG_STONECUTTING = Feature.Tag.of("minecraft", "stonecutting");
    protected static final @NotNull Feature.Tag TAG_SMITHING = Feature.Tag.of("minecraft", "smithing");
    protected static final @NotNull Feature.Tag TAG_BREWING = Feature.Tag.of("minecraft", "brewing");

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
    public final @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> load(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            byte @NotNull [] data
    ) {
        return load(nexo, platform, path, data, Resource.Policy.LENIENT);
    }

    @Override
    public final @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> load(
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
        JsonElement typeEl = root.get("type");
        if (typeEl == null || !typeEl.isJsonPrimitive() || !typeEl.getAsJsonPrimitive().isString()) {
            return null;
        }
        return loadRecipe(nexo, platform, path, root, parseLocation(typeEl.getAsString()), policy);
    }

    protected abstract @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    );

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildShaped(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonArray patternArray = getRequiredArray(root, "pattern", path);
        if (patternArray.isEmpty()) {
            throw new IllegalArgumentException("Shaped recipe pattern must not be empty: " + path);
        }
        List<String> rawRows = new ArrayList<>(patternArray.size());
        int maxLen = 0;
        for (JsonElement element : patternArray) {
            if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
                throw new IllegalArgumentException("Shaped recipe pattern rows must be strings: " + path);
            }
            String row = element.getAsString();
            rawRows.add(row);
            if (row.length() > maxLen) {
                maxLen = row.length();
            }
        }
        if (maxLen == 0) {
            throw new IllegalArgumentException("Shaped recipe pattern must contain at least one symbol: " + path);
        }

        JsonObject keyObject = getRequiredObject(root, "key", path);
        Map<Character, Ingredient<ItemUnit>> keyMap = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : keyObject.entrySet()) {
            String keyStr = entry.getKey();
            if (keyStr.length() != 1) {
                throw new IllegalArgumentException("Shaped recipe key '" + keyStr + "' must be a single character: " + path);
            }
            char symbol = keyStr.charAt(0);
            if (symbol == ' ') {
                throw new IllegalArgumentException("Shaped recipe key cannot redefine space character: " + path);
            }
            Ingredient<ItemUnit> ingredient = ingredientParser.parse(nexo, platform, entry.getValue(), path, policy);
            if (ingredient == null) {
                return null;
            }
            keyMap.put(symbol, ingredient);
        }

        int minRow = rawRows.size();
        int maxRow = -1;
        int minCol = maxLen;
        int maxCol = -1;
        for (int r = 0; r < rawRows.size(); r++) {
            String row = rawRows.get(r);
            for (int c = 0; c < row.length(); c++) {
                if (row.charAt(c) != ' ') {
                    if (r < minRow) {
                        minRow = r;
                    }
                    if (r > maxRow) {
                        maxRow = r;
                    }
                    if (c < minCol) {
                        minCol = c;
                    }
                    if (c > maxCol) {
                        maxCol = c;
                    }
                }
            }
        }
        if (maxRow < minRow || maxCol < minCol) {
            throw new IllegalArgumentException("Shaped recipe pattern is blank: " + path);
        }

        int width = maxCol - minCol + 1;
        int height = maxRow - minRow + 1;
        List<@Nullable Ingredient<ItemUnit>> grid = new ArrayList<>(width * height);
        for (int r = minRow; r <= maxRow; r++) {
            String row = rawRows.get(r);
            for (int c = minCol; c <= maxCol; c++) {
                char symbol = c < row.length() ? row.charAt(c) : ' ';
                if (symbol == ' ') {
                    grid.add(null);
                } else {
                    Ingredient<ItemUnit> ingredient = keyMap.get(symbol);
                    if (ingredient == null) {
                        throw new IllegalArgumentException("Shaped recipe pattern symbol '" + symbol + "' is not defined in key: " + path);
                    }
                    grid.add(ingredient);
                }
            }
        }

        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (result == null) {
            return null;
        }

        return identity -> SimpleRecipe.builder(() -> new ShapedCraftingRole(width, height, true))
                .tag(TAG_CRAFTING)
                .matches((recipe, world) -> matchesShaped(recipe, grid, width, height))
                .craft((recipe, world, simulate) -> craftShaped(nexo, recipe, grid, width, height, result, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildShapeless(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonArray ingredientsArray = getRequiredArray(root, "ingredients", path);
        if (ingredientsArray.isEmpty()) {
            throw new IllegalArgumentException("Shapeless recipe ingredients must not be empty: " + path);
        }
        List<Ingredient<ItemUnit>> ingredients = new ArrayList<>(ingredientsArray.size());
        for (JsonElement element : ingredientsArray) {
            Ingredient<ItemUnit> ingredient = ingredientParser.parse(nexo, platform, element, path, policy);
            if (ingredient == null) {
                return null;
            }
            ingredients.add(ingredient);
        }

        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (result == null) {
            return null;
        }

        List<Ingredient<ItemUnit>> frozen = List.copyOf(ingredients);
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(TAG_CRAFTING)
                .matches((recipe, world) -> matchesShapeless(recipe, frozen))
                .craft((recipe, world, simulate) -> craftShapeless(nexo, recipe, frozen, result, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildTransmute(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        return buildTransmuteLike(nexo, platform, path, root, policy, "input", "material", 1, 1, ingredientParser, resultParser);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildCraftingDye(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonElement targetEl = root.get("target");
        JsonElement dyeEl = root.get("dye");
        if (targetEl == null || dyeEl == null) {
            throw new IllegalArgumentException("Dye recipe requires 'target' and 'dye': " + path);
        }
        Ingredient<ItemUnit> target = ingredientParser.parse(nexo, platform, targetEl, path, policy);
        Ingredient<ItemUnit> dye = ingredientParser.parse(nexo, platform, dyeEl, path, policy);
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (target == null || dye == null || result == null) {
            return null;
        }
        int minMaterialCount = 1;
        int maxMaterialCount = 8;
        JsonElement materialCountEl = root.get("material_count");
        if (materialCountEl != null && !materialCountEl.isJsonNull()) {
            int @NotNull [] bounds = parseMaterialCountBounds(materialCountEl, path);
            minMaterialCount = bounds[0];
            maxMaterialCount = bounds[1];
        }
        JsonElement addMaterialCountEl = root.get("add_material_count_to_result");
        boolean addMaterialCountToResult = addMaterialCountEl != null
                && !addMaterialCountEl.isJsonNull()
                && addMaterialCountEl.getAsBoolean();
        int finalMinMaterialCount = minMaterialCount;
        int finalMaxMaterialCount = maxMaterialCount;
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(TAG_CRAFTING)
                .matches((recipe, world) -> {
                    Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
                    return input != null && findTransmuteMatch(input, target, dye, finalMinMaterialCount, finalMaxMaterialCount) != null;
                })
                .craft((recipe, world, simulate) -> craftDye(
                        nexo,
                        platform,
                        recipe,
                        target,
                        dye,
                        finalMinMaterialCount,
                        finalMaxMaterialCount,
                        addMaterialCountToResult,
                        result,
                        simulate
                ))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildCraftingImbue(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonElement sourceEl = root.get("source");
        JsonElement materialEl = root.get("material");
        if (sourceEl == null || materialEl == null) {
            throw new IllegalArgumentException("Imbue recipe requires 'source' and 'material': " + path);
        }
        Ingredient<ItemUnit> source = ingredientParser.parse(nexo, platform, sourceEl, path, policy);
        Ingredient<ItemUnit> material = ingredientParser.parse(nexo, platform, materialEl, path, policy);
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (source == null || material == null || result == null) {
            return null;
        }
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(TAG_CRAFTING)
                .matches((recipe, world) -> matchesImbue(recipe, source, material))
                .craft((recipe, world, simulate) -> craftImbue(nexo, platform, recipe, source, material, result, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildCooking(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            int defaultDuration,
            @NotNull Feature.Tag tag,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonElement ingredientEl = root.get("ingredient");
        if (ingredientEl == null) {
            throw new IllegalArgumentException("Cooking recipe is missing 'ingredient': " + path);
        }
        Ingredient<ItemUnit> ingredient = ingredientParser.parse(nexo, platform, ingredientEl, path, policy);
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (ingredient == null || result == null) {
            return null;
        }
        int duration = root.has("cookingtime") ? root.get("cookingtime").getAsInt() : defaultDuration;
        if (duration < 0) {
            throw new IllegalArgumentException("Cooking recipe 'cookingtime' must not be negative: " + path);
        }

        return identity -> SimpleRecipe.builder(() -> new SmeltingRole(duration))
                .tag(tag)
                .matches((recipe, world) -> matchesSingle(recipe, ingredient))
                .craft((recipe, world, simulate) -> craftSingle(nexo, recipe, ingredient, result, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildStonecutting(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonElement ingredientEl = root.get("ingredient");
        if (ingredientEl == null) {
            throw new IllegalArgumentException("Stonecutting recipe is missing 'ingredient': " + path);
        }
        Ingredient<ItemUnit> ingredient = ingredientParser.parse(nexo, platform, ingredientEl, path, policy);
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (ingredient == null || result == null) {
            return null;
        }

        return identity -> SimpleRecipe.builder(CuttingRole::new)
                .tag(TAG_STONECUTTING)
                .matches((recipe, world) -> matchesSingle(recipe, ingredient))
                .craft((recipe, world, simulate) -> craftSingle(nexo, recipe, ingredient, result, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildSmithingTransform(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            boolean requireTemplate,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        Ingredient<ItemUnit> template = parseOptionalSmithingIngredient(nexo, platform, root.get("template"), path, policy, ingredientParser);
        if ((requireTemplate && template == null) || (isNonEmptyElement(root.get("template")) && template == null)) {
            return null;
        }
        Ingredient<ItemUnit> base = parseOptionalSmithingIngredient(nexo, platform, root.get("base"), path, policy, ingredientParser);
        if (isNonEmptyElement(root.get("base")) && base == null) {
            return null;
        }
        Ingredient<ItemUnit> addition = parseOptionalSmithingIngredient(nexo, platform, root.get("addition"), path, policy, ingredientParser);
        if (isNonEmptyElement(root.get("addition")) && addition == null) {
            return null;
        }
        if (base == null && addition == null && template == null) {
            throw new IllegalArgumentException("Smithing recipe must specify at least one ingredient: " + path);
        }
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (result == null) {
            return null;
        }

        return identity -> SimpleRecipe.builder(SmithingRole::new)
                .tag(TAG_SMITHING)
                .matches((recipe, world) -> matchesSmithing(recipe, template, base, addition))
                .craft((recipe, world, simulate) -> craftSmithing(nexo, platform, recipe, template, base, addition, result, null, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildSmithingTrim(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            boolean requireTemplate,
            @NotNull IngredientParser ingredientParser
    ) {
        Ingredient<ItemUnit> template = parseOptionalSmithingIngredient(nexo, platform, root.get("template"), path, policy, ingredientParser);
        if ((requireTemplate && template == null) || (isNonEmptyElement(root.get("template")) && template == null)) {
            return null;
        }
        Ingredient<ItemUnit> base = parseOptionalSmithingIngredient(nexo, platform, root.get("base"), path, policy, ingredientParser);
        if (isNonEmptyElement(root.get("base")) && base == null) {
            return null;
        }
        Ingredient<ItemUnit> addition = parseOptionalSmithingIngredient(nexo, platform, root.get("addition"), path, policy, ingredientParser);
        if (isNonEmptyElement(root.get("addition")) && addition == null) {
            return null;
        }
        if (base == null) {
            throw new IllegalArgumentException("Smithing trim recipe requires 'base': " + path);
        }
        JsonElement patternEl = root.get("pattern");
        Location pattern = null;
        if (patternEl != null && patternEl.isJsonPrimitive() && patternEl.getAsJsonPrimitive().isString()) {
            pattern = parseLocation(patternEl.getAsString());
        }
        Location finalPattern = pattern;
        return identity -> SimpleRecipe.builder(SmithingRole::new)
                .tag(TAG_SMITHING)
                .matches((recipe, world) -> matchesSmithing(recipe, template, base, addition))
                .craft((recipe, world, simulate) -> craftSmithing(nexo, platform, recipe, template, base, addition, null, finalPattern, simulate))
                .build(identity);
    }

    protected static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildBrewing(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy
    ) {
        JsonElement inputEl = root.has("input") ? root.get("input") : root.get("base");
        JsonElement reagentEl = root.has("reagent") ? root.get("reagent") : root.get("ingredient");
        if (inputEl == null || reagentEl == null) {
            throw new IllegalArgumentException("Brewing recipe requires 'input'/'base' and 'reagent'/'ingredient': " + path);
        }
        Ingredient<ItemUnit> input = parseBrewingIngredient(nexo, platform, inputEl, path, policy);
        Ingredient<ItemUnit> reagent = parseBrewingIngredient(nexo, platform, reagentEl, path, policy);
        JsonObject resultRoot = root;
        JsonElement resultEl = root.get("result");
        JsonElement outputEl = root.get("output");
        if ((resultEl == null || resultEl.isJsonNull()) && outputEl != null) {
            resultRoot = root.deepCopy();
            resultRoot.add("result", outputEl);
        }
        ResultSpec result = parseFlexibleIdResult(nexo, platform, resultRoot, path, policy);
        if (input == null || reagent == null || result == null) {
            return null;
        }

        List<Ingredient<ItemUnit>> ingredients = List.of(input, reagent);
        return identity -> SimpleRecipe.builder()
                .tag(TAG_BREWING)
                .matches((recipe, world) -> matchesShapeless(recipe, ingredients))
                .craft((recipe, world, simulate) -> craftShapeless(nexo, recipe, ingredients, result, simulate))
                .build(identity);
    }

    protected static @Nullable Ingredient<ItemUnit> parseObjectIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            boolean allowTags
    ) {
        return parseObjectIngredientInternal(nexo, platform, element, path, policy, allowTags);
    }

    protected static @Nullable Ingredient<ItemUnit> parseLegacyObjectIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        return parseObjectIngredientInternal(nexo, platform, element, path, policy, false);
    }

    protected static @Nullable Ingredient<ItemUnit> parseStringIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String raw = element.getAsString();
            if (raw.startsWith("#")) {
                return resolveTagIngredient(nexo, platform, raw.substring(1));
            }
            return resolveItemIngredient(nexo, platform, raw, path, policy);
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.isEmpty()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Ingredient array must not be empty: " + path);
                }
                return null;
            }
            List<Ingredient<ItemUnit>> options = new ArrayList<>(array.size());
            for (JsonElement entry : array) {
                if (!entry.isJsonPrimitive() || !entry.getAsJsonPrimitive().isString()) {
                    return null;
                }
                Ingredient<ItemUnit> parsed = parseStringIngredient(nexo, platform, entry, path, policy);
                if (parsed != null) {
                    options.add(parsed);
                }
            }
            if (options.isEmpty()) {
                return null;
            }
            return options.size() == 1 ? options.getFirst() : Ingredient.anyOf(ItemUnit.class, 1, options);
        }
        return null;
    }

    protected static @Nullable Ingredient<ItemUnit> parseBrewingIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String raw = element.getAsString();
            if (raw.startsWith("#")) {
                return resolveTagIngredient(nexo, platform, raw.substring(1));
            }
            return resolveItemIngredient(nexo, platform, raw, path, policy);
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("item")) {
                Ingredient<ItemUnit> base = resolveItemIngredient(nexo, platform, getRequiredString(obj, "item", path), path, policy);
                if (base == null) {
                    return null;
                }
                return applyComponentPredicates(nexo, platform, base, obj, path, policy);
            }
            if (obj.has("tag")) {
                Ingredient<ItemUnit> base = resolveTagIngredient(nexo, platform, getRequiredString(obj, "tag", path));
                return applyComponentPredicates(nexo, platform, base, obj, path, policy);
            }
            throw new IllegalArgumentException("Ingredient object must contain 'item' or 'tag': " + path);
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.isEmpty()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Ingredient array must not be empty: " + path);
                }
                return null;
            }
            List<Ingredient<ItemUnit>> options = new ArrayList<>(array.size());
            for (JsonElement entry : array) {
                boolean validEntry = (entry.isJsonPrimitive() && entry.getAsJsonPrimitive().isString()) || entry.isJsonObject();
                if (!validEntry) {
                    return null;
                }
                Ingredient<ItemUnit> parsed = parseBrewingIngredient(nexo, platform, entry, path, policy);
                if (parsed != null) {
                    options.add(parsed);
                }
            }
            if (options.isEmpty()) {
                return null;
            }
            return options.size() == 1 ? options.getFirst() : Ingredient.anyOf(ItemUnit.class, 1, options);
        }
        return null;
    }

    protected static @Nullable ResultSpec parseItemResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        JsonElement resultEl = root.get("result");
        if (resultEl == null || !resultEl.isJsonObject()) {
            return null;
        }
        JsonObject obj = resultEl.getAsJsonObject();
        if (!obj.has("item")) {
            return null;
        }
        String rawItem = getRequiredString(obj, "item", path);
        int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
        return resolveResult(nexo, platform, rawItem, count, path, policy);
    }

    protected static @Nullable ResultSpec parseIdResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        JsonElement resultEl = root.get("result");
        if (resultEl == null || !resultEl.isJsonObject()) {
            return null;
        }
        JsonObject obj = resultEl.getAsJsonObject();
        if (!obj.has("id")) {
            return null;
        }
        String rawItem = getRequiredString(obj, "id", path);
        int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
        ResultSpec base = resolveResult(nexo, platform, rawItem, count, path, policy);
        if (base == null) {
            return null;
        }
        List<@NotNull ComponentPatch> components = parseComponentPatches(nexo, platform, obj.get("components"), path, policy);
        if (components.isEmpty()) {
            return base;
        }
        return new ResultSpec(base.item(), base.count(), components);
    }

    protected static @Nullable ResultSpec parseStringResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        JsonElement resultEl = root.get("result");
        if (resultEl == null || !resultEl.isJsonPrimitive() || !resultEl.getAsJsonPrimitive().isString()) {
            return null;
        }
        int count = root.has("count") ? root.get("count").getAsInt() : 1;
        return resolveResult(nexo, platform, resultEl.getAsString(), count, path, policy);
    }

    protected static @Nullable ResultSpec parseFlexibleIdResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        return parseFlexibleResultInternal(nexo, platform, root, path, policy, false);
    }

    protected static @Nullable ResultSpec parseFlexibleTransmuteResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        return parseFlexibleResultInternal(nexo, platform, root, path, policy, true);
    }

    protected static @Nullable Ingredient<ItemUnit> resolveItemIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull String raw,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        return resolveItemIngredientAt(nexo, platform, parseLocation(raw), path, policy);
    }

    protected static @NotNull Ingredient<ItemUnit> resolveTagIngredient(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull String raw) {
        String cleaned = raw.startsWith("#") ? raw.substring(1) : raw;
        Location requested = parseLocation(cleaned);
        Feature.Tag tag = platform.tag(Feature.Type.ITEM, requested);
        return Ingredient.itemTag(nexo, tag);
    }

    protected static @Nullable ResultSpec resolveResult(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull String rawItem,
            int count,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        return resolveResultAt(nexo, platform, parseLocation(rawItem), count, path, policy);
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

    protected static @NotNull JsonArray getRequiredArray(@NotNull JsonObject obj, @NotNull String member, @NotNull Location path) {
        JsonElement element = obj.get(member);
        if (element != null && element.isJsonArray()) {
            return element.getAsJsonArray();
        }
        throw new IllegalArgumentException("Missing array field '" + member + "' in " + path);
    }

    protected static @NotNull JsonObject getRequiredObject(@NotNull JsonObject obj, @NotNull String member, @NotNull Location path) {
        JsonElement element = obj.get(member);
        if (element != null && element.isJsonObject()) {
            return element.getAsJsonObject();
        }
        throw new IllegalArgumentException("Missing object field '" + member + "' in " + path);
    }

    private static boolean isNonEmptyElement(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return false;
        }
        if (element.isJsonObject() && element.getAsJsonObject().isEmpty()) {
            return false;
        }
        return !(element.isJsonArray() && element.getAsJsonArray().isEmpty());
    }

    private static @Nullable Ingredient<ItemUnit> parseObjectIngredientInternal(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            boolean allowTags
    ) {
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("item")) {
                String raw = getRequiredString(obj, "item", path);
                return resolveItemIngredient(nexo, platform, raw, path, policy);
            }
            if (obj.has("tag")) {
                if (!allowTags) {
                    return null;
                }
                return resolveTagIngredient(nexo, platform, getRequiredString(obj, "tag", path));
            }
            throw new IllegalArgumentException("Ingredient object must contain 'item' or 'tag': " + path);
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.isEmpty()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Ingredient array must not be empty: " + path);
                }
                return null;
            }
            List<Ingredient<ItemUnit>> options = new ArrayList<>(array.size());
            for (JsonElement entry : array) {
                if (!entry.isJsonObject()) {
                    return null;
                }
                if (!allowTags && entry.getAsJsonObject().has("tag")) {
                    return null;
                }
                Ingredient<ItemUnit> parsed = parseObjectIngredientInternal(nexo, platform, entry, path, policy, allowTags);
                if (parsed != null) {
                    options.add(parsed);
                }
            }
            if (options.isEmpty()) {
                return null;
            }
            return options.size() == 1 ? options.getFirst() : Ingredient.anyOf(ItemUnit.class, 1, options);
        }
        return null;
    }

    private static @Nullable Integer getOptionalInt(@NotNull JsonObject obj, @NotNull String member) {
        JsonElement element = obj.get(member);
        if (element instanceof JsonPrimitive primitive && primitive.isNumber()) {
            return primitive.getAsInt();
        }
        return null;
    }

    private static @Nullable Ingredient<ItemUnit> resolveItemIngredientAt(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location requested,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        Feature.Identity<ItemBase> identity = platform.feature(Feature.Type.ITEM, requested);
        return resolveItemIngredientIdentityAt(nexo, identity, requested, path, policy);
    }

    private static @Nullable Ingredient<ItemUnit> resolveItemIngredientIdentityAt(
            @NotNull Nexo nexo,
            @NotNull Feature.Identity<ItemBase> identity,
            @NotNull Location requested,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if ("minecraft".equals(requested.namespace()) && !identity.isPresent()) {
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unknown Minecraft item '" + requested + "' in " + path);
            }
            nexo.logger().debug("Skipping unknown Minecraft item '{}' in {}", requested, path);
            return null;
        }
        return Ingredient.item(identity);
    }

    private static @Nullable ResultSpec resolveResultAt(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location requested,
            int count,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        Feature.Identity<ItemBase> identity = platform.feature(Feature.Type.ITEM, requested);
        return resolveResultIdentityAt(nexo, identity, requested, count, path, policy);
    }

    private static @Nullable ResultSpec resolveResultIdentityAt(
            @NotNull Nexo nexo,
            @NotNull Feature.Identity<ItemBase> identity,
            @NotNull Location requested,
            int count,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (count <= 0) {
            throw new IllegalArgumentException("Recipe result count must be positive (" + count + "): " + path);
        }
        if ("minecraft".equals(requested.namespace()) && !identity.isPresent()) {
            if (policy == Resource.Policy.STRICT) {
                throw new IllegalArgumentException("Unknown Minecraft result item '" + requested + "' in " + path);
            }
            nexo.logger().debug("Skipping recipe {} with unknown Minecraft result item '{}'", path, requested);
            return null;
        }
        return new ResultSpec(identity, count, List.of());
    }

    private static int @NotNull [] parseMaterialCountBounds(@NotNull JsonElement element, @NotNull Location path) {
        int min;
        int max;
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            min = element.getAsInt();
            max = min;
        } else if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            Integer minEl = getOptionalInt(obj, "min");
            Integer maxEl = getOptionalInt(obj, "max");
            min = minEl != null ? minEl : 1;
            max = maxEl != null ? maxEl : 8;
        } else {
            throw new IllegalArgumentException("Recipe 'material_count' must be an integer or an object: " + path);
        }
        if (min < 1 || max < min || max > 8) {
            throw new IllegalArgumentException("Recipe 'material_count' range must satisfy 1 <= min <= max <= 8: " + path);
        }
        return new int[]{min, max};
    }

    private static @Nullable ResultSpec parseFlexibleResultInternal(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull JsonObject root,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            boolean allowOmittedItem
    ) {
        JsonElement resultEl = root.get("result");
        if (resultEl == null) {
            return null;
        }
        if (resultEl.isJsonPrimitive() && resultEl.getAsJsonPrimitive().isString()) {
            int count = root.has("count") ? root.get("count").getAsInt() : 1;
            return resolveResult(nexo, platform, resultEl.getAsString(), count, path, policy);
        }
        if (resultEl.isJsonObject()) {
            JsonObject obj = resultEl.getAsJsonObject();
            if (!obj.has("id")) {
                if (!allowOmittedItem) {
                    return null;
                }
                int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
                if (count <= 0) {
                    throw new IllegalArgumentException("Recipe result count must be positive (" + count + "): " + path);
                }
                List<@NotNull ComponentPatch> components = parseComponentPatches(nexo, platform, obj.get("components"), path, policy);
                return new ResultSpec(null, count, components);
            }
        }
        return parseIdResult(nexo, platform, root, path, policy);
    }

    private static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildTransmuteLike(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Resource.Policy policy,
            @NotNull String inputField,
            @NotNull String materialField,
            int defaultMinMaterialCount,
            int defaultMaxMaterialCount,
            @NotNull IngredientParser ingredientParser,
            @NotNull ResultParser resultParser
    ) {
        JsonElement inputEl = root.get(inputField);
        JsonElement materialEl = root.get(materialField);
        if (inputEl == null || materialEl == null) {
            throw new IllegalArgumentException("Transmute recipe requires '" + inputField + "' and '" + materialField + "': " + path);
        }
        Ingredient<ItemUnit> input = ingredientParser.parse(nexo, platform, inputEl, path, policy);
        Ingredient<ItemUnit> material = ingredientParser.parse(nexo, platform, materialEl, path, policy);
        ResultSpec result = resultParser.parse(nexo, platform, root, path, policy);
        if (input == null || material == null || result == null) {
            return null;
        }
        int minMaterialCount = defaultMinMaterialCount;
        int maxMaterialCount = defaultMaxMaterialCount;
        JsonElement materialCountEl = root.get("material_count");
        if (materialCountEl != null && !materialCountEl.isJsonNull()) {
            int @NotNull [] bounds = parseMaterialCountBounds(materialCountEl, path);
            minMaterialCount = bounds[0];
            maxMaterialCount = bounds[1];
        }
        JsonElement addMaterialCountEl = root.get("add_material_count_to_result");
        boolean addMaterialCountToResult = addMaterialCountEl != null && !addMaterialCountEl.isJsonNull() && addMaterialCountEl.getAsBoolean();
        int finalMinMaterialCount = minMaterialCount;
        int finalMaxMaterialCount = maxMaterialCount;
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(TAG_CRAFTING)
                .matches((recipe, world) -> matchesTransmute(
                        nexo,
                        recipe,
                        input,
                        material,
                        finalMinMaterialCount,
                        finalMaxMaterialCount,
                        addMaterialCountToResult,
                        result
                ))
                .craft((recipe, world, simulate) -> craftTransmute(
                        nexo,
                        recipe,
                        input,
                        material,
                        finalMinMaterialCount,
                        finalMaxMaterialCount,
                        addMaterialCountToResult,
                        result,
                        simulate
                ))
                .build(identity);
    }

    private static @Nullable Ingredient<ItemUnit> applyComponentPredicates(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Ingredient<ItemUnit> base,
            @NotNull JsonObject obj,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        List<ComponentPredicate> predicates = new ArrayList<>();
        for (Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            if ("item".equals(key) || "tag".equals(key)) {
                continue;
            }
            boolean removal = key.startsWith("!");
            String rawId = removal ? key.substring(1) : key;
            if (rawId.isEmpty()) {
                throw new IllegalArgumentException("Ingredient component key must not be empty: " + path);
            }
            Location location = parseLocation(rawId);
            Feature.Identity<DataBase<?>> identity = resolveData(nexo, platform, location);
            if (!identity.isPresent()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown data component '" + location + "' in " + path);
                }
                nexo.logger().debug("Skipping unknown data component '{}' in {}", location, path);
                continue;
            }
            if (!removal && location.equals(POTION_CONTENTS) && hasPotionsPredicate(entry.getValue())) {
                try {
                    List<Location> potions = parsePotionsPredicate(entry.getValue(), path);
                    predicates.add(new ComponentPredicate(identity, null, potions));
                } catch (IllegalArgumentException exception) {
                    nexo.logger().debug("Skipping unsupported data component predicate '{}' in {}", location, path);
                }
                continue;
            }
            Object value;
            if (removal) {
                value = null;
            } else {
                try {
                    value = deserializeComponent(identity, entry.getValue(), location, path);
                } catch (IllegalArgumentException exception) {
                    nexo.logger().debug("Skipping unsupported data component predicate '{}' in {}", location, path);
                    continue;
                }
            }
            predicates.add(new ComponentPredicate(identity, value, null));
        }
        if (predicates.isEmpty()) {
            return base;
        }
        List<ComponentPredicate> frozen = List.copyOf(predicates);
        return Ingredient.custom(ItemUnit.class, base.amount(), base.consumed(), candidate -> {
            if (!base.test(candidate)) {
                return false;
            }
            for (ComponentPredicate predicate : frozen) {
                if (predicate.potions() != null) {
                    if (!matchesPotionsPredicate(candidate, predicate.data(), predicate.potions())) {
                        return false;
                    }
                    continue;
                }
                Feature.Identity<DataBase<Object>> dataIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(predicate.data());
                Object actual = candidate.getData(dataIdentity);
                if (predicate.value() == null ? actual != null : !Objects.equals(actual, predicate.value())) {
                    return false;
                }
            }
            return true;
        }, base::examples);
    }

    private static boolean hasPotionsPredicate(@NotNull JsonElement element) {
        if (!element.isJsonObject()) {
            return false;
        }
        JsonObject obj = element.getAsJsonObject();
        return obj.has("potions") && !obj.get("potions").isJsonNull();
    }

    private static @NotNull List<Location> parsePotionsPredicate(@NotNull JsonElement element, @NotNull Location path) {
        JsonElement potionsEl = element.getAsJsonObject().get("potions");
        if (potionsEl.isJsonPrimitive() && potionsEl.getAsJsonPrimitive().isString()) {
            return List.of(parseLocation(potionsEl.getAsString()));
        }
        if (potionsEl.isJsonArray()) {
            List<Location> potions = new ArrayList<>(potionsEl.getAsJsonArray().size());
            for (JsonElement entry : potionsEl.getAsJsonArray()) {
                if (!entry.isJsonPrimitive() || !entry.getAsJsonPrimitive().isString()) {
                    throw new IllegalArgumentException("Potion predicate 'potions' entries must be strings: " + path);
                }
                potions.add(parseLocation(entry.getAsString()));
            }
            return List.copyOf(potions);
        }
        throw new IllegalArgumentException("Potion predicate 'potions' must be a string or array of strings: " + path);
    }

    private static boolean matchesPotionsPredicate(
            @NotNull ItemUnit candidate,
            @NotNull Feature.Identity<DataBase<?>> dataIdentity,
            @NotNull List<Location> expectedPotions
    ) {
        DataBase<?> resolved = dataIdentity.orNull();
        if (resolved == null) {
            return false;
        }
        Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(dataIdentity);
        Object actual = candidate.getData(castIdentity);
        if (actual == null) {
            return false;
        }
        JsonElement serialized;
        try {
            DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
            serialized = data.serialize(actual);
        } catch (RuntimeException exception) {
            return false;
        }
        String rawPotion = null;
        if (serialized.isJsonPrimitive() && serialized.getAsJsonPrimitive().isString()) {
            rawPotion = serialized.getAsString();
        } else if (serialized.isJsonObject()) {
            JsonElement potionEl = serialized.getAsJsonObject().get("potion");
            if (potionEl != null && potionEl.isJsonPrimitive() && potionEl.getAsJsonPrimitive().isString()) {
                rawPotion = potionEl.getAsString();
            }
        }
        if (rawPotion == null) {
            return false;
        }
        try {
            return expectedPotions.contains(parseLocation(rawPotion));
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }

    private static @Nullable Ingredient<ItemUnit> parseOptionalSmithingIngredient(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy,
            @NotNull IngredientParser parser
    ) {
        if (element == null || !isNonEmptyElement(element)) {
            return null;
        }
        return parser.parse(nexo, platform, element, path, policy);
    }

    private static @NotNull List<@NotNull ComponentPatch> parseComponentPatches(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @Nullable JsonElement element,
            @NotNull Location path,
            @NotNull Resource.Policy policy
    ) {
        if (element == null || element.isJsonNull()) {
            return List.of();
        }
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException("Recipe result 'components' must be an object: " + path);
        }
        JsonObject components = element.getAsJsonObject();
        if (components.isEmpty()) {
            return List.of();
        }
        List<@NotNull ComponentPatch> patches = new ArrayList<>(components.size());
        for (Map.Entry<String, JsonElement> entry : components.entrySet()) {
            String key = entry.getKey();
            boolean removal = key.startsWith("!");
            String rawId = removal ? key.substring(1) : key;
            if (rawId.isEmpty()) {
                throw new IllegalArgumentException("Recipe result component key must not be empty: " + path);
            }
            Location location = parseLocation(rawId);
            Feature.Identity<DataBase<?>> identity = resolveData(nexo, platform, location);
            if (!identity.isPresent()) {
                if (policy == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Unknown data component '" + location + "' in " + path);
                }
                nexo.logger().debug("Skipping unknown data component '{}' in {}", location, path);
                continue;
            }
            if (removal) {
                patches.add(new ComponentPatch(identity, null));
            } else {
                Object value = deserializeComponent(identity, entry.getValue(), location, path);
                patches.add(new ComponentPatch(identity, value));
            }
        }
        return List.copyOf(patches);
    }

    private static @NotNull Object deserializeComponent(
            @NotNull Feature.Identity<DataBase<?>> identity,
            @NotNull JsonElement element,
            @NotNull Location location,
            @NotNull Location path
    ) {
        DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(identity.get());
        try {
            return data.deserialize(element);
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException("Invalid value for data component '" + location + "' in " + path, exception);
        }
    }

    private static @Nullable ItemUnit createResult(@NotNull Nexo nexo, @NotNull ResultSpec result, @Nullable ItemUnit source) {
        return createResult(nexo, result, source, result.count());
    }

    private static @Nullable ItemUnit createResult(@NotNull Nexo nexo, @NotNull ResultSpec result, @Nullable ItemUnit source, int count) {
        ItemUnit crafted = createResultItem(nexo, result, source, count);
        if (crafted == null) {
            return null;
        }
        if (source != null) {
            copyData(source, crafted);
        }
        applyResultPatches(crafted, result);
        return crafted;
    }

    private static @Nullable ItemUnit createResultItem(@NotNull Nexo nexo, @NotNull ResultSpec result, @Nullable ItemUnit source, int count) {
        Feature.Identity<ItemBase> item = result.item();
        if (item != null) {
            return nexo.units().create(item, count);
        }
        if (source == null) {
            return null;
        }
        return nexo.units().create(source.feature().identity(), count);
    }

    private static void applyResultPatches(@NotNull ItemUnit crafted, @NotNull ResultSpec result) {
        for (ComponentPatch patch : result.components()) {
            applyComponentPatch(crafted, patch.data(), patch.value());
        }
    }

    private static void copyData(@NotNull ItemUnit source, @NotNull ItemUnit target) {
        for (DataBase<?> data : source.data()) {
            Feature.Identity<DataBase<Object>> identity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(data.identity());
            Object value = source.getData(identity);
            if (value != null) {
                target.setData(identity, value);
            }
        }
    }

    private static void copyPotionContents(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit source, @NotNull ItemUnit target) {
        Feature.Identity<DataBase<?>> potionData = resolveData(nexo, platform, POTION_CONTENTS);
        if (!potionData.isPresent()) {
            return;
        }
        Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(potionData);
        Object value = source.getData(castIdentity);
        if (value != null) {
            target.setData(castIdentity, value);
        }
    }

    private static void applyDyedColor(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit target,
            @NotNull Vault.Slotted<ItemUnit> input,
            int @NotNull [] matchedSlots,
            @NotNull ItemUnit crafted
    ) {
        Feature.Identity<DataBase<?>> dyedColorData = resolveData(nexo, platform, DYED_COLOR);
        if (!dyedColorData.isPresent()) {
            return;
        }
        Integer existing = readDyedColorRgb(target, dyedColorData);
        List<Integer> dyeColors = new ArrayList<>();
        for (int i = 1; i < matchedSlots.length; i++) {
            Integer dyeColor = extractDyeRgb(nexo, platform, input.get(matchedSlots[i]));
            if (dyeColor != null) {
                dyeColors.add(dyeColor);
            }
        }
        if (dyeColors.isEmpty()) {
            return;
        }
        int totalRed = 0;
        int totalGreen = 0;
        int totalBlue = 0;
        int totalMax = 0;
        int count = 0;
        if (existing != null) {
            int existingRed = (existing >> 16) & 0xFF;
            int existingGreen = (existing >> 8) & 0xFF;
            int existingBlue = existing & 0xFF;
            totalMax += Math.max(existingRed, Math.max(existingGreen, existingBlue));
            totalRed += existingRed;
            totalGreen += existingGreen;
            totalBlue += existingBlue;
            count++;
        }
        for (int dyeColor : dyeColors) {
            int red = (dyeColor >> 16) & 0xFF;
            int green = (dyeColor >> 8) & 0xFF;
            int blue = dyeColor & 0xFF;
            totalMax += Math.max(red, Math.max(green, blue));
            totalRed += red;
            totalGreen += green;
            totalBlue += blue;
            count++;
        }
        int avgRed = totalRed / count;
        int avgGreen = totalGreen / count;
        int avgBlue = totalBlue / count;
        float avgMax = (float) totalMax / (float) count;
        float maxAvg = Math.max(avgRed, Math.max(avgGreen, avgBlue));
        int resultRed = maxAvg > 0.0F ? (int) (avgRed * avgMax / maxAvg) : 0;
        int resultGreen = maxAvg > 0.0F ? (int) (avgGreen * avgMax / maxAvg) : 0;
        int resultBlue = maxAvg > 0.0F ? (int) (avgBlue * avgMax / maxAvg) : 0;
        int rgb = (resultRed << 16) | (resultGreen << 8) | resultBlue;
        writeDyedColor(dyedColorData, rgb, crafted);
    }

    private static @Nullable Integer readDyedColorRgb(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> dyedColorData) {
        Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(dyedColorData);
        Object actual = item.getData(castIdentity);
        DataBase<?> resolved = dyedColorData.orNull();
        if (actual == null || resolved == null) {
            return null;
        }
        try {
            DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
            return extractRgb(data.serialize(actual));
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private static @Nullable Integer extractRgb(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            for (String key : List.of("rgb", "color", "value")) {
                JsonElement child = obj.get(key);
                if (child != null) {
                    Integer parsed = extractRgb(child);
                    if (parsed != null) {
                        return parsed;
                    }
                }
            }
            return null;
        }
        if (!element.isJsonPrimitive()) {
            return null;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            return primitive.getAsInt();
        }
        if (primitive.isString()) {
            String raw = primitive.getAsString();
            if (raw.startsWith("#") || raw.startsWith("0x") || raw.startsWith("0X")) {
                try {
                    return Color.parse(raw).rgb();
                } catch (IllegalArgumentException exception) {
                    return null;
                }
            }
        }
        return null;
    }

    private static @Nullable Integer extractDyeRgb(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit dyeItem) {
        Feature.Identity<DataBase<?>> dyeData = resolveData(nexo, platform, DYE);
        if (dyeData.isPresent()) {
            Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(dyeData);
            Object actual = dyeItem.getData(castIdentity);
            DataBase<?> resolved = dyeData.orNull();
            if (actual != null && resolved != null) {
                try {
                    DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
                    Integer rgb = extractDyeDataRgb(nexo, data.serialize(actual));
                    if (rgb != null) {
                        return rgb;
                    }
                } catch (RuntimeException ignored) {
                    // Fall through to the vanilla dye item mapping.
                }
            }
        }
        Location location = dyeItem.feature().location();
        String itemPath = location.path();
        if ("minecraft".equals(location.namespace()) && itemPath.endsWith("_dye")) {
            return dyeRgbByName(itemPath.substring(0, itemPath.length() - "_dye".length()));
        }
        return null;
    }

    private static @Nullable Integer extractDyeDataRgb(@NotNull Nexo nexo, @NotNull JsonElement element) {
        if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            for (String key : List.of("rgb", "color", "value")) {
                JsonElement child = obj.get(key);
                if (child != null) {
                    Integer parsed = extractRgb(child);
                    if (parsed != null) {
                        return parsed;
                    }
                }
            }
            for (String key : List.of("color", "dye_color", "id", "name", "dye", "material")) {
                JsonElement child = obj.get(key);
                if (child != null && !child.isJsonNull()) {
                    Integer parsed = extractDyeDataRgb(nexo, child);
                    if (parsed != null) {
                        return parsed;
                    }
                }
            }
            return null;
        }
        if (!element.isJsonPrimitive()) {
            return null;
        }
        JsonPrimitive primitive = element.getAsJsonPrimitive();
        if (primitive.isNumber()) {
            int value = primitive.getAsInt();
            Integer rgb = dyeRgbById(value);
            return rgb != null ? rgb : value;
        }
        if (!primitive.isString()) {
            return null;
        }
        String raw = primitive.getAsString();
        if (raw.startsWith("#") || raw.startsWith("0x") || raw.startsWith("0X")) {
            try {
                return Color.parse(raw).rgb();
            } catch (IllegalArgumentException exception) {
                return null;
            }
        }
        String name = raw.indexOf(':') >= 0 ? parseLocation(raw).path() : raw;
        return dyeRgbByName(name);
    }

    private static @Nullable Integer dyeRgbByName(@NotNull String rawName) {
        int index = DYE_NAMES.indexOf(rawName.toLowerCase(Locale.ROOT));
        return index >= 0 ? DYE_RGB[index] : null;
    }

    private static @Nullable Integer dyeRgbById(int id) {
        return id >= 0 && id < DYE_RGB.length ? DYE_RGB[id] : null;
    }

    private static void writeDyedColor(@NotNull Feature.Identity<DataBase<?>> dataIdentity, int rgb, @NotNull ItemUnit item) {
        DataBase<?> resolved = dataIdentity.orNull();
        if (resolved == null) {
            return;
        }
        DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
        Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(dataIdentity);
        List<JsonElement> candidates = new ArrayList<>(3);
        JsonObject full = new JsonObject();
        full.addProperty("rgb", rgb);
        full.addProperty("show_in_tooltip", true);
        candidates.add(full);
        JsonObject simple = new JsonObject();
        simple.addProperty("rgb", rgb);
        candidates.add(simple);
        candidates.add(new JsonPrimitive(rgb));
        for (JsonElement candidate : candidates) {
            try {
                Object value = data.deserialize(candidate);
                item.setData(castIdentity, value);
                return;
            } catch (RuntimeException ignored) {
                // Try the next compatible representation.
            }
        }
    }

    private static void applyComponentPatch(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> dataIdentity, @Nullable Object value) {
        Feature.Identity<DataBase<Object>> identity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(dataIdentity);
        item.setData(identity, value);
    }

    private static boolean matchesShaped(@NotNull RecipeUnit recipe, @NotNull List<@Nullable Ingredient<ItemUnit>> pattern, int width, int height) {
        Vault.Grid<ItemUnit> grid = findInputGrid(recipe);
        if (grid == null || grid.width() < width || grid.height() < height) {
            return false;
        }
        for (int offsetY = 0; offsetY <= grid.height() - height; offsetY++) {
            for (int offsetX = 0; offsetX <= grid.width() - width; offsetX++) {
                if (matchesShapedAt(grid, pattern, width, height, offsetX, offsetY, false)
                        || matchesShapedAt(grid, pattern, width, height, offsetX, offsetY, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean matchesShapedAt(
            @NotNull Vault.Grid<ItemUnit> grid,
            @NotNull List<@Nullable Ingredient<ItemUnit>> pattern,
            int width,
            int height,
            int offsetX,
            int offsetY,
            boolean mirrored
    ) {
        for (int y = 0; y < grid.height(); y++) {
            for (int x = 0; x < grid.width(); x++) {
                int px = x - offsetX;
                int py = y - offsetY;
                Ingredient<ItemUnit> expected = null;
                if (px >= 0 && px < width && py >= 0 && py < height) {
                    int lookupX = mirrored ? (width - 1 - px) : px;
                    expected = pattern.get(py * width + lookupX);
                }
                if (expected == null) {
                    if (!grid.isEmpty(x, y)) {
                        return false;
                    }
                } else {
                    if (grid.isEmpty(x, y) || !expected.test(grid.get(x, y))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static boolean craftShaped(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull List<@Nullable Ingredient<ItemUnit>> pattern,
            int width,
            int height,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        if (!matchesShaped(recipe, pattern, width, height)) {
            return false;
        }
        Vault.Grid<ItemUnit> grid = findInputGrid(recipe);
        Vault<ItemUnit> output = findOutput(recipe, grid);
        if (grid == null || output == null) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, null);
        if (crafted == null || output.insert(crafted, result.count(), true) < result.count()) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = new ArrayList<>();
            for (int y = 0; y < grid.height(); y++) {
                for (int x = 0; x < grid.width(); x++) {
                    if (!grid.isEmpty(x, y)) {
                        consumeSlot(nexo, grid, grid.index(x, y), remainders);
                    }
                }
            }
            placeRemainders(grid, remainders);
            output.insert(crafted, result.count(), false);
        }
        return true;
    }

    private static boolean matchesShapeless(@NotNull RecipeUnit recipe, @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        if (input == null) {
            return false;
        }
        return findShapelessMatch(input, ingredients) != null;
    }

    private static boolean craftShapeless(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        if (input == null || output == null) {
            return false;
        }
        int[] matchedSlots = findShapelessMatch(input, ingredients);
        if (matchedSlots == null) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, null);
        if (crafted == null || output.insert(crafted, result.count(), true) < result.count()) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = new ArrayList<>();
            for (int slot : matchedSlots) {
                if (!input.isEmpty(slot)) {
                    consumeSlot(nexo, input, slot, remainders);
                }
            }
            placeRemainders(input, remainders);
            output.insert(crafted, result.count(), false);
        }
        return true;
    }

    private static boolean matchesTransmute(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> inputIngredient,
            @NotNull Ingredient<ItemUnit> material,
            int minMaterialCount,
            int maxMaterialCount,
            boolean addMaterialCountToResult,
            @NotNull ResultSpec result
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        if (input == null) {
            return false;
        }
        int[] matchedSlots = findTransmuteMatch(input, inputIngredient, material, minMaterialCount, maxMaterialCount);
        if (matchedSlots == null) {
            return false;
        }
        int materialCount = matchedSlots.length - 1;
        int resultCount = addMaterialCountToResult ? result.count() + materialCount : result.count();
        return !isNoOpTransmute(nexo, result, input.get(matchedSlots[0]), resultCount);
    }

    private static boolean craftTransmute(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> inputIngredient,
            @NotNull Ingredient<ItemUnit> material,
            int minMaterialCount,
            int maxMaterialCount,
            boolean addMaterialCountToResult,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        if (input == null || output == null) {
            return false;
        }
        int[] matchedSlots = findTransmuteMatch(input, inputIngredient, material, minMaterialCount, maxMaterialCount);
        if (matchedSlots == null) {
            return false;
        }
        int inputSlot = matchedSlots[0];
        int materialCount = matchedSlots.length - 1;
        int resultCount = addMaterialCountToResult ? result.count() + materialCount : result.count();
        ItemUnit source = input.get(inputSlot).copy();
        ItemUnit crafted = createResult(nexo, result, source, resultCount);
        if (crafted == null || isNoOpResult(crafted, input.get(inputSlot), resultCount)) {
            return false;
        }
        if (output.insert(crafted, resultCount, true) < resultCount) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = new ArrayList<>();
            for (int slot : matchedSlots) {
                consumeSlot(nexo, input, slot, remainders);
            }
            placeRemainders(input, remainders);
            output.insert(crafted, resultCount, false);
        }
        return true;
    }

    private static boolean isNoOpTransmute(@NotNull Nexo nexo, @NotNull ResultSpec result, @NotNull ItemUnit source, int resultCount) {
        if (resultCount != 1) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, source, resultCount);
        return crafted != null && isNoOpResult(crafted, source, resultCount);
    }

    private static boolean isNoOpResult(@NotNull ItemUnit crafted, @NotNull ItemUnit source, int resultCount) {
        return resultCount == 1 && sameItemAndData(crafted, source);
    }

    private static boolean sameItemAndData(@NotNull ItemUnit first, @NotNull ItemUnit second) {
        if (!first.feature().identity().equals(second.feature().identity())) {
            return false;
        }
        Set<Feature.Identity<DataBase<?>>> identities = new LinkedHashSet<>();
        for (DataBase<?> data : first.data()) {
            identities.add(data.identity());
        }
        for (DataBase<?> data : second.data()) {
            identities.add(data.identity());
        }
        for (Feature.Identity<DataBase<?>> identity : identities) {
            Feature.Identity<DataBase<Object>> cast = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(identity);
            if (!Objects.equals(first.getData(cast), second.getData(cast))) {
                return false;
            }
        }
        return true;
    }

    private static boolean craftDye(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> target,
            @NotNull Ingredient<ItemUnit> dye,
            int minMaterialCount,
            int maxMaterialCount,
            boolean addMaterialCountToResult,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        if (input == null || output == null) {
            return false;
        }
        int[] matchedSlots = findTransmuteMatch(input, target, dye, minMaterialCount, maxMaterialCount);
        if (matchedSlots == null) {
            return false;
        }
        int inputSlot = matchedSlots[0];
        int materialCount = matchedSlots.length - 1;
        int resultCount = addMaterialCountToResult ? result.count() + materialCount : result.count();
        ItemUnit source = input.get(inputSlot).copy();
        ItemUnit crafted = createResult(nexo, result, source, resultCount);
        if (crafted == null) {
            return false;
        }
        applyDyedColor(nexo, platform, input.get(inputSlot), input, matchedSlots, crafted);
        if (output.insert(crafted, resultCount, true) < resultCount) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = new ArrayList<>();
            for (int slot : matchedSlots) {
                consumeSlot(nexo, input, slot, remainders);
            }
            placeRemainders(input, remainders);
            output.insert(crafted, resultCount, false);
        }
        return true;
    }

    private static boolean matchesImbue(@NotNull RecipeUnit recipe, @NotNull Ingredient<ItemUnit> source, @NotNull Ingredient<ItemUnit> material) {
        Vault.Grid<ItemUnit> grid = findInputGrid(recipe);
        if (grid == null || grid.width() != 3 || grid.height() != 3) {
            return false;
        }
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if (grid.isEmpty(x, y)) {
                    return false;
                }
                ItemUnit item = grid.get(x, y);
                if (x == 1 && y == 1) {
                    if (!source.test(item)) {
                        return false;
                    }
                } else if (!material.test(item)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean craftImbue(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> sourceIngredient,
            @NotNull Ingredient<ItemUnit> material,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        if (!matchesImbue(recipe, sourceIngredient, material)) {
            return false;
        }
        Vault.Grid<ItemUnit> grid = findInputGrid(recipe);
        Vault<ItemUnit> output = findOutput(recipe, grid);
        if (grid == null || output == null) {
            return false;
        }
        ItemUnit source = grid.get(1, 1);
        ItemUnit crafted = createResultItem(nexo, result, source, result.count());
        if (crafted == null) {
            return false;
        }
        copyPotionContents(nexo, platform, source, crafted);
        applyResultPatches(crafted, result);
        if (output.insert(crafted, result.count(), true) < result.count()) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = new ArrayList<>();
            for (int y = 0; y < 3; y++) {
                for (int x = 0; x < 3; x++) {
                    if (!grid.isEmpty(x, y)) {
                        consumeSlot(nexo, grid, grid.index(x, y), remainders);
                    }
                }
            }
            placeRemainders(grid, remainders);
            output.insert(crafted, result.count(), false);
        }
        return true;
    }

    private static int @Nullable [] findTransmuteMatch(
            @NotNull Vault.Slotted<ItemUnit> input,
            @NotNull Ingredient<ItemUnit> inputIngredient,
            @NotNull Ingredient<ItemUnit> material,
            int minMaterialCount,
            int maxMaterialCount
    ) {
        int inputSlot = -1;
        List<Integer> materialSlots = new ArrayList<>();
        for (int slot = 0; slot < input.slots(); slot++) {
            if (input.isEmpty(slot)) {
                continue;
            }
            ItemUnit item = input.get(slot);
            if (inputIngredient.test(item)) {
                if (inputSlot >= 0) {
                    return null;
                }
                inputSlot = slot;
            } else {
                if (!material.test(item)) {
                    return null;
                }
                materialSlots.add(slot);
                if (materialSlots.size() > maxMaterialCount) {
                    return null;
                }
            }
        }
        if (inputSlot < 0 || materialSlots.size() < minMaterialCount) {
            return null;
        }
        int[] slots = new int[materialSlots.size() + 1];
        slots[0] = inputSlot;
        for (int i = 0; i < materialSlots.size(); i++) {
            slots[i + 1] = materialSlots.get(i);
        }
        return slots;
    }

    private static void consumeSlot(@NotNull Nexo nexo, @NotNull Vault.Slotted<ItemUnit> vault, int slot, @NotNull List<@NotNull ItemUnit> remainders) {
        if (vault.isEmpty(slot)) {
            return;
        }
        ItemUnit current = vault.get(slot);
        ItemBase remainder = current.feature().remainder();
        int extracted = vault.extract(slot, current, 1, false);
        if (extracted <= 0 || remainder == null) {
            return;
        }
        ItemUnit remainderUnit = nexo.units().create(remainder.identity(), 1);
        if (remainderUnit == null) {
            return;
        }
        if (vault.isEmpty(slot)) {
            vault.set(slot, remainderUnit);
        } else {
            remainders.add(remainderUnit);
        }
    }

    private static void placeRemainders(@NotNull Vault.Slotted<ItemUnit> vault, @NotNull List<@NotNull ItemUnit> remainders) {
        for (ItemUnit remainder : remainders) {
            vault.insert(remainder, 1, false);
        }
    }

    private static int @Nullable [] findShapelessMatch(@NotNull Vault.Slotted<ItemUnit> input, @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients) {
        List<Integer> nonEmptySlots = new ArrayList<>();
        for (int i = 0; i < input.slots(); i++) {
            if (!input.isEmpty(i)) {
                nonEmptySlots.add(i);
            }
        }
        int n = ingredients.size();
        if (nonEmptySlots.size() != n) {
            return null;
        }

        int[] slotToIngredient = new int[n];
        Arrays.fill(slotToIngredient, -1);
        for (int ingIdx = 0; ingIdx < n; ingIdx++) {
            boolean[] visited = new boolean[n];
            if (!assignIngredient(ingIdx, input, nonEmptySlots, ingredients, slotToIngredient, visited)) {
                return null;
            }
        }
        int[] slots = new int[n];
        for (int i = 0; i < n; i++) {
            slots[i] = nonEmptySlots.get(i);
        }
        return slots;
    }

    private static boolean assignIngredient(
            int ingIdx,
            @NotNull Vault.Slotted<ItemUnit> input,
            @NotNull List<@NotNull Integer> nonEmptySlots,
            @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients,
            int @NotNull [] slotToIngredient,
            boolean @NotNull [] visited
    ) {
        Ingredient<ItemUnit> ingredient = ingredients.get(ingIdx);
        for (int slotIdx = 0; slotIdx < nonEmptySlots.size(); slotIdx++) {
            if (visited[slotIdx]) {
                continue;
            }
            ItemUnit item = input.get(nonEmptySlots.get(slotIdx));
            if (!ingredient.test(item)) {
                continue;
            }
            visited[slotIdx] = true;
            if (slotToIngredient[slotIdx] == -1 || assignIngredient(slotToIngredient[slotIdx], input, nonEmptySlots, ingredients, slotToIngredient, visited)) {
                slotToIngredient[slotIdx] = ingIdx;
                return true;
            }
        }
        return false;
    }

    private static boolean matchesSingle(@NotNull RecipeUnit recipe, @NotNull Ingredient<ItemUnit> ingredient) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        if (input == null) {
            return false;
        }
        return findFirstNonEmptySlot(input, ingredient) >= 0;
    }

    private static boolean craftSingle(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> ingredient,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        if (input == null || output == null) {
            return false;
        }
        int slot = findFirstNonEmptySlot(input, ingredient);
        if (slot < 0) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, null);
        if (crafted == null || output.insert(crafted, result.count(), true) < result.count()) {
            return false;
        }
        if (!simulate) {
            input.extract(slot, input.get(slot), 1, false);
            output.insert(crafted, result.count(), false);
        }
        return true;
    }

    private static int findFirstNonEmptySlot(@NotNull Vault.Slotted<ItemUnit> input, @NotNull Ingredient<ItemUnit> ingredient) {
        for (int i = 0; i < input.slots(); i++) {
            if (!input.isEmpty(i)) {
                return ingredient.test(input.get(i)) ? i : -1;
            }
        }
        return -1;
    }

    private static boolean matchesSmithing(
            @NotNull RecipeUnit recipe,
            @Nullable Ingredient<ItemUnit> template,
            @Nullable Ingredient<ItemUnit> base,
            @Nullable Ingredient<ItemUnit> addition
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        if (input == null || input.slots() < 3) {
            return false;
        }
        return matchesSmithingSlot(input, 0, template)
                && matchesSmithingSlot(input, 1, base)
                && matchesSmithingSlot(input, 2, addition);
    }

    private static boolean matchesSmithingSlot(@NotNull Vault.Slotted<ItemUnit> input, int slot, @Nullable Ingredient<ItemUnit> expected) {
        if (expected == null) {
            return input.isEmpty(slot);
        }
        return !input.isEmpty(slot) && expected.test(input.get(slot));
    }

    private static boolean craftSmithing(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull RecipeUnit recipe,
            @Nullable Ingredient<ItemUnit> template,
            @Nullable Ingredient<ItemUnit> base,
            @Nullable Ingredient<ItemUnit> addition,
            @Nullable ResultSpec result,
            @Nullable Location pattern,
            boolean simulate
    ) {
        if (!matchesSmithing(recipe, template, base, addition)) {
            return false;
        }
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        if (input == null || output == null) {
            return false;
        }
        ItemUnit crafted;
        int count;
        if (result != null) {
            ItemUnit source = !input.isEmpty(1) ? input.get(1).copy() : null;
            crafted = createResult(nexo, result, source);
            count = result.count();
        } else {
            crafted = input.isEmpty(1) ? null : input.get(1).copy();
            count = 1;
        }
        if (crafted == null) {
            return false;
        }
        if (pattern != null) {
            applyTrim(nexo, platform, crafted, pattern, input.isEmpty(2) ? null : input.get(2));
        }
        if (output.insert(crafted, count, true) < count) {
            return false;
        }
        if (!simulate) {
            if (template != null && !input.isEmpty(0)) {
                input.extract(0, input.get(0), 1, false);
            }
            if (base != null && !input.isEmpty(1)) {
                input.extract(1, input.get(1), 1, false);
            }
            if (addition != null && !input.isEmpty(2)) {
                input.extract(2, input.get(2), 1, false);
            }
            output.insert(crafted, count, false);
        }
        return true;
    }

    private static void applyTrim(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit crafted,
            @NotNull Location pattern,
            @Nullable ItemUnit addition
    ) {
        if (addition == null) {
            return;
        }
        Feature.Identity<DataBase<?>> trimData = resolveData(nexo, platform, TRIM);
        if (!trimData.isPresent()) {
            return;
        }
        String material = resolveTrimMaterial(nexo, platform, addition);
        if (material == null) {
            return;
        }
        DataBase<?> resolved = trimData.orNull();
        if (resolved == null) {
            return;
        }
        JsonObject trimJson = new JsonObject();
        trimJson.addProperty("pattern", pattern.toString());
        trimJson.addProperty("material", material);
        try {
            DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
            Object value = data.deserialize(trimJson);
            Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(trimData);
            crafted.setData(castIdentity, value);
        } catch (RuntimeException ignored) {
            // Best-effort trim application: unmatched trim registries leave the item unchanged.
        }
    }

    private static @Nullable String resolveTrimMaterial(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit addition) {
        Feature.Identity<DataBase<?>> providesData = resolveData(nexo, platform, PROVIDES_TRIM_MATERIAL);
        if (providesData.isPresent()) {
            Feature.Identity<DataBase<Object>> castIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(providesData);
            Object actual = addition.getData(castIdentity);
            DataBase<?> resolved = providesData.orNull();
            if (actual != null && resolved != null) {
                try {
                    DataBase<Object> data = Nexo.<DataBase<Object>>type(DataBase.class).cast(resolved);
                    String rawMaterial = extractTrimMaterialName(data.serialize(actual));
                    if (rawMaterial != null) {
                        return parseLocation(rawMaterial).toString();
                    }
                } catch (RuntimeException ignored) {
                    // Fall through to item-based trim material resolution.
                }
            }
        }
        Location itemLocation = addition.feature().location();
        if (!"minecraft".equals(itemLocation.namespace())) {
            return null;
        }
        String itemPath = itemLocation.path();
        String materialPath = switch (itemPath) {
            case "iron_ingot", "gold_ingot", "netherite_ingot", "copper_ingot" -> itemPath.substring(0, itemPath.length() - "_ingot".length());
            case "diamond", "emerald", "redstone", "quartz" -> itemPath;
            case "lapis_lazuli" -> "lapis";
            case "amethyst_shard" -> "amethyst";
            case "resin_brick" -> "resin";
            default -> null;
        };
        if (materialPath == null) {
            return null;
        }
        return Location.of("minecraft", materialPath).toString();
    }

    private static @Nullable String extractTrimMaterialName(@Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            return element.getAsString();
        }
        if (!element.isJsonObject()) {
            return null;
        }
        JsonObject obj = element.getAsJsonObject();
        for (String key : List.of("material", "trim_material", "asset_name", "id", "name")) {
            JsonElement child = obj.get(key);
            if (child != null && child.isJsonPrimitive() && child.getAsJsonPrimitive().isString()) {
                return child.getAsString();
            }
        }
        return null;
    }

    private static @NotNull Feature.Identity<DataBase<?>> resolveData(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location location
    ) {
        return resolveFeature(nexo, platform, Feature.Type.data(), location);
    }

    private static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> resolveFeature(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Feature.Type<T, U> type,
            @NotNull Location location
    ) {
        Feature.Identity<T> resolved = platform.feature(type, location);
        if (resolved.isPresent() || !"minecraft".equals(location.namespace())) {
            return resolved;
        }
        return nexo.features().get(type, location);
    }

    private static @Nullable Vault.Grid<ItemUnit> findInputGrid(@NotNull RecipeUnit recipe) {
        Vault<ItemUnit> direct = recipe.vault(ItemUnit.class, "input");
        if (direct instanceof Vault.Grid<ItemUnit> grid) {
            return grid;
        }
        for (String name : recipe.vaults(ItemUnit.class)) {
            if ("output".equals(name)) {
                continue;
            }
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, name);
            if (vault instanceof Vault.Grid<ItemUnit> grid) {
                return grid;
            }
        }
        return null;
    }

    private static @Nullable Vault.Slotted<ItemUnit> findInputSlotted(@NotNull RecipeUnit recipe) {
        Vault<ItemUnit> direct = recipe.vault(ItemUnit.class, "input");
        if (direct instanceof Vault.Slotted<ItemUnit> slotted) {
            return slotted;
        }
        for (String name : recipe.vaults(ItemUnit.class)) {
            if ("output".equals(name)) {
                continue;
            }
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, name);
            if (vault instanceof Vault.Slotted<ItemUnit> slotted) {
                return slotted;
            }
        }
        return null;
    }

    private static @Nullable Vault<ItemUnit> findOutput(@NotNull RecipeUnit recipe, @Nullable Vault<ItemUnit> input) {
        Vault<ItemUnit> direct = recipe.vault(ItemUnit.class, "output");
        if (direct != null && direct != input) {
            return direct;
        }
        for (String name : recipe.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, name);
            if (vault != null && vault != input && vault.canInsert()) {
                return vault;
            }
        }
        return null;
    }

    @FunctionalInterface
    protected interface IngredientParser {

        @Nullable Ingredient<ItemUnit> parse(
                @NotNull Nexo nexo,
                @NotNull MinecraftPlatform.Versioned platform,
                @NotNull JsonElement element,
                @NotNull Location path,
                @NotNull Resource.Policy policy
        );

    }

    @FunctionalInterface
    protected interface ResultParser {

        @Nullable ResultSpec parse(
                @NotNull Nexo nexo,
                @NotNull MinecraftPlatform.Versioned platform,
                @NotNull JsonObject root,
                @NotNull Location path,
                @NotNull Resource.Policy policy
        );

    }

    protected record ComponentPatch(@NotNull Feature.Identity<DataBase<?>> data, @Nullable Object value) {}

    protected record ResultSpec(@Nullable Feature.Identity<ItemBase> item, int count, @NotNull List<@NotNull ComponentPatch> components) {}

    private record ComponentPredicate(@NotNull Feature.Identity<DataBase<?>> data, @Nullable Object value, @Nullable List<Location> potions) {}

}
