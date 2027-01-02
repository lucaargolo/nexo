package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.LootEntry;
import dev.lucaargolo.nexo.api.feature.loot.LootPool;
import dev.lucaargolo.nexo.api.feature.loot.SimpleLoot;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.feature.world.SimpleWorld;
import dev.lucaargolo.nexo.api.feature.world.TerrainGenerator;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.api.feature.world.biome.SimpleBiome;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.OreDecoration;
import dev.lucaargolo.nexo.api.feature.world.decoration.PatchDecoration;
import dev.lucaargolo.nexo.api.feature.world.decoration.SimpleDecoration;
import dev.lucaargolo.nexo.api.feature.world.decoration.SpringDecoration;
import dev.lucaargolo.nexo.api.feature.world.decoration.TreeDecoration;
import dev.lucaargolo.nexo.api.feature.world.structure.SimpleStructure;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureTemplate;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.role.world.decoration.TreeRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.Noise;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.List;
import java.util.Map;
import java.util.SplittableRandom;

import static dev.lucaargolo.test.NexoTestMod.id;
import static dev.lucaargolo.test.util.TestAssertions.*;
import static java.util.Objects.requireNonNull;

public final class WorldGenerationTest {

    private static final Location GROVE = id("ruby_grove");
    private static final Location HILLS = id("generation_world");
    private static final Location FLAT = id("flat_generation_world");
    private static final Location CAVERNS = id("cavern_generation_world");

    private WorldGenerationTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        nexo.resources().register(Resource.Type.IMAGE, id("ruby_gem"));
        nexo.resources().register(Resource.Type.IMAGE, id("ruby_ore"));
        Location rubyGemId = id("ruby_gem");
        Location rubyOreId = id("ruby_ore");
        Location rubyVeinsId = id("ruby_veins");
        Feature.Identity<SimpleItem> ruby = nexo.features().register(Feature.Type.ITEM, rubyGemId, (id, policy) -> new SimpleItem(id, ModelTestHelper.model(nexo, id("models/ruby_gem.json")), category));
        Feature.Identity<SimpleBlock> ore = nexo.features().register(Feature.Type.BLOCK, rubyOreId, (id, policy) -> new SimpleBlock(id, ModelTestHelper.model(nexo, id("models/ruby_ore.json"))));
        nexo.features().register(Feature.Type.ITEM, ore.location(), (id, policy) -> new BlockItem(id, ore, category));
        nexo.features().register(
                Feature.Type.LOOT,
                ore.location(),
                (id, policy) -> SimpleLoot.builder(BlockLootRole::new).pool(LootPool.builder().rolls(1).entry(LootEntry.item("drops", ruby, 1)).build()).build(id)
        );
        nexo.features().register(Feature.Type.DECORATION, rubyVeinsId, (id, policy) -> OreDecoration.builder()
                .target(requireNonNull(nexo.minecraft().v1211().tags().block().stoneOreReplaceables()), ore)
                .target(requireNonNull(nexo.minecraft().v1211().tags().block().deepslateOreReplaceables()), ore)
                .veinSize(7)
                .airExposureDiscard(0.25F)
                .placement(DecorationBase.Placement.uniform(12))
                .biome(GROVE)
                .biomeTag(requireNonNull(nexo.minecraft().v1211().tags().biome().isOverworld()))
                .build(id));

