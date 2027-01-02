package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.ItemData;
import dev.lucaargolo.nexo.api.feature.data.ListData;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.SimpleRecipe;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.DrawCall;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.render.ModelRenderer;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.render.util.CullMode;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.role.recipe.CuttingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmithingRole;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ImageAssertions;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector2i;
import org.joml.Vector3i;

import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

import dev.lucaargolo.nexo.api.feature.test.SimpleTest;

public final class RecipeTest {

    public static final Location CRAFTING_STATION = NexoTestMod.id("crafting_station");
    public static final Location FAST_FURNACE = NexoTestMod.id("fast_furnace");

    public static final Location TEST_INGOT = NexoTestMod.id("recipe_test_ingot");
    public static final Location TEST_NUGGET = NexoTestMod.id("recipe_test_nugget");
    public static final Location TEST_CONTAINER = NexoTestMod.id("recipe_test_container");
    public static final Location TEST_FILLED_CONTAINER = NexoTestMod.id("recipe_test_filled_container");
    public static final Location TEST_CATALYST = NexoTestMod.id("recipe_test_catalyst");

    public static final Feature.Tag MIXING_TAG = new Feature.Tag(NexoTestMod.id("mixing"));

    private RecipeTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<ItemCategoryBase> category) {
        Feature.Tag smeltingTag = Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().smelting());
        Feature.Tag blastingTag = Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().blasting());
        Feature.Tag stonecuttingTag = Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().stonecutting());
        Feature.Tag smithingTag = Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().smithing());
        // Custom portable textures for slots & station GUIs (zero vanilla GUI dependency)
        Location slotTexture = NexoTestMod.id("recipe_slot");
        Location craftingGuiTexture = NexoTestMod.id("crafting_station_gui");
        Location furnaceGuiTexture = NexoTestMod.id("fast_furnace_gui");
        nexo.resources().register(Resource.Type.IMAGE, slotTexture);
        nexo.resources().register(Resource.Type.IMAGE, craftingGuiTexture);
        nexo.resources().register(Resource.Type.IMAGE, furnaceGuiTexture);
        Renderer<Graphics2D, Vault.Slot<?>> customSlotRenderer = (slot, graphics) -> {
            graphics.pushState();
            try {
                drawTexturedRect(graphics, slotTexture, 0.0F, 0.0F, 18.0F, 18.0F, 0.0F, 0.0F, 1.0F, 1.0F);
            } finally {
                graphics.popState();
            }
        };

        // Data definitions for our custom crafting station & fast furnace
        Location itemDataId = NexoTestMod.id("recipe_item_data");
        Location stationGridDataId = NexoTestMod.id("station_grid");
        Location furnaceInputDataId = NexoTestMod.id("furnace_input");
        Location furnaceOutputDataId = NexoTestMod.id("furnace_output");
        Location furnaceProgressDataId = NexoTestMod.id("furnace_progress");
        Location furnaceDurationDataId = NexoTestMod.id("furnace_duration");
        Location furnaceLitDataId = NexoTestMod.id("furnace_lit");
        Location recipeCounterDataId = NexoTestMod.id("recipe_counter");
        Feature.Identity<ItemData> itemData = nexo.features().register(Feature.Type.DATA, itemDataId, (id, policy) -> new ItemData(id));
        Feature.Identity<ListData<ItemUnit>> stationGridData = nexo.features().register(Feature.Type.DATA, stationGridDataId, (id, policy) -> DataBase.list(id, itemData));
        Feature.Identity<ListData<ItemUnit>> furnaceInputData = nexo.features().register(Feature.Type.DATA, furnaceInputDataId, (id, policy) -> DataBase.list(id, itemData));
        Feature.Identity<ListData<ItemUnit>> furnaceOutputData = nexo.features().register(Feature.Type.DATA, furnaceOutputDataId, (id, policy) -> DataBase.list(id, itemData));
        Feature.Identity<IntegerData> furnaceProgressData = nexo.features().register(Feature.Type.DATA, furnaceProgressDataId, (id, policy) -> new IntegerData(id, 0));
        Feature.Identity<IntegerData> furnaceDurationData = nexo.features().register(Feature.Type.DATA, furnaceDurationDataId, (id, policy) -> new IntegerData(id, 0));
        Feature.Identity<BooleanData> furnaceLitData = nexo.features().register(Feature.Type.DATA, furnaceLitDataId, (id, policy) -> new BooleanData(id, false));
        Feature.Identity<IntegerData> recipeCounterData = nexo.features().register(Feature.Type.DATA, recipeCounterDataId, (id, policy) -> new IntegerData(id, 42));

        // Portable test items reusing existing test models
        Resource<Model> itemModelA = ModelTestHelper.model(nexo, NexoTestMod.id("models/item_custom.json"));
        Resource<Model> itemModelB = ModelTestHelper.model(nexo, NexoTestMod.id("models/item_custom_rotated.json"));
        Resource<Model> blockModelA = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));
        Resource<Model> blockModelB = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom_rotated.json"));
        Resource<Model> craftingStationModel = nexo.platform().is("minecraft")
                ? TestAssertions.assertNotNull(nexo.minecraft().v1211().models().block().craftingTable(), "Missing block/crafting_table model")
                : blockModelA;
        Resource<Model> furnaceOffModel = nexo.platform().is("minecraft")
                ? TestAssertions.assertNotNull(nexo.minecraft().v1211().models().block().furnace(), "Missing block/furnace model")
                : blockModelB;
        Resource<Model> furnaceOnModel = nexo.platform().is("minecraft")
                ? TestAssertions.assertNotNull(nexo.minecraft().v1211().models().block().furnaceOn(), "Missing block/furnace_on model")
                : blockModelA;

        Feature.Identity<SimpleItem> testIngot = nexo.features().register(Feature.Type.ITEM, TEST_INGOT, (id, policy) -> new SimpleItem(id, itemModelA, category));
        Feature.Identity<SimpleItem> testNugget = nexo.features().register(Feature.Type.ITEM, TEST_NUGGET, (id, policy) -> new SimpleItem(id, itemModelB, category));
        Feature.Identity<SimpleItem> testContainer = nexo.features().register(Feature.Type.ITEM, TEST_CONTAINER, (id, policy) -> new SimpleItem(id, itemModelA, category));
        Feature.Identity<SimpleItem> testFilledContainer = nexo.features().register(Feature.Type.ITEM, TEST_FILLED_CONTAINER, (id, policy) -> new SimpleItem(id, itemModelB, category));
        Feature.Identity<SimpleItem> testCatalyst = nexo.features().register(Feature.Type.ITEM, TEST_CATALYST, (id, policy) -> new SimpleItem(id, itemModelA, category));

        // 1. Custom Shaped Recipe with remainder:
        //    2x1 pattern: [testFilledContainer, testIngot] -> 2x testNugget, leaving testContainer in slot (0, 0)
        Location shapedWithRemainderId = NexoTestMod.id("shaped_with_remainder");
        Feature.Identity<SimpleRecipe> shapedWithRemainder = nexo.features().register(Feature.Type.RECIPE, shapedWithRemainderId, (id, policy) -> SimpleRecipe.builder(() -> new ShapedCraftingRole(2, 1, false))
                .vault(ItemUnit.class, "grid", unit -> new TestVaults.MemoryItemGridVault(nexo, 3, 3))
                .vault(ItemUnit.class, "output", unit -> new TestVaults.MemoryItemGridVault(nexo, 1, 1))
                .data(recipeCounterData)
                .matches((recipe, world) -> {
                    Vault.Grid<ItemUnit> grid = findGrid(recipe);
                    if (grid == null || grid.width() < 2 || grid.height() < 1) {
                        return false;
                    }
                    Ingredient<ItemUnit> filled = Ingredient.item(testFilledContainer);
                    Ingredient<ItemUnit> ingot = Ingredient.item(testIngot);
                    if (!filled.test(grid.get(0, 0)) || !ingot.test(grid.get(1, 0))) {
                        return false;
                    }
                    for (int y = 0; y < grid.height(); y++) {
                        for (int x = 0; x < grid.width(); x++) {
                            if ((x == 0 && y == 0) || (x == 1 && y == 0)) {
                                continue;
                            }
                            if (!grid.isEmpty(x, y)) {
                                return false;
                            }
                        }
                    }
                    return true;
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault.Grid<ItemUnit> grid = findGrid(recipe);
                    Vault<ItemUnit> output = findNonGridItemVault(recipe, grid);
                    if (grid == null || output == null) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testNugget, 1));
                    if (output.insert(result, 1, true) < 1) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 1, false);
                        grid.extract(0, 0, grid.get(0, 0), 1, false);
                        grid.extract(1, 0, grid.get(1, 0), 1, false);
                        // Leave remainder container in input slot (0, 0)
                        ItemUnit container = Objects.requireNonNull(nexo.units().create(testContainer, 1));
                        if (grid.isEmpty(0, 0)) {
                            grid.insert(0, 0, container, 1, false);
                        } else {
                            output.insert(container, 1, false);
                        }
                    }
                    return true;
                })
                .build(id));

        // 2. Custom Multi-Vault Recipe (Item + Fluid + Catalyst)
        Location mixingRecipeId = NexoTestMod.id("custom_mixing");
        Feature.Identity<SimpleRecipe> mixingRecipe = nexo.features().register(Feature.Type.RECIPE, mixingRecipeId, (id, policy) -> SimpleRecipe.builder()
                .tag(MIXING_TAG)
                .vault(ItemUnit.class, "input", unit -> new TestVaults.MemoryItemGridVault(nexo, 2, 1))
                .vault(ItemUnit.class, "output", unit -> new TestVaults.MemoryItemGridVault(nexo, 1, 1))
                .vault(FluidUnit.class, "tank", unit -> new TestVaults.MemoryFluidVault(nexo, 1, 4000))
                .matches((recipe, world) -> {
                    Vault<ItemUnit> input = recipe.vault(ItemUnit.class, "input");
                    Vault<FluidUnit> tank = recipe.vault(FluidUnit.class, "tank");
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || !(tank instanceof Vault.Slotted<FluidUnit> fluidSlotted)) {
                        return false;
                    }
                    Ingredient<ItemUnit> ingot = Ingredient.item(testIngot, 1);
                    Ingredient<ItemUnit> catalyst = Ingredient.catalyst(Ingredient.item(testCatalyst, 1));
                    if (!ingot.test(slotted.get(0)) || !catalyst.test(slotted.get(1))) {
                        return false;
                    }
                    if (fluidSlotted.isEmpty(0)) {
                        return false;
                    }
                    FluidUnit fluid = fluidSlotted.get(0);
                    return fluid.amount() >= 1000;
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault<ItemUnit> input = recipe.vault(ItemUnit.class, "input");
                    Vault<ItemUnit> output = recipe.vault(ItemUnit.class, "output");
                    Vault<FluidUnit> tank = recipe.vault(FluidUnit.class, "tank");
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || output == null || !(tank instanceof Vault.Slotted<FluidUnit> fluidSlotted)) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testFilledContainer, 1));
                    if (output.insert(result, 1, true) < 1) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 1, false);
                        slotted.extract(0, slotted.get(0), 1, false);
                        // Slot 1 is a catalyst: intentionally NOT consumed!
                        fluidSlotted.extract(0, fluidSlotted.get(0), 1000, false);
                    }
                    return true;
                })
                .build(id));

        // 3. Programmatic Nexo Smelting, Blasting, Cutting, Smithing recipes
        Location customSmeltingId = NexoTestMod.id("custom_smelting");
        nexo.features().register(Feature.Type.RECIPE, customSmeltingId, (id, policy) -> SimpleRecipe.builder(() -> new SmeltingRole(100))
                .tag(smeltingTag)
                .matches((recipe, world) -> {
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted)) {
                        return false;
                    }
                    return !slotted.isEmpty(0) && Ingredient.item(testNugget).test(slotted.get(0));
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    Vault<ItemUnit> output = findSecondItemVault(recipe, input);
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || output == null) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testIngot, 1));
                    if (output.insert(result, 1, true) < 1) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 1, false);
                        slotted.extract(0, slotted.get(0), 1, false);
                    }
                    return true;
                })
                .build(id));

        Location customBlastingId = NexoTestMod.id("custom_blasting");
        nexo.features().register(Feature.Type.RECIPE, customBlastingId, (id, policy) -> SimpleRecipe.builder(() -> new SmeltingRole(50))
                .tag(blastingTag)
                .matches((recipe, world) -> {
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    return input instanceof Vault.Slotted<ItemUnit> slotted && !slotted.isEmpty(0) && Ingredient.item(testNugget).test(slotted.get(0));
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    Vault<ItemUnit> output = findSecondItemVault(recipe, input);
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || output == null) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testIngot, 1));
                    if (output.insert(result, 1, true) < 1) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 1, false);
                        slotted.extract(0, slotted.get(0), 1, false);
                    }
                    return true;
                })
                .build(id));

        Location customCuttingId = NexoTestMod.id("custom_cutting");
        nexo.features().register(Feature.Type.RECIPE, customCuttingId, (id, policy) -> SimpleRecipe.builder(CuttingRole::new)
                .tag(stonecuttingTag)
                .matches((recipe, world) -> {
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    return input instanceof Vault.Slotted<ItemUnit> slotted && !slotted.isEmpty(0) && Ingredient.item(testIngot).test(slotted.get(0));
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    Vault<ItemUnit> output = findSecondItemVault(recipe, input);
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || output == null) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testNugget, 4));
                    if (output.insert(result, 4, true) < 4) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 4, false);
                        slotted.extract(0, slotted.get(0), 1, false);
                    }
                    return true;
                })
                .build(id));

        Location customSmithingId = NexoTestMod.id("custom_smithing");
        nexo.features().register(Feature.Type.RECIPE, customSmithingId, (id, policy) -> SimpleRecipe.builder(SmithingRole::new)
                .tag(smithingTag)
                .matches((recipe, world) -> {
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    return input instanceof Vault.Slotted<ItemUnit> slotted
                            && slotted.slots() >= 3
                            && Ingredient.item(testCatalyst).test(slotted.get(0))
                            && Ingredient.item(testContainer).test(slotted.get(1))
                            && Ingredient.item(testIngot).test(slotted.get(2));
                })
                .craft((recipe, world, simulate) -> {
                    if (!recipe.matches()) {
                        return false;
                    }
                    Vault<ItemUnit> input = findFirstItemVault(recipe);
                    Vault<ItemUnit> output = findSecondItemVault(recipe, input);
                    if (!(input instanceof Vault.Slotted<ItemUnit> slotted) || output == null) {
                        return false;
                    }
                    ItemUnit result = Objects.requireNonNull(nexo.units().create(testFilledContainer, 1));
                    if (output.insert(result, 1, true) < 1) {
                        return false;
                    }
                    if (!simulate) {
                        output.insert(result, 1, false);
                        slotted.extract(0, slotted.get(0), 1, false);
                        slotted.extract(1, slotted.get(1), 1, false);
                        slotted.extract(2, slotted.get(2), 1, false);
                    }
                    return true;
                })
                .build(id));

        // =========================================================================
        // Custom Block 1: Persistent Crafting Station (stores 3x3 grid + output)
        // =========================================================================
        InventoryRole.SlotDistribution playerInventoryDistribution = (index, slotCount, slotWidth, slotHeight) -> {
            if (index < 9) {
                return new Vector2i(8 + index * 18, 198);
            }
            int invIndex = index - 9;
            return new Vector2i(8 + (invIndex % 9) * 18, 140 + (invIndex / 9) * 18);
        };
        Renderer<Graphics2D, Vault.Slot<?>> noSlotRenderer = (slot, graphics) -> {};

        Location craftingStationScreenId = NexoTestMod.id("crafting_station_screen");
        Feature.Identity<ScreenBase<Text>> craftingStationScreen = nexo.features().register(Feature.Type.<Text>screen(), craftingStationScreenId, (id, policy) -> new ScreenBase<>(id, () -> new InventoryRole(
                new InventoryRole.ItemInventory(InventoryRole.Target.OWNER, "grid", InventoryRole.SlotDistribution.grid(3).margin(25, 57), 18, 18, customSlotRenderer),
                new InventoryRole.ItemInventory(InventoryRole.Target.OWNER, "output", InventoryRole.SlotDistribution.row().margin(127, 75), 18, 18, customSlotRenderer),
                new InventoryRole.ItemInventory(InventoryRole.Target.ENTITY, "inventory", playerInventoryDistribution, 18, 18, noSlotRenderer)
        ), TextData.get(nexo)) {
            @Override
            public void render(@NotNull ScreenUnit<Text> unit, @NotNull Graphics2D graphics) {
                int left = (unit.width() - 176) / 2;
                int top = (unit.height() - 166) / 2;
                graphics.pushState();
                try {
                    drawTexturedRect(graphics, craftingGuiTexture, left, top + 28, 176.0F, 108.0F, 0.0F, 0.0F, 1.0F, 1.0F);
                    graphics.color(0.95F, 0.96F, 0.98F, 1.0F);
                    graphics.drawText(Text.parse("[font=" + Graphics2D.DEFAULT_FONT + "]Crafting Station[/font]"), left + 10, top + 35);
                } finally {
                    graphics.popState();
                }
            }
        });

        Feature.Identity<SimpleBlock> craftingStationBlock = nexo.features().register(Feature.Type.BLOCK, CRAFTING_STATION, (id, policy) -> new SimpleBlock(id, craftingStationModel) {
            @Override
            public @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData() {
                return List.of(stationGridData);
            }

            @Override
            public @NotNull Interaction onInteract(@NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location, @NotNull ItemUnit item) {
                if (entity.side().isServer()) {
                    Objects.requireNonNull(nexo.units().create(craftingStationScreen)).open(entity, Text.literal("Crafting Station"), block);
                }
                return Interaction.SUCCESS;
            }

            @Override
            public <U extends Unit<?>> @NotNull Map<String, Function<BlockUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                Map<String, Function<BlockUnit, Vault.Slotted<ItemUnit>>> map = new LinkedHashMap<>();
                map.put("grid", unit -> new TestVaults.DataItemGridVault(nexo, unit, stationGridData, 3, 3));
                map.put("output", unit -> new TestVaults.CraftingResultVault(nexo, unit, new TestVaults.DataItemGridVault(nexo, unit, stationGridData, 3, 3)));
                return VaultFactory.of(type, ItemUnit.class, Collections.unmodifiableMap(map));
            }
        });
        nexo.features().register(Feature.Type.ITEM, CRAFTING_STATION, (id, policy) -> new BlockItem(id, craftingStationBlock, category));

        // =========================================================================
        // Custom Block 2: Fast Furnace (2x faster smelting with live progress & lit model)
        // =========================================================================
        AtomicReference<BlockUnit> activeFurnaceView = new AtomicReference<>();
        AtomicBoolean pauseFurnaceTick = new AtomicBoolean(false);
        Location fastFurnaceScreenId = NexoTestMod.id("fast_furnace_screen");
        Feature.Identity<ScreenBase<Text>> fastFurnaceScreen = nexo.features().register(Feature.Type.<Text>screen(), fastFurnaceScreenId, (id, policy) -> new ScreenBase<>(id, () -> new InventoryRole(
                new InventoryRole.ItemInventory(InventoryRole.Target.OWNER, "input", InventoryRole.SlotDistribution.row().margin(39, 75), 18, 18, customSlotRenderer),
                new InventoryRole.ItemInventory(InventoryRole.Target.OWNER, "output", InventoryRole.SlotDistribution.row().margin(121, 75), 18, 18, customSlotRenderer),
                new InventoryRole.ItemInventory(InventoryRole.Target.ENTITY, "inventory", playerInventoryDistribution, 18, 18, noSlotRenderer)
        ), TextData.get(nexo)) {
            @Override
            public void render(@NotNull ScreenUnit<Text> unit, @NotNull Graphics2D graphics) {
                int left = (unit.width() - 176) / 2;
                int top = (unit.height() - 166) / 2;
                graphics.pushState();
                try {
                    // Single 256x128 sprite sheet: panel (0,0,176x92), progress (176,0,40x8), flame (176,16,8x11)
                    drawTexturedRect(graphics, furnaceGuiTexture, left, top + 36, 176.0F, 92.0F, 0.0F, 0.0F, 176.0F / 256.0F, 92.0F / 128.0F);
                    graphics.color(0.95F, 0.96F, 0.98F, 1.0F);
                    graphics.drawText(Text.parse("[font=" + Graphics2D.DEFAULT_FONT + "]Fast Furnace[/font]"), left + 10, top + 43);

                    float fraction = 0.0F;
                    BlockUnit block = activeFurnaceView.get();
                    if (block != null) {
                        int progress = Objects.requireNonNullElse(block.getData(furnaceProgressData), 0);
                        int duration = Objects.requireNonNullElse(block.getData(furnaceDurationData), 0);
                        if (duration > 0) {
                            fraction = new SmeltingRole(duration, progress).fraction();
                        }
                    }
                    if (fraction > 0.0F) {
                        int fillW = Math.round(40.0F * fraction);
                        if (fillW > 0) {
                            drawTexturedRect(graphics, furnaceGuiTexture, left + 68, top + 79, fillW, 8.0F, 176.0F / 256.0F, 0.0F, (176.0F + fillW) / 256.0F, 8.0F / 128.0F);
                        }
                        drawTexturedRect(graphics, furnaceGuiTexture, left + 84, top + 97, 8.0F, 11.0F, 176.0F / 256.0F, 16.0F / 128.0F, 184.0F / 256.0F, 27.0F / 128.0F);
                    }
                } finally {
                    graphics.popState();
                }
            }
        });

        ModelRenderer<BlockUnit> furnaceOffRenderer = new ModelRenderer<>(furnaceOffModel);
        ModelRenderer<BlockUnit> furnaceOnRenderer = new ModelRenderer<>(furnaceOnModel);
        StaticRenderer<Graphics3D, BlockUnit> fastFurnaceRenderer = new StaticRenderer<>() {
            @Override
            public @NotNull List<@NotNull DrawCall<Graphics3D>> calls(@NotNull BlockUnit unit) {
                return Boolean.TRUE.equals(unit.getData(furnaceLitData))
                        ? furnaceOnRenderer.calls(unit)
                        : furnaceOffRenderer.calls(unit);
            }

            @Override
            public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
                Map<String, Material<?>> merged = new LinkedHashMap<>();
                furnaceOffRenderer.materials().forEach((k, v) -> merged.put("off_" + k, v));
                furnaceOnRenderer.materials().forEach((k, v) -> merged.put("on_" + k, v));
                return Collections.unmodifiableMap(merged);
            }

            @Override
            public @NotNull Transform transform(@NotNull Key<Key.ModelTransform> key) {
                return furnaceOffRenderer.transform(key);
            }

            @Override
            public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
                return furnaceOffRenderer.light(key);
            }

            @Override
            public boolean resolved() {
                return furnaceOffRenderer.resolved() && furnaceOnRenderer.resolved();
            }

            @Override
            public boolean shaded() {
                return furnaceOffRenderer.shaded();
            }
        };

        Feature.Identity<SimpleBlock> fastFurnaceBlock = nexo.features().register(Feature.Type.BLOCK, FAST_FURNACE, (id, policy) -> new SimpleBlock(id, furnaceOffModel) {
            @Override
            public @NotNull StaticRenderer<Graphics3D, BlockUnit> renderer() {
                return fastFurnaceRenderer;
            }

            @Override
            public @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData() {
                return List.of(furnaceInputData, furnaceOutputData, furnaceProgressData, furnaceDurationData, furnaceLitData);
            }

            @Override
            public @NotNull Interaction onInteract(@NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location, @NotNull ItemUnit item) {
                if (entity.side().isClient()) {
                    activeFurnaceView.set(block);
                } else {
                    Objects.requireNonNull(nexo.units().create(fastFurnaceScreen)).open(entity, Text.literal("Fast Furnace"), block);
                }
                return Interaction.SUCCESS;
            }

            @Override
            public <U extends Unit<?>> @NotNull Map<String, Function<BlockUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                Map<String, Function<BlockUnit, Vault.Slotted<ItemUnit>>> map = new LinkedHashMap<>();
                map.put("input", unit -> new TestVaults.DataItemGridVault(nexo, unit, furnaceInputData, 1, 1));
                map.put("output", unit -> new TestVaults.DataItemGridVault(nexo, unit, furnaceOutputData, 1, 1));
                return VaultFactory.of(type, ItemUnit.class, Collections.unmodifiableMap(map));
            }

            @Override
            public @NotNull Ticker<BlockUnit> ticker() {
                return block -> {
                    WorldUnit world = block.world();
                    if (world == null || !world.side().isServer() || pauseFurnaceTick.get()) {
                        return;
                    }
                    Optional<RecipeUnit> found = world.findRecipe(SmeltingRole.class, block);
                    if (found.isEmpty() || !found.get().canCraft()) {
                        block.setData(furnaceProgressData, 0);
                        block.setData(furnaceDurationData, 0);
                        if (Boolean.TRUE.equals(block.getData(furnaceLitData))) {
                            block.setData(furnaceLitData, false);
                        }
                        return;
                    }
                    if (!Boolean.TRUE.equals(block.getData(furnaceLitData))) {
                        block.setData(furnaceLitData, true);
                    }
                    RecipeUnit recipeUnit = found.get();
                    SmeltingRole smelting = recipeUnit.get(SmeltingRole.class);
                    int fastDuration = Math.max(1, smelting.duration() / 2);
                    int currentProgress = Objects.requireNonNullElse(block.getData(furnaceProgressData), 0) + 1;
                    SmeltingRole liveRole = new SmeltingRole(fastDuration, currentProgress);
                    block.setData(furnaceDurationData, fastDuration);
                    if (liveRole.isComplete()) {
                        recipeUnit.craft(false);
                        block.setData(furnaceProgressData, 0);
                        if (!recipeUnit.canCraft()) {
                            block.setData(furnaceLitData, false);
                        }
                    } else {
                        block.setData(furnaceProgressData, currentProgress);
                    }
                };
            }
        });
        nexo.features().register(Feature.Type.ITEM, FAST_FURNACE, (id, policy) -> new BlockItem(id, fastFurnaceBlock, category));

        // =========================================================================
        // Test 1: Portable Recipe API & Edge Cases (Server)
        // =========================================================================
        Location recipePortableTestId = NexoTestMod.id("recipe_portable");
        nexo.features().register(Feature.Type.TEST, recipePortableTestId, (id, policy) -> SimpleTest.server()
                .onServer(ctx -> {
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                    Nexo api = ctx.nexo();

                    // 1a. Registration & lookup
                    TestAssertions.assertEquals(shapedWithRemainder.get(), api.features().get(Feature.Type.RECIPE, shapedWithRemainderId).orElse(null), "getFeature must find shaped recipe");
                    TestAssertions.assertEquals(mixingRecipe.get(), api.features().get(Feature.Type.RECIPE, mixingRecipeId).orElse(null), "getFeature must find mixing recipe");
                    TestAssertions.assertTrue(world.recipes().contains(shapedWithRemainder.get()), "world.recipes() must contain shaped recipe");
                    TestAssertions.assertTrue(world.recipes(MIXING_TAG).contains(mixingRecipe.get()), "world.recipes(MIXING_TAG) must contain mixing recipe");
                    TestAssertions.assertTrue(world.recipes(ShapedCraftingRole.class).contains(shapedWithRemainder.get()), "world.recipes(ShapedCraftingRole) must contain shaped recipe");

                    // 1b. Vault.Grid coordinate mechanics & bounds checks
                    TestVaults.MemoryItemGridVault grid = new TestVaults.MemoryItemGridVault(api, 3, 2);
                    TestAssertions.assertEquals(3, grid.width(), "Grid width");
                    TestAssertions.assertEquals(2, grid.height(), "Grid height");
                    TestAssertions.assertEquals(6, grid.slots(), "Grid slots = width * height");
                    TestAssertions.assertEquals(4, grid.index(1, 1), "Grid index(1, 1)");
                    TestAssertions.assertTrue(grid.isEmpty(1, 1), "Grid cell starts empty");
                    grid.set(1, 1, Objects.requireNonNull(api.units().create(testIngot, 3)));
                    TestAssertions.assertFalse(grid.isEmpty(1, 1), "Grid cell non-empty after set");
                    TestAssertions.assertEquals(3, grid.get(1, 1).amount(), "Grid cell amount after set");
                    TestAssertions.assertEquals(1, grid.extract(1, 1, grid.get(1, 1), 1, false), "Grid extract(x, y)");
                    TestAssertions.assertEquals(2, grid.get(1, 1).amount(), "Grid cell amount after extract");
                    grid.clear(1, 1);
                    TestAssertions.assertTrue(grid.isEmpty(1, 1), "Grid cell empty after clear");
                    TestAssertions.assertThrows(IndexOutOfBoundsException.class, () -> grid.index(3, 0), "Out-of-bounds x must throw");
                    TestAssertions.assertThrows(IndexOutOfBoundsException.class, () -> grid.index(0, 2), "Out-of-bounds y must throw");

                    // 1c. Standalone RecipeUnit (VaultFactory + DataProvider)
                    RecipeUnit standalone = TestAssertions.assertNotNull(api.units().create(shapedWithRemainder), "Standalone RecipeUnit must not be null");
                    TestAssertions.assertEquals(42, standalone.getData(recipeCounterData), "Standalone RecipeUnit must initialize initialData");
                    standalone.setData(recipeCounterData, 99);
                    TestAssertions.assertEquals(99, standalone.getData(recipeCounterData), "Standalone RecipeUnit setData/getData");
                    TestAssertions.assertTrue(standalone.vaults(ItemUnit.class).contains("grid"), "Standalone RecipeUnit must expose VaultFactory vaults");
                    TestAssertions.assertTrue(standalone.has(ShapedCraftingRole.class), "RecipeUnit#has must match role");
                    TestAssertions.assertEquals(2, standalone.get(ShapedCraftingRole.class).width(), "RecipeUnit#get must return role");
                    TestAssertions.assertThrows(IllegalArgumentException.class, () -> standalone.get(SmeltingRole.class), "Wrong role lookup must throw");

                    // 1d. Simulate vs execute + remainders + full output vault edge case
                    TestVaults.MemoryItemGridVault craftGrid = new TestVaults.MemoryItemGridVault(api, 3, 3);
                    TestVaults.MemoryItemGridVault fullOutput = new TestVaults.MemoryItemGridVault(api, 1, 1, false, true, 64);
                    TestVaults.MapVaultProvider blockedProvider = new TestVaults.MapVaultProvider()
                            .put(ItemUnit.class, "grid", craftGrid)
                            .put(ItemUnit.class, "output", fullOutput);
                    craftGrid.set(0, 0, Objects.requireNonNull(api.units().create(testFilledContainer, 1)));
                    craftGrid.set(1, 0, Objects.requireNonNull(api.units().create(testIngot, 1)));

                    RecipeUnit blockedUnit = world.findRecipe(ShapedCraftingRole.class, blockedProvider).orElseThrow();
                    TestAssertions.assertTrue(blockedUnit.matches(), "Recipe must match inputs even when output is blocked");
                    TestAssertions.assertFalse(blockedUnit.canCraft(), "canCraft must be false when output rejects insertion");
                    TestAssertions.assertFalse(blockedUnit.craft(false), "craft must fail when output rejects insertion");
                    TestAssertions.assertEquals(testFilledContainer.get(), craftGrid.get(0, 0).feature(), "Failed craft must NOT consume inputs");

                    TestVaults.MemoryItemGridVault realOutput = new TestVaults.MemoryItemGridVault(api, 1, 1);
                    TestVaults.MapVaultProvider validProvider = new TestVaults.MapVaultProvider()
                            .put(ItemUnit.class, "grid", craftGrid)
                            .put(ItemUnit.class, "output", realOutput);
                    RecipeUnit craftUnit = world.findRecipe(ShapedCraftingRole.class, validProvider).orElseThrow();
                    TestAssertions.assertTrue(craftUnit.craft(true), "Simulated craft must succeed");
                    TestAssertions.assertTrue(realOutput.isEmpty(0), "Simulated craft must NOT modify output vault");
                    TestAssertions.assertEquals(testFilledContainer.get(), craftGrid.get(0, 0).feature(), "Simulated craft must NOT modify input vault");

                    TestAssertions.assertTrue(craftUnit.craft(false), "Real craft must succeed");
                    TestAssertions.assertEquals(testNugget.get(), realOutput.get(0).feature(), "Output vault must contain crafted item");
                    TestAssertions.assertEquals(1, realOutput.get(0).amount(), "Output vault must contain 1 nugget");
                    TestAssertions.assertEquals(testContainer.get(), craftGrid.get(0, 0).feature(), "Input slot (0,0) must hold remainder container");
                    TestAssertions.assertTrue(craftGrid.isEmpty(1, 0), "Input slot (1,0) must be empty after consumption");

                    // 1d-ii. Ingredient amount, catalyst, empty, and anyOf semantics
                    Ingredient<ItemUnit> threeIngots = Ingredient.item(testIngot, 3);
                    TestAssertions.assertFalse(threeIngots.test(api.units().create(testIngot, 2)), "Ingredient(amount=3) must reject stack of 2");
                    TestAssertions.assertTrue(threeIngots.test(api.units().create(testIngot, 3)), "Ingredient(amount=3) must accept stack of 3");
                    TestAssertions.assertTrue(threeIngots.test(api.units().create(testIngot, 5)), "Ingredient(amount=3) must accept stack of 5");
                    Ingredient<ItemUnit> unitIngot = Ingredient.of(Objects.requireNonNull(api.units().create(testIngot, 1)), 2);
                    TestAssertions.assertFalse(unitIngot.test(api.units().create(testIngot, 1)), "Unit ingredient(amount=2) must reject stack of 1");
                    TestAssertions.assertTrue(unitIngot.test(api.units().create(testIngot, 2)), "Unit ingredient(amount=2) must accept stack of 2");
                    Ingredient<ItemUnit> anyTwo = Ingredient.anyOf(ItemUnit.class, 2, Ingredient.item(testIngot), Ingredient.item(testNugget));
                    TestAssertions.assertFalse(anyTwo.test(api.units().create(testNugget, 1)), "anyOf(amount=2) must reject stack of 1");
                    TestAssertions.assertTrue(anyTwo.test(api.units().create(testNugget, 2)), "anyOf(amount=2) must accept stack of 2");
                    Ingredient<ItemUnit> emptyIng = Ingredient.empty(ItemUnit.class);
                    TestAssertions.assertTrue(emptyIng.test(api.units().create(testIngot, 0)), "empty ingredient must accept zero-amount stack");
                    TestAssertions.assertFalse(emptyIng.test(api.units().create(testIngot, 1)), "empty ingredient must reject non-empty stack");
                    Ingredient<ItemUnit> catalystIng = Ingredient.catalyst(Ingredient.item(testCatalyst, 1));
                    TestAssertions.assertFalse(catalystIng.consumed(), "catalyst ingredient must not be consumed");
                    TestAssertions.assertTrue(catalystIng.test(api.units().create(testCatalyst, 1)), "catalyst ingredient must match catalyst");

                    // 1e. Multi-type vaults (Item + Fluid + Catalyst)
                    TestVaults.MemoryItemGridVault mixInput = new TestVaults.MemoryItemGridVault(api, 2, 1);
                    TestVaults.MemoryItemGridVault mixOutput = new TestVaults.MemoryItemGridVault(api, 1, 1);
                    TestVaults.MemoryFluidVault mixTank = new TestVaults.MemoryFluidVault(api, 1, 4000);
                    TestVaults.MapVaultProvider mixProvider = new TestVaults.MapVaultProvider()
                            .put(ItemUnit.class, "input", mixInput)
                            .put(ItemUnit.class, "output", mixOutput)
                            .put(FluidUnit.class, "tank", mixTank);
                    mixInput.set(0, Objects.requireNonNull(api.units().create(testIngot, 1)));
                    mixInput.set(1, Objects.requireNonNull(api.units().create(testCatalyst, 1)));
                    TestAssertions.assertTrue(world.findRecipe(MIXING_TAG, mixProvider).isEmpty(), "Mixing must not match without fluid");

                    Feature.Identity<FluidBase> water = api.minecraft().v1211().fluids().water();
                    FluidUnit waterUnit = Objects.requireNonNull(api.units().create(water)).increment(1999, 1); // ensure >= 2000 mB regardless of initial amount
                    mixTank.set(0, waterUnit);
                    int beforeFluid = mixTank.get(0).amount();
                    RecipeUnit mixUnit = world.findRecipe(MIXING_TAG, mixProvider).orElseThrow();
                    TestAssertions.assertTrue(mixUnit.craft(false), "Mixing craft must succeed");
                    TestAssertions.assertTrue(mixInput.isEmpty(0), "Consumed item must be empty");
                    TestAssertions.assertEquals(testCatalyst.get(), mixInput.get(1).feature(), "Catalyst must NOT be consumed");
                    TestAssertions.assertEquals(beforeFluid - 1000, mixTank.get(0).amount(), "Fluid must be decremented by 1000");
                    TestAssertions.assertEquals(testFilledContainer.get(), mixOutput.get(0).feature(), "Mixing output must be produced");

                    // 1f. Ingredient & Role edge cases
                    Ingredient<ItemUnit> any = Ingredient.anyOf(ItemUnit.class, 1, Ingredient.item(testIngot), Ingredient.item(testNugget));
                    TestAssertions.assertTrue(any.test(api.units().create(testIngot)), "anyOf matches first");
                    TestAssertions.assertTrue(any.test(api.units().create(testNugget)), "anyOf matches second");
                    TestAssertions.assertFalse(any.test(api.units().create(testCatalyst)), "anyOf rejects third");
                    TestAssertions.assertFalse(Ingredient.catalyst(Ingredient.item(testCatalyst)).consumed(), "catalyst consumed == false");
                    TestAssertions.assertTrue(Ingredient.empty(ItemUnit.class).test(TestVaults.emptyItem(api)), "empty ingredient matches empty item");
                    TestAssertions.assertThrows(IllegalArgumentException.class, () -> Ingredient.item(testIngot, 0), "Zero amount ingredient must throw");
                    TestAssertions.assertThrows(IllegalArgumentException.class, () -> new ShapedCraftingRole(0, 2), "Zero grid dimension must throw");
                    TestAssertions.assertThrows(IllegalArgumentException.class, () -> new SmeltingRole(-1), "Negative smelting duration must throw");
                    TestAssertions.assertEquals(1.0F, new SmeltingRole(0, 0).fraction(), 0.001, "Zero duration fraction == 1.0");
                    TestAssertions.assertEquals(0.5F, new SmeltingRole(200).withProgress(100).fraction(), 0.001, "Half progress fraction == 0.5");
                    TestAssertions.assertTrue(new SmeltingRole(200).withProgress(200).isComplete(), "Full progress isComplete == true");
                })
                .build(id));

        // =========================================================================
        // Test 2: Minecraft Vanilla Wrapping & Programmatic Bridging + /reload
        // =========================================================================
        if (nexo.platform().is("minecraft")) {
            Location recipeMinecraftTestId = NexoTestMod.id("recipe_minecraft");
            nexo.features().register(Feature.Type.TEST, recipeMinecraftTestId, (id, policy) -> SimpleTest.server()
                    .onServer(ctx -> {
                        WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                        Nexo api = ctx.nexo();

                        Feature.Identity<ItemBase> oakLog = api.minecraft().v1211().items().oakLog();
                        Feature.Identity<ItemBase> oakPlanks = api.minecraft().v1211().items().oakPlanks();
                        Feature.Identity<ItemBase> chest = api.minecraft().v1211().items().chest();
                        Feature.Identity<ItemBase> milkBucket = api.minecraft().v1211().items().milkBucket();
                        Feature.Identity<ItemBase> sugar = api.minecraft().v1211().items().sugar();
                        Feature.Identity<ItemBase> wheat = api.minecraft().v1211().items().wheat();
                        Feature.Identity<ItemBase> egg = api.minecraft().v1211().items().egg();
                        Feature.Identity<ItemBase> bucket = api.minecraft().v1211().items().bucket();
                        Feature.Identity<ItemBase> cake = api.minecraft().v1211().items().cake();
                        Feature.Identity<ItemBase> rawIron = api.minecraft().v1211().items().rawIron();
                        Feature.Identity<ItemBase> ironIngot = api.minecraft().v1211().items().ironIngot();
                        Feature.Identity<ItemBase> stone = api.minecraft().v1211().items().stone();
                        Feature.Identity<ItemBase> netheriteUpgrade = api.minecraft().v1211().items().netheriteUpgradeSmithingTemplate();
                        Feature.Identity<ItemBase> diamondChestplate = api.minecraft().v1211().items().diamondChestplate();
                        Feature.Identity<ItemBase> netheriteIngot = api.minecraft().v1211().items().netheriteIngot();
                        Feature.Identity<ItemBase> netheriteChestplate = api.minecraft().v1211().items().netheriteChestplate();

                        // 2a. Vanilla Shapeless: oak_log -> 4 oak_planks
                        TestVaults.MemoryItemGridVault logGrid = new TestVaults.MemoryItemGridVault(api, 3, 3);
                        TestVaults.MemoryItemGridVault logOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        logGrid.set(1, 1, Objects.requireNonNull(api.units().create(oakLog, 1)));
                        TestVaults.MapVaultProvider logVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "grid", logGrid)
                                .put(ItemUnit.class, "output", logOut);
                        RecipeUnit planksUnit = world.findRecipe(ShapelessCraftingRole.class, logVaults).orElseThrow();
                        TestAssertions.assertTrue(planksUnit.craft(false), "Vanilla shapeless oak_planks craft must succeed");
                        TestAssertions.assertEquals(oakPlanks.get(), logOut.get(0).feature(), "Crafted item must be oak_planks");
                        TestAssertions.assertEquals(4, logOut.get(0).amount(), "Crafted oak_planks amount must be 4");
                        TestAssertions.assertTrue(logGrid.isEmpty(1, 1), "oak_log must be consumed");

                        // 2b. Vanilla Shaped: 8 oak_planks ring -> chest
                        TestVaults.MemoryItemGridVault chestGrid = new TestVaults.MemoryItemGridVault(api, 3, 3);
                        TestVaults.MemoryItemGridVault chestOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        for (int y = 0; y < 3; y++) {
                            for (int x = 0; x < 3; x++) {
                                if (x == 1 && y == 1) {
                                    continue;
                                }
                                chestGrid.set(x, y, Objects.requireNonNull(api.units().create(oakPlanks, 1)));
                            }
                        }
                        TestVaults.MapVaultProvider chestVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "grid", chestGrid)
                                .put(ItemUnit.class, "output", chestOut);
                        RecipeUnit chestUnit = world.findRecipe(ShapedCraftingRole.class, chestVaults).orElseThrow();
                        TestAssertions.assertTrue(chestUnit.craft(false), "Vanilla shaped chest craft must succeed");
                        TestAssertions.assertEquals(chest.get(), chestOut.get(0).feature(), "Crafted item must be chest");

                        // 2c. Vanilla Remainders: cake (3 milk buckets -> 3 empty buckets left in grid!)
                        TestVaults.MemoryItemGridVault cakeGrid = new TestVaults.MemoryItemGridVault(api, 3, 3);
                        TestVaults.MemoryItemGridVault cakeOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        cakeGrid.set(0, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        cakeGrid.set(1, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        cakeGrid.set(2, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        cakeGrid.set(0, 1, Objects.requireNonNull(api.units().create(sugar, 1)));
                        cakeGrid.set(1, 1, Objects.requireNonNull(api.units().create(egg, 1)));
                        cakeGrid.set(2, 1, Objects.requireNonNull(api.units().create(sugar, 1)));
                        cakeGrid.set(0, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        cakeGrid.set(1, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        cakeGrid.set(2, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        TestVaults.MapVaultProvider cakeVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "grid", cakeGrid)
                                .put(ItemUnit.class, "output", cakeOut);
                        RecipeUnit cakeUnit = world.findRecipe(ShapedCraftingRole.class, cakeVaults).orElseThrow();
                        TestAssertions.assertTrue(cakeUnit.craft(false), "Vanilla cake craft must succeed");
                        TestAssertions.assertEquals(cake.get(), cakeOut.get(0).feature(), "Crafted item must be cake");
                        TestAssertions.assertEquals(bucket.get(), cakeGrid.get(0, 0).feature(), "Slot (0,0) must have empty bucket remainder");
                        TestAssertions.assertEquals(bucket.get(), cakeGrid.get(1, 0).feature(), "Slot (1,0) must have empty bucket remainder");
                        TestAssertions.assertEquals(bucket.get(), cakeGrid.get(2, 0).feature(), "Slot (2,0) must have empty bucket remainder");

                        // 2d. Vanilla Smelting & Blasting tags
                        TestVaults.MemoryItemGridVault smeltIn = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        TestVaults.MemoryItemGridVault smeltOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        smeltIn.set(0, Objects.requireNonNull(api.units().create(rawIron, 1)));
                        TestVaults.MapVaultProvider smeltVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "input", smeltIn)
                                .put(ItemUnit.class, "output", smeltOut);
                        RecipeUnit smeltingUnit = world.findRecipe(smeltingTag, smeltVaults).orElseThrow();
                        RecipeUnit blastingUnit = world.findRecipe(blastingTag, smeltVaults).orElseThrow();
                        TestAssertions.assertTrue(smeltingUnit.has(SmeltingRole.class), "Vanilla smelting must have SmeltingRole");
                        TestAssertions.assertTrue(blastingUnit.has(SmeltingRole.class), "Vanilla blasting must have SmeltingRole");
                        TestAssertions.assertTrue(blastingUnit.get(SmeltingRole.class).duration() < smeltingUnit.get(SmeltingRole.class).duration(), "Blasting must be faster than smelting");
                        TestAssertions.assertTrue(smeltingUnit.craft(false), "Vanilla smelting craft must succeed");
                        TestAssertions.assertEquals(ironIngot.get(), smeltOut.get(0).feature(), "Smelted output must be iron_ingot");

                        // 2e. Vanilla Stonecutting: multiple recipes match stone
                        TestVaults.MemoryItemGridVault cutIn = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        TestVaults.MemoryItemGridVault cutOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        cutIn.set(0, Objects.requireNonNull(api.units().create(stone, 1)));
                        TestVaults.MapVaultProvider cutVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "input", cutIn)
                                .put(ItemUnit.class, "output", cutOut);
                        List<RecipeUnit> cutMatches = world.findRecipes(CuttingRole.class, cutVaults);
                        TestAssertions.assertTrue(cutMatches.size() > 3, "Multiple stonecutting recipes must match stone (found " + cutMatches.size() + ")");

                        // 2f. Vanilla Smithing: diamond chestplate -> netherite chestplate
                        TestVaults.MemoryItemGridVault smithIn = new TestVaults.MemoryItemGridVault(api, 3, 1);
                        TestVaults.MemoryItemGridVault smithOut = new TestVaults.MemoryItemGridVault(api, 1, 1);
                        smithIn.set(0, Objects.requireNonNull(api.units().create(netheriteUpgrade, 1)));
                        smithIn.set(1, Objects.requireNonNull(api.units().create(diamondChestplate, 1)));
                        smithIn.set(2, Objects.requireNonNull(api.units().create(netheriteIngot, 1)));
                        TestVaults.MapVaultProvider smithVaults = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "input", smithIn)
                                .put(ItemUnit.class, "output", smithOut);
                        RecipeUnit smithUnit = world.findRecipe(SmithingRole.class, smithVaults).orElseThrow();
                        TestAssertions.assertTrue(smithUnit.craft(false), "Vanilla smithing craft must succeed");
                        TestAssertions.assertEquals(netheriteChestplate.get(), smithOut.get(0).feature(), "Smithed output must be netherite_chestplate");

                        // 2g. Programmatic Nexo recipes survive /reload
                        ctx.runCommand("reload");
                        ctx.waitTicks(5);
                        Collection<RecipeBase> afterReload = world.recipes();
                        TestAssertions.assertTrue(afterReload.stream().anyMatch(r -> r.location().equals(shapedWithRemainderId)), "Shaped Nexo recipe must survive /reload");
                        TestAssertions.assertTrue(afterReload.stream().anyMatch(r -> r.location().equals(customSmeltingId)), "Smelting Nexo recipe must survive /reload");
                        TestAssertions.assertTrue(afterReload.stream().anyMatch(r -> r.location().equals(customBlastingId)), "Blasting Nexo recipe must survive /reload");
                        TestAssertions.assertTrue(afterReload.stream().anyMatch(r -> r.location().equals(customCuttingId)), "Cutting Nexo recipe must survive /reload");
                        TestAssertions.assertTrue(afterReload.stream().anyMatch(r -> r.location().equals(customSmithingId)), "Smithing Nexo recipe must survive /reload");
                    })
                    .build(id));

            // =========================================================================
            // Test 3: Multiplayer Server-to-Client Recipe Sync
            // =========================================================================
            Location recipeSyncTestId = NexoTestMod.id("recipe_sync");
            nexo.features().register(Feature.Type.TEST, recipeSyncTestId, (id, policy) -> SimpleTest.multiplayer(1)
                    .onServer(ctx -> {
                        WorldUnit serverWorld = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                        TestAssertions.assertTrue(serverWorld.recipes().stream().anyMatch(r -> r.location().equals(customSmeltingId)), "Server must have custom smelting recipe");
                        ctx.signal("server_ready");
                        ctx.await("client_verified");
                    })
                    .onClient(0, ctx -> {
                        ctx.await("server_ready");
                        ctx.waitTicks(10);
                        WorldUnit clientWorld = TestAssertions.assertNotNull(ctx.world(), "Client world must not be null");
                        TestAssertions.assertTrue(clientWorld.recipes().stream().anyMatch(r -> r.location().equals(shapedWithRemainderId)), "Client must receive synced shaped Nexo recipe");
                        TestAssertions.assertTrue(clientWorld.recipes().stream().anyMatch(r -> r.location().equals(customSmeltingId)), "Client must receive synced smelting Nexo recipe");
                        TestAssertions.assertTrue(clientWorld.recipes().stream().anyMatch(r -> r.location().equals(mixingRecipeId)), "Client must receive synced custom Nexo recipe");
                        ctx.signal("client_verified");
                    })
                    .build(id));
        }

        // =========================================================================
        // Test 4: Visual Test — Persistent Crafting Station (Before & After Craft)
        // =========================================================================
        Location craftingVisualTestId = NexoTestMod.id("recipe_crafting_station_visual");
        nexo.features().register(Feature.Type.TEST, craftingVisualTestId, (id, policy) -> SimpleTest.multiplayer(1)
                .resolution(384, 336)
                .onServer(ctx -> {
                    Nexo api = ctx.nexo();
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                    Vector3i pos = new Vector3i(0, 64, 4);
                    ctx.runCommand("setblock 0 64 4 " + CRAFTING_STATION);
                    ctx.waitTicks(5);

                    BlockUnit station = TestAssertions.assertNotNull(world.getBlock(pos), "Crafting station block must exist");
                    Vault.Grid<ItemUnit> grid = (Vault.Grid<ItemUnit>) TestAssertions.assertNotNull(station.vault(ItemUnit.class, "grid"), "Station must have grid vault");
                    Vault.Slotted<ItemUnit> output = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(station.vault(ItemUnit.class, "output"), "Station must have output vault");

                    // Populate persistent 3x3 grid — output slot immediately previews the crafted result!
                    grid.set(0, 0, Objects.requireNonNull(api.units().create(testFilledContainer, 1)));
                    grid.set(1, 0, Objects.requireNonNull(api.units().create(testIngot, 1)));
                    TestAssertions.assertEquals(testFilledContainer.get(), grid.get(0, 0).feature(), "Grid must persist item at (0,0)");
                    TestAssertions.assertEquals(testIngot.get(), grid.get(1, 0).feature(), "Grid must persist item at (1,0)");
                    TestAssertions.assertEquals(testNugget.get(), output.get(0).feature(), "Output slot must preview crafted nugget");
                    TestAssertions.assertEquals(1, output.get(0).amount(), "Output preview must have amount 1");

                    // Open the inventory-backed screen from the server so slots sync natively
                    ctx.waitUntil(() -> !ctx.players().isEmpty());
                    ctx.waitTicks(5);
                    EntityUnit serverPlayer = ctx.player(0);
                    Objects.requireNonNull(api.units().create(craftingStationScreen)).open(serverPlayer, Text.literal("Crafting Station"), station);

                    ctx.signal("station_ready");
                    ctx.await("before_captured", Duration.ofSeconds(30));

                    // Taking from the output slot crafts the recipe, consuming inputs and leaving the remainder!
                    ItemUnit crafted = output.remove(0);
                    TestAssertions.assertEquals(testNugget.get(), crafted.feature(), "Taken output must be crafted nugget");
                    TestAssertions.assertEquals(1, crafted.amount(), "Taken output must have amount 1");
                    TestAssertions.assertEquals(testContainer.get(), grid.get(0, 0).feature(), "Crafting station must hold remainder container");
                    TestAssertions.assertTrue(grid.isEmpty(1, 0), "Crafting station slot (1,0) must be empty");
                    TestAssertions.assertTrue(output.isEmpty(0), "Output slot must be empty after ingredients are consumed");

                    ctx.signal("station_crafted");
                    ctx.await("after_captured");
                })
                .onClient(0, ctx -> {
                    ctx.await("station_ready");
                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 180.0F, 0.0F, 0.0F);
                    ctx.waitUntil(() -> ctx.screen() != null);
                    ctx.waitTicks(5);
                    ctx.waitFrames(6);

                    Image beforeShot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(beforeShot, "Crafting station before-craft screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/crafting_station_before", beforeShot);
                    ctx.signal("before_captured");

                    ctx.await("station_crafted");
                    ctx.waitTicks(5);
                    ctx.waitFrames(6);

                    Image afterShot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(afterShot, "Crafting station after-craft screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/crafting_station_after", afterShot);
                    ImageAssertions.Diff diff = ImageAssertions.compare(beforeShot, afterShot, 10);
                    TestAssertions.assertTrue(diff.differentPixels() > 0, "Crafting station UI must visually update after crafting");
                    ctx.signal("after_captured");
                })
                .build(id));

        // =========================================================================
        // Test 5: Portable Visual Test — Fast Furnace (Idle -> 50% Progress -> Done)
        // =========================================================================
        Location furnaceVisualTestId = NexoTestMod.id("recipe_fast_furnace_visual");
        nexo.features().register(Feature.Type.TEST, furnaceVisualTestId, (id, policy) -> SimpleTest.multiplayer(1)
                .resolution(384, 336)
                .onServer(ctx -> {
                    Nexo api = ctx.nexo();
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                    Vector3i pos = new Vector3i(2, 64, 4);
                    ctx.runCommand("setblock 2 64 4 " + FAST_FURNACE);
                    ctx.waitTicks(5);

                    BlockUnit furnace = TestAssertions.assertNotNull(world.getBlock(pos), "Fast furnace block must exist");
                    Vault.Slotted<ItemUnit> input = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(furnace.vault(ItemUnit.class, "input"), "Fast furnace must have input vault");
                    Vault.Slotted<ItemUnit> output = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(furnace.vault(ItemUnit.class, "output"), "Fast furnace must have output vault");

                    // Open the inventory-backed screen from the server so slots sync natively
                    TestAssertions.assertEquals(
                            Boolean.FALSE,
                            TestAssertions.assertNotNull(world.getBlock(pos), "Fast furnace block must exist").getData(furnaceLitData),
                            "Fast furnace must start unlit"
                    );
                    ctx.waitUntil(() -> !ctx.players().isEmpty());
                    ctx.waitTicks(5);
                    EntityUnit serverPlayer = ctx.player(0);
                    Objects.requireNonNull(api.units().create(fastFurnaceScreen)).open(serverPlayer, Text.literal("Fast Furnace"), furnace);

                    ctx.signal("furnace_idle");
                    ctx.await("idle_captured", Duration.ofSeconds(30));

                    // Insert portable testNugget — fast furnace smelts custom_smelting 2x faster!
                    pauseFurnaceTick.set(false);
                    input.set(0, Objects.requireNonNull(api.units().create(testNugget, 1)));
                    ctx.waitUntil(() -> {
                        int progress = Objects.requireNonNullElse(furnace.getData(furnaceProgressData), 0);
                        int duration = Objects.requireNonNullElse(furnace.getData(furnaceDurationData), 0);
                        if (duration > 0 && progress >= duration / 2 && output.isEmpty(0)) {
                            pauseFurnaceTick.set(true);
                            furnace.setData(furnaceProgressData, duration / 2);
                            return true;
                        }
                        return false;
                    });
                    TestAssertions.assertEquals(
                            Boolean.TRUE,
                            TestAssertions.assertNotNull(world.getBlock(pos), "Fast furnace block must exist").getData(furnaceLitData),
                            "Fast furnace must be lit while smelting"
                    );
                    ctx.signal("furnace_mid");
                    ctx.await("mid_captured");
                    pauseFurnaceTick.set(false);

                    // Wait for smelting completion
                    ctx.waitUntil(() -> !output.isEmpty(0));
                    TestAssertions.assertTrue(input.isEmpty(0), "Fast furnace input must be empty after smelting");
                    TestAssertions.assertEquals(testIngot.get(), output.get(0).feature(), "Fast furnace output must be testIngot");
                    TestAssertions.assertEquals(
                            Boolean.FALSE,
                            TestAssertions.assertNotNull(world.getBlock(pos), "Fast furnace block must exist").getData(furnaceLitData),
                            "Fast furnace must return to unlit after smelting"
                    );
                    ctx.signal("furnace_done");
                    ctx.await("done_captured");
                })
                .onClient(0, ctx -> {
                    ctx.await("furnace_idle");
                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 180.0F, 0.0F, 0.0F);
                    ctx.waitUntil(() -> ctx.screen() != null);
                    ctx.waitTicks(5);
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Client world must not be null");
                    BlockUnit furnace = TestAssertions.assertNotNull(world.getBlock(new Vector3i(2, 64, 4)), "Client fast furnace block must exist");
                    activeFurnaceView.set(furnace);
                    ctx.waitFrames(4);
                    Image idleShot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(idleShot, "Fast furnace idle screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_idle", idleShot);
                    ctx.signal("idle_captured");

                    ctx.await("furnace_mid");
                    ctx.waitTicks(3);
                    ctx.waitFrames(4);
                    Image midShot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(midShot, "Fast furnace mid-smelt screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_mid", midShot);
                    TestAssertions.assertTrue(ImageAssertions.compare(idleShot, midShot, 10).differentPixels() > 0, "Fast furnace UI must show input & smelting progress bar");
                    ctx.signal("mid_captured");

                    ctx.await("furnace_done");
                    ctx.waitTicks(3);
                    ctx.waitFrames(4);
                    Image doneShot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(doneShot, "Fast furnace completed screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_done", doneShot);
                    TestAssertions.assertTrue(ImageAssertions.compare(midShot, doneShot, 10).differentPixels() > 0, "Fast furnace UI must update when smelting finishes");
                    ctx.signal("done_captured");
                })
                .build(id));

        if (nexo.platform().is("minecraft")) {
            // =========================================================================
            // Test 6: Minecraft Recipe Variant — Crafting Station (Vanilla Cake + Bucket Remainders)
            // =========================================================================
            Location mcCraftingVisualTestId = NexoTestMod.id("recipe_crafting_station_minecraft_visual");
            nexo.features().register(Feature.Type.TEST, mcCraftingVisualTestId, (id, policy) -> SimpleTest.multiplayer(1)
                    .resolution(384, 336)
                    .onServer(ctx -> {
                        Nexo api = ctx.nexo();
                        WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                        Vector3i pos = new Vector3i(0, 64, 4);
                        ctx.runCommand("setblock 0 64 4 " + CRAFTING_STATION);
                        ctx.waitTicks(5);

                        BlockUnit station = TestAssertions.assertNotNull(world.getBlock(pos), "Crafting station block must exist");
                        Vault.Grid<ItemUnit> grid = (Vault.Grid<ItemUnit>) TestAssertions.assertNotNull(station.vault(ItemUnit.class, "grid"), "Station must have grid vault");
                        Vault.Slotted<ItemUnit> output = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(station.vault(ItemUnit.class, "output"), "Station must have output vault");

                        Feature.Identity<ItemBase> milkBucket = api.minecraft().v1211().items().milkBucket();
                        Feature.Identity<ItemBase> sugar = api.minecraft().v1211().items().sugar();
                        Feature.Identity<ItemBase> egg = api.minecraft().v1211().items().egg();
                        Feature.Identity<ItemBase> wheat = api.minecraft().v1211().items().wheat();
                        Feature.Identity<ItemBase> bucket = api.minecraft().v1211().items().bucket();
                        Feature.Identity<ItemBase> cake = api.minecraft().v1211().items().cake();

                        grid.set(0, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        grid.set(1, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        grid.set(2, 0, Objects.requireNonNull(api.units().create(milkBucket, 1)));
                        grid.set(0, 1, Objects.requireNonNull(api.units().create(sugar, 1)));
                        grid.set(1, 1, Objects.requireNonNull(api.units().create(egg, 1)));
                        grid.set(2, 1, Objects.requireNonNull(api.units().create(sugar, 1)));
                        grid.set(0, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        grid.set(1, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        grid.set(2, 2, Objects.requireNonNull(api.units().create(wheat, 1)));
                        TestAssertions.assertEquals(cake.get(), output.get(0).feature(), "Output slot must preview vanilla cake");

                        ctx.waitUntil(() -> !ctx.players().isEmpty());
                        ctx.waitTicks(5);
                        EntityUnit serverPlayer = ctx.player(0);
                        Objects.requireNonNull(api.units().create(craftingStationScreen)).open(serverPlayer, Text.literal("Crafting Station"), station);

                        ctx.signal("minecraft_station_ready");
                        ctx.await("minecraft_before_captured", Duration.ofSeconds(30));

                        ItemUnit crafted = output.remove(0);
                        TestAssertions.assertEquals(cake.get(), crafted.feature(), "Taken output must be vanilla cake");
                        TestAssertions.assertEquals(1, crafted.amount(), "Taken output must hold 1 cake");
                        TestAssertions.assertTrue(output.isEmpty(0), "Output slot must be empty after cake is taken");
                        TestAssertions.assertEquals(bucket.get(), grid.get(0, 0).feature(), "Grid (0,0) must hold empty bucket remainder");
                        TestAssertions.assertEquals(bucket.get(), grid.get(1, 0).feature(), "Grid (1,0) must hold empty bucket remainder");
                        TestAssertions.assertEquals(bucket.get(), grid.get(2, 0).feature(), "Grid (2,0) must hold empty bucket remainder");
                        TestAssertions.assertTrue(grid.isEmpty(1, 1), "Grid (1,1) egg must be consumed");

                        ctx.signal("minecraft_station_crafted");
                        ctx.await("minecraft_after_captured");
                    })
                    .onClient(0, ctx -> {
                        ctx.await("minecraft_station_ready");
                        ctx.setFov(70.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.62, 0.5, 180.0F, 0.0F, 0.0F);
                        ctx.waitUntil(() -> ctx.screen() != null);
                        ctx.waitTicks(5);
                        ctx.waitFrames(6);

                        Image beforeShot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(beforeShot, "Minecraft crafting station before-craft screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/crafting_station_minecraft_before", beforeShot);
                        ctx.signal("minecraft_before_captured");

                        ctx.await("minecraft_station_crafted");
                        ctx.waitTicks(5);
                        ctx.waitFrames(6);

                        Image afterShot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(afterShot, "Minecraft crafting station after-craft screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/crafting_station_minecraft_after", afterShot);
                        ImageAssertions.Diff diff = ImageAssertions.compare(beforeShot, afterShot, 10);
                        TestAssertions.assertTrue(diff.differentPixels() > 0, "Minecraft crafting station UI must visually update after crafting");
                        ctx.signal("minecraft_after_captured");
                    })
                    .build(id));

            // =========================================================================
            // Test 7: Minecraft Recipe Variant — Fast Furnace (Vanilla Raw Iron -> Iron Ingot)
            // =========================================================================
            Location mcFurnaceVisualTestId = NexoTestMod.id("recipe_fast_furnace_minecraft_visual");
            nexo.features().register(Feature.Type.TEST, mcFurnaceVisualTestId, (id, policy) -> SimpleTest.multiplayer(1)
                    .resolution(384, 336)
                    .onServer(ctx -> {
                        Nexo api = ctx.nexo();
                        WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Server world must not be null");
                        Vector3i pos = new Vector3i(2, 64, 4);
                        ctx.runCommand("setblock 2 64 4 " + FAST_FURNACE);
                        ctx.waitTicks(5);

                        BlockUnit furnace = TestAssertions.assertNotNull(world.getBlock(pos), "Fast furnace block must exist");
                        Vault.Slotted<ItemUnit> input = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(furnace.vault(ItemUnit.class, "input"), "Fast furnace must have input vault");
                        Vault.Slotted<ItemUnit> output = (Vault.Slotted<ItemUnit>) TestAssertions.assertNotNull(furnace.vault(ItemUnit.class, "output"), "Fast furnace must have output vault");

                        Feature.Identity<ItemBase> rawIron = api.minecraft().v1211().items().rawIron();
                        Feature.Identity<ItemBase> ironIngot = api.minecraft().v1211().items().ironIngot();

                        ctx.waitUntil(() -> !ctx.players().isEmpty());
                        ctx.waitTicks(5);
                        EntityUnit serverPlayer = ctx.player(0);
                        Objects.requireNonNull(api.units().create(fastFurnaceScreen)).open(serverPlayer, Text.literal("Fast Furnace"), furnace);

                        ctx.signal("minecraft_furnace_idle");
                        ctx.await("minecraft_idle_captured", Duration.ofSeconds(30));

                        pauseFurnaceTick.set(false);
                        input.set(0, Objects.requireNonNull(api.units().create(rawIron, 1)));
                        ctx.waitUntil(() -> {
                            int progress = Objects.requireNonNullElse(furnace.getData(furnaceProgressData), 0);
                            int duration = Objects.requireNonNullElse(furnace.getData(furnaceDurationData), 0);
                            if (duration > 0 && progress >= duration / 2 && output.isEmpty(0)) {
                                pauseFurnaceTick.set(true);
                                furnace.setData(furnaceProgressData, duration / 2);
                                return true;
                            }
                            return false;
                        });
                        ctx.signal("minecraft_furnace_mid");
                        ctx.await("minecraft_mid_captured");
                        pauseFurnaceTick.set(false);

                        ctx.waitUntil(() -> !output.isEmpty(0));
                        TestAssertions.assertTrue(input.isEmpty(0), "Fast furnace input must be empty after Minecraft smelting");
                        TestAssertions.assertEquals(ironIngot.get(), output.get(0).feature(), "Fast furnace output must be Minecraft iron_ingot");
                        TestAssertions.assertEquals(1, output.get(0).amount(), "Fast furnace output must hold 1 iron_ingot");
                        ctx.signal("minecraft_furnace_done");
                        ctx.await("minecraft_done_captured");
                    })
                    .onClient(0, ctx -> {
                        ctx.await("minecraft_furnace_idle");
                        ctx.setFov(70.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.62, 0.5, 180.0F, 0.0F, 0.0F);
                        ctx.waitUntil(() -> ctx.screen() != null);
                        ctx.waitTicks(5);
                        WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Client world must not be null");
                        BlockUnit furnace = TestAssertions.assertNotNull(world.getBlock(new Vector3i(2, 64, 4)), "Client fast furnace block must exist");
                        activeFurnaceView.set(furnace);
                        ctx.waitFrames(4);
                        Image idleShot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(idleShot, "Minecraft fast furnace idle screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_minecraft_idle", idleShot);
                        ctx.signal("minecraft_idle_captured");

                        ctx.await("minecraft_furnace_mid");
                        ctx.waitTicks(3);
                        ctx.waitFrames(4);
                        Image midShot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(midShot, "Minecraft fast furnace mid-smelt screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_minecraft_mid", midShot);
                        TestAssertions.assertTrue(ImageAssertions.compare(idleShot, midShot, 10).differentPixels() > 0, "Minecraft fast furnace UI must show raw_iron & smelting progress bar");
                        ctx.signal("minecraft_mid_captured");

                        ctx.await("minecraft_furnace_done");
                        ctx.waitTicks(3);
                        ctx.waitFrames(4);
                        Image doneShot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(doneShot, "Minecraft fast furnace completed screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "recipe/fast_furnace_minecraft_done", doneShot);
                        TestAssertions.assertTrue(ImageAssertions.compare(midShot, doneShot, 10).differentPixels() > 0, "Minecraft fast furnace UI must update when smelting finishes");
                        ctx.signal("minecraft_done_captured");
                    })
                    .build(id));
        }
    }

    private static void drawTexturedRect(
            @NotNull Graphics2D graphics,
            @NotNull Location texture,
            float x, float y, float width, float height,
            float u0, float v0, float u1, float v1
    ) {
        Material<Location> mat = new Material<>(texture, texture, Color.WHITE, CullMode.DISABLED, BlendMode.ALPHA);
        graphics.bindMaterial(mat);
        graphics.color(1.0F, 1.0F, 1.0F, 1.0F);
        graphics.begin(PrimitiveType.QUADS, VertexLayout.POSITION_TEX);
        graphics.vertex(x, y + height, 0.0F, u0, v1);
        graphics.vertex(x + width, y + height, 0.0F, u1, v1);
        graphics.vertex(x + width, y, 0.0F, u1, v0);
        graphics.vertex(x, y, 0.0F, u0, v0);
        graphics.end();
    }

    private static @Nullable Vault.Grid<ItemUnit> findGrid(@NotNull RecipeUnit recipe) {
        for (String key : recipe.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, key);
            if (vault instanceof Vault.Grid<ItemUnit> grid) {
                return grid;
            }
        }
        return null;
    }

    private static @Nullable Vault<ItemUnit> findNonGridItemVault(@NotNull RecipeUnit recipe, @Nullable Vault.Grid<ItemUnit> grid) {
        String gridKey = null;
        for (String key : recipe.vaults(ItemUnit.class)) {
            if (recipe.vault(ItemUnit.class, key) instanceof Vault.Grid<?>) {
                gridKey = key;
                break;
            }
        }
        for (String key : recipe.vaults(ItemUnit.class)) {
            if (key.equals(gridKey)) {
                continue;
            }
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, key);
            if (vault != null) {
                return vault;
            }
        }
        return null;
    }

    private static @Nullable Vault<ItemUnit> findFirstItemVault(@NotNull RecipeUnit recipe) {
        for (String key : recipe.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, key);
            if (vault != null) {
                return vault;
            }
        }
        return null;
    }

    private static @Nullable Vault<ItemUnit> findSecondItemVault(@NotNull RecipeUnit recipe, @Nullable Vault<ItemUnit> first) {
        boolean skippedFirst = false;
        for (String key : recipe.vaults(ItemUnit.class)) {
            Vault<ItemUnit> vault = recipe.vault(ItemUnit.class, key);
            if (vault == null) {
                continue;
            }
            if (!skippedFirst) {
                skippedFirst = true;
                continue;
            }
            return vault;
        }
        return null;
    }

}
