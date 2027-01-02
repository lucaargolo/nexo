package dev.lucaargolo.test.test;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1120RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1130RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1140RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1160RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1205RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1200RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft1212RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.Minecraft2630RecipeLoader;
import dev.lucaargolo.nexo.api.feature.recipe.loader.MinecraftRecipeLoader;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.language.loader.LangLanguageLoader;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1152ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft12111ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1212ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1216ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft1219ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft180ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft190ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft2610ModelLoader;
import dev.lucaargolo.nexo.api.resource.model.loader.Minecraft2630ModelLoader;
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
        // 1. File-backed recipe resource (26.4.1: iron_chain -> chain, turtle_scute, #planks)
        Location fileRecipeId = NexoTestMod.id("loader_shaped");
        Feature.Identity<RecipeBase> fileRecipe = nexo.features().register(
                Feature.Type.RECIPE,
                fileRecipeId,
                nexo.resources().get(Resource.Type.RECIPE, fileRecipeId, nexo.minecraft().v2641())
        );

        // 2. 1.21.1 shaped recipe (object ingredients + result.id)
        Feature.Identity<RecipeBase> mc1211Shaped = registerJson(nexo, nexo.minecraft().v1211(), "loader_1211_shaped", """
                {
                  "type": "minecraft:crafting_shaped",
                  "pattern": [
                    "S"
                  ],
                  "key": {
                    "S": { "item": "minecraft:turtle_scute" }
                  },
                  "result": {
                    "id": "minecraft:clock",
                    "count": 1
                  }
                }
                """, Resource.Policy.STRICT);

        // 3a. 1.12.2 shaped recipe (minecraft:grass -> grass_block, minecraft:sign -> oak_sign)
        Feature.Identity<RecipeBase> legacy112Shaped = registerJson(nexo, nexo.minecraft().v1122(), "loader_legacy_112_shaped", """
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

        // 3b. 1.20.2 shaped recipe (same minecraft:grass -> short_grass, minecraft:scute -> turtle_scute)
        Feature.Identity<RecipeBase> legacy1202Shaped = registerJson(nexo, nexo.minecraft().v1202(), "loader_legacy_1202_shaped", """
                {
                  "type": "minecraft:crafting_shaped",
                  "pattern": [
                    "G",
                    "S"
                  ],
                  "key": {
                    "G": { "item": "minecraft:grass" },
                    "S": { "item": "minecraft:scute" }
                  },
                  "result": {
                    "item": "minecraft:emerald",
                    "count": 1
                  }
                }
                """, Resource.Policy.STRICT);

        // 3d. 1.12.2 recipe with legacy metadata "data" resolves items directly and ignores data
        Feature.Identity<RecipeBase> legacy112DataIgnored = registerJson(nexo, nexo.minecraft().v1122(), "loader_legacy_112_data_ignored", """
                {
                  "type": "crafting_shaped",
                  "pattern": [
                    "S"
                  ],
                  "key": {
                    "S": { "item": "minecraft:stone", "data": 1 }
                  },
                  "result": {
                    "item": "minecraft:stone",
                    "data": 1,
                    "count": 1
                  }
                }
                """, Resource.Policy.STRICT);

        // 3c. 1.20.3 shaped recipe with removed minecraft:grass stays UNBOUND in LENIENT
        Feature.Identity<RecipeBase> grass1203Missing = registerJson(nexo, nexo.minecraft().v1203(), "loader_1203_grass_missing", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    { "item": "minecraft:grass" }
                  ],
                  "result": {
                    "item": "minecraft:emerald",
                    "count": 1
                  }
                }
                """, Resource.Policy.LENIENT);

        // 4. Shapeless recipe with overlapping tag + specific item + 1.21.2+ string array alternatives
        Feature.Identity<RecipeBase> shapeless = registerJson(nexo, nexo.minecraft().v1212(), "loader_shapeless", """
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

        // 5. Legacy smelting (1.14-1.20.4 string result) & modern blasting (1.21.2+ object result)
        Feature.Identity<RecipeBase> legacySmelting = registerJson(nexo, nexo.minecraft().v1202(), "loader_legacy_smelting", """
                {
                  "type": "minecraft:smelting",
                  "ingredient": { "item": "minecraft:raw_iron" },
                  "result": "minecraft:iron_ingot",
                  "experience": 0.7,
                  "cookingtime": 180
                }
                """, Resource.Policy.STRICT);

        Feature.Identity<RecipeBase> modernBlasting = registerJson(nexo, nexo.minecraft().v1212(), "loader_modern_blasting", """
                {
                  "type": "minecraft:blasting",
                  "ingredient": "minecraft:raw_gold",
                  "result": { "id": "minecraft:gold_ingot" },
                  "cookingtime": 90
                }
                """, Resource.Policy.STRICT);

        // 6. Legacy stonecutting (string result + root count)
        Feature.Identity<RecipeBase> legacyStonecutting = registerJson(nexo, nexo.minecraft().v1202(), "loader_legacy_stonecutting", """
                {
                  "type": "minecraft:stonecutting",
                  "ingredient": { "item": "minecraft:stone" },
                  "result": "minecraft:stone_slab",
                  "count": 2
                }
                """, Resource.Policy.STRICT);

        // 7. Smithing transform (1.21.2+) and legacy smithing (1.16, no template)
        Feature.Identity<RecipeBase> smithingTransform = registerJson(nexo, nexo.minecraft().v1212(), "loader_smithing_transform", """
                {
                  "type": "minecraft:smithing_transform",
                  "template": "minecraft:netherite_upgrade_smithing_template",
                  "base": "minecraft:diamond_sword",
                  "addition": "minecraft:netherite_ingot",
                  "result": { "id": "minecraft:netherite_sword" }
                }
                """, Resource.Policy.STRICT);

        Feature.Identity<RecipeBase> legacySmithing = registerJson(nexo, nexo.minecraft().v1160(), "loader_legacy_smithing", """
                {
                  "type": "minecraft:smithing",
                  "base": { "item": "minecraft:diamond_pickaxe" },
                  "addition": { "item": "minecraft:netherite_ingot" },
                  "result": { "item": "minecraft:netherite_pickaxe" }
                }
                """, Resource.Policy.STRICT);

        // 7b. 1.20.2 historical platform smithing trim must apply runtime trim component when crafted
        Feature.Identity<RecipeBase> legacy1202Trim = registerJson(nexo, nexo.minecraft().v1202(), "loader_legacy_1202_smithing_trim", """
                {
                  "type": "minecraft:smithing_trim",
                  "template": { "item": "minecraft:sentry_armor_trim_smithing_template" },
                  "base": { "item": "minecraft:diamond_chestplate" },
                  "addition": { "item": "minecraft:gold_ingot" },
                  "pattern": "minecraft:sentry"
                }
                """, Resource.Policy.STRICT);

        // 7c. 1.20.5 recipe loader with historical platform resolves runtime component patches
        Feature.Identity<RecipeBase> legacy1202ComponentPatch = registerDirect(
                nexo,
                new Minecraft1205RecipeLoader(),
                nexo.minecraft().v1202(),
                "loader_legacy_1202_component_patch",
                """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    { "item": "minecraft:diamond" }
                  ],
                  "result": {
                    "id": "minecraft:diamond_sword",
                    "components": {
                      "minecraft:custom_name": "Excalibur"
                    }
                  }
                }
                """,
                Resource.Policy.STRICT
        );

        // 7d. 26.4 brewing with historical platform resolves runtime component predicates and patches
        Feature.Identity<RecipeBase> legacy1202Brewing = registerDirect(
                nexo,
                new Minecraft2630RecipeLoader(),
                nexo.minecraft().v1202(),
                "loader_legacy_1202_brewing",
                """
                {
                  "type": "minecraft:brewing",
                  "input": {
                    "item": "minecraft:glass_bottle",
                    "!minecraft:custom_name": true
                  },
                  "reagent": "minecraft:nether_wart",
                  "result": {
                    "id": "minecraft:potion",
                    "components": {
                      "minecraft:custom_name": "Brewed"
                    }
                  }
                }
                """,
                Resource.Policy.STRICT
        );

        // 7e. 26.4 imbue with historical platform copies runtime potion contents
        Feature.Identity<RecipeBase> legacy1202Imbue = registerDirect(
                nexo,
                new Minecraft2630RecipeLoader(),
                nexo.minecraft().v1202(),
                "loader_legacy_1202_imbue",
                """
                {
                  "type": "minecraft:crafting_imbue",
                  "source": "minecraft:potion",
                  "material": "minecraft:gold_ingot",
                  "result": "minecraft:splash_potion"
                }
                """,
                Resource.Policy.STRICT
        );

        // 7f. 26.4 dye recipe with historical platform writes runtime dyed color
        Feature.Identity<RecipeBase> legacy1202Dye = registerDirect(
                nexo,
                new Minecraft2630RecipeLoader(),
                nexo.minecraft().v1202(),
                "loader_legacy_1202_dye",
                """
                {
                  "type": "minecraft:crafting_dye",
                  "target": "minecraft:leather_chestplate",
                  "dye": "minecraft:red_dye",
                  "result": "minecraft:leather_chestplate"
                }
                """,
                Resource.Policy.STRICT
        );

        // 8. 1.21.2+ crafting_transmute
        Feature.Identity<RecipeBase> transmute = registerJson(nexo, nexo.minecraft().v1212(), "loader_transmute", """
                {
                  "type": "minecraft:crafting_transmute",
                  "input": "minecraft:shulker_box",
                  "material": "minecraft:red_dye",
                  "result": "minecraft:red_shulker_box"
                }
                """, Resource.Policy.STRICT);

        // 9. Lenient cross-version: drops unknown future alternative inside array, still succeeds
        Feature.Identity<RecipeBase> lenientPartialAlt = registerJson(nexo, nexo.minecraft().v2641(), "loader_lenient_alt", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": [
                    ["minecraft:nonexistent_future_item", "minecraft:diamond"]
                  ],
                  "result": { "id": "minecraft:emerald", "count": 1 }
                }
                """, Resource.Policy.LENIENT);

        // 10. Lenient cross-version: unknown required Minecraft item leaves identity UNBOUND without crashing
        Location missingItemId = NexoTestMod.id("loader_lenient_missing");
        Feature.Identity<RecipeBase> lenientMissing = registerJson(nexo, nexo.minecraft().v2641(), "loader_lenient_missing", """
                {
                  "type": "minecraft:crafting_shapeless",
                  "ingredients": ["minecraft:nonexistent_future_item"],
                  "result": { "id": "minecraft:diamond" }
                }
                """, Resource.Policy.LENIENT);

        // 11. Lenient unsupported recipe type leaves identity UNBOUND without crashing
        Feature.Identity<RecipeBase> lenientUnsupported = registerJson(nexo, nexo.minecraft().v2641(), "loader_lenient_unsupported", """
                {
                  "type": "minecraft:crafting_special_armordye"
                }
                """, Resource.Policy.LENIENT);

        nexo.features().register(Feature.Type.TEST, NexoTestMod.id("recipe_loader"), id -> SimpleTest.server()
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
                    grid.set(1, 0, requireItem(nexo, nexo.minecraft().v1211().items().turtleScute(), 1));
                    grid.set(2, 0, requireItem(nexo, nexo.minecraft().v2641().items().ironChain(), 1));
                    grid.set(2, 1, requireItem(nexo, nexo.minecraft().v1211().items().oakPlanks(), 1));
                    RecipeUnit unit = Objects.requireNonNull(nexo.units().create(fileRecipe, vaults(grid, out)));
                    TestAssertions.assertTrue(fileRecipe.get().matches(unit, test.world()), "Mirrored file recipe must match");
                    TestAssertions.assertTrue(fileRecipe.get().craft(unit, test.world(), false), "Mirrored file recipe must craft");
                    TestAssertions.assertEquals(2, out.get(0).amount(), "Crafted compass count must be 2");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().compass().get(), out.get(0).feature(), "Crafted item must be compass");

                    // Verify 1.21.1 shaped recipe (object ingredient + result.id)
                    TestAssertions.assertTrue(mc1211Shaped.isPresent(), "1.21.1 shaped recipe must be BOUND");
                    Vault.Grid<ItemUnit> v1211Grid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> v1211Out = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    v1211Grid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().turtleScute(), 1));
                    RecipeUnit v1211Unit = Objects.requireNonNull(nexo.units().create(mc1211Shaped, vaults(v1211Grid, v1211Out)));
                    TestAssertions.assertTrue(mc1211Shaped.get().craft(v1211Unit, test.world(), false), "1.21.1 shaped recipe must craft");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().clock().get(), v1211Out.get(0).feature(), "1.21.1 shaped result must be clock");

                    // Verify versioned loader isolation across all recipe, model, and language versions
                    byte[] sample1205 = """
                            {"type":"minecraft:crafting_shaped","pattern":["S"],"key":{"S":{"item":"minecraft:diamond"}},"result":{"id":"minecraft:clock","count":1}}
                            """.getBytes(StandardCharsets.UTF_8);
                    Location samplePath = NexoTestMod.id("recipes/isolation.json");
                    TestAssertions.assertTrue(new Minecraft1120RecipeLoader().load(nexo, nexo.minecraft().v1122(), samplePath, sample1205) == null, "1.12 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1130RecipeLoader().load(nexo, nexo.minecraft().v1131(), samplePath, sample1205) == null, "1.13 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1140RecipeLoader().load(nexo, nexo.minecraft().v1140(), samplePath, sample1205) == null, "1.14 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1160RecipeLoader().load(nexo, nexo.minecraft().v1160(), samplePath, sample1205) == null, "1.16 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1200RecipeLoader().load(nexo, nexo.minecraft().v1202(), samplePath, sample1205) == null, "1.20 must decline 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1205RecipeLoader().load(nexo, nexo.minecraft().v1205(), samplePath, sample1205) != null, "1.20.5 must accept 1.20.5");
                    TestAssertions.assertTrue(new Minecraft1212RecipeLoader().load(nexo, nexo.minecraft().v1212(), samplePath, sample1205) == null, "1.21.2 must decline 1.20.5");

                    byte[] sample113Tag = """
                            {"type":"minecraft:crafting_shapeless","ingredients":[{"tag":"minecraft:planks"}],"result":{"item":"minecraft:stick","count":1}}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1120RecipeLoader().load(nexo, nexo.minecraft().v1122(), samplePath, sample113Tag) == null, "1.12 must decline tag ingredient");
                    TestAssertions.assertTrue(new Minecraft1130RecipeLoader().load(nexo, nexo.minecraft().v1131(), samplePath, sample113Tag) != null, "1.13 must accept tag ingredient");

                    byte[] sample264Brewing = """
                            {"type":"minecraft:brewing","input":"minecraft:glass_bottle","reagent":"minecraft:nether_wart","result":"minecraft:potion"}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1212RecipeLoader().load(nexo, nexo.minecraft().v1212(), samplePath, sample264Brewing) == null, "1.21.2 must decline 26.4 brewing");
                    TestAssertions.assertTrue(new Minecraft2630RecipeLoader().load(nexo, nexo.minecraft().v2641(), samplePath, sample264Brewing) != null, "26.4 must accept brewing");

                    // Verify model version loader progression (1.8 -> 26.3)
                    Location modelPath = NexoTestMod.id("models/isolation.json");
                    byte[] model18 = """
                            {"textures":{"all":"minecraft:block/stone"},"display":{"thirdperson":{"scale":[1,1,1]}},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertNotNull(new Minecraft180ModelLoader().load(nexo, nexo.minecraft().v188(), modelPath, model18), "1.8 model loader must accept legacy thirdperson");
                    TestAssertions.assertTrue(new Minecraft190ModelLoader().load(nexo, nexo.minecraft().v193(), modelPath, model18) == null, "1.9 model loader must decline legacy thirdperson");

                    byte[] model1216 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"rotation":{"origin":[8,8,8],"axis":"y","angle":15},"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1152ModelLoader().load(nexo, nexo.minecraft().v1152(), modelPath, model1216) == null, "1.15.2 must decline non-22.5 angle");
                    TestAssertions.assertTrue(new Minecraft1212ModelLoader().load(nexo, nexo.minecraft().v1212(), modelPath, model1216) == null, "1.21.2 must decline non-22.5 angle");
                    TestAssertions.assertNotNull(new Minecraft1216ModelLoader().load(nexo, nexo.minecraft().v1216(), modelPath, model1216), "1.21.6 must accept arbitrary angle");

                    byte[] model12111 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"rotation":{"origin":[8,8,8],"x":15,"y":30,"z":0},"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft1219ModelLoader().load(nexo, nexo.minecraft().v1219(), modelPath, model12111) == null, "1.21.9 must decline multi-axis rotation");
                    TestAssertions.assertNotNull(new Minecraft12111ModelLoader().load(nexo, nexo.minecraft().v12111(), modelPath, model12111), "1.21.11 must accept multi-axis rotation");

                    byte[] model261 = """
                            {"textures":{"all":{"sprite":"minecraft:block/stone","force_translucent":true}},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft12111ModelLoader().load(nexo, nexo.minecraft().v12111(), modelPath, model261) == null, "1.21.11 must decline 26.1 sprite object");
                    TestAssertions.assertNotNull(new Minecraft2610ModelLoader().load(nexo, nexo.minecraft().v2610(), modelPath, model261), "26.1 must accept sprite object");

                    byte[] model263 = """
                            {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"shade_direction_override":"up","faces":{"up":{"texture":"#all"}}}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft2610ModelLoader().load(nexo, nexo.minecraft().v2610(), modelPath, model263) == null, "26.1 must decline 26.3 shade_direction_override");
                    Model loaded263 = new Minecraft2630ModelLoader().load(nexo, nexo.minecraft().v2630(), modelPath, model263);
                    TestAssertions.assertNotNull(loaded263, "26.3 must accept shade_direction_override");

                    // Verify LangLanguageLoader (.lang format from 1.0 - 1.12.2)
                    Language legacyLang = new LangLanguageLoader().load(
                            nexo,
                            nexo.minecraft().v1122(),
                            NexoTestMod.id("lang/en_US.lang"),
                            "# Comment line\n\ntile.stone.name=Stone\nitem.apple.name=Red=Apple\n".getBytes(StandardCharsets.UTF_8)
                    );
                    TestAssertions.assertEquals("en_us", legacyLang.locale(), "LangLanguageLoader must normalize locale to lowercase");
                    TestAssertions.assertEquals("Stone", legacyLang.entries().get("tile.stone.name"), "LangLanguageLoader must parse key=value");
                    TestAssertions.assertEquals("Red=Apple", legacyLang.entries().get("item.apple.name"), "LangLanguageLoader must preserve '=' inside values");

                    // Verify 1.12.2 shaped (minecraft:grass -> grass_block, minecraft:sign -> oak_sign)
                    TestAssertions.assertTrue(legacy112Shaped.isPresent(), "1.12.2 shaped recipe must be BOUND");
                    Vault.Grid<ItemUnit> legacy112Grid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> legacy112Out = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    legacy112Grid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().grassBlock(), 1));
                    legacy112Grid.set(0, 1, requireItem(nexo, nexo.minecraft().v1211().items().oakSign(), 1));
                    RecipeUnit legacy112Unit = Objects.requireNonNull(nexo.units().create(legacy112Shaped, vaults(legacy112Grid, legacy112Out)));
                    TestAssertions.assertTrue(legacy112Shaped.get().craft(legacy112Unit, test.world(), false), "1.12.2 shaped recipe must craft with grass_block");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().emerald().get(), legacy112Out.get(0).feature(), "1.12.2 shaped result must be emerald");

                    // Verify 1.20.2 shaped (same minecraft:grass -> short_grass, minecraft:scute -> turtle_scute)
                    TestAssertions.assertTrue(legacy1202Shaped.isPresent(), "1.20.2 shaped recipe must be BOUND");
                    Vault.Grid<ItemUnit> legacy1202Grid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> legacy1202Out = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    legacy1202Grid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().shortGrass(), 1));
                    legacy1202Grid.set(0, 1, requireItem(nexo, nexo.minecraft().v1211().items().turtleScute(), 1));
                    RecipeUnit legacy1202Unit = Objects.requireNonNull(nexo.units().create(legacy1202Shaped, vaults(legacy1202Grid, legacy1202Out)));
                    TestAssertions.assertTrue(legacy1202Shaped.get().craft(legacy1202Unit, test.world(), false), "1.20.2 shaped recipe must craft with short_grass");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().emerald().get(), legacy1202Out.get(0).feature(), "1.20.2 shaped result must be emerald");

                    // Verify 1.20.3 removed minecraft:grass stays UNBOUND
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, grass1203Missing.status(), "1.20.3 minecraft:grass must be UNBOUND");

                    // Verify legacy "data" metadata fields are ignored and items resolve directly
                    TestAssertions.assertTrue(legacy112DataIgnored.isPresent(), "1.12.2 recipe with data metadata must be BOUND");
                    Vault.Grid<ItemUnit> dataGrid = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> dataOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    dataGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().stone(), 1));
                    RecipeUnit dataUnit = Objects.requireNonNull(nexo.units().create(legacy112DataIgnored, vaults(dataGrid, dataOut)));
                    TestAssertions.assertTrue(legacy112DataIgnored.get().craft(dataUnit, test.world(), false), "Recipe with ignored data metadata must craft");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().stone().get(), dataOut.get(0).feature(), "Data metadata must not change stone result");

                    // Verify shapeless bipartite matching (oak_planks first, birch_planks second, charcoal third)
                    TestAssertions.assertTrue(shapeless.isPresent(), "Shapeless recipe must be BOUND");
                    TestAssertions.assertTrue(shapeless.get().has(ShapelessCraftingRole.class), "Must have ShapelessCraftingRole");
                    Vault.Grid<ItemUnit> slGrid = new TestVaults.MemoryItemGridVault(nexo, 3, 3);
                    Vault.Slotted<ItemUnit> slOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    slGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().oakPlanks(), 1));
                    slGrid.set(1, 0, requireItem(nexo, nexo.minecraft().v1211().items().birchPlanks(), 1));
                    slGrid.set(2, 0, requireItem(nexo, nexo.minecraft().v1211().items().charcoal(), 1));
                    RecipeUnit slUnit = Objects.requireNonNull(nexo.units().create(shapeless, vaults(slGrid, slOut)));
                    TestAssertions.assertTrue(shapeless.get().craft(slUnit, test.world(), false), "Shapeless recipe must match via bipartite matching");
                    TestAssertions.assertEquals(4, slOut.get(0).amount(), "Shapeless output count must be 4");

                    // Verify cooking (legacy smelting & modern blasting)
                    TestAssertions.assertTrue(legacySmelting.isPresent(), "Legacy smelting must be BOUND");
                    TestAssertions.assertEquals(180, legacySmelting.get().get(SmeltingRole.class).duration(), "Smelting duration must be 180");
                    Vault.Slotted<ItemUnit> smeltIn = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> smeltOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    smeltIn.set(0, requireItem(nexo, nexo.minecraft().v1211().items().rawIron(), 1));
                    RecipeUnit smeltUnit = Objects.requireNonNull(nexo.units().create(legacySmelting, vaults(smeltIn, smeltOut)));
                    TestAssertions.assertTrue(legacySmelting.get().craft(smeltUnit, test.world(), false), "Legacy smelting must craft");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().ironIngot().get(), smeltOut.get(0).feature(), "Smelting output must be iron_ingot");

                    TestAssertions.assertTrue(modernBlasting.isPresent(), "Modern blasting must be BOUND");
                    TestAssertions.assertEquals(90, modernBlasting.get().get(SmeltingRole.class).duration(), "Blasting duration must be 90");
                    TestAssertions.assertTrue(modernBlasting.get().is(Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().blasting())), "Blasting tag must be set");

                    // Verify legacy stonecutting
                    TestAssertions.assertTrue(legacyStonecutting.isPresent(), "Legacy stonecutting must be BOUND");
                    TestAssertions.assertTrue(legacyStonecutting.get().has(CuttingRole.class), "Must have CuttingRole");
                    Vault.Slotted<ItemUnit> cutIn = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> cutOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    cutIn.set(0, requireItem(nexo, nexo.minecraft().v1211().items().stone(), 1));
                    RecipeUnit cutUnit = Objects.requireNonNull(nexo.units().create(legacyStonecutting, vaults(cutIn, cutOut)));
                    TestAssertions.assertTrue(legacyStonecutting.get().craft(cutUnit, test.world(), false), "Stonecutting must craft");
                    TestAssertions.assertEquals(2, cutOut.get(0).amount(), "Stonecutting count must be 2");

                    // Verify smithing transform & legacy smithing
                    TestAssertions.assertTrue(smithingTransform.isPresent(), "Smithing transform must be BOUND");
                    TestAssertions.assertTrue(smithingTransform.get().has(SmithingRole.class), "Must have SmithingRole");
                    Vault.Slotted<ItemUnit> smIn = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    Vault.Slotted<ItemUnit> smOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    smIn.set(0, requireItem(nexo, nexo.minecraft().v1211().items().netheriteUpgradeSmithingTemplate(), 1));
                    smIn.set(1, requireItem(nexo, nexo.minecraft().v1211().items().diamondSword(), 1));
                    smIn.set(2, requireItem(nexo, nexo.minecraft().v1211().items().netheriteIngot(), 1));
                    RecipeUnit smUnit = Objects.requireNonNull(nexo.units().create(smithingTransform, vaults(smIn, smOut)));
                    TestAssertions.assertTrue(smithingTransform.get().craft(smUnit, test.world(), false), "Smithing transform must craft");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().netheriteSword().get(), smOut.get(0).feature(), "Result must be netherite_sword");

                    TestAssertions.assertTrue(legacySmithing.isPresent(), "Legacy smithing must be BOUND");
                    Vault.Slotted<ItemUnit> lsmIn = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    Vault.Slotted<ItemUnit> lsmOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    lsmIn.set(1, requireItem(nexo, nexo.minecraft().v1211().items().diamondPickaxe(), 1));
                    lsmIn.set(2, requireItem(nexo, nexo.minecraft().v1211().items().netheriteIngot(), 1));
                    RecipeUnit lsmUnit = Objects.requireNonNull(nexo.units().create(legacySmithing, vaults(lsmIn, lsmOut)));
                    TestAssertions.assertTrue(legacySmithing.get().craft(lsmUnit, test.world(), false), "Legacy smithing must craft with empty template slot");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().netheritePickaxe().get(), lsmOut.get(0).feature(), "Result must be netherite_pickaxe");

                    // Verify explicit historical platforms resolve runtime data components
                    var runtimeData = nexo.minecraft().v1211().data();
                    TestAssertions.assertTrue(legacy1202Trim.isPresent(), "1.20.2 smithing trim must be BOUND");
                    Vault.Slotted<ItemUnit> trimIn = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    Vault.Slotted<ItemUnit> trimOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    trimIn.set(0, requireItem(nexo, nexo.minecraft().v1211().items().sentryArmorTrimSmithingTemplate(), 1));
                    trimIn.set(1, requireItem(nexo, nexo.minecraft().v1211().items().diamondChestplate(), 1));
                    trimIn.set(2, requireItem(nexo, nexo.minecraft().v1211().items().goldIngot(), 1));
                    RecipeUnit trimUnit = Objects.requireNonNull(nexo.units().create(legacy1202Trim, vaults(trimIn, trimOut)));
                    TestAssertions.assertTrue(legacy1202Trim.get().craft(trimUnit, test.world(), false), "1.20.2 smithing trim must craft");
                    ItemUnit trimmed = trimOut.get(0);
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().diamondChestplate().get(), trimmed.feature(), "Smithing trim must keep base item");
                    String trimJson = serializedData(trimmed, runtimeData.trim(), "1.20.2 smithing trim must apply runtime trim component").toString();
                    TestAssertions.assertTrue(trimJson.contains("sentry"), "Applied trim must keep sentry pattern");
                    TestAssertions.assertTrue(trimJson.contains("gold"), "Applied trim must keep gold material");

                    TestAssertions.assertTrue(legacy1202ComponentPatch.isPresent(), "1.20.2 component patch recipe must be BOUND");
                    Vault.Grid<ItemUnit> patchGrid = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    Vault.Slotted<ItemUnit> patchOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    patchGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().diamond(), 1));
                    RecipeUnit patchUnit = Objects.requireNonNull(nexo.units().create(legacy1202ComponentPatch, vaults(patchGrid, patchOut)));
                    TestAssertions.assertTrue(legacy1202ComponentPatch.get().craft(patchUnit, test.world(), false), "Component patch recipe must craft");
                    ItemUnit patched = patchOut.get(0);
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().diamondSword().get(), patched.feature(), "Component patch result must be diamond_sword");
                    TestAssertions.assertTrue(
                            serializedData(patched, runtimeData.customName(), "Component patch must apply runtime custom_name").toString().contains("Excalibur"),
                            "Component patch custom_name must contain Excalibur"
                    );

                    TestAssertions.assertTrue(legacy1202Brewing.isPresent(), "1.20.2 brewing recipe must be BOUND");
                    Vault.Grid<ItemUnit> brewGrid = new TestVaults.MemoryItemGridVault(nexo, 2, 1);
                    Vault.Slotted<ItemUnit> brewOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    brewGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().glassBottle(), 1));
                    brewGrid.set(1, 0, requireItem(nexo, nexo.minecraft().v1211().items().netherWart(), 1));
                    RecipeUnit brewUnit = Objects.requireNonNull(nexo.units().create(legacy1202Brewing, vaults(brewGrid, brewOut)));
                    TestAssertions.assertTrue(legacy1202Brewing.get().craft(brewUnit, test.world(), false), "Brewing recipe with runtime component predicate must craft");
                    ItemUnit brewed = brewOut.get(0);
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().potion().get(), brewed.feature(), "Brewing result must be potion");
                    TestAssertions.assertTrue(
                            serializedData(brewed, runtimeData.customName(), "Brewing result patch must apply runtime custom_name").toString().contains("Brewed"),
                            "Brewing result custom_name must contain Brewed"
                    );

                    TestAssertions.assertTrue(legacy1202Imbue.isPresent(), "1.20.2 imbue recipe must be BOUND");
                    Vault.Grid<ItemUnit> imbueGrid = new TestVaults.MemoryItemGridVault(nexo, 3, 3);
                    Vault.Slotted<ItemUnit> imbueOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    ItemUnit potionSource = requireItem(nexo, nexo.minecraft().v1211().items().potion(), 1);
                    applyDataJson(potionSource, runtimeData.potionContents(), "{\"potion\":\"minecraft:healing\"}");
                    for (int y = 0; y < 3; y++) {
                        for (int x = 0; x < 3; x++) {
                            if (x == 1 && y == 1) {
                                imbueGrid.set(x, y, potionSource);
                            } else {
                                imbueGrid.set(x, y, requireItem(nexo, nexo.minecraft().v1211().items().goldIngot(), 1));
                            }
                        }
                    }
                    RecipeUnit imbueUnit = Objects.requireNonNull(nexo.units().create(legacy1202Imbue, vaults(imbueGrid, imbueOut)));
                    TestAssertions.assertTrue(legacy1202Imbue.get().craft(imbueUnit, test.world(), false), "Imbue recipe must craft");
                    ItemUnit imbued = imbueOut.get(0);
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().splashPotion().get(), imbued.feature(), "Imbue result must be splash_potion");
                    TestAssertions.assertTrue(
                            serializedData(imbued, runtimeData.potionContents(), "Imbue must copy runtime potion_contents").toString().contains("healing"),
                            "Imbued splash potion must keep healing potion contents"
                    );

                    TestAssertions.assertTrue(legacy1202Dye.isPresent(), "1.20.2 dye recipe must be BOUND");
                    Vault.Grid<ItemUnit> dyeGrid = new TestVaults.MemoryItemGridVault(nexo, 2, 1);
                    Vault.Slotted<ItemUnit> dyeOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    dyeGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().leatherChestplate(), 1));
                    dyeGrid.set(1, 0, requireItem(nexo, nexo.minecraft().v1211().items().redDye(), 1));
                    RecipeUnit dyeUnit = Objects.requireNonNull(nexo.units().create(legacy1202Dye, vaults(dyeGrid, dyeOut)));
                    TestAssertions.assertTrue(legacy1202Dye.get().craft(dyeUnit, test.world(), false), "Dye recipe must craft");
                    ItemUnit dyed = dyeOut.get(0);
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().leatherChestplate().get(), dyed.feature(), "Dye result must keep leather_chestplate");
                    TestAssertions.assertNotNull(dataValue(dyed, runtimeData.dyedColor()), "Dye recipe must apply runtime dyed_color component");

                    // Verify 1.21.2+ transmute
                    TestAssertions.assertTrue(transmute.isPresent(), "Transmute recipe must be BOUND");
                    Vault.Grid<ItemUnit> trGrid = new TestVaults.MemoryItemGridVault(nexo, 2, 2);
                    Vault.Slotted<ItemUnit> trOut = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    trGrid.set(0, 0, requireItem(nexo, nexo.minecraft().v1211().items().shulkerBox(), 1));
                    trGrid.set(1, 1, requireItem(nexo, nexo.minecraft().v1211().items().redDye(), 1));
                    RecipeUnit trUnit = Objects.requireNonNull(nexo.units().create(transmute, vaults(trGrid, trOut)));
                    TestAssertions.assertTrue(transmute.get().craft(trUnit, test.world(), false), "Transmute must craft");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().redShulkerBox().get(), trOut.get(0).feature(), "Result must be red_shulker_box");

                    // Verify LENIENT policies
                    TestAssertions.assertTrue(lenientPartialAlt.isPresent(), "Lenient alternative array must survive missing future item");
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, lenientMissing.status(), "Lenient missing required item must stay UNBOUND");
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, lenientUnsupported.status(), "Lenient unsupported type must stay UNBOUND");

                    // Verify STRICT policies fail fast on missing item or unsupported type
                    boolean strictMissingThrew = false;
                    try {
                        nexo.resources().register(
                                Resource.Type.RECIPE,
                                missingItemId.withPathSuffix("_strict.json"),
                                Resource.Options.of("""
                                        {"type":"minecraft:crafting_shapeless","ingredients":["minecraft:nonexistent_future_item"],"result":{"id":"minecraft:diamond"}}
                                        """.getBytes(StandardCharsets.UTF_8))
                                        .platform(nexo.minecraft().v2641())
                                        .policy(Resource.Policy.STRICT)
                        );
                    } catch (RuntimeException expected) {
                        strictMissingThrew = true;
                    }
                    TestAssertions.assertTrue(strictMissingThrew, "STRICT policy must throw on unknown Minecraft item");

                    boolean strictUnsupportedThrew = false;
                    try {
                        nexo.resources().register(
                                Resource.Type.RECIPE,
                                NexoTestMod.id("loader_strict_unsupported.json"),
                                Resource.Options.of("""
                                        {"type":"minecraft:crafting_special_armordye"}
                                        """.getBytes(StandardCharsets.UTF_8))
                                        .platform(nexo.minecraft().v2641())
                                        .policy(Resource.Policy.STRICT)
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
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull String name,
            @NotNull String json,
            @NotNull Resource.Policy policy
    ) {
        Location id = NexoTestMod.id(name);
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        Resource.Options options = Resource.Options.of(bytes).platform(platform).policy(policy);
        if (policy == Resource.Policy.STRICT) {
            Resource<Function<Feature.Identity<?>, RecipeBase>> resource = nexo.resources().register(Resource.Type.RECIPE, id.withPathSuffix(".json"), options);
            return nexo.features().register(Feature.Type.RECIPE, id, policy, resource);
        }
        return nexo.features().register(Feature.Type.RECIPE, id, policy, (identity, ignored) -> {
            Function<Feature.Identity<?>, RecipeBase> factory = nexo.resources().load(Resource.Type.RECIPE, id.withPathSuffix(".json"), options);
            return factory != null ? factory.apply(identity) : null;
        });
    }

    private static @NotNull Feature.Identity<RecipeBase> registerDirect(
            @NotNull Nexo nexo,
            @NotNull MinecraftRecipeLoader loader,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull String name,
            @NotNull String json,
            @NotNull Resource.Policy policy
    ) {
        Location id = NexoTestMod.id(name);
        Location path = id.withPathSuffix(".json");
        Function<Feature.Identity<?>, RecipeBase> factory = Objects.requireNonNull(
                loader.load(nexo, platform, path, json.getBytes(StandardCharsets.UTF_8), policy),
                () -> "Recipe loader must accept " + path
        );
        return nexo.features().register(Feature.Type.RECIPE, id, policy, (identity, ignored) -> factory.apply(identity));
    }

    private static @Nullable Object dataValue(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> rawData) {
        Feature.Identity<DataBase<Object>> typed = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(rawData);
        return item.getData(typed);
    }

    private static @NotNull JsonElement serializedData(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> rawData, @NotNull String message) {
        Object value = TestAssertions.assertNotNull(dataValue(item, rawData), message);
        DataBase<?> data = TestAssertions.assertNotNull(rawData.orElse(null), message);
        DataBase<Object> typed = Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
        return typed.serialize(value);
    }

    private static void applyDataJson(@NotNull ItemUnit item, @NotNull Feature.Identity<DataBase<?>> rawData, @NotNull String json) {
        DataBase<?> data = TestAssertions.assertNotNull(rawData.orElse(null), "Data component must be registered");
        DataBase<Object> typedData = Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
        Feature.Identity<DataBase<Object>> typedIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(rawData);
        item.setData(typedIdentity, typedData.deserialize(JsonParser.parseString(json)));
    }

    private static @NotNull ItemUnit requireItem(@NotNull Nexo nexo, @NotNull Feature.Identity<ItemBase> item, int count) {
        return Objects.requireNonNull(nexo.units().create(item, count));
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
