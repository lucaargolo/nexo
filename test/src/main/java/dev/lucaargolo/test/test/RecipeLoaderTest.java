package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft112RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft113RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft114RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft116RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1205RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft120RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1212RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft264RecipeLoader;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.language.loader.LangLanguageLoader;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1152ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft12111ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1212ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1216ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1219ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft18ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft19ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft261ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft263ModelLoader;
import dev.lucaargolo.nexo.api.role.recipe.CuttingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmeltingRole;
import dev.lucaargolo.nexo.api.role.recipe.SmithingRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

public final class RecipeLoaderTest {

    private RecipeLoaderTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // 1. File-backed recipe resource combining 1.21.9+ ID (iron_chain), 1.20.4 ID (scute), and 1.21.2+ string/tag syntax
        Location fileRecipeId = NexoTestMod.id("loader_shaped");
        Feature.Identity<RecipeBase> fileRecipe = nexo.registerFeature(Feature.Type.RECIPE, fileRecipeId, nexo.getResource(Resource.Type.RECIPE, fileRecipeId));

        // 2. 1.21.1 shaped recipe (object ingredients + result.id + legacy alias scute -> turtle_scute)
        Feature.Identity<RecipeBase> mc1211Shaped = registerJson(nexo, "loader_1211_shaped", """
                {
                  "type": "minecraft:crafting_shaped",
                  "pattern": [
                    "S"
                  ],
                  "key": {
                    "S": { "item": "minecraft:scute" }
                  },
                  "result": {
                    "id": "minecraft:clock",
                    "count": 1
                  }
                }
                """, Resource.Policy.STRICT);

        // 3. Legacy 1.12/1.20.4 shaped recipe (un-namespaced type, "item" result, legacy IDs: grass -> short_grass, sign -> oak_sign)
        Feature.Identity<RecipeBase> legacyShaped = registerJson(nexo, "loader_legacy_shaped", """
                {
                  "type": "crafting_shaped",
                  "pattern": [
                    "G",
                    "S"
                  ],
                  "key": {
                    "G": { "item": "minecraft:grass" },
                    "S": { "item": "minecraft:sign" }
                  },
                  "result": {
                    "item": "minecraft:emerald",
                    "count": 1
                  }
                }
                """, Resource.Policy.STRICT);