        Location forest = nexo.minecraft().v1211().biomes().forest().location();
        Location overworld = nexo.minecraft().v1211().worlds().overworld().location();
        Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
        Feature.Identity<BlockBase> dirt = nexo.minecraft().v1211().blocks().dirt();
        Feature.Identity<BlockBase> grass = nexo.minecraft().v1211().blocks().grassBlock();
        Feature.Identity<BlockBase> poppy = nexo.minecraft().v1211().blocks().poppy();
        nexo.resources().register(Resource.Type.IMAGE, id("ruby_log"));
        nexo.resources().register(Resource.Type.IMAGE, id("ruby_log_top"));
        nexo.resources().register(Resource.Type.IMAGE, id("ruby_leaves"));
        Location rubyLogId = id("ruby_log");
        Location rubyLeavesId = id("ruby_leaves");
        Feature.Identity<SimpleBlock> trunk = nexo.features().register(Feature.Type.BLOCK, rubyLogId, (id, policy) -> new SimpleBlock(id, ModelTestHelper.model(nexo, id("models/ruby_log.json"))));
        Feature.Identity<SimpleBlock> leaves = nexo.features().register(Feature.Type.BLOCK, rubyLeavesId, (id, policy) -> new SimpleBlock(id, ModelTestHelper.model(nexo, id("models/ruby_leaves.json"))));
        nexo.features().register(Feature.Type.ITEM, trunk.location(), (id, policy) -> new BlockItem(id, trunk, category));
        nexo.features().register(Feature.Type.ITEM, leaves.location(), (id, policy) -> new BlockItem(id, leaves, category));
        nexo.features().tag(trunk, requireNonNull(nexo.minecraft().v1211().tags().block().logs()));
        nexo.features().tag(leaves, requireNonNull(nexo.minecraft().v1211().tags().block().leaves()));
        Feature.Identity<SimpleBiome> grove = nexo.features().register(Feature.Type.BIOME, GROVE, (id, policy) -> SimpleBiome.builder()
                .climate(15.0F, 0.8F)
                .color(requireNonNull(nexo.minecraft().v1211().keys().biomeColor().foliage()), Color.ofRgb(0xD15A73))
                .color(requireNonNull(nexo.minecraft().v1211().keys().biomeColor().grass()), Color.ofRgb(0x87DBAC))
                .surface(grass, dirt, 3)
                .spawn(nexo.minecraft().v1211().entities().sheep().location(), requireNonNull(nexo.minecraft().v1211().keys().spawnCategory().creature()), 12, 2, 4)
                .inject(new BiomeBase.Placement.Replace(overworld, forest, 0.15))
                .build(id));
        Location rubyTreeId = id("ruby_tree");
        Feature.Identity<TreeDecoration> rubyTree = nexo.features().register(Feature.Type.DECORATION, rubyTreeId, (id, policy) -> TreeDecoration.builder(trunk, leaves)
                .shape(TreeRole.Shape.WEEPING)
                .height(7, 10)
                .soil(dirt)
                .placement(DecorationBase.Placement.surface(1))
                .biome(forest)
                .biome(GROVE)
                .build(id));

        Feature.Identity<FluidBase> water = nexo.minecraft().v1211().fluids().water();
        Location rubyFlowersId = id("ruby_flowers");
        nexo.features().register(Feature.Type.DECORATION, rubyFlowersId, (id, policy) -> PatchDecoration.builder(poppy)
                .tries(16)
                .spread(4, 2)
                .groundTag(requireNonNull(nexo.minecraft().v1211().tags().block().dirt()))
                .placement(DecorationBase.Placement.surface(1))
                .biome(GROVE)
                .build(id));
        Location rubySpringsId = id("ruby_springs");
        nexo.features().register(
                Feature.Type.DECORATION,
                rubySpringsId,
                (id, policy) -> SpringDecoration.builder(water, requireNonNull(nexo.minecraft().v1211().tags().block().stoneOreReplaceables()))
                        .placement(DecorationBase.Placement.triangle(2, -16, 16))
                        .biome(GROVE)
                        .build(id)
        );

