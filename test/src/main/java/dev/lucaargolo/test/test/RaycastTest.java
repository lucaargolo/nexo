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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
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
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class RaycastTest {

    private RaycastTest() {

    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        registerCommands(nexo);
        registerDebugOverlay(nexo);

        ParticleBase nexoParticle = nexo.registerFeature(SimpleParticle.builder()
                .lifetime(100)
                .size(0.6F)
                .gravity(0.0F)
                .build(), NexoTestMod.id("raycast_test_particle"));

        EmitterBase sphereEmitter = nexo.registerFeature(SimpleEmitter.builder(nexoParticle.location())
                .duration(100)
                .rateOverTime(0.0F)
                .shape(EmitterBase.Shape.sphere(1.0F))
                .build(), NexoTestMod.id("raycast_test_emitter"));

        BiomeBase biomeA = nexo.registerFeature(SimpleBiome.builder().climate(10.0F, 0.5F).build(), NexoTestMod.id("raycast_biome_a"));
        BiomeBase biomeB = nexo.registerFeature(SimpleBiome.builder().climate(20.0F, 0.1F).build(), NexoTestMod.id("raycast_biome_b"));
        BlockBase stoneForWorld = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone"));
        Location biomeWorldId = NexoTestMod.id("raycast_biome_world");
        if (stoneForWorld != null) {
            BiomeProvider splitBiomes = BiomeProvider.of(Set.of(biomeA, biomeB), (x, y, z, seed) -> x < 0 ? biomeA : biomeB);
            nexo.registerFeature(SimpleWorld.builder()
                    .bounds(0, 32)
                    .seaLevel(0)
                    .biomeProvider(splitBiomes)
                    .terrainGenerator(TerrainGenerator.flat(List.of(new TerrainGenerator.Layer(stoneForWorld, 4))))
                    .build(), biomeWorldId);
        }

        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> {
                    test.await("server_ready");
                    WorldUnit clientWorld = test.world();
                    EntityUnit clientPlayer = test.player();
                    TestAssertions.assertNotNull(clientWorld, "Expected client world");
                    TestAssertions.assertNotNull(clientPlayer, "Expected client player");

                    // 1. Nexo custom ParticleHit on client
                    Vector3d nexoPartPos = new Vector3d(10.5, -60.5, 10.5);
                    clientWorld.spawnParticle(nexoParticle, nexoPartPos, new Vector3d(), 1, new Vector3d(), true);
                    Raycast.Hit nexoPartHit = clientWorld.raycast(
                            new Vector3d(10.5, -60.5, 7.5),
                            new Vector3d(10.5, -60.5, 13.5),
                            Feature.Type.PARTICLE
                    );
                    TestAssertions.assertTrue(nexoPartHit instanceof Raycast.ParticleHit, "Expected ParticleHit for Nexo particle");
                    Raycast.ParticleHit pHit = (Raycast.ParticleHit) nexoPartHit;
                    TestAssertions.assertEquals(nexoParticle, pHit.particle().feature(), "ParticleHit should wrap the Nexo particle feature");

                    // 2. Vanilla ParticleHit on client (via ParticleMixin + ParticleEngineTypeMixin)
                    ParticleBase flame = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "flame"));
                    TestAssertions.assertNotNull(flame, "Expected vanilla flame particle");
                    Vector3d vanillaPartPos = new Vector3d(14.5, -60.5, 10.5);
                    clientWorld.spawnParticle(flame, vanillaPartPos, new Vector3d(), 1, new Vector3d(), true);
                    test.waitTicks(1);
                    Raycast.Hit vanillaPartHit = clientWorld.raycast(
                            new Vector3d(14.5, -60.5, 7.5),
                            new Vector3d(14.5, -60.5, 13.5),
                            Feature.Type.PARTICLE
                    );
                    TestAssertions.assertTrue(vanillaPartHit instanceof Raycast.ParticleHit, "Expected ParticleHit for vanilla flame particle");
                    Raycast.ParticleHit vpHit = (Raycast.ParticleHit) vanillaPartHit;
                    TestAssertions.assertEquals(flame, vpHit.particle().feature(), "Vanilla ParticleHit should resolve minecraft:flame ParticleBase");

                    // 3. EmitterHit on client (using EmitterBase.Shape.Sphere)
                    Vector3d emitterPos = new Vector3d(18.5, -60.5, 10.5);
                    EmitterUnit spawnedEmitter = clientWorld.spawnEmitter(sphereEmitter, emitterPos);
                    TestAssertions.assertNotNull(spawnedEmitter, "Expected emitter to spawn on client");
                    Raycast.Hit emitterHit = clientWorld.raycast(
                            new Vector3d(18.5, -60.5, 6.5),
                            new Vector3d(18.5, -60.5, 14.5),
                            Feature.Type.EMITTER
                    );
                    TestAssertions.assertTrue(emitterHit instanceof Raycast.EmitterHit, "Expected EmitterHit for sphere emitter");
                    Raycast.EmitterHit eHit = (Raycast.EmitterHit) emitterHit;
                    TestAssertions.assertEquals(sphereEmitter, eHit.emitter().feature(), "EmitterHit should wrap the sphere emitter feature");
                    spawnedEmitter.stop();

                    // 4. Client-side structure & decoration raycasts and region queries execute cleanly
                    clientWorld.raycast(
                            new Vector3d(0.5, -60.5, 0.5),
                            new Vector3d(0.5, -60.5, 5.5),
                            Feature.Type.STRUCTURE
                    );
                    clientWorld.raycast(
                            new Vector3d(0.5, -60.5, 0.5),
                            new Vector3d(0.5, -60.5, 5.5),
                            Feature.Type.DECORATION
                    );
                    TestAssertions.assertNotNull(clientWorld.structures(new Vector3i(-16, -64, -16), new Vector3i(16, 64, 16)), "Client structures() should return a collection");
                    TestAssertions.assertNotNull(clientWorld.decorations(new Vector3i(-16, -64, -16), new Vector3i(16, 64, 16)), "Client decorations() should return a collection");

                    test.signal("client_done");
                })
                .onServer(test -> {
                    WorldUnit world = test.world();
                    EntityUnit player = test.player(0);
                    TestAssertions.assertNotNull(world, "Expected server world");

                    BlockBase stone = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone"));
                    BlockBase glass = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "glass"));
                    BlockBase air = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "air"));
                    BlockBase stoneBricks = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone_bricks"));
                    FluidBase water = nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water"));
                    TestAssertions.assertNotNull(stone, "Expected stone block");
                    TestAssertions.assertNotNull(glass, "Expected glass block");
                    TestAssertions.assertNotNull(air, "Expected air block");
                    TestAssertions.assertNotNull(stoneBricks, "Expected stone_bricks block");
                    TestAssertions.assertNotNull(water, "Expected water fluid");

                    Vector3i stonePos = new Vector3i(4, -60, 4);
                    Vector3i glassPos = new Vector3i(4, -60, 6);
                    Vector3i waterPos = new Vector3i(6, -60, 4);
                    world.setBlock(stonePos, nexo.unit(stone));
                    world.setBlock(glassPos, nexo.unit(glass));
                    world.setFluid(waterPos, nexo.unit(water));

                    // 1. Default raycast (BLOCK) hits stone on NORTH face
                    Raycast.Hit blockHit = world.raycast(new Vector3d(4.5, -59.5, 1.5), new Vector3d(4.5, -59.5, 8.5));
                    TestAssertions.assertTrue(blockHit instanceof Raycast.BlockHit, "Default raycast should return BlockHit");
                    Raycast.BlockHit bHit = (Raycast.BlockHit) blockHit;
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
                    TestAssertions.assertTrue(filteredHit instanceof Raycast.BlockHit, "Filtered raycast should hit glass behind stone");
                    TestAssertions.assertEquals(glass, ((Raycast.BlockHit) filteredHit).block().feature(), "Filtered BlockHit should be glass");

                    // 3. FluidHit: default BLOCK ignores water, FLUID hits water and extends BlockHit
                    Raycast.Hit ignoreWater = world.raycast(new Vector3d(6.5, -59.5, 1.5), new Vector3d(6.5, -59.5, 6.5));
                    TestAssertions.assertTrue(ignoreWater == null, "Default BLOCK raycast should ignore water");

                    Raycast.Hit fluidHit = world.raycast(new Vector3d(6.5, -59.5, 1.5), new Vector3d(6.5, -59.5, 6.5), Feature.Type.FLUID);
                    TestAssertions.assertTrue(fluidHit instanceof Raycast.FluidHit, "FLUID raycast should return FluidHit");
                    TestAssertions.assertTrue(fluidHit instanceof Raycast.BlockHit, "FluidHit should extend BlockHit");
                    TestAssertions.assertEquals(water, ((Raycast.FluidHit) fluidHit).fluid().feature(), "FluidHit should wrap water fluid");

                    // 4. WorldHit
                    Raycast.Hit worldHit = world.raycast(new Vector3d(4.5, -59.5, 1.5), new Vector3d(4.5, -59.5, 8.5), Feature.Type.WORLD);
                    TestAssertions.assertTrue(worldHit instanceof Raycast.WorldHit, "WORLD raycast should return WorldHit");
                    TestAssertions.assertEquals(world, worldHit.world(), "WorldHit should reference the cast world");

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
                    TestAssertions.assertTrue(entityHit instanceof Raycast.EntityHit, "ENTITY raycast should hit player");
                    TestAssertions.assertEquals(player, ((Raycast.EntityHit) entityHit).entity(), "EntityHit should wrap the player");

                    Raycast.Hit selfHit = player.raycast(5.0, Feature.Type.ENTITY);
                    TestAssertions.assertTrue(selfHit == null || !player.equals(selfHit.target()), "EntityUnit.raycast must exclude self");
                    TestAssertions.assertEquals(player.range(Feature.Type.BLOCK), player.range(Feature.Type.SOUND), "Invalid Feature.Type range should default to block range");
                    TestAssertions.assertTrue(player.range(Feature.Type.BLOCK) >= player.range(Feature.Type.ENTITY), "Player block range should be >= entity range");

                    // 7. BiomeHit: ray crossing the x = 0 biome boundary (biomeA -> biomeB) in nexo_test:raycast_biome_world
                    WorldUnit biomeWorld = test.world(biomeWorldId);
                    TestAssertions.assertNotNull(biomeWorld, "Expected raycast_biome_world for BiomeHit test");
                    Raycast.Hit biomeHit = biomeWorld.raycast(
                            new Vector3d(-8.5, 10.5, 0.5),
                            new Vector3d(8.5, 10.5, 0.5),
                            Feature.Type.BIOME
                    );
                    TestAssertions.assertTrue(biomeHit instanceof Raycast.BiomeHit, "BIOME raycast across biome boundary should return BiomeHit");
                    Raycast.BiomeHit bmHit = (Raycast.BiomeHit) biomeHit;
                    TestAssertions.assertEquals(biomeB, bmHit.biome().feature(), "BiomeHit should cross from biomeA into biomeB");
                    TestAssertions.assertEquals(Orientation.WEST, bmHit.face(), "BiomeHit face crossing +X should be WEST");

                    // 8. StructureHit: ray hitting nexo_test:test_cross_chunk in nexo_test:flat_generation_world
                    WorldUnit flatWorld = test.world(NexoTestMod.id("flat_generation_world"));
                    TestAssertions.assertNotNull(flatWorld, "Expected flat_generation_world for StructureHit/DecorationHit test");
                    StructureBase crossChunk = nexo.getFeature(Feature.Type.STRUCTURE, NexoTestMod.id("test_cross_chunk"));
                    TestAssertions.assertNotNull(crossChunk, "Expected test_cross_chunk structure");
                    // Ensure chunk (0, 0) is loaded and generated
                    flatWorld.getBlock(new Vector3i(8, 0, 8));
                    Raycast.Hit structHit = flatWorld.raycast(
                            new Vector3d(8.5, 5.0, 8.5),
                            new Vector3d(8.5, -2.0, 8.5),
                            Feature.Type.STRUCTURE
                    );
                    TestAssertions.assertTrue(structHit instanceof Raycast.StructureHit, "STRUCTURE raycast should hit test_cross_chunk");
                    Raycast.StructureHit sHit = (Raycast.StructureHit) structHit;
                    TestAssertions.assertEquals(crossChunk, sHit.structure().feature(), "StructureHit should wrap test_cross_chunk");
                    TestAssertions.assertTrue(!sHit.structure().pieces().isEmpty(), "StructureUnit should expose generated pieces");
                    Collection<StructureUnit> foundStructures = flatWorld.structures(new Vector3i(0, -4, 0), new Vector3i(16, 8, 16));
                    TestAssertions.assertTrue(foundStructures.stream().anyMatch(s -> s.feature() == crossChunk), "WorldUnit.structures(min, max) should find test_cross_chunk");

                    // 9. DecorationHit: ray hitting nexo_test:test_deep_marker at y = -32 in chunk (0, 0)
                    DecorationBase deepMarker = nexo.getFeature(Feature.Type.DECORATION, NexoTestMod.id("test_deep_marker"));
                    TestAssertions.assertNotNull(deepMarker, "Expected test_deep_marker decoration");
                    Vector3i markerPos = null;
                    for (int x = 0; x < 16 && markerPos == null; x++) {
                        for (int z = 0; z < 16 && markerPos == null; z++) {
                            var block = flatWorld.getBlock(new Vector3i(x, -32, z));
                            if (block != null && block.feature() == stoneBricks) {
                                markerPos = new Vector3i(x, -32, z);
                            }
                        }
                    }
                    TestAssertions.assertNotNull(markerPos, "Expected test_deep_marker bricks block at y = -32 in chunk (0, 0)");
                    DecorationUnit markerDec = flatWorld.getDecoration(markerPos);
                    TestAssertions.assertNotNull(markerDec, "WorldUnit.getDecoration(pos) should find test_deep_marker");
                    TestAssertions.assertEquals(deepMarker, markerDec.feature(), "WorldUnit.getDecoration(pos) should wrap test_deep_marker");
                    Vector3i finalMarkerPos = markerPos;
                    Collection<DecorationUnit> foundDecorations = flatWorld.decorations(new Vector3i(0, -32, 0), new Vector3i(15, -31, 15));
                    TestAssertions.assertTrue(foundDecorations.stream().anyMatch(d -> d.feature() == deepMarker && d.position().equals(finalMarkerPos)), "WorldUnit.decorations(min, max) should contain test_deep_marker");
                    Raycast.Hit decHit = flatWorld.raycast(
                            new Vector3d(markerPos.x + 0.5, -30.5, markerPos.z + 0.5),
                            new Vector3d(markerPos.x + 0.5, -32.5, markerPos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    TestAssertions.assertTrue(decHit instanceof Raycast.DecorationHit, "DECORATION raycast should hit test_deep_marker");
                    Raycast.DecorationHit dHit = (Raycast.DecorationHit) decHit;
                    TestAssertions.assertEquals(deepMarker, dHit.decoration().feature(), "DecorationHit should wrap test_deep_marker");
                    TestAssertions.assertEquals(markerPos, dHit.position(), "DecorationHit position should match marker block");

                    // 9b. Heightmap-based DecorationHit: ray hitting a generated ruby_tree in nexo_test:flat_generation_world
                    BlockBase rubyLog = nexo.getFeature(Feature.Type.BLOCK, NexoTestMod.id("ruby_log"));
                    DecorationBase rubyTree = nexo.getFeature(Feature.Type.DECORATION, NexoTestMod.id("ruby_tree"));
                    TestAssertions.assertNotNull(rubyLog, "Expected ruby_log block");
                    TestAssertions.assertNotNull(rubyTree, "Expected ruby_tree decoration");
                    Vector3i treePos = null;
                    for (int x = 0; x < 16 && treePos == null; x++) {
                        for (int z = 0; z < 16 && treePos == null; z++) {
                            var block = flatWorld.getBlock(new Vector3i(x, 0, z));
                            if (block != null && block.feature() == rubyLog) {
                                treePos = new Vector3i(x, 0, z);
                            }
                        }
                    }
                    TestAssertions.assertNotNull(treePos, "Expected ruby_tree trunk at y = 0 in chunk (0, 0)");
                    Raycast.Hit treeDecHit = flatWorld.raycast(
                            new Vector3d(treePos.x - 1.5, treePos.y + 0.5, treePos.z + 0.5),
                            new Vector3d(treePos.x + 1.5, treePos.y + 0.5, treePos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    TestAssertions.assertTrue(treeDecHit instanceof Raycast.DecorationHit, "DECORATION raycast should hit heightmap-placed ruby_tree");
                    TestAssertions.assertEquals(rubyTree, ((Raycast.DecorationHit) treeDecHit).decoration().feature(), "DecorationHit should wrap ruby_tree");

                    // 10. Vanilla NoiseBasedChunkGenerator DecorationHit (minecraft:the_nether)
                    WorldUnit nether = test.world(Location.of("minecraft", "the_nether"));
                    TestAssertions.assertNotNull(nether, "Expected vanilla the_nether world");
                    BlockBase quartzOre = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "nether_quartz_ore"));
                    TestAssertions.assertNotNull(quartzOre, "Expected nether_quartz_ore block");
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
                    TestAssertions.assertNotNull(quartzPos, "Expected nether_quartz_ore decoration in chunk (0, 0) of the_nether");
                    Raycast.Hit vanillaDecHit = nether.raycast(
                            new Vector3d(quartzPos.x + 0.5, quartzPos.y + 1.5, quartzPos.z + 0.5),
                            new Vector3d(quartzPos.x + 0.5, quartzPos.y - 0.5, quartzPos.z + 0.5),
                            Feature.Type.DECORATION
                    );
                    TestAssertions.assertTrue(vanillaDecHit instanceof Raycast.DecorationHit, "DECORATION raycast in vanilla the_nether should return DecorationHit");
                    Raycast.DecorationHit vdHit = (Raycast.DecorationHit) vanillaDecHit;
                    TestAssertions.assertTrue(vdHit.decoration().feature().location().namespace().equals("minecraft"), "Vanilla DecorationHit should resolve a minecraft PlacedFeature");

                    // Clean up placed blocks
                    world.setBlock(stonePos, nexo.unit(air));
                    world.setBlock(glassPos, nexo.unit(air));
                    world.setBlock(waterPos, nexo.unit(air));

                    test.signal("server_ready");
                    test.await("client_done");
                })
                .build(), NexoTestMod.id("raycast"));
    }

    private static void registerCommands(@NotNull Nexo nexo) {
        SimpleCommand.Builder serverCmd = SimpleCommand.server("raycast");
        addRaycastBranch(serverCmd, "block", Feature.Type.BLOCK);
        addRaycastBranch(serverCmd, "fluid", Feature.Type.FLUID);
        addRaycastBranch(serverCmd, "entity", Feature.Type.ENTITY);
        addRaycastBranch(serverCmd, "biome", Feature.Type.BIOME);
        addRaycastBranch(serverCmd, "world", Feature.Type.WORLD);
        addRaycastBranch(serverCmd, "structure", Feature.Type.STRUCTURE);
        addRaycastBranch(serverCmd, "decoration", Feature.Type.DECORATION);
        addRaycastBranch(serverCmd, "all", Feature.Type.BLOCK, Feature.Type.FLUID, Feature.Type.ENTITY, Feature.Type.STRUCTURE, Feature.Type.DECORATION);
        nexo.registerFeature(serverCmd.build(), NexoTestMod.id("raycast_server_command"));

        SimpleCommand.Builder clientCmd = SimpleCommand.client("raycast_client");
        addRaycastBranch(clientCmd, "block", Feature.Type.BLOCK);
        addRaycastBranch(clientCmd, "fluid", Feature.Type.FLUID);
        addRaycastBranch(clientCmd, "entity", Feature.Type.ENTITY);
        addRaycastBranch(clientCmd, "biome", Feature.Type.BIOME);
        addRaycastBranch(clientCmd, "world", Feature.Type.WORLD);
        addRaycastBranch(clientCmd, "particle", Feature.Type.PARTICLE);
        addRaycastBranch(clientCmd, "emitter", Feature.Type.EMITTER);
        addRaycastBranch(clientCmd, "structure", Feature.Type.STRUCTURE);
        addRaycastBranch(clientCmd, "decoration", Feature.Type.DECORATION);
        addRaycastBranch(clientCmd, "all", Feature.Type.BLOCK, Feature.Type.FLUID, Feature.Type.ENTITY, Feature.Type.PARTICLE, Feature.Type.EMITTER, Feature.Type.STRUCTURE, Feature.Type.DECORATION);
        nexo.registerFeature(clientCmd.build(), NexoTestMod.id("raycast_client_command"));
    }

    private static void addRaycastBranch(
            @NotNull SimpleCommand.Builder root,
            @NotNull String name,
            @NotNull Feature.Type<?, ?> @NotNull ... types
    ) {
        root.literal(name, branch -> branch
                .executes(cmd -> runRaycastCommand(cmd, null, types))
                .argument("distance", DoubleData.DOUBLE, dist -> dist
                        .executes(cmd -> runRaycastCommand(cmd, cmd.argument("distance", DoubleData.DOUBLE), types))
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
        nexo.registerFeature(
                SimpleCommand.client("raycast_debug")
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
                        .build(),
                NexoTestMod.id("raycast_debug_command")
        );

        Material<Void> lineMaterial = Material.untextured().withBlendMode(BlendMode.ALPHA);
        nexo.on(WorldRenderEvent.class, event -> {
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
