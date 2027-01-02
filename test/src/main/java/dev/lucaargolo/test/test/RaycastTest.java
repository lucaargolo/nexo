package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.WorldRenderEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.SimpleCommand;
import dev.lucaargolo.nexo.api.feature.data.DoubleData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.particle.SimpleEmitter;
import dev.lucaargolo.nexo.api.feature.particle.SimpleParticle;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.feature.world.SimpleWorld;
import dev.lucaargolo.nexo.api.feature.world.TerrainGenerator;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.api.feature.world.biome.SimpleBiome;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.unit.command.CommandUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public final class RaycastTest {

    private RaycastTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        registerCommands(nexo);
        registerDebugOverlay(nexo);

        Location particleId = NexoTestMod.id("raycast_test_particle");
        Feature.Identity<SimpleParticle> nexoParticle = nexo.features().register(Feature.Type.PARTICLE, particleId, id -> SimpleParticle.builder()
                .lifetime(100)
                .size(0.6F)
                .gravity(0.0F)
                .build(id));

        Location emitterId = NexoTestMod.id("raycast_test_emitter");
        Feature.Identity<SimpleEmitter> sphereEmitter = nexo.features().register(Feature.Type.EMITTER, emitterId, id -> SimpleEmitter.builder(nexoParticle.location())
                        .duration(100)
                        .rateOverTime(0.0F)
                        .shape(EmitterBase.Shape.sphere(1.0F))
                        .build(id));

        Location biomeAId = NexoTestMod.id("raycast_biome_a");
        Feature.Identity<SimpleBiome> biomeA = nexo.features().register(Feature.Type.BIOME, biomeAId, id -> SimpleBiome.builder().climate(10.0F, 0.5F).build(id));
        Location biomeBId = NexoTestMod.id("raycast_biome_b");
        Feature.Identity<SimpleBiome> biomeB = nexo.features().register(Feature.Type.BIOME, biomeBId, id -> SimpleBiome.builder().climate(20.0F, 0.1F).build(id));
        Feature.Identity<BlockBase> stoneForWorld = nexo.minecraft().v1211().blocks().stone();
        Location biomeWorldId = NexoTestMod.id("raycast_biome_world");
        if (stoneForWorld.isPresent()) {
            BiomeProvider splitBiomes = BiomeProvider.of(Set.of(biomeA, biomeB), (x, y, z, seed) -> x < 0 ? biomeA : biomeB);
            nexo.features().register(Feature.Type.WORLD, biomeWorldId, id -> SimpleWorld.builder()
                    .bounds(0, 32)
                    .seaLevel(0)
                    .biomeProvider(splitBiomes)
                    .terrainGenerator(TerrainGenerator.flat(List.of(new TerrainGenerator.Layer(stoneForWorld, 4))))
                    .build(id));
        }

        Location testId = NexoTestMod.id("raycast");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.multiplayer(1)
                .onClient(test -> {
                    test.await("server_ready");
                    WorldUnit clientWorld = TestAssertions.assertNotNull(test.world(), "Expected client world");
                    EntityUnit clientPlayer = TestAssertions.assertNotNull(test.player(), "Expected client player");

                    // 1. Nexo custom ParticleHit on client
                    Vector3d nexoPartPos = new Vector3d(10.5, -60.5, 10.5);
                    clientWorld.spawnParticle(nexoParticle, nexoPartPos, new Vector3d(), 1, new Vector3d(), true);
                    Raycast.Hit nexoPartHit = clientWorld.raycast(new Vector3d(10.5, -60.5, 7.5), new Vector3d(10.5, -60.5, 13.5), Feature.Type.PARTICLE);
                    Raycast.ParticleHit pHit = assertInstanceOf(nexoPartHit, Raycast.ParticleHit.class, "Expected ParticleHit for Nexo particle");
                    TestAssertions.assertEquals(nexoParticle.get(), pHit.particle().feature(), "ParticleHit should wrap the Nexo particle feature");

                    // 2. Vanilla ParticleHit on client (via ParticleMixin + ParticleEngineTypeMixin)
                    Feature.Identity<ParticleBase> flame = nexo.minecraft().v1211().particles().flame();
                    TestAssertions.assertTrue(flame.isPresent(), "Expected vanilla flame particle");
                    Vector3d vanillaPartPos = new Vector3d(14.5, -60.5, 10.5);
                    clientWorld.spawnParticle(flame, vanillaPartPos, new Vector3d(), 1, new Vector3d(), true);
                    test.waitTicks(1);
                    Raycast.Hit vanillaPartHit = clientWorld.raycast(new Vector3d(14.5, -60.5, 7.5), new Vector3d(14.5, -60.5, 13.5), Feature.Type.PARTICLE);
                    Raycast.ParticleHit vpHit = assertInstanceOf(vanillaPartHit, Raycast.ParticleHit.class, "Expected ParticleHit for vanilla flame particle");
                    TestAssertions.assertEquals(flame.get(), vpHit.particle().feature(), "Vanilla ParticleHit should resolve minecraft:flame ParticleBase");

                    // 3. EmitterHit on client (using EmitterBase.Shape.Sphere)
                    Vector3d emitterPos = new Vector3d(18.5, -60.5, 10.5);
                    EmitterUnit spawnedEmitter = TestAssertions.assertNotNull(
                            clientWorld.spawnEmitter(sphereEmitter, emitterPos),
                            "Expected emitter to spawn on client"
                    );
                    Raycast.Hit emitterHit = clientWorld.raycast(new Vector3d(18.5, -60.5, 6.5), new Vector3d(18.5, -60.5, 14.5), Feature.Type.EMITTER);
                    Raycast.EmitterHit eHit = assertInstanceOf(emitterHit, Raycast.EmitterHit.class, "Expected EmitterHit for sphere emitter");
                    TestAssertions.assertEquals(sphereEmitter.get(), eHit.emitter().feature(), "EmitterHit should wrap the sphere emitter feature");
                    spawnedEmitter.stop();

                    // 4. Client-side structure & decoration raycasts and region queries execute cleanly
                    clientWorld.raycast(new Vector3d(0.5, -60.5, 0.5), new Vector3d(0.5, -60.5, 5.5), Feature.Type.STRUCTURE);
                    clientWorld.raycast(new Vector3d(0.5, -60.5, 0.5), new Vector3d(0.5, -60.5, 5.5), Feature.Type.DECORATION);
                    TestAssertions.assertNotNull(clientWorld.structures(new Vector3i(-16, -64, -16), new Vector3i(16, 64, 16)), "Client structures() should return a collection");
                    TestAssertions.assertNotNull(clientWorld.decorations(new Vector3i(-16, -64, -16), new Vector3i(16, 64, 16)), "Client decorations() should return a collection");

                    test.signal("client_done");
                })
                .onServer(test -> {
                    WorldUnit world = TestAssertions.assertNotNull(test.world(), "Expected server world");
                    EntityUnit player = test.player(0);

                    Feature.Identity<BlockBase> stoneRef = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> glassRef = nexo.minecraft().v1211().blocks().glass();
                    Feature.Identity<BlockBase> airRef = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<FluidBase> waterRef = nexo.minecraft().v1211().fluids().water();
                    BlockBase stone = TestAssertions.assertNotNull(stoneRef.orElse(null), "Expected stone block");
                    BlockBase glass = TestAssertions.assertNotNull(glassRef.orElse(null), "Expected glass block");
                    TestAssertions.assertTrue(airRef.isPresent(), "Expected air block");
                    BlockBase stoneBricks = TestAssertions.assertNotNull(nexo.minecraft().v1211().blocks().stoneBricks().orElse(null), "Expected stone_bricks block");
                    FluidBase water = TestAssertions.assertNotNull(waterRef.orElse(null), "Expected water fluid");

                    Vector3i stonePos = new Vector3i(4, -60, 4);
                    Vector3i glassPos = new Vector3i(4, -60, 6);
                    Vector3i waterPos = new Vector3i(6, -60, 4);
                    world.setBlock(stonePos, Objects.requireNonNull(nexo.units().create(stoneRef)));
                    world.setBlock(glassPos, Objects.requireNonNull(nexo.units().create(glassRef)));
                    world.setFluid(waterPos, Objects.requireNonNull(nexo.units().create(waterRef)));

                    // 1. Default raycast (BLOCK) hits stone on NORTH face
                    Raycast.Hit blockHit = world.raycast(new Vector3d(4.5, -59.5, 1.5), new Vector3d(4.5, -59.5, 8.5));
                    Raycast.BlockHit bHit = assertInstanceOf(blockHit, Raycast.BlockHit.class, "Default raycast should return BlockHit");
                    TestAssertions.assertEquals(stone, bHit.block().feature(), "BlockHit should hit stone");
                    TestAssertions.assertEquals(Orientation.NORTH, bHit.face(), "BlockHit face should be NORTH");
                    TestAssertions.assertEquals(new Vector3i(4, -60, 3), bHit.adjacentPosition(), "Adjacent position should offset by NORTH");

                    // 2. Filter skipping stone passes through to glass
                    Raycast.Hit filteredHit = world.raycast(
                            new Vector3d(4.5, -59.5, 1.5),
                            new Vector3d(4.5, -59.5, 8.5),
                            unit -> unit.feature() != stone,
                            Feature.Type.BLOCK
                    );
                    Raycast.BlockHit filteredBlockHit = assertInstanceOf(filteredHit, Raycast.BlockHit.class, "Filtered raycast should hit glass behind stone");
                    TestAssertions.assertEquals(glass, filteredBlockHit.block().feature(), "Filtered BlockHit should be glass");

                    // 3. FluidHit: default BLOCK ignores water, FLUID hits water and extends BlockHit
                    Raycast.Hit ignoreWater = world.raycast(new Vector3d(6.5, -59.5, 1.5), new Vector3d(6.5, -59.5, 6.5));
                    TestAssertions.assertTrue(ignoreWater == null, "Default BLOCK raycast should ignore water");

                    Raycast.Hit fluidHit = world.raycast(new Vector3d(6.5, -59.5, 1.5), new Vector3d(6.5, -59.5, 6.5), Feature.Type.FLUID);
                    Raycast.FluidHit fluidResult = assertInstanceOf(fluidHit, Raycast.FluidHit.class, "FLUID raycast should return FluidHit");
                    TestAssertions.assertTrue(fluidHit instanceof Raycast.BlockHit, "FluidHit should extend BlockHit");
                    TestAssertions.assertEquals(water, fluidResult.fluid().feature(), "FluidHit should wrap water fluid");

                    // 4. WorldHit
                    Raycast.Hit worldHit = world.raycast(new Vector3d(4.5, -59.5, 1.5), new Vector3d(4.5, -59.5, 8.5), Feature.Type.WORLD);
                    Raycast.WorldHit wHit = assertInstanceOf(worldHit, Raycast.WorldHit.class, "WORLD raycast should return WorldHit");
                    TestAssertions.assertEquals(world, wHit.world(), "WorldHit should reference the cast world");

                    // 5. Invalid Feature.Type is ignored
                    Raycast.Hit invalidHit = world.raycast(new Vector3d(4.5, -59.5, 1.5), new Vector3d(4.5, -59.5, 8.5), Feature.Type.SOUND);
                    TestAssertions.assertTrue(invalidHit == null, "Invalid Feature.Type should be ignored");

                    // 6. EntityHit & EntityUnit.range / self-exclusion
                    Vector3d playerPos = player.position();
                    Raycast.Hit entityHit = world.raycast(
                            new Vector3d(playerPos.x, playerPos.y + 1.0, playerPos.z - 3.0),
                            new Vector3d(playerPos.x, playerPos.y + 1.0, playerPos.z + 3.0),
                            Feature.Type.ENTITY
                    );
                    Raycast.EntityHit eHit = assertInstanceOf(entityHit, Raycast.EntityHit.class, "ENTITY raycast should hit player");
                    TestAssertions.assertEquals(player, eHit.entity(), "EntityHit should wrap the player");

                    Raycast.Hit selfHit = player.raycast(5.0, Feature.Type.ENTITY);
                    TestAssertions.assertTrue(selfHit == null || !player.equals(selfHit.target()), "EntityUnit.raycast must exclude self");
                    TestAssertions.assertEquals(player.range(Feature.Type.BLOCK), player.range(Feature.Type.SOUND), "Invalid Feature.Type range should default to block range");
                    TestAssertions.assertTrue(player.range(Feature.Type.BLOCK) >= player.range(Feature.Type.ENTITY), "Player block range should be >= entity range");

                    // 7. BiomeHit: ray crossing the x = 0 biome boundary (biomeA -> biomeB) in nexo_test:raycast_biome_world
                    WorldUnit biomeWorld = TestAssertions.assertNotNull(test.world(biomeWorldId), "Expected raycast_biome_world for BiomeHit test");
                    Raycast.Hit biomeHit = biomeWorld.raycast(new Vector3d(-8.5, 10.5, 0.5), new Vector3d(8.5, 10.5, 0.5), Feature.Type.BIOME);
                    Raycast.BiomeHit bmHit = assertInstanceOf(biomeHit, Raycast.BiomeHit.class, "BIOME raycast across biome boundary should return BiomeHit");
                    TestAssertions.assertEquals(biomeB.get(), bmHit.biome().feature(), "BiomeHit should cross from biomeA into biomeB");
                    TestAssertions.assertEquals(Orientation.WEST, bmHit.face(), "BiomeHit face crossing +X should be WEST");

                    // 8. StructureHit: ray hitting nexo_test:test_cross_chunk in nexo_test:flat_generation_world
                    WorldUnit flatWorld = TestAssertions.assertNotNull(
                            test.world(NexoTestMod.id("flat_generation_world")),
                            "Expected flat_generation_world for StructureHit/DecorationHit test"
                    );
                    StructureBase crossChunk = TestAssertions.assertNotNull(
                            nexo.features().get(Feature.Type.STRUCTURE, NexoTestMod.id("test_cross_chunk")).orElse(null),
                            "Expected test_cross_chunk structure"
                    );
                    // Ensure chunk (0, 0) is loaded and generated
                    flatWorld.getBlock(new Vector3i(8, 0, 8));
                    Raycast.Hit structHit = flatWorld.raycast(new Vector3d(8.5, 5.0, 8.5), new Vector3d(8.5, -2.0, 8.5), Feature.Type.STRUCTURE);
                    Raycast.StructureHit sHit = assertInstanceOf(structHit, Raycast.StructureHit.class, "STRUCTURE raycast should hit test_cross_chunk");
                    TestAssertions.assertEquals(crossChunk, sHit.structure().feature(), "StructureHit should wrap test_cross_chunk");
                    TestAssertions.assertTrue(!sHit.structure().pieces().isEmpty(), "StructureUnit should expose generated pieces");
                    Collection<StructureUnit> foundStructures = flatWorld.structures(new Vector3i(0, -4, 0), new Vector3i(16, 8, 16));
                    TestAssertions.assertTrue(foundStructures.stream().anyMatch(s -> s.feature() == crossChunk), "WorldUnit.structures(min, max) should find test_cross_chunk");

                    // 9. DecorationHit: ray hitting nexo_test:test_deep_marker at y = -32 in chunk (0, 0)
                    DecorationBase deepMarker = TestAssertions.assertNotNull(
                            nexo.features().get(Feature.Type.DECORATION, NexoTestMod.id("test_deep_marker")).orElse(null),
                            "Expected test_deep_marker decoration"
                    );
                    Vector3i markerPos = null;
                    for (int x = 0; x < 16 && markerPos == null; x++) {
                        for (int z = 0; z < 16 && markerPos == null; z++) {
                            var block = flatWorld.getBlock(new Vector3i(x, -32, z));
                            if (block != null && block.feature() == stoneBricks) {
                                markerPos = new Vector3i(x, -32, z);
                            }
                        }
                    }
                    markerPos = TestAssertions.assertNotNull(markerPos, "Expected test_deep_marker bricks block at y = -32 in chunk (0, 0)");
                    DecorationUnit markerDec = TestAssertions.assertNotNull(
                            flatWorld.getDecoration(markerPos),
                            "WorldUnit.getDecoration(pos) should find test_deep_marker"
                    );
                    TestAssertions.assertEquals(deepMarker, markerDec.feature(), "WorldUnit.getDecoration(pos) should wrap test_deep_marker");
                    Vector3i finalMarkerPos = markerPos;
                    Collection<DecorationUnit> foundDecorations = flatWorld.decorations(new Vector3i(0, -32, 0), new Vector3i(15, -31, 15));
                    TestAssertions.assertTrue(
                            foundDecorations.stream().anyMatch(d -> d.feature() == deepMarker && Objects.equals(d.position(), finalMarkerPos)),
                            "WorldUnit.decorations(min, max) should contain test_deep_marker"
                    );
                    Raycast.Hit decHit = flatWorld.raycast(
                            new Vector3d(markerPos.x + 0.5, -30.5, markerPos.z + 0.5),
                            new Vector3d(markerPos.x + 0.5, -32.5, markerPos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    Raycast.DecorationHit dHit = assertInstanceOf(decHit, Raycast.DecorationHit.class, "DECORATION raycast should hit test_deep_marker");
                    TestAssertions.assertEquals(deepMarker, dHit.decoration().feature(), "DecorationHit should wrap test_deep_marker");
                    TestAssertions.assertEquals(markerPos, dHit.position(), "DecorationHit position should match marker block");

                    // 9b. Heightmap-based DecorationHit: ray hitting a generated ruby_tree in nexo_test:flat_generation_world
                    BlockBase rubyLog = TestAssertions.assertNotNull(nexo.features().get(Feature.Type.BLOCK, NexoTestMod.id("ruby_log")).orElse(null), "Expected ruby_log block");
                    DecorationBase rubyTree = TestAssertions.assertNotNull(
                            nexo.features().get(Feature.Type.DECORATION, NexoTestMod.id("ruby_tree")).orElse(null),
                            "Expected ruby_tree decoration"
                    );
                    Vector3i treePos = null;
                    for (int x = 0; x < 16 && treePos == null; x++) {
                        for (int z = 0; z < 16 && treePos == null; z++) {
                            var block = flatWorld.getBlock(new Vector3i(x, 0, z));
                            if (block != null && block.feature() == rubyLog) {
                                treePos = new Vector3i(x, 0, z);
                            }
                        }
                    }
                    treePos = TestAssertions.assertNotNull(treePos, "Expected ruby_tree trunk at y = 0 in chunk (0, 0)");
                    Raycast.Hit treeDecHit = flatWorld.raycast(
                            new Vector3d(treePos.x - 1.5, treePos.y + 0.5, treePos.z + 0.5),
                            new Vector3d(treePos.x + 1.5, treePos.y + 0.5, treePos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    Raycast.DecorationHit treeHit = assertInstanceOf(
                            treeDecHit,
                            Raycast.DecorationHit.class,
                            "DECORATION raycast should hit heightmap-placed ruby_tree"
                    );
                    TestAssertions.assertEquals(rubyTree, treeHit.decoration().feature(), "DecorationHit should wrap ruby_tree");

                    // 10. Vanilla NoiseBasedChunkGenerator DecorationHit (minecraft:the_nether)
                    WorldUnit nether = TestAssertions.assertNotNull(
                            test.world(nexo.minecraft().v1211().worlds().theNether().location()),
                            "Expected vanilla the_nether world"
                    );
                    BlockBase quartzOre = TestAssertions.assertNotNull(nexo.minecraft().v1211().blocks().netherQuartzOre().orElse(null), "Expected nether_quartz_ore block");
                    Vector3i quartzPos = null;
                    for (int x = 0; x < 16 && quartzPos == null; x++) {
                        for (int z = 0; z < 16 && quartzPos == null; z++) {
                            for (int y = 10; y < 115 && quartzPos == null; y++) {
                                var block = nether.getBlock(new Vector3i(x, y, z));
                                if (block != null && block.feature() == quartzOre) {
                                    quartzPos = new Vector3i(x, y, z);
                                }
                            }
                        }
                    }
                    quartzPos = TestAssertions.assertNotNull(quartzPos, "Expected nether_quartz_ore decoration in chunk (0, 0) of the_nether");
                    Raycast.Hit vanillaDecHit = nether.raycast(
                            new Vector3d(quartzPos.x + 0.5, quartzPos.y + 1.5, quartzPos.z + 0.5),
                            new Vector3d(quartzPos.x + 0.5, quartzPos.y - 0.5, quartzPos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    Raycast.DecorationHit vdHit = assertInstanceOf(
                            vanillaDecHit,
                            Raycast.DecorationHit.class,
                            "DECORATION raycast in vanilla the_nether should return DecorationHit"
                    );
                    TestAssertions.assertTrue(vdHit.decoration().feature().location().namespace().equals("minecraft"), "Vanilla DecorationHit should resolve a minecraft PlacedFeature");

                    // Clean up placed blocks
                    world.setBlock(stonePos, Objects.requireNonNull(nexo.units().create(airRef)));
                    world.setBlock(glassPos, Objects.requireNonNull(nexo.units().create(airRef)));
                    world.setBlock(waterPos, Objects.requireNonNull(nexo.units().create(airRef)));

                    test.signal("server_ready");
                    test.await("client_done");
                })
                .build(id));
    }

    private static void registerCommands(@NotNull Nexo nexo) {
        SimpleCommand.Builder serverCmd = SimpleCommand.server("raycast");
        addRaycastBranch(nexo, serverCmd, "block", Feature.Type.BLOCK);
        addRaycastBranch(nexo, serverCmd, "fluid", Feature.Type.FLUID);
        addRaycastBranch(nexo, serverCmd, "entity", Feature.Type.ENTITY);
        addRaycastBranch(nexo, serverCmd, "biome", Feature.Type.BIOME);
        addRaycastBranch(nexo, serverCmd, "world", Feature.Type.WORLD);
        addRaycastBranch(nexo, serverCmd, "structure", Feature.Type.STRUCTURE);
        addRaycastBranch(nexo, serverCmd, "decoration", Feature.Type.DECORATION);
        addRaycastBranch(nexo, serverCmd, "all", Feature.Type.BLOCK, Feature.Type.FLUID, Feature.Type.ENTITY, Feature.Type.STRUCTURE, Feature.Type.DECORATION);
        Location serverCmdId = NexoTestMod.id("raycast_server_command");
        nexo.features().register(Feature.Type.COMMAND, serverCmdId, serverCmd::build);

        SimpleCommand.Builder clientCmd = SimpleCommand.client("raycast_client");
        addRaycastBranch(nexo, clientCmd, "block", Feature.Type.BLOCK);
        addRaycastBranch(nexo, clientCmd, "fluid", Feature.Type.FLUID);
        addRaycastBranch(nexo, clientCmd, "entity", Feature.Type.ENTITY);
        addRaycastBranch(nexo, clientCmd, "biome", Feature.Type.BIOME);
        addRaycastBranch(nexo, clientCmd, "world", Feature.Type.WORLD);
        addRaycastBranch(nexo, clientCmd, "particle", Feature.Type.PARTICLE);
        addRaycastBranch(nexo, clientCmd, "emitter", Feature.Type.EMITTER);
        addRaycastBranch(nexo, clientCmd, "structure", Feature.Type.STRUCTURE);
        addRaycastBranch(nexo, clientCmd, "decoration", Feature.Type.DECORATION);
        addRaycastBranch(nexo, clientCmd, "all", Feature.Type.BLOCK, Feature.Type.FLUID, Feature.Type.ENTITY, Feature.Type.PARTICLE, Feature.Type.EMITTER, Feature.Type.STRUCTURE, Feature.Type.DECORATION);
        Location clientCmdId = NexoTestMod.id("raycast_client_command");
        nexo.features().register(Feature.Type.COMMAND, clientCmdId, clientCmd::build);
    }

    private static void addRaycastBranch(
            @NotNull Nexo nexo,
            @NotNull SimpleCommand.Builder root,
            @NotNull String name,
            @NotNull Feature.Type<?, ?> @NotNull ... types
    ) {
        Feature.Identity<DoubleData> doubleData = DoubleData.get(nexo);
        root.literal(name, branch -> branch
                .executes(cmd -> runRaycastCommand(cmd, null, types))
                .argument("distance", doubleData, dist -> dist
                        .executes(cmd -> runRaycastCommand(cmd, cmd.argument("distance", doubleData), types))
                )
        );
    }

    private static int runRaycastCommand(@NotNull CommandUnit cmd, Double distance, @NotNull Feature.Type<?, ?> @NotNull ... types) {
        EntityUnit entity = cmd.entity();
        if (entity == null) {
            cmd.send(Text.literal("Raycast command requires an entity source."));
            return 0;
        }
        long startNanos = System.nanoTime();
        Raycast.Hit hit = distance != null ? entity.raycast(distance, types) : entity.raycast(types);
        double elapsedMs = (System.nanoTime() - startNanos) / 1_000_000.0;
        if (hit == null) {
            cmd.send(Text.literal(String.format(Locale.ROOT, "[Raycast] Miss (%.2f ms)", elapsedMs)));
            return 0;
        }
        String details = switch (hit) {
            case Raycast.FluidHit f -> "FluidHit " + f.fluid().feature().location() + " face=" + f.face() + " pos=" + formatPos(f.position());
            case Raycast.BlockHit b -> "BlockHit " + b.block().feature().location() + " face=" + b.face() + " pos=" + formatPos(b.position());
            case Raycast.BiomeHit bm -> "BiomeHit " + bm.biome().feature().location() + " face=" + bm.face() + " pos=" + formatPos(bm.position());
            case Raycast.EntityHit e -> "EntityHit " + e.entity().feature().location();
            case Raycast.ParticleHit p -> "ParticleHit " + p.particle().feature().location();
            case Raycast.EmitterHit em -> "EmitterHit " + em.emitter().feature().location();
            case Raycast.StructureHit s -> "StructureHit " + s.structure().feature().location() + " face=" + s.face() + " bounds=" + formatPos(s.structure().min()) + ".." + formatPos(s.structure().max()) + " pieces=" + s.structure().pieces().size();
            case Raycast.DecorationHit d -> "DecorationHit " + d.decoration().feature().location() + " face=" + d.face() + " pos=" + formatPos(d.position());
            case Raycast.WorldHit w -> "WorldHit " + w.world().feature().location();
        };
        Vector3d loc = hit.location();
        cmd.send(Text.literal(String.format(Locale.ROOT, "[Raycast] %s at (%.2f, %.2f, %.2f) (%.2f ms)", details, loc.x, loc.y, loc.z, elapsedMs)));
        return 1;
    }

    private static void registerDebugOverlay(@NotNull Nexo nexo) {
        DebugState debug = new DebugState();
        Location debugCmdId = NexoTestMod.id("raycast_debug_command");
        nexo.features().register(Feature.Type.COMMAND, debugCmdId, id -> SimpleCommand.client("raycast_debug")
                        .literal("off", b -> b.executes(cmd -> {
                            debug.structures = false;
                            debug.decorations = false;
                            cmd.send(Text.literal("[RaycastDebug] " + debug.summary()));
                            return 1;
                        }))
                        .literal("structures", b -> b.executes(cmd -> {
                            debug.structures = !debug.structures;
                            cmd.send(Text.literal("[RaycastDebug] " + debug.summary()));
                            return 1;
                        }))
                        .literal("decorations", b -> b.executes(cmd -> {
                            debug.decorations = !debug.decorations;
                            cmd.send(Text.literal("[RaycastDebug] " + debug.summary()));
                            return 1;
                        }))
                        .literal("all", b -> b.executes(cmd -> {
                            debug.structures = true;
                            debug.decorations = true;
                            cmd.send(Text.literal("[RaycastDebug] " + debug.summary()));
                            return 1;
                        }))
                        .build(id));

        Material<Void> lineMaterial = Material.untextured().withBlendMode(BlendMode.ALPHA);
        nexo.events().on(WorldRenderEvent.class, event -> {
            if (!debug.structures && !debug.decorations) {
                return true;
            }
            WorldUnit world = event.world();
            Graphics3D g = event.graphics();
            Vector3d cam = event.camera();
            int camX = (int) Math.floor(cam.x);
            int camY = (int) Math.floor(cam.y);
            int camZ = (int) Math.floor(cam.z);

            g.pushState();
            g.bindMaterial(lineMaterial);
            g.lineWidth(2.0F);

            if (debug.structures) {
                g.color(1.0F, 0.9F, 0.1F, 0.9F);
                Vector3i min = new Vector3i(camX - 48, world.minY(), camZ - 48);
                Vector3i max = new Vector3i(camX + 48, world.maxY(), camZ + 48);
                for (StructureUnit structure : world.structures(min, max)) {
                    for (StructureUnit.Piece piece : structure.pieces()) {
                        Vector3i pMin = piece.min();
                        Vector3i pMax = piece.max();
                        g.drawBox(
                                (float) (pMin.x - 0.005 - cam.x),
                                (float) (pMin.y - 0.005 - cam.y),
                                (float) (pMin.z - 0.005 - cam.z),
                                (float) (pMax.x + 1.005 - cam.x),
                                (float) (pMax.y + 1.005 - cam.y),
                                (float) (pMax.z + 1.005 - cam.z)
                        );
                    }
                }
            }

            if (debug.decorations) {
                double maxRangeSq = 24.0 * 24.0;
                Vector3i min = new Vector3i(camX - 24, camY - 24, camZ - 24);
                Vector3i max = new Vector3i(camX + 24, camY + 24, camZ + 24);
                for (DecorationUnit decoration : world.decorations(min, max)) {
                    Vector3i pos = decoration.position();
                    if (pos == null) {
                        continue;
                    }
                    double dx = (pos.x + 0.5) - cam.x;
                    double dy = (pos.y + 0.5) - cam.y;
                    double dz = (pos.z + 0.5) - cam.z;
                    if (dx * dx + dy * dy + dz * dz <= maxRangeSq) {
                        float[] rgb = colorFor(decoration.feature().stage());
                        g.color(rgb[0], rgb[1], rgb[2], 0.9F);
                        g.drawBox(
                                (float) (pos.x - 0.005 - cam.x),
                                (float) (pos.y - 0.005 - cam.y),
                                (float) (pos.z - 0.005 - cam.z),
                                (float) (pos.x + 1.005 - cam.x),
                                (float) (pos.y + 1.005 - cam.y),
                                (float) (pos.z + 1.005 - cam.z)
                        );
                    }
                }
            }

            g.popState();
            return true;
        });
    }

    private static <T> @NotNull T assertInstanceOf(@Nullable Object value, @NotNull Class<T> type, @NotNull String message) {
        if (!type.isInstance(value)) {
            throw new AssertionError(message);
        }
        return Objects.requireNonNull(type.cast(value), "value");
    }

    private static float @NotNull [] colorFor(@NotNull DecorationBase.Stage stage) {
        return switch (stage) {
            case UNDERGROUND -> new float[]{1.0F, 0.55F, 0.15F};
            case SURFACE -> new float[]{0.2F, 0.85F, 1.0F};
            case VEGETATION -> new float[]{0.25F, 0.95F, 0.35F};
            case TOP -> new float[]{0.85F, 0.35F, 1.0F};
        };
    }

    private static @NotNull String formatPos(@NotNull Vector3i pos) {
        return "(" + pos.x + ", " + pos.y + ", " + pos.z + ")";
    }

    private static final class DebugState {

        private boolean structures = false;
        private boolean decorations = false;

        private @NotNull String summary() {
            return "structures=" + this.structures + ", decorations=" + this.decorations;
        }

    }

}
