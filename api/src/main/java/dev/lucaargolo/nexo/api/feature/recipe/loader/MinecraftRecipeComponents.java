package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.ComponentPatch;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.Context;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

final class MinecraftRecipeComponents {

    private static final @NotNull Location DYED_COLOR = Location.of("minecraft", "dyed_color");
    private static final @NotNull Location DYE = Location.of("minecraft", "dye");
    private static final @NotNull Location POTION_CONTENTS = Location.of("minecraft", "potion_contents");
    private static final @NotNull Location TRIM = Location.of("minecraft", "trim");
    private static final @NotNull Location PROVIDES_TRIM_MATERIAL = Location.of("minecraft", "provides_trim_material");
    private static final @NotNull List<@NotNull String> DYE_NAMES = List.of(
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
    );
    private static final int @NotNull [] DYE_RGB = {
        0xF9FFFE, 0xF9801D, 0xC74EBD, 0x3AB3DA, 0xFED83D, 0x80C71F, 0xF38BAA, 0x474F52,
        0x9D9D97, 0x169C9C, 0x8932B8, 0x3C44AA, 0x835432, 0x5E7C16, 0xB02E26, 0x1D1D21
    };

    private MinecraftRecipeComponents() {}

    static @NotNull List<@NotNull ComponentPatch> parseComponentPatches(@NotNull Context ctx, @Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return List.of();
        }
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException("Recipe result 'components' must be an object: " + ctx.path());
        }
        JsonObject components = element.getAsJsonObject();
        if (components.isEmpty()) {
            return List.of();
        }
        List<@NotNull ComponentPatch> patches = new ArrayList<>(components.size());
        MinecraftLoaderSupport.forEachComponent(ctx, components, false, "Recipe result component", (location, identity, removal, valueEl) -> {
            Object value = removal ? null : MinecraftLoaderSupport.deserialize(identity, valueEl, location, ctx.path());
            patches.add(new ComponentPatch(identity, value));
        });
        return List.copyOf(patches);
    }

    static @NotNull Ingredient<ItemUnit> applyComponentPredicates(@NotNull Context ctx, @NotNull Ingredient<ItemUnit> base, @NotNull JsonObject obj) {
        List<ComponentPredicate> predicates = new ArrayList<>();
        MinecraftLoaderSupport.forEachComponent(ctx, obj, true, "Ingredient component", (location, identity, removal, valueEl) -> {
            if (!removal && location.equals(POTION_CONTENTS) && hasPotionsPredicate(valueEl)) {
                try {
                    predicates.add(new ComponentPredicate(identity, null, parsePotionsPredicate(valueEl, ctx.path())));
                } catch (IllegalArgumentException exception) {
                    ctx.nexo().logger().debug("Skipping unsupported data component predicate '{}' in {}", location, ctx.path());
                }
                return;
            }
            Object value = null;
            if (!removal) {
                try {
                    value = MinecraftLoaderSupport.deserialize(identity, valueEl, location, ctx.path());
                } catch (IllegalArgumentException exception) {
                    ctx.nexo().logger().debug("Skipping unsupported data component predicate '{}' in {}", location, ctx.path());
                    return;
                }
            }
            predicates.add(new ComponentPredicate(identity, value, null));
        });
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
                Object actual = MinecraftLoaderSupport.getData(candidate, predicate.data());
                if (predicate.value() == null ? actual != null : !Objects.equals(actual, predicate.value())) {
                    return false;
                }
            }
            return true;
        }, base::examples);
    }

    static void copyPotionContents(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit source, @NotNull ItemUnit target) {
        Feature.Identity<DataBase<?>> potionData = MinecraftLoaderSupport.resolveData(nexo, platform, POTION_CONTENTS);
        if (!potionData.isPresent()) {
            return;
        }
        Object value = MinecraftLoaderSupport.getData(source, potionData);
        if (value != null) {
            MinecraftLoaderSupport.setData(target, potionData, value);
        }
    }

    static void applyDyedColor(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit target,
            @NotNull Vault.Slotted<ItemUnit> input,
            int @NotNull [] matchedSlots,
            @NotNull ItemUnit crafted
    ) {
        Feature.Identity<DataBase<?>> dyedColorData = MinecraftLoaderSupport.resolveData(nexo, platform, DYED_COLOR);
        if (!dyedColorData.isPresent()) {
            return;
        }
        List<Integer> colors = new ArrayList<>();
        Integer existing = extractRgb(MinecraftLoaderSupport.getDataJson(target, dyedColorData), false);
        if (existing != null) {
            colors.add(existing);
        }
        int baseCount = colors.size();
        for (int i = 1; i < matchedSlots.length; i++) {
            Integer dyeColor = extractDyeRgb(nexo, platform, input.get(matchedSlots[i]));
            if (dyeColor != null) {
                colors.add(dyeColor);
            }
        }
        if (colors.size() == baseCount) {
            return;
        }
        int totalRed = 0;
        int totalGreen = 0;
        int totalBlue = 0;
        int totalMax = 0;
        for (int color : colors) {
            int r = (color >> 16) & 0xFF;
            int g = (color >> 8) & 0xFF;
            int b = color & 0xFF;
            totalMax += Math.max(r, Math.max(g, b));
            totalRed += r;
            totalGreen += g;
            totalBlue += b;
        }
        int count = colors.size();
        int avgRed = totalRed / count;
        int avgGreen = totalGreen / count;
        int avgBlue = totalBlue / count;
        float avgMax = (float) totalMax / (float) count;
        float maxAvg = Math.max(avgRed, Math.max(avgGreen, avgBlue));
        int outR = maxAvg > 0.0F ? (int) (avgRed * avgMax / maxAvg) : 0;
        int outG = maxAvg > 0.0F ? (int) (avgGreen * avgMax / maxAvg) : 0;
        int outB = maxAvg > 0.0F ? (int) (avgBlue * avgMax / maxAvg) : 0;
        int rgb = (outR << 16) | (outG << 8) | outB;
        JsonObject full = new JsonObject();
        full.addProperty("rgb", rgb);
        full.addProperty("show_in_tooltip", true);
        JsonObject simple = new JsonObject();
        simple.addProperty("rgb", rgb);
        MinecraftLoaderSupport.applyDataCandidates(crafted, dyedColorData, List.of(full, simple, new JsonPrimitive(rgb)));
    }

    static void applyTrim(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull ItemUnit crafted,
            @NotNull Location pattern,
            @Nullable ItemUnit addition
    ) {
        if (addition == null) {
            return;
        }
        Feature.Identity<DataBase<?>> trimData = MinecraftLoaderSupport.resolveData(nexo, platform, TRIM);
        String material = resolveTrimMaterial(nexo, platform, addition);
        if (!trimData.isPresent() || material == null) {
            return;
        }
        JsonObject trimJson = new JsonObject();
        trimJson.addProperty("pattern", pattern.toString());
        trimJson.addProperty("material", material);
        MinecraftLoaderSupport.applyDataCandidates(crafted, trimData, List.of(trimJson));
    }

    private static boolean hasPotionsPredicate(@NotNull JsonElement element) {
        return element.isJsonObject()
                && element.getAsJsonObject().has("potions")
                && !element.getAsJsonObject().get("potions").isJsonNull();
    }

    private static @NotNull List<Location> parsePotionsPredicate(@NotNull JsonElement element, @NotNull Location path) {
        JsonElement potionsEl = element.getAsJsonObject().get("potions");
        if (MinecraftLoaderSupport.isString(potionsEl)) {
            return List.of(MinecraftLoaderSupport.parseLocation(potionsEl.getAsString()));
        }
        if (potionsEl.isJsonArray()) {
            List<Location> potions = new ArrayList<>(potionsEl.getAsJsonArray().size());
            for (JsonElement entry : potionsEl.getAsJsonArray()) {
                if (!MinecraftLoaderSupport.isString(entry)) {
                    throw new IllegalArgumentException("Potion predicate 'potions' entries must be strings: " + path);
                }
                potions.add(MinecraftLoaderSupport.parseLocation(entry.getAsString()));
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
        JsonElement serialized = MinecraftLoaderSupport.getDataJson(candidate, dataIdentity);
        if (serialized == null) {
            return false;
        }
        String rawPotion = MinecraftLoaderSupport.isString(serialized)
                ? serialized.getAsString()
                : (serialized instanceof JsonObject obj ? MinecraftLoaderSupport.optStr(obj, "potion") : null);
        if (rawPotion == null) {
            return false;
        }
        Location parsed = MinecraftLoaderSupport.tryOrNull(() -> MinecraftLoaderSupport.parseLocation(rawPotion));
        return parsed != null && expectedPotions.contains(parsed);
    }

    private static @Nullable Integer extractDyeRgb(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit dyeItem) {
        Feature.Identity<DataBase<?>> dyeData = MinecraftLoaderSupport.resolveData(nexo, platform, DYE);
        if (dyeData.isPresent()) {
            Integer rgb = extractRgb(MinecraftLoaderSupport.getDataJson(dyeItem, dyeData), true);
            if (rgb != null) {
                return rgb;
            }
        }
        Location location = dyeItem.feature().location();
        String itemPath = location.path();
        if ("minecraft".equals(location.namespace()) && itemPath.endsWith("_dye")) {
            return dyeRgbByName(itemPath.substring(0, itemPath.length() - "_dye".length()));
        }
        return null;
    }

    private static @Nullable Integer extractRgb(@Nullable JsonElement element, boolean allowDyeNames) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element instanceof JsonObject obj) {
            for (String key : List.of("rgb", "color", "value")) {
                Integer parsed = extractRgb(obj.get(key), false);
                if (parsed != null) {
                    return parsed;
                }
            }
            if (allowDyeNames) {
                for (String key : List.of("color", "dye_color", "id", "name", "dye", "material")) {
                    Integer parsed = extractRgb(obj.get(key), true);
                    if (parsed != null) {
                        return parsed;
                    }
                }
            }
            return null;
        }
        if (!(element instanceof JsonPrimitive primitive)) {
            return null;
        }
        if (primitive.isNumber()) {
            int value = primitive.getAsInt();
            return allowDyeNames && value >= 0 && value < DYE_RGB.length ? DYE_RGB[value] : value;
        }
        if (!primitive.isString()) {
            return null;
        }
        String raw = primitive.getAsString();
        if (raw.startsWith("#") || raw.startsWith("0x") || raw.startsWith("0X")) {
            return MinecraftLoaderSupport.tryOrNull(() -> Color.parse(raw).rgb());
        }
        return allowDyeNames ? dyeRgbByName(raw.indexOf(':') >= 0 ? MinecraftLoaderSupport.parseLocation(raw).path() : raw) : null;
    }

    private static @Nullable Integer dyeRgbByName(@NotNull String rawName) {
        int index = DYE_NAMES.indexOf(rawName.toLowerCase(Locale.ROOT));
        return index >= 0 ? DYE_RGB[index] : null;
    }

    private static @Nullable String resolveTrimMaterial(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull ItemUnit addition) {
        Feature.Identity<DataBase<?>> providesData = MinecraftLoaderSupport.resolveData(nexo, platform, PROVIDES_TRIM_MATERIAL);
        if (providesData.isPresent()) {
            JsonElement json = MinecraftLoaderSupport.getDataJson(addition, providesData);
            String rawMaterial = json instanceof JsonPrimitive primitive && primitive.isString()
                    ? primitive.getAsString()
                    : (json instanceof JsonObject obj ? MinecraftLoaderSupport.optStr(obj, "material", "trim_material", "asset_name", "id", "name") : null);
            if (rawMaterial != null) {
                return MinecraftLoaderSupport.parseLocation(rawMaterial).toString();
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
        return materialPath != null ? Location.of("minecraft", materialPath).toString() : null;
    }

    private record ComponentPredicate(@NotNull Feature.Identity<DataBase<?>> data, @Nullable Object value, @Nullable List<Location> potions) {}

}