        BiomeProvider provider = BiomeProvider.fixed(grove);
        Noise hillNoise = Noise.simplex(42L);
        Noise cavernNoise = Noise.simplex(99L);
        Noise caveNoise = Noise.simplex(123L);
        TerrainGenerator hills = TerrainGenerator.heightmap(stone, water, (x, z, biome, seed) -> 20 + (int) (hillNoise.sample(x * 0.04, z * 0.04) * 7));
        TerrainGenerator flat = TerrainGenerator.flat(List.of(new TerrainGenerator.Layer(stone, 30), new TerrainGenerator.Layer(dirt, 2)));
        TerrainGenerator caverns = TerrainGenerator.density(stone, water, (x, y, z, biome, seed) -> 16.0 - y + cavernNoise.sample(x * 0.05, y * 0.05, z * 0.05) * 6.0)
                .carve((x, y, z, biome, seed) -> y > -24 && y < 4 && caveNoise.sample(x * 0.08, y * 0.08, z * 0.08) > 0.55);
        nexo.features().register(Feature.Type.WORLD, HILLS, (id, policy) -> SimpleWorld.builder().bounds(-32, 64).seaLevel(16).biomeProvider(provider).terrainGenerator(hills).build(id));
        nexo.features().register(Feature.Type.WORLD, FLAT, (id, policy) -> SimpleWorld.builder().bounds(-32, 32).seaLevel(-2).biomeProvider(provider).terrainGenerator(flat).build(id));
        nexo.features().register(Feature.Type.WORLD, CAVERNS, (id, policy) -> SimpleWorld.builder()
                .bounds(-32, 48)
                .seaLevel(10)
                .fixedTime(6000L)
                .coordinateScale(2.0)
                .skyType(WorldBase.SkyType.NORMAL)
                .biomeProvider(provider)
                .terrainGenerator(caverns)
                .build(id));

        Feature.Identity<BlockBase> bricks = nexo.minecraft().v1211().blocks().stoneBricks();
        Feature.Identity<BlockBase> chest = nexo.minecraft().v1211().blocks().chest();
        Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
        Feature.Identity<BlockBase> trim = nexo.minecraft().v1211().blocks().polishedDeepslate();
        Feature.Identity<BlockBase> paving = nexo.minecraft().v1211().blocks().andesite();
        Location treasureId = id("castle_treasure");
        Feature.Identity<SimpleLoot> treasure = nexo.features().register(
                        Feature.Type.LOOT,
                        treasureId,
                        (id, policy) -> SimpleLoot.builder(ContainerLootRole::new)
                                .pool(LootPool.builder().rolls(1).entry(LootEntry.item("inventory", ruby, 1)).build())
                                .build(id)
                );
        Location castleId = id("castle");
        nexo.features().register(Feature.Type.STRUCTURE, castleId, (id, policy) -> SimpleStructure.builder(new Vector3i(25, 12, 25), (world, origin, orientation, random) -> {
            BlockUnit masonry = requireNonNull(nexo.units().create(bricks));
            BlockUnit cap = requireNonNull(nexo.units().create(trim));
            BlockUnit floor = requireNonNull(nexo.units().create(paving));
            BlockUnit empty = requireNonNull(nexo.units().create(air));
            for (int x = 0; x < 25; x++) {
                for (int z = 0; z < 25; z++) {
                    boolean tower = (x < 5 || x >= 20) && (z < 5 || z >= 20);
                    boolean edge = x == 0 || z == 0 || x == 24 || z == 24;
                    boolean wall = edge || tower && (x == 4 || x == 20 || z == 4 || z == 20);
                    int height = tower ? 11 : 7;
                    boolean gate = z == 0 && x >= 10 && x <= 14;
                    boolean slit = tower && edge && (x == 2 || x == 22 || z == 2 || z == 22);
                    world.setBlock(StructureBase.offset(origin, x, 0, z, orientation), wall ? cap : floor);
                    for (int y = 1; y <= 11; y++) {
                        boolean opening = gate && y <= (x == 10 || x == 14 ? 3 : 4) || slit && (y == 5 || y == 6);
                        boolean stonework = wall && (y < height || y == height && (x + z) % 2 == 0) || tower && y == height - 1;
                        Vector3i pos = StructureBase.offset(origin, x, y, z, orientation);
                        if (stonework && !opening) {
                            world.setBlock(pos, y == height - 1 || y == 1 ? cap : masonry);
                        } else if (world.getBlock(pos) != null) {
                            world.setBlock(pos, empty);
                        }
                    }
                }
            }
            placeChest(world, StructureBase.offset(origin, 12, 1, 12, orientation), chest, treasure);
            return true;
        }).anchor(StructureBase.Anchor.SURFACE)
                .adaptation(StructureBase.Adaptation.BASE)
                .spacing(384, 128)
                .biome(forest)
                .biome(GROVE)
                .world(overworld)
                .world(HILLS)
                .build(id));

