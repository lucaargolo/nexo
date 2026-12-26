package dev.lucaargolo.nexo.feature.recipe;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.recipe.CuttingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmithingRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.recipe.MinecraftRecipeUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

public final class MinecraftRecipe extends RecipeBase {

    private static final Feature.Tag BLASTING_TAG = new Feature.Tag(Location.of("minecraft", "blasting"));
    private static final Feature.Tag SMOKING_TAG = new Feature.Tag(Location.of("minecraft", "smoking"));
    private static final Feature.Tag CAMPFIRE_TAG = new Feature.Tag(Location.of("minecraft", "campfire_cooking"));

    private static volatile @Nullable NexoMinecraft activeNexo;
    private static volatile @Nullable Holder<RecipeType<?>> customRecipeType;
    private static volatile @Nullable Holder<RecipeSerializer<?>> recipeSerializer;

    private static final Map<RecipeHolder<?>, MinecraftRecipe> WRAPPED_CACHE = Collections.synchronizedMap(new WeakHashMap<>());

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull RecipeHolder<?> holder;
    private final @NotNull List<@NotNull Tag> tags;

    private MinecraftRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeHolder<?> holder) {
        super(() -> uncraftRole(holder.value()));
        this.nexo = nexo;
        this.holder = holder;
        ResourceLocation typeId = BuiltInRegistries.RECIPE_TYPE.getKey(holder.value().getType());
        this.tags = typeId != null ? List.of(new Tag(NexoMinecraft.id(typeId))) : List.of();
        MinecraftFeature.RECIPE.identify(nexo, this, NexoMinecraft.id(holder.id()), true);
    }

    public static void init(@NotNull NexoMinecraft nexo) {
        activeNexo = nexo;
        ResourceLocation id = NexoMinecraft.rl(Location.of(Nexo.MOD_ID, "recipe"));
        customRecipeType = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.RECIPE_TYPE, id, () -> new RecipeType<NexoBridgedRecipe<?>>() {
            @Override
            public String toString() {
                return id.toString();
            }
        });
        recipeSerializer = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.RECIPE_SERIALIZER, id, NexoRecipeSerializer::new);
    }

    private static @NotNull RecipeType<?> customRecipeType() {
        return Objects.requireNonNull(customRecipeType, "Nexo recipe type is not initialized").value();
    }

    private static @NotNull RecipeSerializer<?> recipeSerializer() {
        return Objects.requireNonNull(recipeSerializer, "Nexo recipe serializer is not initialized").value();
    }

    public static @NotNull RecipeBase register(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
        return recipe;
    }

    public static @NotNull RecipeBase wrap(@NotNull NexoMinecraft nexo, @NotNull RecipeHolder<?> holder) {
        if (holder.value() instanceof NexoBridgedRecipe<?> bridged) {
            return bridged.nexoRecipe();
        }
        return WRAPPED_CACHE.computeIfAbsent(holder, h -> new MinecraftRecipe(nexo, h));
    }

    public @NotNull RecipeHolder<?> holder() {
        return this.holder;
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

    @Override
    public boolean matches(@NotNull RecipeUnit recipe, @Nullable WorldUnit world) {
        Level level = levelOf(world);
        Recipe<?> mcRecipe = this.holder.value();
        if (mcRecipe instanceof CraftingRecipe craftingRecipe) {
            GridExtraction grid = extractGrid(recipe);
            return grid != null && craftingRecipe.matches(grid.input(), level);
        }
        if (mcRecipe instanceof AbstractCookingRecipe cookingRecipe) {
            SingleExtraction single = extractSingle(recipe);
            return single != null && cookingRecipe.matches(single.input(), level);
        }
        if (mcRecipe instanceof StonecutterRecipe stonecutterRecipe) {
            SingleExtraction single = extractSingle(recipe);
            return single != null && stonecutterRecipe.matches(single.input(), level);
        }
        if (mcRecipe instanceof SmithingRecipe smithingRecipe) {
            SmithingExtraction smithing = extractSmithing(recipe);
            return smithing != null && smithingRecipe.matches(smithing.input(), level);
        }
        return false;
    }

    @Override
    public boolean craft(@NotNull RecipeUnit recipe, @Nullable WorldUnit world, boolean simulate) {
        Level level = levelOf(world);
        HolderLookup.Provider registries = level != null ? level.registryAccess() : this.nexo.getRegistryHandler().access();
        Recipe<?> mcRecipe = this.holder.value();

        if (mcRecipe instanceof CraftingRecipe craftingRecipe) {
            GridExtraction grid = extractGrid(recipe);
            if (grid == null || !craftingRecipe.matches(grid.input(), level)) {
                return false;
            }
            ItemStack result = craftingRecipe.assemble(grid.input(), registries);
            if (result.isEmpty()) {
                return false;
            }
            Vault<ItemUnit> outputVault = findOutputVault(recipe, grid.key());
            if (outputVault == null) {
                return false;
            }
            ItemUnit resultUnit = this.nexo.stackToUnit(result.copy());
            if (outputVault.insert(resultUnit, result.getCount(), true) < result.getCount()) {
                return false;
            }
            if (!simulate) {
                NonNullList<ItemStack> remainders = craftingRecipe.getRemainingItems(grid.input());
                outputVault.insert(resultUnit, result.getCount(), false);
                Vault.Slotted<ItemUnit> inputVault = grid.vault();
                for (int i = 0; i < grid.slotIndices().length; i++) {
                    int slot = grid.slotIndices()[i];
                    ItemUnit current = inputVault.get(slot);
                    if (!inputVault.isEmpty(slot)) {
                        inputVault.extract(slot, current, 1, false);
                    }
                    ItemStack remainder = i < remainders.size() ? remainders.get(i) : ItemStack.EMPTY;
                    if (!remainder.isEmpty()) {
                        ItemUnit remainderUnit = this.nexo.stackToUnit(remainder.copy());
                        if (inputVault.isEmpty(slot) && inputVault.canInsert(slot, remainderUnit)) {
                            inputVault.insert(slot, remainderUnit, remainder.getCount(), false);
                        } else {
                            int inserted = inputVault.insert(remainderUnit, remainder.getCount(), false);
                            int leftover = remainder.getCount() - inserted;
                            if (leftover > 0) {
                                outputVault.insert(remainderUnit, leftover, false);
                            }
                        }
                    }
                }
            }
            return true;
        }

        if (mcRecipe instanceof AbstractCookingRecipe cookingRecipe) {
            return craftSingle(recipe, level, registries, cookingRecipe, simulate);
        }

        if (mcRecipe instanceof StonecutterRecipe stonecutterRecipe) {
            return craftSingle(recipe, level, registries, stonecutterRecipe, simulate);
        }

        if (mcRecipe instanceof SmithingRecipe smithingRecipe) {
            SmithingExtraction smithing = extractSmithing(recipe);
            if (smithing == null || !smithingRecipe.matches(smithing.input(), level)) {
                return false;
            }
            ItemStack result = smithingRecipe.assemble(smithing.input(), registries);
            if (result.isEmpty()) {
                return false;
            }
            Vault<ItemUnit> outputVault = findOutputVault(recipe, smithing.excludeKeys());
            if (outputVault == null) {
                return false;
            }
            ItemUnit resultUnit = this.nexo.stackToUnit(result.copy());
            if (outputVault.insert(resultUnit, result.getCount(), true) < result.getCount()) {
                return false;
            }
            if (!simulate) {
                outputVault.insert(resultUnit, result.getCount(), false);
                for (SlotRef ref : smithing.slots()) {
                    if (ref != null && !ref.vault().isEmpty(ref.slot())) {
                        ref.vault().extract(ref.slot(), ref.vault().get(ref.slot()), 1, false);
                    }
                }
            }
            return true;
        }

        return false;
    }

    private boolean craftSingle(
            @NotNull RecipeUnit recipe,
            @Nullable Level level,
            @NotNull HolderLookup.Provider registries,
            @NotNull Recipe<SingleRecipeInput> mcRecipe,
            boolean simulate
    ) {
        SingleExtraction single = extractSingle(recipe);
        if (single == null || !mcRecipe.matches(single.input(), level)) {
            return false;
        }
        ItemStack result = mcRecipe.assemble(single.input(), registries);
        if (result.isEmpty()) {
            return false;
        }
        Vault<ItemUnit> outputVault = findOutputVault(recipe, single.key());
        if (outputVault == null) {
            return false;
        }
        ItemUnit resultUnit = this.nexo.stackToUnit(result.copy());
        if (outputVault.insert(resultUnit, result.getCount(), true) < result.getCount()) {
            return false;
        }
        if (!simulate) {
            outputVault.insert(resultUnit, result.getCount(), false);
            if (single.vault() instanceof Vault.Slotted<ItemUnit> slotted && single.slot() >= 0) {
                slotted.extract(single.slot(), slotted.get(single.slot()), 1, false);
            } else {
                single.vault().extract(single.unit(), 1, false);
            }
        }
        return true;
    }

    public static @NotNull InjectionResult inject(
            @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType,
            @NotNull Map<ResourceLocation, RecipeHolder<?>> byName
    ) {
        NexoMinecraft nexo = activeNexo;
        if (nexo == null || customRecipeType == null || recipeSerializer == null) {
            return new InjectionResult(byType, byName);
        }
        Collection<RecipeBase> registered = MinecraftFeature.RECIPE.values();
        if (registered.isEmpty()) {
            return new InjectionResult(byType, byName);
        }

        ImmutableMultimap.Builder<RecipeType<?>, RecipeHolder<?>> typeBuilder = ImmutableMultimap.builder();
        typeBuilder.putAll(byType);
        Map<ResourceLocation, RecipeHolder<?>> nameBuilder = new LinkedHashMap<>(byName);

        for (RecipeBase recipe : registered) {
            if (MinecraftFeature.isMinecraft(recipe)) {
                continue;
            }
            ResourceLocation id = NexoMinecraft.rl(recipe.location());
            if (nameBuilder.containsKey(id)) {
                continue;
            }
            RecipeHolder<?> holder = bridge(nexo, recipe);
            typeBuilder.put(holder.value().getType(), holder);
            nameBuilder.put(id, holder);
        }

        return new InjectionResult(typeBuilder.build(), Collections.unmodifiableMap(nameBuilder));
    }

    public static @NotNull RecipeHolder<?> bridge(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
        ResourceLocation id = NexoMinecraft.rl(recipe.location());
        NexoBridgedRecipe<?> bridged = createBridgedRecipe(nexo, recipe);
        return new RecipeHolder<>(id, bridged);
    }

    private static @NotNull NexoBridgedRecipe<?> createBridgedRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
        if (recipe.has(ShapedCraftingRole.class) || recipe.has(ShapelessCraftingRole.class)) {
            return new NexoCraftingRecipe(nexo, recipe);
        }
        if (recipe.has(SmeltingRole.class)) {
            SmeltingRole smelting = recipe.get(SmeltingRole.class);
            if (recipe.is(BLASTING_TAG)) {
                return new NexoBlastingRecipe(nexo, recipe, smelting.duration());
            }
            if (recipe.is(SMOKING_TAG)) {
                return new NexoSmokingRecipe(nexo, recipe, smelting.duration());
            }
            if (recipe.is(CAMPFIRE_TAG)) {
                return new NexoCampfireRecipe(nexo, recipe, smelting.duration());
            }
            return new NexoSmeltingRecipe(nexo, recipe, smelting.duration());
        }
        if (recipe.has(CuttingRole.class)) {
            return new NexoCuttingRecipe(nexo, recipe);
        }
        if (recipe.has(SmithingRole.class)) {
            return new NexoSmithingRecipe(nexo, recipe);
        }
        return new NexoGenericRecipe(nexo, recipe);
    }

    private static @Nullable Role uncraftRole(@NotNull Recipe<?> recipe) {
        if (recipe instanceof ShapedRecipe shaped) {
            return new ShapedCraftingRole(shaped.getWidth(), shaped.getHeight(), true);
        }
        if (recipe instanceof ShapelessRecipe) {
            return new ShapelessCraftingRole();
        }
        if (recipe instanceof AbstractCookingRecipe cooking) {
            return new SmeltingRole(cooking.getCookingTime());
        }
        if (recipe instanceof StonecutterRecipe) {
            return new CuttingRole();
        }
        if (recipe instanceof SmithingRecipe) {
            return new SmithingRole();
        }
        return null;
    }

    private static @Nullable Level levelOf(@Nullable WorldUnit world) {
        return world instanceof MinecraftWorldUnit mcWorld ? mcWorld.get() : null;
    }

    private static @NotNull ItemStack toStack(@Nullable ItemUnit unit) {
        if (unit instanceof MinecraftItemUnit mcItem) {
            return mcItem.get().copy();
        }
        return ItemStack.EMPTY;
    }

    private static @NotNull Map<String, Vault<ItemUnit>> itemVaults(@NotNull VaultProvider provider) {
        Map<String, Vault<ItemUnit>> vaults = new LinkedHashMap<>();
        for (String key : provider.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = provider.vault(ItemUnit.class, key);
            if (vault != null) {
                vaults.put(key, vault);
            }
        }
        return vaults;
    }

    private static @Nullable GridExtraction extractGrid(@NotNull VaultProvider provider) {
        Map<String, Vault<ItemUnit>> vaults = itemVaults(provider);
        for (Map.Entry<String, Vault<ItemUnit>> entry : vaults.entrySet()) {
            if (entry.getValue() instanceof Vault.Grid<ItemUnit> grid) {
                int w = grid.width();
                int h = grid.height();
                List<ItemStack> stacks = new ArrayList<>(w * h);
                int[] indices = new int[w * h];
                for (int i = 0; i < w * h; i++) {
                    stacks.add(toStack(grid.get(i)));
                    indices[i] = i;
                }
                return new GridExtraction(entry.getKey(), grid, CraftingInput.of(w, h, stacks), indices);
            }
        }
        for (Map.Entry<String, Vault<ItemUnit>> entry : vaults.entrySet()) {
            if (entry.getValue() instanceof Vault.Slotted<ItemUnit> slotted && slotted.slots() > 0) {
                int count = slotted.slots();
                int side = (int) Math.ceil(Math.sqrt(count));
                List<ItemStack> stacks = new ArrayList<>(side * side);
                int[] indices = new int[count];
                for (int i = 0; i < side * side; i++) {
                    if (i < count) {
                        stacks.add(toStack(slotted.get(i)));
                        indices[i] = i;
                    } else {
                        stacks.add(ItemStack.EMPTY);
                    }
                }
                return new GridExtraction(entry.getKey(), slotted, CraftingInput.of(side, side, stacks), indices);
            }
        }
        return null;
    }

    private static @Nullable SingleExtraction extractSingle(@NotNull VaultProvider provider) {
        for (Map.Entry<String, Vault<ItemUnit>> entry : itemVaults(provider).entrySet()) {
            Vault<ItemUnit> vault = entry.getValue();
            if (vault instanceof Vault.Slotted<ItemUnit> slotted) {
                for (int i = 0; i < slotted.slots(); i++) {
                    if (!slotted.isEmpty(i)) {
                        ItemUnit unit = slotted.get(i);
                        ItemStack stack = toStack(unit);
                        if (!stack.isEmpty()) {
                            return new SingleExtraction(entry.getKey(), vault, i, unit, new SingleRecipeInput(stack));
                        }
                    }
                }
            } else {
                for (ItemUnit unit : vault) {
                    ItemStack stack = toStack(unit);
                    if (!stack.isEmpty()) {
                        return new SingleExtraction(entry.getKey(), vault, -1, unit, new SingleRecipeInput(stack));
                    }
                }
            }
        }
        return null;
    }

    private static @Nullable SmithingExtraction extractSmithing(@NotNull VaultProvider provider) {
        List<SlotRef> refs = new ArrayList<>(3);
        List<String> used = new ArrayList<>();
        for (Map.Entry<String, Vault<ItemUnit>> entry : itemVaults(provider).entrySet()) {
            if (entry.getValue() instanceof Vault.Slotted<ItemUnit> slotted) {
                if (slotted.slots() >= 3 && refs.isEmpty()) {
                    refs.add(new SlotRef(slotted, 0));
                    refs.add(new SlotRef(slotted, 1));
                    refs.add(new SlotRef(slotted, 2));
                    used.add(entry.getKey());
                    break;
                }
                for (int i = 0; i < slotted.slots() && refs.size() < 3; i++) {
                    refs.add(new SlotRef(slotted, i));
                }
                used.add(entry.getKey());
                if (refs.size() >= 3) {
                    break;
                }
            }
        }
        if (refs.size() < 3) {
            return null;
        }
        ItemStack template = toStack(refs.get(0).vault().get(refs.get(0).slot()));
        ItemStack base = toStack(refs.get(1).vault().get(refs.get(1).slot()));
        ItemStack addition = toStack(refs.get(2).vault().get(refs.get(2).slot()));
        return new SmithingExtraction(refs, used, new SmithingRecipeInput(template, base, addition));
    }

    private static @Nullable Vault<ItemUnit> findOutputVault(@NotNull VaultProvider provider, @NotNull String excludeKey) {
        return findOutputVault(provider, List.of(excludeKey));
    }

    private static @Nullable Vault<ItemUnit> findOutputVault(@NotNull VaultProvider provider, @NotNull List<String> excludeKeys) {
        Map<String, Vault<ItemUnit>> vaults = itemVaults(provider);
        for (Map.Entry<String, Vault<ItemUnit>> entry : vaults.entrySet()) {
            if (!excludeKeys.contains(entry.getKey()) && entry.getValue().canInsert()) {
                return entry.getValue();
            }
        }
        for (Vault<ItemUnit> vault : vaults.values()) {
            if (vault.canInsert()) {
                return vault;
            }
        }
        return null;
    }

    private record GridExtraction(@NotNull String key, @NotNull Vault.Slotted<ItemUnit> vault, @NotNull CraftingInput input, int @NotNull [] slotIndices) {
    }

    private record SingleExtraction(@NotNull String key, @NotNull Vault<ItemUnit> vault, int slot, @NotNull ItemUnit unit, @NotNull SingleRecipeInput input) {
    }

    private record SlotRef(@NotNull Vault.Slotted<ItemUnit> vault, int slot) {
    }

    private record SmithingExtraction(@NotNull List<SlotRef> slots, @NotNull List<String> excludeKeys, @NotNull SmithingRecipeInput input) {
    }

    public record InjectionResult(
            @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType,
            @NotNull Map<ResourceLocation, RecipeHolder<?>> byName
    ) {
    }

    private static final class SimpleItemArrayVault implements Vault.Grid<ItemUnit> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull ItemUnit empty;
        private final @NotNull ItemStack[] stacks;
        private final int width;
        private final int height;

        private SimpleItemArrayVault(@NotNull NexoMinecraft nexo, int width, int height, @NotNull ItemStack[] stacks) {
            this.nexo = nexo;
            this.empty = nexo.stackToUnit(ItemStack.EMPTY);
            this.width = width;
            this.height = height;
            this.stacks = stacks;
        }

        private static @NotNull SimpleItemArrayVault single(@NotNull NexoMinecraft nexo, @NotNull ItemStack stack) {
            return new SimpleItemArrayVault(nexo, 1, 1, new ItemStack[]{stack.copy()});
        }

        private static @NotNull SimpleItemArrayVault fromGrid(@NotNull NexoMinecraft nexo, @NotNull CraftingInput input) {
            int w = Math.max(1, input.width());
            int h = Math.max(1, input.height());
            ItemStack[] stacks = new ItemStack[w * h];
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    ItemStack stack = (x < input.width() && y < input.height()) ? input.getItem(x, y) : ItemStack.EMPTY;
                    stacks[y * w + x] = stack.copy();
                }
            }
            return new SimpleItemArrayVault(nexo, w, h, stacks);
        }

        private static @NotNull SimpleItemArrayVault fromSmithing(@NotNull NexoMinecraft nexo, @NotNull SmithingRecipeInput input) {
            return new SimpleItemArrayVault(nexo, 3, 1, new ItemStack[]{
                    input.template().copy(),
                    input.base().copy(),
                    input.addition().copy()
            });
        }

        @Override
        public int width() {
            return this.width;
        }

        @Override
        public int height() {
            return this.height;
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
        public @NotNull ItemUnit get(int slot) {
            Objects.checkIndex(slot, this.stacks.length);
            ItemStack stack = this.stacks[slot];
            return stack.isEmpty() ? this.empty : this.nexo.stackToUnit(stack.copy());
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, this.stacks.length);
            ItemUnit previous = this.get(slot);
            this.stacks[slot] = toStack(value);
            return previous;
        }

        private @NotNull ItemStack raw(int slot) {
            return this.stacks[slot];
        }

    }

    private static final class SimpleVaultProvider implements VaultProvider {

        private final @NotNull Map<@NotNull String, Vault<ItemUnit>> itemVaults;

        private SimpleVaultProvider(@NotNull Vault<ItemUnit> input, @NotNull Vault<ItemUnit> output) {
            Map<String, Vault<ItemUnit>> map = new LinkedHashMap<>();
            map.put("input", input);
            map.put("output", output);
            this.itemVaults = Collections.unmodifiableMap(map);
        }

        @Override
        public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
            return type == ItemUnit.class ? this.itemVaults.keySet() : Set.of();
        }

        @Override
        @SuppressWarnings("unchecked")
        public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
            if (type != ItemUnit.class) {
                return null;
            }
            return (Vault<U>) this.itemVaults.get(key);
        }

    }

    public interface NexoBridgedRecipe<I extends RecipeInput> extends Recipe<I> {

        @NotNull RecipeBase nexoRecipe();

    }

    private static final class NexoRecipeSerializer implements RecipeSerializer<NexoBridgedRecipe<?>> {

        private static final MapCodec<NexoBridgedRecipe<?>> CODEC = ResourceLocation.CODEC.fieldOf("recipe").flatXmap(
                id -> {
                    NexoMinecraft nexo = activeNexo;
                    if (nexo == null) {
                        return DataResult.error(() -> "Nexo is not initialized");
                    }
                    RecipeBase recipe = MinecraftFeature.RECIPE.lookup(NexoMinecraft.id(id));
                    if (recipe == null) {
                        return DataResult.error(() -> "Unknown Nexo recipe: " + id);
                    }
                    return DataResult.success(createBridgedRecipe(nexo, recipe));
                },
                bridged -> DataResult.success(NexoMinecraft.rl(bridged.nexoRecipe().location()))
        );

        private static final StreamCodec<RegistryFriendlyByteBuf, NexoBridgedRecipe<?>> STREAM_CODEC = StreamCodec.composite(
                ResourceLocation.STREAM_CODEC,
                bridged -> NexoMinecraft.rl(bridged.nexoRecipe().location()),
                id -> {
                    NexoMinecraft nexo = Objects.requireNonNull(activeNexo, "Nexo is not initialized");
                    RecipeBase recipe = MinecraftFeature.RECIPE.lookup(NexoMinecraft.id(id));
                    if (recipe == null) {
                        throw new IllegalStateException("Unknown Nexo recipe synced from server: " + id);
                    }
                    return createBridgedRecipe(nexo, recipe);
                }
        );

        @Override
        public @NotNull MapCodec<NexoBridgedRecipe<?>> codec() {
            return CODEC;
        }

        @Override
        public @NotNull StreamCodec<RegistryFriendlyByteBuf, NexoBridgedRecipe<?>> streamCodec() {
            return STREAM_CODEC;
        }

    }

    private static boolean evalMatches(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, @NotNull SimpleItemArrayVault inputVault, @Nullable Level level) {
        SimpleItemArrayVault outputVault = SimpleItemArrayVault.single(nexo, ItemStack.EMPTY);
        WorldUnit world = level != null ? nexo.levelToUnit(level) : null;
        RecipeUnit unit = new MinecraftRecipeUnit(nexo, recipe, recipe.role(), world, new SimpleVaultProvider(inputVault, outputVault));
        return recipe.matches(unit, world);
    }

    private static @NotNull ItemStack evalAssemble(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, @NotNull SimpleItemArrayVault inputVault, @Nullable Level level) {
        SimpleItemArrayVault outputVault = SimpleItemArrayVault.single(nexo, ItemStack.EMPTY);
        WorldUnit world = level != null ? nexo.levelToUnit(level) : null;
        RecipeUnit unit = new MinecraftRecipeUnit(nexo, recipe, recipe.role(), world, new SimpleVaultProvider(inputVault, outputVault));
        if (!recipe.craft(unit, world, false)) {
            return ItemStack.EMPTY;
        }
        return outputVault.raw(0).copy();
    }

    private static @NotNull NonNullList<ItemStack> evalRemainders(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, @NotNull CraftingInput input) {
        SimpleItemArrayVault inputVault = SimpleItemArrayVault.fromGrid(nexo, input);
        SimpleItemArrayVault outputVault = SimpleItemArrayVault.single(nexo, ItemStack.EMPTY);
        RecipeUnit unit = new MinecraftRecipeUnit(nexo, recipe, recipe.role(), null, new SimpleVaultProvider(inputVault, outputVault));
        NonNullList<ItemStack> remainders = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        if (!recipe.craft(unit, null, false)) {
            return remainders;
        }
        for (int i = 0; i < input.size(); i++) {
            ItemStack original = input.getItem(i);
            ItemStack after = inputVault.raw(i);
            if (!after.isEmpty() && !ItemStack.isSameItemSameComponents(original, after)) {
                remainders.set(i, after.copy());
            } else if (!original.isEmpty() && !after.isEmpty()
                    && ItemStack.isSameItemSameComponents(original, after)
                    && after.getCount() >= original.getCount()) {
                remainders.set(i, after.copyWithCount(1));
            }
        }
        return remainders;
    }

    private static final class NexoCraftingRecipe extends CustomRecipe implements NexoBridgedRecipe<CraftingInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoCraftingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
            super(CraftingBookCategory.MISC);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull CraftingInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.fromGrid(this.nexo, input), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull CraftingInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.fromGrid(this.nexo, input), null);
        }

        @Override
        public @NotNull NonNullList<ItemStack> getRemainingItems(@NotNull CraftingInput input) {
            return evalRemainders(this.nexo, this.recipe, input);
        }

        @Override
        public boolean canCraftInDimensions(int width, int height) {
            if (this.recipe.has(ShapedCraftingRole.class)) {
                ShapedCraftingRole shaped = this.recipe.get(ShapedCraftingRole.class);
                return width >= shaped.width() && height >= shaped.height();
            }
            return true;
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoSmeltingRecipe extends SmeltingRecipe implements NexoBridgedRecipe<SingleRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoSmeltingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, int cookingTime) {
            super("", CookingBookCategory.MISC, Ingredient.EMPTY, ItemStack.EMPTY, 0.0F, cookingTime);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull SingleRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SingleRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), null);
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoBlastingRecipe extends BlastingRecipe implements NexoBridgedRecipe<SingleRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoBlastingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, int cookingTime) {
            super("", CookingBookCategory.MISC, Ingredient.EMPTY, ItemStack.EMPTY, 0.0F, cookingTime);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull SingleRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SingleRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), null);
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoSmokingRecipe extends SmokingRecipe implements NexoBridgedRecipe<SingleRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoSmokingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, int cookingTime) {
            super("", CookingBookCategory.MISC, Ingredient.EMPTY, ItemStack.EMPTY, 0.0F, cookingTime);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull SingleRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SingleRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), null);
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoCampfireRecipe extends CampfireCookingRecipe implements NexoBridgedRecipe<SingleRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoCampfireRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe, int cookingTime) {
            super("", CookingBookCategory.MISC, Ingredient.EMPTY, ItemStack.EMPTY, 0.0F, cookingTime);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull SingleRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SingleRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), null);
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoCuttingRecipe extends StonecutterRecipe implements NexoBridgedRecipe<SingleRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoCuttingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
            super("", Ingredient.EMPTY, ItemStack.EMPTY);
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull SingleRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SingleRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.single(this.nexo, input.item()), null);
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoSmithingRecipe implements SmithingRecipe, NexoBridgedRecipe<SmithingRecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoSmithingRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean isTemplateIngredient(@NotNull ItemStack stack) {
            return !stack.isEmpty();
        }

        @Override
        public boolean isBaseIngredient(@NotNull ItemStack stack) {
            return !stack.isEmpty();
        }

        @Override
        public boolean isAdditionIngredient(@NotNull ItemStack stack) {
            return !stack.isEmpty();
        }

        @Override
        public boolean matches(@NotNull SmithingRecipeInput input, @NotNull Level level) {
            return evalMatches(this.nexo, this.recipe, SimpleItemArrayVault.fromSmithing(this.nexo, input), level);
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull SmithingRecipeInput input, @NotNull HolderLookup.Provider registries) {
            return evalAssemble(this.nexo, this.recipe, SimpleItemArrayVault.fromSmithing(this.nexo, input), null);
        }

        @Override
        public @NotNull ItemStack getResultItem(@NotNull HolderLookup.Provider registries) {
            return ItemStack.EMPTY;
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

    }

    private static final class NexoGenericRecipe implements NexoBridgedRecipe<RecipeInput> {

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull RecipeBase recipe;

        private NexoGenericRecipe(@NotNull NexoMinecraft nexo, @NotNull RecipeBase recipe) {
            this.nexo = nexo;
            this.recipe = recipe;
        }

        @Override
        public @NotNull RecipeBase nexoRecipe() {
            return this.recipe;
        }

        @Override
        public boolean matches(@NotNull RecipeInput input, @NotNull Level level) {
            return false;
        }

        @Override
        public @NotNull ItemStack assemble(@NotNull RecipeInput input, @NotNull HolderLookup.Provider registries) {
            return ItemStack.EMPTY;
        }

        @Override
        public boolean canCraftInDimensions(int width, int height) {
            return true;
        }

        @Override
        public @NotNull ItemStack getResultItem(@NotNull HolderLookup.Provider registries) {
            return ItemStack.EMPTY;
        }

        @Override
        public @NotNull RecipeSerializer<?> getSerializer() {
            return recipeSerializer();
        }

        @Override
        public @NotNull RecipeType<?> getType() {
            return customRecipeType();
        }

    }

}
