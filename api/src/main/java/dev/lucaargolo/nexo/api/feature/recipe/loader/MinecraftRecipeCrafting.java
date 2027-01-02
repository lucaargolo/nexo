package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport;
import dev.lucaargolo.nexo.api.platform.MinecraftLoaderSupport.ComponentPatch;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

final class MinecraftRecipeCrafting {

    private MinecraftRecipeCrafting() {}

    static boolean matchesShaped(@NotNull RecipeUnit recipe, @NotNull List<@Nullable Ingredient<ItemUnit>> pattern, int width, int height) {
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

    static boolean craftShaped(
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
        ItemUnit crafted = createResult(nexo, result, null, result.count());
        return craftSlots(nexo, grid, output, nonEmptySlots(grid), true, crafted, result.count(), simulate);
    }

    static boolean matchesShapeless(@NotNull RecipeUnit recipe, @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        return input != null && findShapelessMatch(input, ingredients) != null;
    }

    static boolean craftShapeless(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        int[] matched = input != null ? findShapelessMatch(input, ingredients) : null;
        if (input == null || output == null || matched == null) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, null, result.count());
        return craftSlots(nexo, input, output, matched, true, crafted, result.count(), simulate);
    }

    static boolean matchesTransmuteOrDye(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> target,
            @NotNull Ingredient<ItemUnit> material,
            int minMaterialCount,
            int maxMaterialCount,
            boolean addMaterialCountToResult,
            @NotNull ResultSpec result,
            boolean isDye
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        int[] matched = input != null ? findTransmuteMatch(input, target, material, minMaterialCount, maxMaterialCount) : null;
        if (input == null || matched == null) {
            return false;
        }
        if (isDye) {
            return true;
        }
        int resultCount = addMaterialCountToResult ? result.count() + (matched.length - 1) : result.count();
        if (resultCount != 1) {
            return true;
        }
        ItemUnit source = input.get(matched[0]);
        ItemUnit crafted = createResult(nexo, result, source, resultCount);
        return crafted == null || !sameItemAndData(crafted, source);
    }

    static boolean craftTransmuteOrDye(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> target,
            @NotNull Ingredient<ItemUnit> material,
            int minMaterialCount,
            int maxMaterialCount,
            boolean addMaterialCountToResult,
            @NotNull ResultSpec result,
            boolean isDye,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        int[] matched = input != null ? findTransmuteMatch(input, target, material, minMaterialCount, maxMaterialCount) : null;
        if (input == null || output == null || matched == null) {
            return false;
        }
        int resultCount = addMaterialCountToResult ? result.count() + (matched.length - 1) : result.count();
        ItemUnit original = input.get(matched[0]);
        ItemUnit crafted = createResult(nexo, result, original.copy(), resultCount);
        if (crafted == null) {
            return false;
        }
        if (isDye) {
            MinecraftRecipeComponents.applyDyedColor(nexo, platform, original, input, matched, crafted);
        } else if (resultCount == 1 && sameItemAndData(crafted, original)) {
            return false;
        }
        return craftSlots(nexo, input, output, matched, true, crafted, resultCount, simulate);
    }

    static boolean matchesImbue(@NotNull RecipeUnit recipe, @NotNull Ingredient<ItemUnit> source, @NotNull Ingredient<ItemUnit> material) {
        Vault.Grid<ItemUnit> grid = findInputGrid(recipe);
        if (grid == null || grid.width() != 3 || grid.height() != 3) {
            return false;
        }
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if (grid.isEmpty(x, y)) {
                    return false;
                }
                Ingredient<ItemUnit> expected = (x == 1 && y == 1) ? source : material;
                if (!expected.test(grid.get(x, y))) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean craftImbue(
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
        MinecraftRecipeComponents.copyPotionContents(nexo, platform, source, crafted);
        crafted = MinecraftLoaderSupport.applyComponentPatches(crafted, result.components());
        return craftSlots(nexo, grid, output, nonEmptySlots(grid), true, crafted, result.count(), simulate);
    }

    static boolean matchesSingle(@NotNull RecipeUnit recipe, @NotNull Ingredient<ItemUnit> ingredient) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        return input != null && findFirstNonEmptySlot(input, ingredient) >= 0;
    }