        StructureTemplate shrineTemplate = StructureTemplate.fromLayers(
                Map.of('B', bricks, 'C', chest),
                List.of(List.of("BBB", "BBB", "BBB"), List.of("B.B", ".C.", "B.B"))
        );
        Location shrineId = id("ruby_shrine");
        Feature.Identity<SimpleStructure> shrine = nexo.features().register(Feature.Type.STRUCTURE, shrineId, (id, policy) -> SimpleStructure.builder(shrineTemplate, (world, pos, block, marker, random) -> {
            if ("C".equals(marker)) {
                BlockUnit container = world.getBlock(pos);
                if (container != null) {
                    requireNonNull(world.loot(treasure, container, new ContainerLootRole(pos, null))).generate(random);
                }
            }
        }).anchor(StructureBase.Anchor.SURFACE)
                .adaptation(StructureBase.Adaptation.BASE)
                .spacing(64, 16)
                .biome(GROVE)
                .world(CAVERNS)
                .build(id));

        Location crossChunkId = id("test_cross_chunk");
        Feature.Identity<SimpleStructure> crossChunk = nexo.features().register(Feature.Type.STRUCTURE, crossChunkId, (id, policy) -> SimpleStructure.builder(new Vector3i(9, 2, 9), (world, origin, rotation, random) -> {
            Vector3i far = StructureBase.offset(origin, 8, 0, 8, rotation);
            if (world.setBlock(far, requireNonNull(nexo.units().create(bricks)))) {
                BlockUnit placed = assertNotNull(world.getBlock(far), "Missing structure block");
                WorldUnit owner = assertNotNull(placed.world(), "Missing structure world");
                Vector3i outside = new Vector3i(far).add(0, 2, 0);
                assertFalse(owner.setBlock(outside, requireNonNull(nexo.units().create(bricks))), "Block escaped structure bounds");
                assertFalse(owner.setFluid(outside, requireNonNull(nexo.units().create(water))), "Fluid escaped structure bounds");
            }
            placeChest(world, origin, chest, treasure);
            return true;
        }).anchor(StructureBase.Anchor.SURFACE)
                .spacing(16, 0)
                .biome(GROVE)
                .world(FLAT)
                .build(id));
        Location deepMarkerId = id("test_deep_marker");
        nexo.features().register(
                Feature.Type.DECORATION,
                deepMarkerId,
                (id, policy) -> SimpleDecoration.builder((world, pos, random) -> world.setBlock(pos, requireNonNull(nexo.units().create(bricks))))
                        .stage(DecorationBase.Stage.TOP)
                        .placement(DecorationBase.Placement.uniform(1, -32, -31))
                        .biome(GROVE)
                        .world(FLAT)
                        .build(id)
        );

        Feature.Identity<BlockBase> glass = nexo.minecraft().v1211().blocks().glass();
        Location timelineLayer1Id = id("test_timeline_layer1");
        Feature.Identity<SimpleDecoration> timelineLayer1 = nexo.features().register(Feature.Type.DECORATION, timelineLayer1Id, (id, policy) -> SimpleDecoration.builder((world, pos, random) -> {
            world.setBlock(new Vector3i((pos.x & ~15) + 4, -1, (pos.z & ~15) + 4), requireNonNull(nexo.units().create(glass)));
            return true;
        })
                .stage(DecorationBase.Stage.UNDERGROUND)
                .placement(DecorationBase.Placement.uniform(1, -1, 0))
                .biome(GROVE)
                .world(FLAT)
                .build(id));
        Location timelineLayer2Id = id("test_timeline_layer2");
        Feature.Identity<SimpleDecoration> timelineLayer2 = nexo.features().register(Feature.Type.DECORATION, timelineLayer2Id, (id, policy) -> SimpleDecoration.builder((world, pos, random) -> {
            world.setBlock(new Vector3i((pos.x & ~15) + 4, -1, (pos.z & ~15) + 4), requireNonNull(nexo.units().create(bricks)));
            return true;
        })
                .stage(DecorationBase.Stage.TOP)
                .placement(DecorationBase.Placement.uniform(1, -1, 0))
                .biome(GROVE)
                .world(FLAT)
                .build(id));

