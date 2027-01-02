package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.SimpleRecipe;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Bounds;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.ComponentPatch;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Context;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.recipe.CuttingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmithingRole;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

public abstract class MinecraftRecipeLoader
        implements ResourceLoader.Platform<Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase>, MinecraftPlatform.Versioned> {

    private static final @NotNull Set<@NotNull String> KNOWN_TYPES = Set.of(
            "crafting_shaped", "crafting_shapeless", "crafting_transmute", "crafting_dye", "crafting_imbue",
            "smelting", "blasting", "smoking", "campfire_cooking", "stonecutting",
            "smithing", "smithing_transform", "smithing_trim", "brewing"
    );

    private final @NotNull Format format;

    protected MinecraftRecipeLoader(@NotNull Format format) {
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
        JsonObject root = MinecraftLoaderSupport.parseJsonObject(data);
        String rawType = root != null ? MinecraftLoaderSupport.optStr(root, "type") : null;
        if (root == null || rawType == null) {
            return null;
        }
        return loadRecipe(new Context(nexo, platform, path, policy), root, MinecraftLoaderSupport.parseLocation(rawType));
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Context ctx,
            @NotNull JsonObject root,
            @NotNull Location recipeType
    ) {
        if (!"minecraft".equals(recipeType.namespace())) {
            return null;
        }
        String type = recipeType.path();
        if (!this.format.supportsType(type)) {
            if (this.format.strictUnsupported() && ctx.policy() == Resource.Policy.STRICT && !KNOWN_TYPES.contains(type)) {
                throw new IllegalArgumentException("Unsupported Minecraft recipe type '" + recipeType + "' in " + ctx.path());
            }
            return null;
        }
        return switch (type) {
            case "crafting_shaped" -> buildShaped(ctx, root);
            case "crafting_shapeless" -> buildShapeless(ctx, root);
            case "crafting_transmute" -> buildTransmuteOrDye(ctx, root, false);
            case "crafting_dye" -> buildTransmuteOrDye(ctx, root, true);
            case "crafting_imbue" -> buildImbue(ctx, root);
            case "smelting" -> buildSingle(ctx, root, "smelting", 200);
            case "blasting" -> buildSingle(ctx, root, "blasting", 100);
            case "smoking" -> buildSingle(ctx, root, "smoking", 100);
            case "campfire_cooking" -> buildSingle(ctx, root, "campfire_cooking", 600);
            case "stonecutting" -> buildSingle(ctx, root, "stonecutting", -1);
            case "smithing", "smithing_transform" -> buildSmithing(ctx, root, false);
            case "smithing_trim" -> buildSmithing(ctx, root, true);
            case "brewing" -> buildBrewing(ctx, root);
            default -> null;
        };
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildShaped(@NotNull Context ctx, @NotNull JsonObject root) {
        JsonArray patternArray = ctx.reqArr(root, "pattern");
        if (patternArray.isEmpty()) {
            throw new IllegalArgumentException("Shaped recipe pattern must not be empty: " + ctx.path());
        }
        List<String> rows = new ArrayList<>(patternArray.size());
        int minRow = patternArray.size();
        int maxRow = -1;
        int minCol = Integer.MAX_VALUE;
        int maxCol = -1;
        for (int r = 0; r < patternArray.size(); r++) {
            JsonElement element = patternArray.get(r);
            if (!MinecraftLoaderSupport.isString(element)) {
                throw new IllegalArgumentException("Shaped recipe pattern rows must be strings: " + ctx.path());
            }
            String row = element.getAsString();
            rows.add(row);
            for (int c = 0; c < row.length(); c++) {
                if (row.charAt(c) != ' ') {
                    minRow = Math.min(minRow, r);
                    maxRow = Math.max(maxRow, r);
                    minCol = Math.min(minCol, c);
                    maxCol = Math.max(maxCol, c);
                }
            }
        }
        if (maxRow < minRow || maxCol < minCol) {
            throw new IllegalArgumentException("Shaped recipe pattern is blank: " + ctx.path());
        }
        JsonObject keyObject = ctx.reqObj(root, "key");
        Map<Character, Ingredient<ItemUnit>> keyMap = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : keyObject.entrySet()) {
            String keyStr = entry.getKey();
            if (keyStr.length() != 1 || keyStr.charAt(0) == ' ') {
                throw new IllegalArgumentException("Invalid shaped recipe key '" + keyStr + "': " + ctx.path());
            }
            Ingredient<ItemUnit> ingredient = parseIngredient(ctx, entry.getValue(), this.format.ingredients());
            if (ingredient == null) {
                return null;
            }
            keyMap.put(keyStr.charAt(0), ingredient);
        }
        int width = maxCol - minCol + 1;
        int height = maxRow - minRow + 1;
        List<@Nullable Ingredient<ItemUnit>> grid = new ArrayList<>(width * height);
        for (int r = minRow; r <= maxRow; r++) {
            String row = rows.get(r);
            for (int c = minCol; c <= maxCol; c++) {
                char symbol = c < row.length() ? row.charAt(c) : ' ';
                Ingredient<ItemUnit> ingredient = symbol == ' ' ? null : keyMap.get(symbol);
                if (symbol != ' ' && ingredient == null) {
                    throw new IllegalArgumentException("Shaped recipe pattern symbol '" + symbol + "' is not defined in key: " + ctx.path());
                }
                grid.add(ingredient);
            }
        }
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, root, this.format.craftingResult());
        if (result == null) {
            return null;
        }
        return identity -> SimpleRecipe.builder(() -> new ShapedCraftingRole(width, height, true))
                .tag(Feature.Tag.of("minecraft", "crafting"))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesShaped(recipe, grid, width, height))
                .craft((recipe, world, sim) -> MinecraftRecipeCrafting.craftShaped(ctx.nexo(), recipe, grid, width, height, result, sim))
                .build(identity);
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildShapeless(@NotNull Context ctx, @NotNull JsonObject root) {
        JsonArray ingredientsArray = ctx.reqArr(root, "ingredients");
        if (ingredientsArray.isEmpty()) {
            throw new IllegalArgumentException("Shapeless recipe ingredients must not be empty: " + ctx.path());
        }
        List<Ingredient<ItemUnit>> ingredients = new ArrayList<>(ingredientsArray.size());
        for (JsonElement element : ingredientsArray) {
            Ingredient<ItemUnit> ingredient = parseIngredient(ctx, element, this.format.ingredients());
            if (ingredient == null) {
                return null;
            }
            ingredients.add(ingredient);
        }
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, root, this.format.craftingResult());
        if (result == null) {
            return null;
        }
        List<Ingredient<ItemUnit>> frozen = List.copyOf(ingredients);
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(Feature.Tag.of("minecraft", "crafting"))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesShapeless(recipe, frozen))
                .craft((recipe, world, sim) -> MinecraftRecipeCrafting.craftShapeless(ctx.nexo(), recipe, frozen, result, sim))
                .build(identity);
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildTransmuteOrDye(
            @NotNull Context ctx,
            @NotNull JsonObject root,
            boolean isDye
    ) {
        String targetKey = isDye ? "target" : "input";
        String materialKey = isDye ? "dye" : "material";
        JsonElement targetEl = root.get(targetKey);
        JsonElement materialEl = root.get(materialKey);
        if (targetEl == null || materialEl == null) {
            throw new IllegalArgumentException((isDye ? "Dye" : "Transmute") + " recipe requires '" + targetKey + "' and '" + materialKey + "': " + ctx.path());
        }
        Ingredient<ItemUnit> target = parseIngredient(ctx, targetEl, this.format.ingredients());
        Ingredient<ItemUnit> material = parseIngredient(ctx, materialEl, this.format.ingredients());
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, root, ResultFormat.FLEXIBLE_TRANSMUTE);
        if (target == null || material == null || result == null) {
            return null;
        }
        int[] bounds = parseMaterialCountBounds(root.get("material_count"), isDye ? 8 : 1, ctx.path());
        boolean addCount = MinecraftLoaderSupport.bool(root, "add_material_count_to_result");
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(Feature.Tag.of("minecraft", "crafting"))
                .matches((r, w) -> MinecraftRecipeCrafting.matchesTransmuteOrDye(ctx.nexo(), r, target, material, bounds[0], bounds[1], addCount, result, isDye))
                .craft((r, w, sim) -> MinecraftRecipeCrafting.craftTransmuteOrDye(
                        ctx.nexo(), ctx.platform(), r, target, material, bounds[0], bounds[1], addCount, result, isDye, sim
                ))
                .build(identity);
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildImbue(@NotNull Context ctx, @NotNull JsonObject root) {
        JsonElement sourceEl = root.get("source");
        JsonElement materialEl = root.get("material");
        if (sourceEl == null || materialEl == null) {
            throw new IllegalArgumentException("Imbue recipe requires 'source' and 'material': " + ctx.path());
        }
        Ingredient<ItemUnit> source = parseIngredient(ctx, sourceEl, this.format.ingredients());
        Ingredient<ItemUnit> material = parseIngredient(ctx, materialEl, this.format.ingredients());
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, root, ResultFormat.FLEXIBLE_TRANSMUTE);
        if (source == null || material == null || result == null) {
            return null;
        }
        return identity -> SimpleRecipe.builder(ShapelessCraftingRole::new)
                .tag(Feature.Tag.of("minecraft", "crafting"))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesImbue(recipe, source, material))
                .craft((recipe, world, sim) -> MinecraftRecipeCrafting.craftImbue(ctx.nexo(), ctx.platform(), recipe, source, material, result, sim))
                .build(identity);
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildSingle(
            @NotNull Context ctx,
            @NotNull JsonObject root,
            @NotNull String tagPath,
            int defaultDuration
    ) {
        JsonElement ingredientEl = root.get("ingredient");
        if (ingredientEl == null) {
            throw new IllegalArgumentException("Recipe is missing 'ingredient': " + ctx.path());
        }
        Ingredient<ItemUnit> ingredient = parseIngredient(ctx, ingredientEl, this.format.ingredients());
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, root, this.format.cookingResult());
        if (ingredient == null || result == null) {
            return null;
        }
        Supplier<Role> role;
        if (defaultDuration >= 0) {
            int duration = root.has("cookingtime") ? root.get("cookingtime").getAsInt() : defaultDuration;
            if (duration < 0) {
                throw new IllegalArgumentException("Cooking recipe 'cookingtime' must not be negative: " + ctx.path());
            }
            role = () -> new SmeltingRole(duration);
        } else {
            role = CuttingRole::new;
        }
        return identity -> SimpleRecipe.builder(role)
                .tag(Feature.Tag.of("minecraft", tagPath))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesSingle(recipe, ingredient))
                .craft((recipe, world, sim) -> MinecraftRecipeCrafting.craftSingle(ctx.nexo(), recipe, ingredient, result, sim))
                .build(identity);
    }

    private @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildSmithing(@NotNull Context ctx, @NotNull JsonObject root, boolean isTrim) {
        JsonElement templateEl = root.get("template");
        JsonElement baseEl = root.get("base");
        JsonElement additionEl = root.get("addition");
        Ingredient<ItemUnit> template = MinecraftLoaderSupport.isNonEmptyElement(templateEl) ? parseIngredient(ctx, templateEl, this.format.ingredients()) : null;
        Ingredient<ItemUnit> base = MinecraftLoaderSupport.isNonEmptyElement(baseEl) ? parseIngredient(ctx, baseEl, this.format.ingredients()) : null;
        Ingredient<ItemUnit> addition = MinecraftLoaderSupport.isNonEmptyElement(additionEl) ? parseIngredient(ctx, additionEl, this.format.ingredients()) : null;
        if ((this.format.requireSmithingTemplate() && template == null)
                || (MinecraftLoaderSupport.isNonEmptyElement(templateEl) && template == null)
                || (MinecraftLoaderSupport.isNonEmptyElement(baseEl) && base == null)
                || (MinecraftLoaderSupport.isNonEmptyElement(additionEl) && addition == null)) {
            return null;
        }
        if (isTrim ? base == null : (base == null && addition == null && template == null)) {
            throw new IllegalArgumentException("Smithing recipe is missing required ingredients: " + ctx.path());
        }
        MinecraftRecipeCrafting.ResultSpec result = isTrim ? null : parseResult(ctx, root, this.format.craftingResult());
        if (!isTrim && result == null) {
            return null;
        }
        String rawPattern = isTrim ? MinecraftLoaderSupport.optStr(root, "pattern") : null;
        Location pattern = rawPattern != null ? MinecraftLoaderSupport.parseLocation(rawPattern) : null;
        return identity -> SimpleRecipe.builder(SmithingRole::new)
                .tag(Feature.Tag.of("minecraft", "smithing"))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesSmithing(recipe, template, base, addition))
                .craft((r, w, sim) -> MinecraftRecipeCrafting.craftSmithing(ctx.nexo(), ctx.platform(), r, template, base, addition, result, pattern, sim))
                .build(identity);
    }

    private static @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> buildBrewing(@NotNull Context ctx, @NotNull JsonObject root) {
        JsonElement inputEl = root.has("input") ? root.get("input") : root.get("base");
        JsonElement reagentEl = root.has("reagent") ? root.get("reagent") : root.get("ingredient");
        if (inputEl == null || reagentEl == null) {
            throw new IllegalArgumentException("Brewing recipe requires 'input'/'base' and 'reagent'/'ingredient': " + ctx.path());
        }
        Ingredient<ItemUnit> input = parseIngredient(ctx, inputEl, IngredientFormat.BREWING);
        Ingredient<ItemUnit> reagent = parseIngredient(ctx, reagentEl, IngredientFormat.BREWING);
        JsonObject resultRoot = root;
        JsonElement resultEl = root.get("result");
        if ((resultEl == null || resultEl.isJsonNull()) && root.has("output")) {
            resultRoot = root.deepCopy();
            resultRoot.add("result", root.get("output"));
        }
        MinecraftRecipeCrafting.ResultSpec result = parseResult(ctx, resultRoot, ResultFormat.FLEXIBLE_ID);
        if (input == null || reagent == null || result == null) {
            return null;
        }
        List<Ingredient<ItemUnit>> ingredients = List.of(input, reagent);
        return identity -> SimpleRecipe.builder()
                .tag(Feature.Tag.of("minecraft", "brewing"))
                .matches((recipe, world) -> MinecraftRecipeCrafting.matchesShapeless(recipe, ingredients))
                .craft((recipe, world, sim) -> MinecraftRecipeCrafting.craftShapeless(ctx.nexo(), recipe, ingredients, result, sim))
                .build(identity);
    }

    private static @Nullable Ingredient<ItemUnit> parseIngredient(@NotNull Context ctx, @NotNull JsonElement element, @NotNull IngredientFormat fmt) {
        if (fmt.allowStrings && MinecraftLoaderSupport.isString(element)) {
            String raw = element.getAsString();
            return raw.startsWith("#") ? resolveTag(ctx, raw.substring(1)) : resolveItemIngredient(ctx, raw);
        }
        if (fmt.allowObjects && element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            Ingredient<ItemUnit> base;
            if (obj.has("item")) {
                base = resolveItemIngredient(ctx, ctx.reqStr(obj, "item"));
                if (base == null) {
                    return null;
                }
            } else if (obj.has("tag")) {
                if (!fmt.allowTags) {
                    return null;
                }
                base = resolveTag(ctx, ctx.reqStr(obj, "tag"));
            } else {
                throw new IllegalArgumentException("Ingredient object must contain 'item' or 'tag': " + ctx.path());
            }
            return fmt.allowComponents ? MinecraftRecipeComponents.applyComponentPredicates(ctx, base, obj) : base;
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.isEmpty()) {
                if (ctx.policy() == Resource.Policy.STRICT) {
                    throw new IllegalArgumentException("Ingredient array must not be empty: " + ctx.path());
                }
                return null;
            }
            List<Ingredient<ItemUnit>> options = new ArrayList<>(array.size());
            for (JsonElement entry : array) {
                boolean valid = (fmt.allowStrings && MinecraftLoaderSupport.isString(entry)) || (fmt.allowObjects && entry.isJsonObject());
                if (!valid || (!fmt.allowTags && entry.isJsonObject() && entry.getAsJsonObject().has("tag"))) {
                    return null;
                }
                Ingredient<ItemUnit> parsed = parseIngredient(ctx, entry, fmt);
                if (parsed != null) {
                    options.add(parsed);
                }
            }
            return options.isEmpty() ? null : (options.size() == 1 ? options.getFirst() : Ingredient.anyOf(ItemUnit.class, 1, options));
        }
        return null;
    }

    private static @Nullable MinecraftRecipeCrafting.ResultSpec parseResult(@NotNull Context ctx, @NotNull JsonObject root, @NotNull ResultFormat fmt) {
        JsonElement resultEl = root.get("result");
        if (resultEl == null) {
            return null;
        }
        if (fmt.allowString && MinecraftLoaderSupport.isString(resultEl)) {
            return resolveResult(ctx, resultEl.getAsString(), root.has("count") ? root.get("count").getAsInt() : 1);
        }
        if (fmt.allowObject && resultEl.isJsonObject()) {
            JsonObject obj = resultEl.getAsJsonObject();
            String idKey = fmt.usesIdKey ? "id" : "item";
            int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
            if (!obj.has(idKey)) {
                if (!fmt.allowOmittedItem) {
                    return null;
                }
                if (count <= 0) {
                    throw new IllegalArgumentException("Recipe result count must be positive (" + count + "): " + ctx.path());
                }
                List<ComponentPatch> patches = fmt.allowComponents
                        ? MinecraftRecipeComponents.parseComponentPatches(ctx, obj.get("components"))
                        : List.of();
                return new MinecraftRecipeCrafting.ResultSpec(null, count, patches);
            }
            MinecraftRecipeCrafting.ResultSpec base = resolveResult(ctx, ctx.reqStr(obj, idKey), count);
            if (base == null || !fmt.allowComponents) {
                return base;
            }
            List<ComponentPatch> patches = MinecraftRecipeComponents.parseComponentPatches(ctx, obj.get("components"));
            return patches.isEmpty() ? base : new MinecraftRecipeCrafting.ResultSpec(base.item(), base.count(), patches);
        }
        return null;
    }

    private static @Nullable Ingredient<ItemUnit> resolveItemIngredient(@NotNull Context ctx, @NotNull String raw) {
        Feature.Identity<ItemBase> identity = ctx.resolveItem(raw, "item");
        return identity != null ? Ingredient.item(identity) : null;
    }

    private static @NotNull Ingredient<ItemUnit> resolveTag(@NotNull Context ctx, @NotNull String raw) {
        return Ingredient.itemTag(ctx.nexo(), ctx.resolveTag(Feature.Type.ITEM, raw));
    }

    private static @Nullable MinecraftRecipeCrafting.ResultSpec resolveResult(@NotNull Context ctx, @NotNull String raw, int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Recipe result count must be positive (" + count + "): " + ctx.path());
        }
        Feature.Identity<ItemBase> identity = ctx.resolveItem(raw, "result item");
        return identity != null ? new MinecraftRecipeCrafting.ResultSpec(identity, count, List.of()) : null;
    }

    private static int @NotNull [] parseMaterialCountBounds(@Nullable JsonElement element, int defaultMax, @NotNull Location path) {
        if (element == null || element.isJsonNull()) {
            return new int[]{1, defaultMax};
        }
        if (!(element instanceof JsonPrimitive p && p.isNumber()) && !(element instanceof JsonObject)) {
            throw new IllegalArgumentException("Recipe 'material_count' must be an integer or an object: " + path);
        }
        Bounds bounds = MinecraftLoaderSupport.parseBounds(element, path);
        int min = Double.isFinite(bounds.min()) ? (int) bounds.min() : 1;
        int max = Double.isFinite(bounds.max()) ? (int) bounds.max() : 8;
        if (min < 1 || max < min || max > 8) {
            throw new IllegalArgumentException("Recipe 'material_count' range must satisfy 1 <= min <= max <= 8: " + path);
        }
        return new int[]{min, max};
    }

    protected enum Format {
        V1_12,
        V1_13,
        V1_14,
        V1_16,
        V1_20,
        V1_20_5,
        V1_21_2,
        V26_3;

        boolean atLeast(@NotNull Format required) {
            return this.compareTo(required) >= 0;
        }

        boolean supportsType(@NotNull String type) {
            return switch (type) {
                case "crafting_shaped", "crafting_shapeless" -> true;
                case "smelting" -> atLeast(V1_13);
                case "blasting", "smoking", "campfire_cooking", "stonecutting" -> atLeast(V1_14);
                case "smithing" -> this == V1_16;
                case "smithing_transform", "smithing_trim" -> atLeast(V1_20);
                case "crafting_transmute", "crafting_dye", "crafting_imbue" -> atLeast(V1_21_2);
                case "brewing" -> atLeast(V26_3);
                default -> false;
            };
        }

        @NotNull IngredientFormat ingredients() {
            return this == V1_12 ? IngredientFormat.LEGACY_OBJECT : atLeast(V1_21_2) ? IngredientFormat.STRING : IngredientFormat.OBJECT;
        }

        @NotNull ResultFormat craftingResult() {
            return atLeast(V1_21_2) ? ResultFormat.FLEXIBLE_ID : atLeast(V1_20_5) ? ResultFormat.ID_OBJECT : ResultFormat.ITEM_OBJECT;
        }

        @NotNull ResultFormat cookingResult() {
            return atLeast(V1_21_2) ? ResultFormat.FLEXIBLE_ID : atLeast(V1_20_5) ? ResultFormat.ID_OBJECT : ResultFormat.STRING;
        }

        boolean requireSmithingTemplate() {
            return this == V1_20 || this == V1_20_5;
        }

        boolean strictUnsupported() {
            return this == V26_3;
        }
    }

    private enum IngredientFormat {
        LEGACY_OBJECT(false, true, false, false),
        OBJECT(false, true, true, false),
        STRING(true, false, true, false),
        BREWING(true, true, true, true);

        private final boolean allowStrings;
        private final boolean allowObjects;
        private final boolean allowTags;
        private final boolean allowComponents;

        IngredientFormat(boolean allowStrings, boolean allowObjects, boolean allowTags, boolean allowComponents) {
            this.allowStrings = allowStrings;
            this.allowObjects = allowObjects;
            this.allowTags = allowTags;
            this.allowComponents = allowComponents;
        }
    }

    private enum ResultFormat {
        ITEM_OBJECT(false, true, false, false, false),
        STRING(true, false, false, false, false),
        ID_OBJECT(false, true, true, true, false),
        FLEXIBLE_ID(true, true, true, true, false),
        FLEXIBLE_TRANSMUTE(true, true, true, true, true);

        private final boolean allowString;
        private final boolean allowObject;
        private final boolean usesIdKey;
        private final boolean allowComponents;
        private final boolean allowOmittedItem;

        ResultFormat(boolean allowString, boolean allowObject, boolean usesIdKey, boolean allowComponents, boolean allowOmittedItem) {
            this.allowString = allowString;
            this.allowObject = allowObject;
            this.usesIdKey = usesIdKey;
            this.allowComponents = allowComponents;
            this.allowOmittedItem = allowOmittedItem;
        }
    }

}