    static boolean craftSingle(
            @NotNull Nexo nexo,
            @NotNull RecipeUnit recipe,
            @NotNull Ingredient<ItemUnit> ingredient,
            @NotNull ResultSpec result,
            boolean simulate
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        Vault<ItemUnit> output = findOutput(recipe, input);
        int slot = input != null ? findFirstNonEmptySlot(input, ingredient) : -1;
        if (input == null || output == null || slot < 0) {
            return false;
        }
        ItemUnit crafted = createResult(nexo, result, null, result.count());
        return craftSlots(nexo, input, output, new int[]{slot}, false, crafted, result.count(), simulate);
    }

    static boolean matchesSmithing(
            @NotNull RecipeUnit recipe,
            @Nullable Ingredient<ItemUnit> template,
            @Nullable Ingredient<ItemUnit> base,
            @Nullable Ingredient<ItemUnit> addition
    ) {
        Vault.Slotted<ItemUnit> input = findInputSlotted(recipe);
        if (input == null || input.slots() < 3) {
            return false;
        }
        return matchesSlot(input, 0, template) && matchesSlot(input, 1, base) && matchesSlot(input, 2, addition);
    }

    static boolean craftSmithing(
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
        ItemUnit baseCopy = input.isEmpty(1) ? null : input.get(1).copy();
        ItemUnit crafted = result != null ? createResult(nexo, result, baseCopy, result.count()) : baseCopy;
        int count = result != null ? result.count() : 1;
        if (crafted == null) {
            return false;
        }
        if (pattern != null) {
            MinecraftRecipeComponents.applyTrim(nexo, platform, crafted, pattern, input.isEmpty(2) ? null : input.get(2));
        }
        int[] consume = {template != null ? 0 : -1, base != null ? 1 : -1, addition != null ? 2 : -1};
        return craftSlots(nexo, input, output, consume, false, crafted, count, simulate);
    }

    private static boolean craftSlots(
            @NotNull Nexo nexo,
            @NotNull Vault.Slotted<ItemUnit> input,
            @NotNull Vault<ItemUnit> output,
            int @NotNull [] slots,
            boolean placeRemainders,
            @Nullable ItemUnit crafted,
            int count,
            boolean simulate
    ) {
        if (crafted == null || output.insert(crafted, count, true) < count) {
            return false;
        }
        if (!simulate) {
            List<ItemUnit> remainders = placeRemainders ? new ArrayList<>() : null;
            for (int slot : slots) {
                if (slot < 0 || input.isEmpty(slot)) {
                    continue;
                }
                if (remainders != null) {
                    consumeSlot(nexo, input, slot, remainders);
                } else {
                    input.extract(slot, input.get(slot), 1, false);
                }
            }
            if (remainders != null) {
                for (ItemUnit remainder : remainders) {
                    input.insert(remainder, 1, false);
                }
            }
            output.insert(crafted, count, false);
        }
        return true;
    }