        Location worldGenTestId = id("world_generation");
        nexo.features().register(Feature.Type.TEST, worldGenTestId, (id, policy) -> SimpleTest.server().onServer(ctx -> {
            WorldUnit world = assertNotNull(ctx.world(HILLS), "Missing heightmap world");
            WorldUnit plain = assertNotNull(ctx.world(FLAT), "Missing flat world");
            WorldUnit cavernsWorld = assertNotNull(ctx.world(CAVERNS), "Missing 3D density world");
            Noise noise = Noise.fbm(Noise.simplex(991), 4, 2, 0.5);
            assertEquals(noise.sample(-17.5, 9.25), Noise.fbm(Noise.simplex(991), 4, 2, 0.5).sample(-17.5, 9.25), "Noise changed for the same seed");
            assertTrue(noise.sample(3.25, 4.5, -5.1) != Noise.fbm(Noise.simplex(992), 4, 2, 0.5).sample(3.25, 4.5, -5.1), "Distinct seeds produced identical noise");
            assertEquals(-32, world.minY(), "Incorrect bottom");
            assertEquals(64, world.maxY(), "Incorrect upper bound");
            assertEquals(grove.get(), world.getBiome(new Vector3i(-1, 20, -1)), "Incorrect generated biome");
            assertNotNull(world.findBiome(grove, new Vector3i(0, 20, 0), 128), "Failed to locate custom biome");
            assertNotNull(plain.findStructure(crossChunk, new Vector3i(0, 0, 0), 128), "Failed to locate custom structure");
            assertNotNull(cavernsWorld.findStructure(shrine, new Vector3i(0, 16, 0), 256), "Failed to locate template structure");
            assertEquals(1, grove.get().spawns().size(), "Expected biome spawn entry");
            assertEquals(grass.get(), requireNonNull(world.getBlock(new Vector3i(0, 20, 0))).feature(), "Heightmap surface");
            assertEquals(dirt.get(), requireNonNull(plain.getBlock(new Vector3i(-1, -1, -1))).feature(), "Flat top layer");
            assertTrue(cavernsWorld.surfaceY(0, 0) > -32, "3D density world generated empty column");
            assertTrue(plain.place(rubyTree, new Vector3i(-4, 0, -4), new SplittableRandom(77)), "Runtime tree placement failed");
            assertTrue(plain.surfaceY(8, 8) >= 0, "Missing structure above flat surface");
            BlockUnit container = assertNotNull(plain.getBlock(new Vector3i(8, 0, 8)), "Missing generated container");
            assertEquals(chest.get(), container.feature(), "Incorrect structure origin");
            assertTrue(container.world() == plain, "Generated chest retained a generation view after loading");
            Vault<ItemUnit> inventory = assertNotNull(container.vault(ItemUnit.class, "inventory"), "Missing chest inventory");
            assertEquals(1, inventory.extract(requireNonNull(nexo.units().create(ruby)), 64, true), "Expected exactly one generated ruby");
            int markers = 0, trees = 0, veins = 0;
            boolean canopy = false;
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    if (requireNonNull(plain.getBlock(new Vector3i(x, -32, z))).feature().identity().equals(bricks)) {
                        markers++;
                    }
                    BlockUnit treeBase = plain.getBlock(new Vector3i(x, 0, z));
                    if (treeBase != null && treeBase.feature().identity().equals(trunk)) {
                        trees++;
                    }
                    if (!canopy) {
                        BlockUnit top = plain.getBlock(new Vector3i(x, plain.surfaceY(x, z), z));
                        canopy = top != null && top.feature().identity().equals(leaves);
                    }
                    for (int y = -31; y < -2 && veins == 0; y++) {
                        if (requireNonNull(plain.getBlock(new Vector3i(x, y, z))).feature().identity().equals(ore)) {
                            veins++;
                        }
                    }
                }
            }
            assertEquals(1, markers, "Decoration must be injected once");
            assertTrue(trees > 0, "No custom trees in grove");
            assertTrue(canopy, "Missing ruby leaves above the grove");
            assertTrue(veins > 0, "No native ruby ore veins");
            TestVaults.MemoryItemGridVault drops = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
            assertTrue(
                    requireNonNull(world.loot(requireNonNull(ore.get().loot()).identity(), new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", drops))).generate(),
                    "Ruby ore generated no drops"
            );
            assertEquals(ruby.get(), drops.get(0).feature(), "Incorrect ruby ore drop");

            // Nexo structure previous() & restore() in chunk (1, 0) of flat_generation_world (leaves chunk (0, 0) intact)
            Vector3i restoreChestPos = new Vector3i(24, 0, 8);
            BlockUnit restoreChest = assertNotNull(plain.getBlock(restoreChestPos), "Expected test_cross_chunk chest at (24, 0, 8)");
            assertEquals(chest.get(), restoreChest.feature(), "Expected chest at (24, 0, 8)");
            StructureUnit nexoStruct = plain.structures(restoreChestPos).stream()
                    .filter(s -> s.feature().identity().equals(crossChunk))
                    .findFirst()
                    .orElse(null);
            nexoStruct = assertNotNull(nexoStruct, "Expected test_cross_chunk StructureUnit at (24, 0, 8)");
            Map<Vector3i, BlockUnit> nexoStructPrev = nexoStruct.previous();
            assertTrue(!nexoStructPrev.isEmpty(), "Nexo StructureUnit.previous() should record modified blocks");
            assertTrue(nexoStructPrev.containsKey(restoreChestPos), "Nexo StructureUnit.previous() should include chest origin");
            assertEquals(air.get(), nexoStructPrev.get(restoreChestPos).feature(), "Origin (24, 0, 8) should have been air before test_cross_chunk");
            assertTrue(nexoStruct.restore(), "Nexo StructureUnit.restore() should succeed");
            assertTrue(plain.getBlock(restoreChestPos) == null, "Restoring test_cross_chunk should revert (24, 0, 8) to air");
            assertTrue(nexoStruct.previous().isEmpty(), "Nexo StructureUnit.previous() should be empty after restore()");

            // Nexo multi-layer decoration timeline (dirt -> glass -> stone_bricks) in chunk (1, 0)
            Vector3i timelinePos = new Vector3i(20, -1, 4);
            assertEquals(bricks.get(), requireNonNull(plain.getBlock(timelinePos)).feature(), "Timeline top block should be stone_bricks");
            DecorationUnit topLayer = assertNotNull(plain.getDecoration(timelinePos), "Expected top timeline decoration at (20, -1, 4)");
            assertEquals(timelineLayer2.get(), topLayer.feature(), "Top timeline decoration should be layer 2");
            assertEquals(glass.get(), assertNotNull(topLayer.previous(), "Layer 2 previous() should be present").feature(), "Layer 2 previous() should be glass");
            assertTrue(topLayer.restore(), "Restoring layer 2 should succeed");
            assertEquals(glass.get(), requireNonNull(plain.getBlock(timelinePos)).feature(), "Restoring layer 2 should reveal layer 1 glass");

            DecorationUnit bottomLayer = assertNotNull(plain.getDecoration(timelinePos), "Layer 1 should remain after restoring layer 2");
            assertEquals(timelineLayer1.get(), bottomLayer.feature(), "Remaining timeline decoration should be layer 1");
            assertEquals(dirt.get(), assertNotNull(bottomLayer.previous(), "Layer 1 previous() should be present").feature(), "Layer 1 previous() should be pure terrain dirt");
            assertTrue(bottomLayer.restore(), "Restoring layer 1 should succeed");
            assertEquals(dirt.get(), requireNonNull(plain.getBlock(timelinePos)).feature(), "Restoring layer 1 should reveal pure terrain dirt");
            assertTrue(plain.getDecoration(timelinePos) == null, "Timeline should be empty after restoring all layers");

            // Vanilla decoration previous() & restore() (nether_quartz_ore in minecraft:the_nether)
            WorldUnit nether = assertNotNull(ctx.world(nexo.minecraft().v1211().worlds().theNether().location()), "Missing vanilla the_nether world");
            BlockBase quartzOre = nexo.minecraft().v1211().blocks().netherQuartzOre().get();
            BlockBase netherrack = nexo.minecraft().v1211().blocks().netherrack().get();
            Vector3i quartzPos = null;
            for (int x = 16; x < 32 && quartzPos == null; x++) {
                for (int z = 16; z < 32 && quartzPos == null; z++) {
                    for (int y = 10; y < 115 && quartzPos == null; y++) {
                        BlockUnit b = nether.getBlock(new Vector3i(x, y, z));
                        if (b != null && b.feature() == quartzOre) {
                            quartzPos = new Vector3i(x, y, z);
                        }
                    }
                }
            }
            quartzPos = assertNotNull(quartzPos, "Expected vanilla nether_quartz_ore in chunk (1, 1) of the_nether");
            DecorationUnit vanillaDec = assertNotNull(nether.getDecoration(quartzPos), "Expected DecorationUnit for vanilla nether_quartz_ore");
            assertTrue(vanillaDec.feature().location().namespace().equals("minecraft"), "Expected minecraft decoration namespace");
            assertEquals(netherrack, assertNotNull(vanillaDec.previous(), "Vanilla quartz ore should record previous block").feature(), "Vanilla quartz ore previous() should be netherrack");
            assertTrue(vanillaDec.restore(), "Vanilla DecorationUnit.restore() should succeed");
            assertEquals(netherrack, requireNonNull(nether.getBlock(quartzPos)).feature(), "Restoring vanilla quartz ore should revert to netherrack");
            assertTrue(nether.getDecoration(quartzPos) == null, "Vanilla decoration should be cleared after restore()");

            // Vanilla structure previous() & restore() in minecraft:the_nether (skip chunk (0, 0) used by RaycastTest)
            StructureUnit vanillaStruct = null;
            for (int cx = 2; cx < 18 && vanillaStruct == null; cx++) {
                for (int cz = 0; cz < 16 && vanillaStruct == null; cz++) {
                    nether.getBlock(new Vector3i(cx * 16 + 8, 64, cz * 16 + 8));
                    for (StructureUnit candidate : nether.structures(new Vector3i(cx * 16, 0, cz * 16), new Vector3i(cx * 16 + 15, 128, cz * 16 + 15))) {
                        if (candidate.feature().location().namespace().equals("minecraft") && !candidate.previous().isEmpty()) {
                            vanillaStruct = candidate;
                            break;
                        }
                    }
                }
            }
            vanillaStruct = assertNotNull(vanillaStruct, "Expected a vanilla structure with recorded previous blocks in the_nether");
            Map<Vector3i, BlockUnit> vanillaStructPrev = vanillaStruct.previous();
            Map.Entry<Vector3i, BlockUnit> sample = vanillaStructPrev.entrySet().iterator().next();
            assertTrue(vanillaStruct.restore(), "Vanilla StructureUnit.restore() should succeed");
            BlockUnit afterRestore = nether.getBlock(sample.getKey());
            if (sample.getValue().feature().identity().equals(air)) {
                assertTrue(afterRestore == null, "Restoring vanilla structure block should revert to air");
            } else {
                assertEquals(sample.getValue().feature(), requireNonNull(afterRestore).feature(), "Restoring vanilla structure block should revert to its previous block");
            }
            assertTrue(vanillaStruct.previous().isEmpty(), "Vanilla StructureUnit.previous() should be empty after restore()");
        }).build(id));
    }

    private static void placeChest(WorldUnit world, Vector3i pos, Feature.Identity<? extends BlockBase> chest, Feature.Identity<? extends LootBase> loot) {
        if (world.setBlock(pos, requireNonNull(world.nexo().units().create(chest)))) {
            BlockUnit container = requireNonNull(world.getBlock(pos));
            requireNonNull(world.loot(loot, container, new ContainerLootRole(pos, null))).generate(new SplittableRandom(world.seed() ^ pos.hashCode()));
        }
    }
}
