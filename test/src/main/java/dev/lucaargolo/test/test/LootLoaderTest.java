package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft114LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft117LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1205LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft120LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft1212LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft19LootLoader;
import dev.lucaargolo.nexo.api.feature.loot.loader.Minecraft263LootLoader;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;

public final class LootLoaderTest {

    private LootLoaderTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // 1. File-backed loot table resource (1.20.5+ loot_table/ folder + scute->turtle_scute + set_count + limit_count)
        Location fileLootId = NexoTestMod.id("loader_chest");
        Feature.Identity<LootBase> fileLoot = nexo.registerFeature(Feature.Type.LOOT, fileLootId, nexo.getResource(Resource.Type.LOOT, fileLootId));

        // 2. 1.9 legacy loot table (no top-level type, implicit uniform rolls, legacy grass->short_grass)
        Feature.Identity<LootBase> loot19 = registerJson(nexo, "loader_loot_19", """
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

        // 3. 1.14 composite alternatives + match_tool + inverted + top-level function
        Feature.Identity<LootBase> loot114 = registerJson(nexo, "loader_loot_114", """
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
        Feature.Identity<LootBase> loot117 = registerJson(nexo, "loader_loot_117", """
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
        Feature.Identity<LootBase> loot120 = registerJson(nexo, "loader_loot_120", """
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
        Feature.Identity<LootBase> loot1205 = registerJson(nexo, "loader_loot_1205", """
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
        Feature.Identity<LootBase> loot263 = registerJson(nexo, "loader_loot_263", """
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

        nexo.registerFeature(Feature.Type.TEST, NexoTestMod.id("loot_loader"), id -> SimpleTest.server()
                .onServer(test -> {
                    Random rng = new Random(42L);

                    // 1. File-backed chest loot (scute->turtle_scute, set_count 5 clamped to 3)
                    TestAssertions.assertTrue(fileLoot.isPresent(), "File-backed loot table must be BOUND");
                    TestAssertions.assertTrue(fileLoot.get().has(ContainerLootRole.class), "Chest loot must have ContainerLootRole");
                    Vault.Slotted<ItemUnit> drops1 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit1 = Objects.requireNonNull(nexo.unit(fileLoot, dropsVault(drops1)));
                    TestAssertions.assertTrue(fileLoot.get().generate(unit1, test.world(), rng, false), "File loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().turtleScute().get(), drops1.get(0).feature(), "scute must remap to turtle_scute");
                    TestAssertions.assertEquals(3, drops1.get(0).amount(), "limit_count must clamp 5 -> 3");

                    // 2. 1.9 legacy loot (2 rolls x 2 short_grass = 4)
                    TestAssertions.assertTrue(loot19.isPresent(), "1.9 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops19 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit19 = Objects.requireNonNull(nexo.unit(loot19, dropsVault(drops19)));
                    TestAssertions.assertTrue(loot19.get().generate(unit19, test.world(), rng, false), "1.9 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().shortGrass().get(), drops19.get(0).feature(), "grass must remap to short_grass");
                    TestAssertions.assertEquals(4, drops19.get(0).amount(), "2 rolls x 2 count must total 4");

                    // 3. 1.14 alternatives + match_tool + top-level limit_count
                    TestAssertions.assertTrue(loot114.isPresent(), "1.14 loot must be BOUND");
                    TestAssertions.assertTrue(loot114.get().has(BlockLootRole.class), "Block loot must have BlockLootRole");
                    ItemUnit pickaxe = Objects.requireNonNull(nexo.unit(nexo.minecraft().items().diamondPickaxe(), 1));
                    Vault.Slotted<ItemUnit> dropsWithPick = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unitWithPick = Objects.requireNonNull(nexo.unit(loot114, dropsVault(dropsWithPick), new BlockLootRole(null, null, null, pickaxe)));
                    TestAssertions.assertTrue(loot114.get().generate(unitWithPick, test.world(), rng, false), "1.14 loot with pickaxe must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().diamond().get(), dropsWithPick.get(0).feature(), "Diamond pickaxe must drop diamond");
                    TestAssertions.assertEquals(4, dropsWithPick.get(0).amount(), "Top-level limit_count must clamp 6 -> 4");

                    Vault.Slotted<ItemUnit> dropsNoPick = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unitNoPick = Objects.requireNonNull(nexo.unit(loot114, dropsVault(dropsNoPick), new BlockLootRole()));
                    TestAssertions.assertTrue(loot114.get().generate(unitNoPick, test.world(), rng, false), "1.14 fallback must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().cobblestone().get(), dropsNoPick.get(0).feature(), "Without pickaxe must fall back to cobblestone");

                    // 4. 1.17 set_count add=true (2 + 3 = 5)
                    TestAssertions.assertTrue(loot117.isPresent(), "1.17 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops117 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit117 = Objects.requireNonNull(nexo.unit(loot117, dropsVault(drops117)));
                    TestAssertions.assertTrue(loot117.get().generate(unit117, test.world(), rng, false), "1.17 loot must generate");
                    TestAssertions.assertEquals(5, drops117.get(0).amount(), "set_count 2 + add 3 must equal 5");

                    // 5. 1.20 random_sequence + all_of/any_of
                    TestAssertions.assertTrue(loot120.isPresent(), "1.20 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops120 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit120 = Objects.requireNonNull(nexo.unit(loot120, dropsVault(drops120)));
                    TestAssertions.assertTrue(loot120.get().generate(unit120, test.world(), rng, false), "1.20 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().goldIngot().get(), drops120.get(0).feature(), "1.20 loot must drop gold_ingot");

                    // 6. 1.20.5 inline loot_table value + set_item
                    TestAssertions.assertTrue(loot1205.isPresent(), "1.20.5 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops1205 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit1205 = Objects.requireNonNull(nexo.unit(loot1205, dropsVault(drops1205)));
                    TestAssertions.assertTrue(loot1205.get().generate(unit1205, test.world(), rng, false), "1.20.5 inline loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().emerald().get(), drops1205.get(0).feature(), "set_item must replace stick with emerald");

                    // 7. 26.3 streamlined modifier & condition keys + iron_chain->chain
                    TestAssertions.assertTrue(loot263.isPresent(), "26.3 loot must be BOUND");
                    Vault.Slotted<ItemUnit> drops263 = new TestVaults.MemoryItemGridVault(nexo, 4, 1);
                    LootUnit unit263 = Objects.requireNonNull(nexo.unit(loot263, dropsVault(drops263)));
                    TestAssertions.assertTrue(loot263.get().generate(unit263, test.world(), rng, false), "26.3 loot must generate");
                    TestAssertions.assertEquals(nexo.minecraft().items().ironChain().get(), drops263.get(0).feature(), "iron_chain must remap to chain");
                    TestAssertions.assertEquals(3, drops263.get(0).amount(), "26.3 single-object modifier must set count 3");

                    // 8. Versioned loader isolation across all 7 loot loaders
                    Location path = NexoTestMod.id("loot_table/isolation.json");
                    byte[] sample263 = """
                            {"type":"minecraft:chest","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"minecraft:diamond","modifier":{"function":"minecraft:set_count","count":2}}]}]}
                            """.getBytes(StandardCharsets.UTF_8);
                    TestAssertions.assertTrue(new Minecraft19LootLoader().load(nexo, path, sample263) == null, "1.9 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft114LootLoader().load(nexo, path, sample263) == null, "1.14 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft117LootLoader().load(nexo, path, sample263) == null, "1.17 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft120LootLoader().load(nexo, path, sample263) == null, "1.20 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1205LootLoader().load(nexo, path, sample263) == null, "1.20.5 must decline 26.3");
                    TestAssertions.assertTrue(new Minecraft1212LootLoader().load(nexo, path, sample263) == null, "1.21.2 must decline 26.3");
                    TestAssertions.assertNotNull(new Minecraft263LootLoader().load(nexo, path, sample263), "26.3 must accept 26.3");

                    // 9. STRICT policy throws on unknown Minecraft item
                    boolean strictThrew = false;
                    try {
                        ResourceLoader.load(
                                nexo,
                                Resource.Type.LOOT,
                                NexoTestMod.id("loot_table/strict_missing.json"),
                                """
                                {"type":"minecraft:chest","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"minecraft:nonexistent_future_item"}]}]}
                                """.getBytes(StandardCharsets.UTF_8),
                                Resource.Policy.STRICT
                        );
                    } catch (RuntimeException expected) {
                        strictThrew = true;
                    }
                    TestAssertions.assertTrue(strictThrew, "STRICT policy must throw on unknown Minecraft loot item");
                })
                .build(id));
    }

    private static @NotNull Feature.Identity<LootBase> registerJson(
            @NotNull Nexo nexo,
            @NotNull String name,
            @NotNull String json,
            @NotNull Resource.Policy policy
    ) {
        Location id = NexoTestMod.id(name);
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        Resource<Function<Feature.Identity<?>, LootBase>> resource = nexo.registerResource(Resource.Type.LOOT, id.withPathSuffix(".json"), bytes, policy);
        return nexo.registerFeature(Feature.Type.LOOT, id, policy, resource);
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