    private static void consumeSlot(@NotNull Nexo nexo, @NotNull Vault.Slotted<ItemUnit> vault, int slot, @NotNull List<@NotNull ItemUnit> remainders) {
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

    private static @Nullable ItemUnit createResult(@NotNull Nexo nexo, @NotNull ResultSpec result, @Nullable ItemUnit source, int count) {
        ItemUnit crafted = createResultItem(nexo, result, source, count);
        if (crafted == null) {
            return null;
        }
        if (source != null) {
            crafted = MinecraftLoaderSupport.copyData(source, crafted);
        }
        return MinecraftLoaderSupport.applyComponentPatches(crafted, result.components());
    }

    private static @Nullable ItemUnit createResultItem(@NotNull Nexo nexo, @NotNull ResultSpec result, @Nullable ItemUnit source, int count) {
        Feature.Identity<ItemBase> item = result.item();
        if (item != null) {
            return nexo.units().create(item, count);
        }
        return source != null ? nexo.units().create(source.feature().identity(), count) : null;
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
            if (!Objects.equals(MinecraftLoaderSupport.getData(first, identity), MinecraftLoaderSupport.getData(second, identity))) {
                return false;
            }
        }
        return true;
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
                    expected = pattern.get(py * width + (mirrored ? (width - 1 - px) : px));
                }
                if (expected == null ? !grid.isEmpty(x, y) : (grid.isEmpty(x, y) || !expected.test(grid.get(x, y)))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int @NotNull [] nonEmptySlots(@NotNull Vault.Slotted<ItemUnit> vault) {
        int[] raw = new int[vault.slots()];
        int count = 0;
        for (int i = 0; i < vault.slots(); i++) {
            if (!vault.isEmpty(i)) {
                raw[count++] = i;
            }
        }
        return Arrays.copyOf(raw, count);
    }

    private static int @Nullable [] findShapelessMatch(@NotNull Vault.Slotted<ItemUnit> input, @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients) {
        int[] occupied = nonEmptySlots(input);
        int n = ingredients.size();
        if (occupied.length != n) {
            return null;
        }
        int[] slotToIngredient = new int[n];
        Arrays.fill(slotToIngredient, -1);
        for (int ingIdx = 0; ingIdx < n; ingIdx++) {
            if (!assignIngredient(ingIdx, input, occupied, ingredients, slotToIngredient, new boolean[n])) {
                return null;
            }
        }
        return occupied;
    }

    private static boolean assignIngredient(
            int ingIdx,
            @NotNull Vault.Slotted<ItemUnit> input,
            int @NotNull [] occupied,
            @NotNull List<@NotNull Ingredient<ItemUnit>> ingredients,
            int @NotNull [] slotToIngredient,
            boolean @NotNull [] visited
    ) {
        Ingredient<ItemUnit> ingredient = ingredients.get(ingIdx);
        for (int slotIdx = 0; slotIdx < occupied.length; slotIdx++) {
            if (visited[slotIdx] || !ingredient.test(input.get(occupied[slotIdx]))) {
                continue;
            }
            visited[slotIdx] = true;
            if (slotToIngredient[slotIdx] == -1 || assignIngredient(slotToIngredient[slotIdx], input, occupied, ingredients, slotToIngredient, visited)) {
                slotToIngredient[slotIdx] = ingIdx;
                return true;
            }
        }
        return false;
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
            } else if (material.test(item)) {
                materialSlots.add(slot);
                if (materialSlots.size() > maxMaterialCount) {
                    return null;
                }
            } else {
                return null;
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

    private static int findFirstNonEmptySlot(@NotNull Vault.Slotted<ItemUnit> input, @NotNull Ingredient<ItemUnit> ingredient) {
        for (int i = 0; i < input.slots(); i++) {
            if (!input.isEmpty(i)) {
                return ingredient.test(input.get(i)) ? i : -1;
            }
        }
        return -1;
    }

    private static boolean matchesSlot(@NotNull Vault.Slotted<ItemUnit> input, int slot, @Nullable Ingredient<ItemUnit> expected) {
        return expected == null ? input.isEmpty(slot) : (!input.isEmpty(slot) && expected.test(input.get(slot)));
    }

    private static @Nullable Vault.Grid<ItemUnit> findInputGrid(@NotNull RecipeUnit recipe) {
        return findInput(recipe, Vault.Grid.class) instanceof Vault.Grid<ItemUnit> grid ? grid : null;
    }

    private static @Nullable Vault.Slotted<ItemUnit> findInputSlotted(@NotNull RecipeUnit recipe) {
        return findInput(recipe, Vault.Slotted.class) instanceof Vault.Slotted<ItemUnit> slotted ? slotted : null;
    }

    private static @Nullable Vault<ItemUnit> findInput(@NotNull RecipeUnit recipe, @NotNull Class<?> vaultType) {
        Vault<ItemUnit> direct = recipe.vault(ItemUnit.class, "input");
        if (vaultType.isInstance(direct)) {
            return direct;
        }
        for (String name : recipe.vaults(ItemUnit.class)) {
            if ("output".equals(name)) {
                continue;
            }
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, name);
            if (vaultType.isInstance(vault)) {
                return vault;
            }
        }
        return null;
    }

    private static @Nullable Vault<ItemUnit> findOutput(@NotNull RecipeUnit recipe, @Nullable Vault<ItemUnit> input) {
        return MinecraftLoaderSupport.findOutputVault(recipe, "output", input);
    }

    record ResultSpec(@Nullable Feature.Identity<ItemBase> item, int count, @NotNull List<@NotNull ComponentPatch> components) {}

}
