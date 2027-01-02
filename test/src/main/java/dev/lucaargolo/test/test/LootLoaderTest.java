package dev.lucaargolo.test.test;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1140LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1170LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1205LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1200LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1212LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft190LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft2630LootLoader;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public final class LootLoaderTest {

    private LootLoaderTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // 1. File-backed loot table resource (1.20.2: scute->turtle_scute + set_count + limit_count)
        Location fileLootId = NexoTestMod.id("loader_chest");
        Feature.Identity<LootBase> fileLoot = nexo.features().register(
                Feature.Type.LOOT,
                fileLootId,
                nexo.resources().get(Resource.Type.LOOT, fileLootId, nexo.minecraft().v1202())
        );

        // 2. Legacy 1.9 loader format with implicit uniform rolls and grass -> grass_block.
        Feature.Identity<LootBase> loot19 = registerJson(nexo, nexo.minecraft().v193(), "loader_loot_19", """
                {
                  "pools": [
                    {
                      "rolls": { "min": 2, "max": 2 },
                      "entries": [
                        {
                          "type": "item",
                          "name": "minecraft:grass",
                          "functions": [
                            { "function": "set_count", "count": 2 }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 2b. Legacy set_data metadata function is accepted as a no-op
        Feature.Identity<LootBase> loot19SetData = registerJson(nexo, nexo.minecraft().v193(), "loader_loot_19_set_data", """
                {
                  "pools": [
                    {
                      "rolls": { "min": 1, "max": 1 },
                      "entries": [
                        {
                          "type": "item",
                          "name": "minecraft:stone",
                          "functions": [
                            { "function": "set_data", "data": 1 }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 3. 1.14 composite alternatives + match_tool + inverted + top-level function
        Feature.Identity<LootBase> loot114 = registerJson(nexo, nexo.minecraft().v1140(), "loader_loot_114", """
                {
                  "type": "minecraft:block",
                  "functions": [
                    { "function": "minecraft:limit_count", "limit": { "max": 4 } }
                  ],
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:alternatives",
                          "children": [
                            {
                              "type": "minecraft:item",
                              "name": "minecraft:diamond",
                              "conditions": [
                                { "condition": "minecraft:match_tool", "predicate": { "items": "minecraft:diamond_pickaxe" } }
                              ],
                              "functions": [
                                { "function": "minecraft:set_count", "count": 6 }
                              ]
                            },
                            {
                              "type": "minecraft:item",
                              "name": "minecraft:cobblestone"
                            }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 4. 1.17 set_count with add=true
        Feature.Identity<LootBase> loot117 = registerJson(nexo, nexo.minecraft().v1170(), "loader_loot_117", """
                {
                  "type": "minecraft:generic",
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:iron_ingot",
                          "functions": [
                            { "function": "minecraft:set_count", "count": 2 },
                            { "function": "minecraft:set_count", "count": 3, "add": true }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 5. 1.20 random_sequence + any_of + all_of
        Feature.Identity<LootBase> loot120 = registerJson(nexo, nexo.minecraft().v1202(), "loader_loot_120", """
                {
                  "type": "minecraft:generic",
                  "random_sequence": "nexo_test:loader_loot_120",
                  "pools": [
                    {
                      "rolls": 1,
                      "conditions": [
                        {
                          "condition": "minecraft:all_of",
                          "terms": [
                            { "condition": "minecraft:random_chance", "chance": 1.0 },
                            {
                              "condition": "minecraft:any_of",
                              "terms": [
                                { "condition": "minecraft:random_chance", "chance": 0.0 },
                                { "condition": "minecraft:random_chance", "chance": 1.0 }
                              ]
                            }
                          ]
                        }
                      ],
                      "entries": [
                        { "type": "minecraft:item", "name": "minecraft:gold_ingot" }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 6. 1.20.5 inline loot_table value + set_item
        Feature.Identity<LootBase> loot1205 = registerJson(nexo, nexo.minecraft().v1205(), "loader_loot_1205", """
                {
                  "type": "minecraft:chest",
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:loot_table",
                          "value": {
                            "type": "minecraft:chest",
                            "pools": [
                              {
                                "rolls": 1,
                                "entries": [
                                  {
                                    "type": "minecraft:item",
                                    "name": "minecraft:stick",
                                    "functions": [
                                      { "function": "minecraft:set_item", "item": "minecraft:emerald" }
                                    ]
                                  }
                                ]
                              }
                            ]
                          }
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 7. 26.3 streamlined single-object modifier & condition keys
        Feature.Identity<LootBase> loot263 = registerJson(nexo, nexo.minecraft().v2630(), "loader_loot_263", """
                {
                  "type": "minecraft:chest",
                  "pools": [
                    {
                      "rolls": 1,
                      "condition": { "condition": "minecraft:random_chance", "chance": 1.0 },
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:iron_chain",
                          "modifier": { "function": "minecraft:set_count", "count": 3 }
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 7a. 1.20.2 historical platform dynamic decorated pot sherds entry
        Feature.Identity<LootBase> loot1202Sherds = registerJson(nexo, nexo.minecraft().v1202(), "loader_loot_1202_sherds", """
                {
                  "type": "minecraft:block",
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:dynamic",
                          "name": "minecraft:sherds"
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 7b. 1.14 historical platform with modern data component functions parsed under STRICT
        Feature.Identity<LootBase> loot114Data = registerJson(nexo, nexo.minecraft().v1140(), "loader_loot_114_data", """
                {
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:paper",
                          "functions": [
                            { "function": "minecraft:set_name", "name": "Relic" }
                          ]
                        }
                      ]
                    },
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:paper",
                          "functions": [
                            { "function": "minecraft:set_name", "target": "item_name", "name": "Named Item" }
                          ]
                        }
                      ]
                    },
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:paper",
                          "functions": [
                            { "function": "minecraft:copy_name", "source": "block_entity" }
                          ]
                        }
                      ]
                    },
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:paper",
                          "functions": [
                            { "function": "minecraft:set_lore", "lore": ["Line one", "Line two"] }
                          ]
                        }
                      ]
                    },
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:diamond_pickaxe",
                          "functions": [
                            { "function": "minecraft:set_damage", "damage": 0.5 }
                          ]
                        }
                      ]
                    },
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:paper",
                          "functions": [
                            {
                              "function": "minecraft:set_enchantments",
                              "enchantments": { "minecraft:sharpness": 3 }
                            }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        // 7c. 1.19 historical platform with set_potion parsed under STRICT
        Feature.Identity<LootBase> loot119Potion = registerJson(nexo, nexo.minecraft().v1190(), "loader_loot_119_potion", """
                {
                  "type": "minecraft:chest",
                  "pools": [
                    {
                      "rolls": 1,
                      "entries": [
                        {
                          "type": "minecraft:item",
                          "name": "minecraft:glass_bottle",
                          "functions": [
                            { "function": "minecraft:set_potion", "id": "minecraft:healing" }
                          ]
                        }
                      ]
                    }
                  ]
                }
                """, Resource.Policy.STRICT);

        nexo.features().register(Feature.Type.TEST, NexoTestMod.id("loot_loader"), id -> SimpleTest.server()
                .onServer(test -> {
                    Random rng = new Random(42L);

                    // 1. File-backed chest loot (scute->turtle_scute, set_count 5 clamped to 3)
                    TestAssertions.assertTrue(fileLoot.isPresent(), "File-backed loot table must be BOUND");
                    TestAssertions.assertTrue(fileLoot.get().has(ContainerLootRole.class), "Chest loot must have ContainerLootRole");
                    Vault.Slotted<ItemUnit> drops1 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit1 = Objects.requireNonNull(nexo.units().create(fileLoot, dropsVault(drops1)));
                    TestAssertions.assertTrue(fileLoot.get().generate(unit1, test.world(), rng, false), "File loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().turtleScute().get(), drops1.get(0).feature(), "scute must remap to turtle_scute");
                    TestAssertions.assertEquals(3, drops1.get(0).amount(), "limit_count must clamp 5 -> 3");

                    // 2. 1.9 legacy loot (2 rolls x 2 grass_block = 4)
                    TestAssertions.assertTrue(loot19.isPresent(), "1.9 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops19 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit19 = Objects.requireNonNull(nexo.units().create(loot19, dropsVault(drops19)));
                    TestAssertions.assertTrue(loot19.get().generate(unit19, test.world(), rng, false), "1.9 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().grassBlock().get(), drops19.get(0).feature(), "1.9 grass must remap to grass_block");
                    TestAssertions.assertEquals(4, drops19.get(0).amount(), "2 rolls x 2 count must total 4");

                    // 2b. Legacy set_data metadata function is accepted without changing the item
                    TestAssertions.assertTrue(loot19SetData.isPresent(), "1.9 loot with set_data must be BOUND");
                    Vault.Slotted<ItemUnit> dropsSetData = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unitSetData = Objects.requireNonNull(nexo.units().create(loot19SetData, dropsVault(dropsSetData)));
                    TestAssertions.assertTrue(loot19SetData.get().generate(unitSetData, test.world(), rng, false), "Loot with set_data must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().stone().get(), dropsSetData.get(0).feature(), "set_data must not change the item identity");

                    // 3. 1.14 alternatives + match_tool + top-level limit_count
                    TestAssertions.assertTrue(loot114.isPresent(), "1.14 loot must be BOUND");
                    TestAssertions.assertTrue(loot114.get().has(BlockLootRole.class), "Block loot must have BlockLootRole");
                    ItemUnit pickaxe = Objects.requireNonNull(nexo.units().create(nexo.minecraft().v1211().items().diamondPickaxe(), 1));
                    Vault.Slotted<ItemUnit> dropsWithPick = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unitWithPick = Objects.requireNonNull(nexo.units().create(loot114, dropsVault(dropsWithPick), new BlockLootRole(null, null, null, pickaxe)));
                    TestAssertions.assertTrue(loot114.get().generate(unitWithPick, test.world(), rng, false), "1.14 loot with pickaxe must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().diamond().get(), dropsWithPick.get(0).feature(), "Diamond pickaxe must drop diamond");
                    TestAssertions.assertEquals(4, dropsWithPick.get(0).amount(), "Top-level limit_count must clamp 6 -> 4");

                    Vault.Slotted<ItemUnit> dropsNoPick = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unitNoPick = Objects.requireNonNull(nexo.units().create(loot114, dropsVault(dropsNoPick), new BlockLootRole()));
                    TestAssertions.assertTrue(loot114.get().generate(unitNoPick, test.world(), rng, false), "1.14 fallback must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().cobblestone().get(), dropsNoPick.get(0).feature(), "Without pickaxe must fall back to cobblestone");

                    // 4. 1.17 set_count add=true (2 + 3 = 5)
                    TestAssertions.assertTrue(loot117.isPresent(), "1.17 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops117 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit117 = Objects.requireNonNull(nexo.units().create(loot117, dropsVault(drops117)));
                    TestAssertions.assertTrue(loot117.get().generate(unit117, test.world(), rng, false), "1.17 loot must generate");
                    TestAssertions.assertEquals(5, drops117.get(0).amount(), "set_count 2 + add 3 must equal 5");

                    // 5. 1.20 random_sequence + all_of/any_of
                    TestAssertions.assertTrue(loot120.isPresent(), "1.20 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops120 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit120 = Objects.requireNonNull(nexo.units().create(loot120, dropsVault(drops120)));
                    TestAssertions.assertTrue(loot120.get().generate(unit120, test.world(), rng, false), "1.20 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().goldIngot().get(), drops120.get(0).feature(), "1.20 loot must drop gold_ingot");

                    // 6. 1.20.5 inline loot_table value + set_item
                    TestAssertions.assertTrue(loot1205.isPresent(), "1.20.5 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops1205 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit1205 = Objects.requireNonNull(nexo.units().create(loot1205, dropsVault(drops1205)));
                    TestAssertions.assertTrue(loot1205.get().generate(unit1205, test.world(), rng, false), "1.20.5 inline loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().emerald().get(), drops1205.get(0).feature(), "set_item must replace stick with emerald");

                    // 7. 26.3 streamlined modifier & condition keys + iron_chain->chain
                    TestAssertions.assertTrue(loot263.isPresent(), "26.3 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops263 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit263 = Objects.requireNonNull(nexo.units().create(loot263, dropsVault(drops263)));
                    TestAssertions.assertTrue(loot263.get().generate(unit263, test.world(), rng, false), "26.3 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v2641().items().ironChain().get(), drops263.get(0).feature(), "iron_chain must remap to chain");
                    TestAssertions.assertEquals(3, drops263.get(0).amount(), "26.3 single-object modifier must set count 3");

                    // 8. Versioned loader isolation across all 7 loot loaders
                    Location path = NexoTestMod.id("loot_table/isolation.json");
                    byte[] sample263 = """
                            {"type":"minecraft:chest","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"minecraft:diamond","modifier":{"function":"minecraft:set_count","count":2}}]}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft190LootLoader().load(nexo, nexo.minecraft().v193(), path, sample263) == null, "1.9 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1140LootLoader().load(nexo, nexo.minecraft().v1140(), path, sample263) == null, "1.14 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1170LootLoader().load(nexo, nexo.minecraft().v1170(), path, sample263) == null, "1.17 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1200LootLoader().load(nexo, nexo.minecraft().v1202(), path, sample263) == null, "1.20 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1205LootLoader().load(nexo, nexo.minecraft().v1205(), path, sample263) == null, "1.20.5 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1212LootLoader().load(nexo, nexo.minecraft().v1212(), path, sample263) == null, "1.21.2 must decline 26.3");
                    TestAssertions.assertNotNull(new Minecraft2630LootLoader().load(nexo, nexo.minecraft().v2630(), path, sample263), "26.3 must accept 26.3");

                    // 9. STRICT policy throws on unknown Minecraft item
                    boolean strictThrew = false;
                    try {
                        nexo.resources().load(
                                Resource.Type.LOOT,
                                NexoTestMod.id("loot_table/strict_missing.json"),
                                Resource.Options.of("""
                                        {"type":"minecraft:chest","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"minecraft:nonexistent_future_item"}]}]}
                                        """.getBytes(StandardCharsets.UTF_8))
                                        .platform(nexo.minecraft().v2630())
                                        .policy(Resource.Policy.STRICT)
                        );
                    } catch (RuntimeException expected) {
                        strictThrew = true;
                    }
                    TestAssertions.assertTrue(strictThrew, "STRICT policy must throw on unknown Minecraft loot item");

                    // 10. Explicit historical platforms resolve data components against the runtime catalog
                    var runtimeData = nexo.minecraft().v1211().data();
                    TestAssertions.assertTrue(loot114Data.isPresent(), "1.14 loot with data functions must be BOUND");
                    Vault.Slotted<ItemUnit> drops114Data = new TestVaults.MemoryItemGridVault(nexo, 6, 1);
                    LootUnit unit114Data = Objects.requireNonNull(nexo.units().create(loot114Data, dropsVault(drops114Data)));
                    TestAssertions.assertTrue(loot114Data.get().generate(unit114Data, test.world(), rng, false), "1.14 loot with data functions must generate");
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().paper().orNull(), drops114Data.get(0).feature(), "set_name item identity");
                    TestAssertions.assertTrue(
                            serializedData(drops114Data.get(0), runtimeData.customName(), "set_name must populate custom_name").toString().contains("Relic"),
                            "set_name must store the runtime custom_name component"
                    );
                    TestAssertions.assertTrue(
                            serializedData(drops114Data.get(1), runtimeData.itemName(), "set_name item_name must populate item_name").toString().contains("Named Item"),
                            "set_name with item_name target must store the runtime item_name component"
                    );
                    TestAssertions.assertEquals(nexo.minecraft().v1211().items().paper().orNull(), drops114Data.get(2).feature(), "copy_name output item identity");
                    TestAssertions.assertTrue(
                            serializedData(drops114Data.get(3), runtimeData.lore(), "set_lore must populate lore").toString().contains("Line one"),
                            "set_lore must store the runtime lore component"
                    );
                    Object maxDamage = TestAssertions.assertNotNull(dataValue(drops114Data.get(4), runtimeData.maxDamage()), "set_damage requires runtime max_damage");
                    Object damage = TestAssertions.assertNotNull(dataValue(drops114Data.get(4), runtimeData.damage()), "set_damage must populate damage");
                    TestAssertions.assertTrue(maxDamage instanceof Number max && max.intValue() > 0, "damageable item must have positive max_damage");
                    TestAssertions.assertTrue(damage instanceof Number current && current.intValue() > 0, "set_damage must set a non-zero damage value");
                    TestAssertions.assertTrue(
                            serializedData(drops114Data.get(5), runtimeData.enchantments(), "set_enchantments must populate enchantments").toString().contains("sharpness"),
                            "set_enchantments must store the runtime enchantments component"
                    );

                    TestAssertions.assertTrue(loot119Potion.isPresent(), "1.19 loot with set_potion must be BOUND");
                    Vault.Slotted<ItemUnit> drops119Potion = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    LootUnit unit119Potion = Objects.requireNonNull(nexo.units().create(loot119Potion, dropsVault(drops119Potion)));
                    TestAssertions.assertTrue(loot119Potion.get().generate(unit119Potion, test.world(), rng, false), "1.19 set_potion loot must generate");
                    TestAssertions.assertTrue(
                            serializedData(drops119Potion.get(0), runtimeData.potionContents(), "set_potion must populate potion_contents").toString().contains("healing"),
                            "set_potion must store the runtime potion_contents component"
                    );

                    // 11. Explicit historical platform resolves runtime pot_decorations sherd item IDs
                    TestAssertions.assertTrue(loot1202Sherds.isPresent(), "1.20.2 dynamic sherd loot must be BOUND");
                    WorldUnit world = Objects.requireNonNull(test.world());
                    Vector3i potPos = new Vector3i(4, 65, 4);
                    TestAssertions.assertTrue(
                            world.setBlock(potPos, Objects.requireNonNull(nexo.units().create(nexo.minecraft().v1211().blocks().decoratedPot()))),
                            "Decorated pot must be placed in the test world"
                    );
                    BlockUnit decoratedPot = TestAssertions.assertNotNull(world.getBlock(potPos), "Placed decorated pot must have a block unit");
                    applyDataJson(decoratedPot, runtimeData.potDecorations(), "[\"minecraft:flow_pottery_sherd\"]");
                    Vault.Slotted<ItemUnit> drops1202Sherds = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                    LootUnit unit1202Sherds = Objects.requireNonNull(
                            nexo.units().create(loot1202Sherds, dropsVault(drops1202Sherds), new BlockLootRole(decoratedPot, potPos, null, null))
                    );
                    TestAssertions.assertTrue(
                            loot1202Sherds.get().generate(unit1202Sherds, world, rng, false),
                            "1.20.2 decorated pot dynamic sherd loot must generate"
                    );
                    TestAssertions.assertEquals(
                            nexo.minecraft().v1211().items().flowPotterySherd().orNull(),
                            drops1202Sherds.get(0).feature(),
                            "Dynamic sherd loot must resolve runtime flow_pottery_sherd"
                    );
                    world.setBlock(potPos, Objects.requireNonNull(nexo.units().create(nexo.minecraft().v1211().blocks().air())));
                })
                .build(id));
    }

    private static @NotNull Feature.Identity<LootBase> registerJson(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull String name,
            @NotNull String json,
            @NotNull Resource.Policy policy
    ) {
        Location id = NexoTestMod.id(name);
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        Resource<Function<Feature.Identity<?>, LootBase>> resource = nexo.resources().register(
                Resource.Type.LOOT,
                id.withPathSuffix(".json"),
                Resource.Options.of(bytes).platform(platform).policy(policy)
        );
        return nexo.features().register(Feature.Type.LOOT, id, policy, resource);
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

    private static void applyDataJson(@NotNull BlockUnit block, @NotNull Feature.Identity<DataBase<?>> rawData, @NotNull String json) {
        DataBase<?> data = TestAssertions.assertNotNull(rawData.orElse(null), "Data component must be registered");
        DataBase<Object> typedData = Nexo.<DataBase<Object>>type(DataBase.class).cast(data);
        Feature.Identity<DataBase<Object>> typedIdentity = Nexo.<Feature.Identity<DataBase<Object>>>type(Feature.Identity.class).cast(rawData);
        block.setData(typedIdentity, typedData.deserialize(JsonParser.parseString(json)));
    }

    private static @NotNull VaultProvider dropsVault(@NotNull Vault<ItemUnit> drops) {
        return new VaultProvider() {
            @Override
            public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
                return type == ItemUnit.class ? Set.of("drops") : Set.of();
            }

            @Override
            public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
                if (type != ItemUnit.class || !"drops".equals(key)) {
                    return null;
                }
                return Nexo.<Vault<U>>type(Vault.class).cast(drops);
            }
        };
    }

}