        // 3. Shapeless recipe with overlapping tag + specific item + 1.21.2+ string array alternatives
        Feature.Identity<RecipeBase> shapeless = registerJson(nexo, "loader_shapeless", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    "#minecraft:planks",
                    "minecraft:oak_planks",
                    ["minecraft:coal", "minecraft:charcoal"]
                  ],
                  "result": {
                    "id": "minecraft:torch",
                    "count": 4
                  }
                }
                """, Resource.Policy.STRICT);

        // 4. Legacy smelting (1.14-1.20.4 string result) & modern blasting (1.20.5+ object result)
        Feature.Identity<RecipeBase> legacySmelting = registerJson(nexo, "loader_legacy_smelting", """
                {
                  "type": "minecraft:smelting",
                  "ingredient": { "item": "minecraft:raw_iron" },
                  "result": "minecraft:iron_ingot",
                  "experience": 0.7,
                  "cookingtime": 180
                }
                """, Resource.Policy.STRICT);

        Feature.Identity<RecipeBase> modernBlasting = registerJson(nexo, "loader_modern_blasting", """
                {
                  "type": "minecraft:blasting",
                  "ingredient": "minecraft:raw_gold",
                  "result": { "id": "minecraft:gold_ingot" },
                  "cookingtime": 90
                }
                """, Resource.Policy.STRICT);

        // 5. Legacy stonecutting (string result + root count)
        Feature.Identity<RecipeBase> legacyStonecutting = registerJson(nexo, "loader_legacy_stonecutting", """
                {
                  "type": "minecraft:stonecutting",
                  "ingredient": { "item": "minecraft:stone" },
                  "result": "minecraft:stone_slab",
                  "count": 2
                }
                """, Resource.Policy.STRICT);

        // 6. Smithing transform (1.20+) and legacy smithing (1.16, no template)
        Feature.Identity<RecipeBase> smithingTransform = registerJson(nexo, "loader_smithing_transform", """
                {
                  "type": "minecraft:smithing_transform",
                  "template": "minecraft:netherite_upgrade_smithing_template",
                  "base": "minecraft:diamond_sword",
                  "addition": "minecraft:netherite_ingot",
                  "result": { "id": "minecraft:netherite_sword" }
                }
                """, Resource.Policy.STRICT);

        Feature.Identity<RecipeBase> legacySmithing = registerJson(nexo, "loader_legacy_smithing", """
                {
                  "type": "minecraft:smithing",
                  "base": { "item": "minecraft:diamond_pickaxe" },
                  "addition": { "item": "minecraft:netherite_ingot" },
                  "result": { "item": "minecraft:netherite_pickaxe" }
                }
                """, Resource.Policy.STRICT);

        // 7. 1.21.2+ crafting_transmute
        Feature.Identity<RecipeBase> transmute = registerJson(nexo, "loader_transmute", """
                {
                  "type": "minecraft:crafting_transmute",
                  "input": "minecraft:shulker_box",
                  "material": "minecraft:red_dye",
                  "result": "minecraft:red_shulker_box"
                }
                """, Resource.Policy.STRICT);

        // 8. Lenient cross-version: drops unknown future alternative inside array, still succeeds
        Feature.Identity<RecipeBase> lenientPartialAlt = registerJson(nexo, "loader_lenient_alt", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    ["minecraft:nonexistent_future_item", "minecraft:diamond"]
                  ],
                  "result": { "id": "minecraft:emerald", "count": 1 }
                }
                """, Resource.Policy.LENIENT);

        // 9. Lenient cross-version: unknown required Minecraft item leaves identity UNBOUND without crashing
        Location missingItemId = NexoTestMod.id("loader_lenient_missing");
        Feature.Identity<RecipeBase> lenientMissing = registerJson(nexo, "loader_lenient_missing", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": ["minecraft:nonexistent_future_item"],
                  "result": { "id": "minecraft:diamond" }
                }
                """, Resource.Policy.LENIENT);

        // 10. Lenient unsupported recipe type leaves identity UNBOUND without crashing
        Feature.Identity<RecipeBase> lenientUnsupported = registerJson(nexo, "loader_lenient_unsupported", """
                {
                  "type": "minecraft:crafting_special_armordye"
                }
                """, Resource.Policy.LENIENT);

        nexo.registerFeature(Feature.Type.TEST, NexoTestMod.id("recipe_loader"), id -> SimpleTest.server()
                .onServer(test -> {
                    // Verify file-backed recipe with mirrored matching & multi-version IDs (iron_chain->chain, scute->turtle_scute)
                    TestAssertions.assertTrue(fileRecipe.isPresent(), "File-backed recipe must be BOUND");
                    TestAssertions.assertTrue(fileRecipe.get().has(ShapedCraftingRole.class), "File-backed recipe must have ShapedCraftingRole");
                    ShapedCraftingRole shapedRole = fileRecipe.get().get(ShapedCraftingRole.class);
                    TestAssertions.assertEquals(2, shapedRole.width(), "Trimmed shaped width must be 2");
                    TestAssertions.assertEquals(2, shapedRole.height(), "Trimmed shaped height must be 2");

                    // Craft mirrored: [turtle_scute, chain] / [empty, oak_planks]
                    Vault.Grid<ItemUnit> grid = new TestVaults.MemoryItemGridVault(nexo, 3, 3);
                    Vault.Slotted<ItemUnit> out = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    grid.set(1, 0, requireItem(nexo, nexo.minecraft().items().turtleScute(), 1));
                    grid.set(2, 0, requireItem(nexo, nexo.minecraft().items().ironChain(), 1));
                    grid.set(2, 1, requireItem(nexo, nexo.minecraft().items().oakPlanks(), 1));
                    RecipeUnit unit = Objects.requireNonNull(nexo.unit(fileRecipe, vaults(grid, out)));
                    TestAssertions.assertTrue(fileRecipe.get().matches(unit, test.world()), "Mirrored file recipe must match");
                    TestAssertions.assertTrue(fileRecipe.get().craft(unit, test.world(), false), "Mirrored file recipe must craft");
                    TestAssertions.assertEquals(2, out.get(0).amount(), "Crafted compass count must be 2");
                    TestAssertions.assertEquals(nexo.minecraft().items().compass().get(), out.get(0).feature(), "Crafted item must be compass");

                    // Verify 1.21.1 shaped recipe (object ingredient + result.id)
                    TestAssertions.assertTrue(mc1211Shaped.isPresent(), "1.21.1 shaped recipe must be BOUND");
                    Vault.Grid<ItemUnit> v1211Grid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> v1211Out = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    v1211Grid.set(0, 0, requireItem(nexo, nexo.minecraft().items().turtleScute(), 1));
                    RecipeUnit v1211Unit = Objects.requireNonNull(nexo.unit(mc1211Shaped, vaults(v1211Grid, v1211Out)));
                    TestAssertions.assertTrue(mc1211Shaped.get().craft(v1211Unit, test.world(), false), "1.21.1 shaped recipe must craft");
                    TestAssertions.assertEquals(nexo.minecraft().items().clock().get(), v1211Out.get(0).feature(), "1.21.1 shaped result must be clock");

                    // Verify versioned loader isolation across all recipe, model, and language versions
                    byte[] sample1205 = """
                            {"type":"minecraft:crafting_shaped","pattern":["S"],"key":{"S":{"item":"minecraft:diamond"}},"result":{"id":"minecraft:clock","count":1}}
                            """.getBytes(StandardCharsets.UTF_8);
                    Location samplePath = NexoTestMod.id("recipes/isolation.json");
                    TestAssertions.assertTrue(new Minecraft112RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.12 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft113RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.13 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft114RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.14 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft116RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.16 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft120RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.20 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1205RecipeLoader().load(nexo, samplePath, sample1205) != null, "1.20.5 must accept 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1212RecipeLoader().load(nexo, samplePath, sample1205) == null, "1.21.2 must decline 1.20.5");

                    byte[] sample113Tag = """
                            {"type":"minecraft:crafting_shapeless","ingredients":[{"tag":"minecraft:planks"}],"result":{"item":"minecraft:stick","count":1}}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft112RecipeLoader().load(nexo, samplePath, sample113Tag) == null, "1.12 must decline tag ingredient");
                    TestAssertions.assertTrue(new Minecraft113RecipeLoader().load(nexo, samplePath, sample113Tag) != null, "1.13 must accept tag ingredient");

                    byte[] sample264Brewing = """
                            {"type":"minecraft:brewing","input":"minecraft:glass_bottle","reagent":"minecraft:nether_wart","result":"minecraft:potion"}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1212RecipeLoader().load(nexo, samplePath, sample264Brewing) == null, "1.21.2 must decline 26.4 brewing");
                    TestAssertions.assertTrue(new Minecraft264RecipeLoader().load(nexo, samplePath, sample264Brewing) != null, "26.4 must accept brewing");

                    // Verify model version loader progression (1.8 -> 26.3)
                    Location modelPath = NexoTestMod.id("models/isolation.json");
                    byte[] model18 = """
                            {"textures":{"all":"minecraft:block/stone"},"display":{"thirdperson":{"scale":[1,1,1]}},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertNotNull(new Minecraft18ModelLoader().load(nexo, modelPath, model18), "1.8 model loader must accept legacy thirdperson");
                    TestAssertions.assertTrue(new Minecraft19ModelLoader().load(nexo, modelPath, model18) == null, "1.9 model loader must decline legacy thirdperson");

                    byte[] model1216 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"rotation":{"origin":[8,8,8],"axis":"y","angle":15},"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1152ModelLoader().load(nexo, modelPath, model1216) == null, "1.15.2 must decline non-22.5 angle");
                    TestAssertions.assertTrue(new Minecraft1212ModelLoader().load(nexo, modelPath, model1216) == null, "1.21.2 must decline non-22.5 angle");
                    TestAssertions.assertNotNull(new Minecraft1216ModelLoader().load(nexo, modelPath, model1216), "1.21.6 must accept arbitrary angle");

                    byte[] model12111 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"rotation":{"origin":[8,8,8],"x":15,"y":30,"z":0},"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1219ModelLoader().load(nexo, modelPath, model12111) == null, "1.21.9 must decline multi-axis rotation");
                    TestAssertions.assertNotNull(new Minecraft12111ModelLoader().load(nexo, modelPath, model12111), "1.21.11 must accept multi-axis rotation");

                    byte[] model261 = """
                            {"textures":{"all":{"sprite":"minecraft:block/stone","force_translucent":true}},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft12111ModelLoader().load(nexo, modelPath, model261) == null, "1.21.11 must decline 26.1 sprite object");
                    TestAssertions.assertNotNull(new Minecraft261ModelLoader().load(nexo, modelPath, model261), "26.1 must accept sprite object");

                    byte[] model263 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"shade_direction_override":"up","faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft261ModelLoader().load(nexo, modelPath, model263) == null, "26.1 must decline 26.3 shade_direction_override");
                    Model loaded263 = new Minecraft263ModelLoader().load(nexo, modelPath, model263);
                    TestAssertions.assertNotNull(loaded263, "26.3 must accept shade_direction_override");

                    // Verify LangLanguageLoader (.lang format from 1.0 - 1.12.2)
                    Language legacyLang = new LangLanguageLoader().load(
                            nexo,
                            NexoTestMod.id("lang/en_US.lang"),
                            "# Comment line\n\ntile.stone.name=Stone\nitem.apple.name=Red=Apple\n".getBytes(StandardCharsets.UTF_8)
                    );
                    TestAssertions.assertEquals("en_us", legacyLang.locale(), "LangLanguageLoader must normalize locale to lowercase");
                    TestAssertions.assertEquals("Stone", legacyLang.entries().get("tile.stone.name"), "LangLanguageLoader must parse key=value");
                    TestAssertions.assertEquals("Red=Apple", legacyLang.entries().get("item.apple.name"), "LangLanguageLoader must preserve '=' inside values");

                    // Verify legacy shaped (grass -> short_grass, sign -> oak_sign)
                    TestAssertions.assertTrue(legacyShaped.isPresent(), "Legacy shaped recipe must be BOUND");
                    Vault.Grid<ItemUnit> legacyGrid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> legacyOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    legacyGrid.set(0, 0, requireItem(nexo, nexo.minecraft().items().shortGrass(), 1));
                    legacyGrid.set(0, 1, requireItem(nexo, nexo.minecraft().items().oakSign(), 1));
                    RecipeUnit legacyUnit = Objects.requireNonNull(nexo.unit(legacyShaped, vaults(legacyGrid, legacyOut)));
                    TestAssertions.assertTrue(legacyShaped.get().craft(legacyUnit, test.world(), false), "Legacy shaped recipe must craft");
                    TestAssertions.assertEquals(nexo.minecraft().items().emerald().get(), legacyOut.get(0).feature(), "Legacy shaped result must be emerald");

                    // Verify shapeless bipartite matching (oak_planks first, birch_planks second, charcoal third)
                    TestAssertions.assertTrue(shapeless.isPresent(), "Shapeless recipe must be BOUND");
                    TestAssertions.assertTrue(shapeless.get().has(ShapelessCraftingRole.class), "Must have ShapelessCraftingRole");
                    Vault.Grid<ItemUnit> slGrid = new TestVaults.MemoryItemGridVault(nexo, 3, 3);
                    Vault.Slotted<ItemUnit> slOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    slGrid.set(0, 0, requireItem(nexo, nexo.minecraft().items().oakPlanks(), 1));
                    slGrid.set(1, 0, requireItem(nexo, nexo.minecraft().items().birchPlanks(), 1));
                    slGrid.set(2, 0, requireItem(nexo, nexo.minecraft().items().charcoal(), 1));
                    RecipeUnit slUnit = Objects.requireNonNull(nexo.unit(shapeless, vaults(slGrid, slOut)));
                    TestAssertions.assertTrue(shapeless.get().craft(slUnit, test.world(), false), "Shapeless recipe must match via bipartite matching");
                    TestAssertions.assertEquals(4, slOut.get(0).amount(), "Shapeless output count must be 4");

                    // Verify cooking (legacy smelting & modern blasting)
                    TestAssertions.assertTrue(legacySmelting.isPresent(), "Legacy smelting must be BOUND");
                    TestAssertions.assertEquals(180, legacySmelting.get().get(SmeltingRole.class).duration(), "Smelting duration must be 180");
                    Vault.Slotted<ItemUnit> smeltIn = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> smeltOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    smeltIn.set(0, requireItem(nexo, nexo.minecraft().items().rawIron(), 1));
                    RecipeUnit smeltUnit = Objects.requireNonNull(nexo.unit(legacySmelting, vaults(smeltIn, smeltOut)));
                    TestAssertions.assertTrue(legacySmelting.get().craft(smeltUnit, test.world(), false), "Legacy smelting must craft");
                    TestAssertions.assertEquals(nexo.minecraft().items().ironIngot().get(), smeltOut.get(0).feature(), "Smelting output must be iron_ingot");

                    TestAssertions.assertTrue(modernBlasting.isPresent(), "Modern blasting must be BOUND");
                    TestAssertions.assertEquals(90, modernBlasting.get().get(SmeltingRole.class).duration(), "Blasting duration must be 90");
                    TestAssertions.assertTrue(modernBlasting.get().is(Objects.requireNonNull(nexo.minecraft().recipeTags().blasting())), "Blasting tag must be set");

                    // Verify legacy stonecutting
                    TestAssertions.assertTrue(legacyStonecutting.isPresent(), "Legacy stonecutting must be BOUND");
                    TestAssertions.assertTrue(legacyStonecutting.get().has(CuttingRole.class), "Must have CuttingRole");
                    Vault.Slotted<ItemUnit> cutIn = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> cutOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    cutIn.set(0, requireItem(nexo, nexo.minecraft().items().stone(), 1));
                    RecipeUnit cutUnit = Objects.requireNonNull(nexo.unit(legacyStonecutting, vaults(cutIn, cutOut)));
                    TestAssertions.assertTrue(legacyStonecutting.get().craft(cutUnit, test.world(), false), "Stonecutting must craft");
                    TestAssertions.assertEquals(2, cutOut.get(0).amount(), "Stonecutting count must be 2");

                    // Verify smithing transform & legacy smithing
                    TestAssertions.assertTrue(smithingTransform.isPresent(), "Smithing transform must be BOUND");
                    TestAssertions.assertTrue(smithingTransform.get().has(SmithingRole.class), "Must have SmithingRole");
                    Vault.Slotted<ItemUnit> smIn = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    Vault.Slotted<ItemUnit> smOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    smIn.set(0, requireItem(nexo, nexo.minecraft().items().netheriteUpgradeSmithingTemplate(), 1));
                    smIn.set(1, requireItem(nexo, nexo.minecraft().items().diamondSword(), 1));
                    smIn.set(2, requireItem(nexo, nexo.minecraft().items().netheriteIngot(), 1));
                    RecipeUnit smUnit = Objects.requireNonNull(nexo.unit(smithingTransform, vaults(smIn, smOut)));
                    TestAssertions.assertTrue(smithingTransform.get().craft(smUnit, test.world(), false), "Smithing transform must craft");
                    TestAssertions.assertEquals(nexo.minecraft().items().netheriteSword().get(), smOut.get(0).feature(), "Result must be netherite_sword");

                    TestAssertions.assertTrue(legacySmithing.isPresent(), "Legacy smithing must be BOUND");
                    Vault.Slotted<ItemUnit> lsmIn = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    Vault.Slotted<ItemUnit> lsmOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    lsmIn.set(1, requireItem(nexo, nexo.minecraft().items().diamondPickaxe(), 1));
                    lsmIn.set(2, requireItem(nexo, nexo.minecraft().items().netheriteIngot(), 1));
                    RecipeUnit lsmUnit = Objects.requireNonNull(nexo.unit(legacySmithing, vaults(lsmIn, lsmOut)));
                    TestAssertions.assertTrue(legacySmithing.get().craft(lsmUnit, test.world(), false), "Legacy smithing must craft with empty template slot");
                    TestAssertions.assertEquals(nexo.minecraft().items().netheritePickaxe().get(), lsmOut.get(0).feature(), "Result must be netherite_pickaxe");

                    // Verify 1.21.2+ transmute
                    TestAssertions.assertTrue(transmute.isPresent(), "Transmute recipe must be BOUND");
                    Vault.Grid<ItemUnit> trGrid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> trOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    trGrid.set(0, 0, requireItem(nexo, nexo.minecraft().items().shulkerBox(), 1));
                    trGrid.set(1, 1, requireItem(nexo, nexo.minecraft().items().redDye(), 1));
                    RecipeUnit trUnit = Objects.requireNonNull(nexo.unit(transmute, vaults(trGrid, trOut)));
                    TestAssertions.assertTrue(transmute.get().craft(trUnit, test.world(), false), "Transmute must craft");
                    TestAssertions.assertEquals(nexo.minecraft().items().redShulkerBox().get(), trOut.get(0).feature(), "Result must be red_shulker_box");

                    // Verify LENIENT policies
                    TestAssertions.assertTrue(lenientPartialAlt.isPresent(), "Lenient alternative array must survive missing future item");
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, lenientMissing.status(), "Lenient missing required item must stay UNBOUND");
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, lenientUnsupported.status(), "Lenient unsupported type must stay UNBOUND");

                    // Verify STRICT policies fail fast on missing item or unsupported type
                    boolean strictMissingThrew = false;
                    try {
                        nexo.registerResource(
                                Resource.Type.RECIPE,
                                missingItemId.withPathSuffix("_strict.json"),
                                """
                                {"type":"minecraft:crafting_shapeless","ingredients":["minecraft:nonexistent_future_item"],"result":{"id":"minecraft:diamond"}}
                                """.getBytes(StandardCharsets.UTF_8),
                                Resource.Policy.STRICT
                        );
                    } catch (RuntimeException expected) {
                        strictMissingThrew = true;
                    }
                    TestAssertions.assertTrue(strictMissingThrew, "STRICT policy must throw on unknown Minecraft item");

                    boolean strictUnsupportedThrew = false;
                    try {
                        nexo.registerResource(
                                Resource.Type.RECIPE,
                                NexoTestMod.id("loader_strict_unsupported.json"),
                                """
                                {"type":"minecraft:crafting_special_armordye"}
                                """.getBytes(StandardCharsets.UTF_8),
                                Resource.Policy.STRICT
                        );
                    } catch (RuntimeException expected) {
                        strictUnsupportedThrew = true;
                    }
                    TestAssertions.assertTrue(strictUnsupportedThrew, "STRICT policy must throw on unsupported recipe type");
                })
                .build(id));
    }

    private static @NotNull Feature.Identity<RecipeBase> registerJson(
            @NotNull Nexo nexo,
            @NotNull String name,
            @NotNull String json,
            @NotNull Resource.Policy policy
    ) {
        Location id = NexoTestMod.id(name);
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        if (policy == Resource.Policy.STRICT) {
            Resource<Function<Feature.Identity<?>, RecipeBase>> resource = nexo.registerResource(Resource.Type.RECIPE, id.withPathSuffix(".json"), bytes, policy);
            return nexo.registerFeature(Feature.Type.RECIPE, id, policy, resource);
        }
        return nexo.registerFeature(Feature.Type.RECIPE, id, policy, (identity, ignored) -> {
            Function<Feature.Identity<?>, RecipeBase> factory = ResourceLoader.load(nexo, Resource.Type.RECIPE, id.withPathSuffix(".json"), bytes, policy);
            return factory != null ? factory.apply(identity) : null;
        });
    }

    private static @NotNull ItemUnit requireItem(@NotNull Nexo nexo, @NotNull Feature.Identity<ItemBase> item, int count) {
        return Objects.requireNonNull(nexo.unit(item, count));
    }

    private static @NotNull VaultProvider vaults(@NotNull Vault<ItemUnit> input, @NotNull Vault<ItemUnit> output) {
        return new VaultProvider() {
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
                    return Nexo.<Vault<U>>type(Vault.class).cast(input);
                }
                if ("output".equals(key)) {
                    return Nexo.<Vault<U>>type(Vault.class).cast(output);
                }
                return null;
            }
        };
    }

}
