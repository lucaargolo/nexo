package dev.lucaargolo.nexo.feature.world.decoration;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature.Identity;
import dev.lucaargolo.nexo.api.feature.Feature.Tag;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.role.world.decoration.OreRole;
import dev.lucaargolo.nexo.api.role.world.decoration.PatchRole;
import dev.lucaargolo.nexo.api.role.world.decoration.SpringRole;
import dev.lucaargolo.nexo.api.role.world.decoration.TreeRole;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SpringConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.PineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.EnvironmentScanPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.HeightmapPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class MinecraftDecoration {

    private MinecraftDecoration() {}

    public static @NotNull DecorationBase register(@NotNull NexoMinecraft nexo, @NotNull DecorationBase decoration) {
        ResourceLocation id = NexoMinecraft.rl(decoration.location());
        var handler = nexo.getRegistryHandler();
        handler.registerDynamicFeature(Registries.CONFIGURED_FEATURE, id, () -> configured(nexo, decoration));
        handler.registerDynamicFeature(Registries.PLACED_FEATURE, id, context -> {
            Holder<ConfiguredFeature<?, ?>> configured = context.get(ResourceKey.create(Registries.CONFIGURED_FEATURE, id));
            return new PlacedFeature(configured, modifiers(decoration));
        });
        handler.registerBiomeDecoration(decoration, ResourceKey.create(Registries.PLACED_FEATURE, id), switch (decoration.stage()) {
            case UNDERGROUND -> GenerationStep.Decoration.UNDERGROUND_ORES;
            case SURFACE -> GenerationStep.Decoration.SURFACE_STRUCTURES;
            case VEGETATION -> GenerationStep.Decoration.VEGETAL_DECORATION;
            case TOP -> GenerationStep.Decoration.TOP_LAYER_MODIFICATION;
        });
        return decoration;
    }

    public static @NotNull DecorationBase wrapById(@NotNull NexoMinecraft nexo, @NotNull ResourceLocation resourceLocation, @NotNull DecorationBase.Stage stage) {
        Location id = NexoMinecraft.id(resourceLocation);
        DecorationBase existing = MinecraftFeature.DECORATION.lookup(id);
        if (existing != null) {
            return existing;
        }
        return MinecraftFeature.DECORATION.index(new VanillaDecoration(MinecraftFeature.DECORATION.createIdentity(nexo, id, true), stage));
    }

    private static ConfiguredFeature<?, ?> configured(NexoMinecraft nexo, DecorationBase decoration) {
        if (decoration.role() instanceof OreRole(var roleTargets, int veinSize, float airExposureDiscard)) {
            List<OreConfiguration.TargetBlockState> targets = new ArrayList<>();
            for (Map.Entry<Tag, Identity<? extends BlockBase>> entry : roleTargets.entrySet()) {
                BlockBase targetBlock = entry.getValue().orElse(null);
                if (targetBlock == null) {
                    continue;
                }
                TagMatchTest test = new TagMatchTest(TagKey.create(Registries.BLOCK, NexoMinecraft.rl(entry.getKey().location())));
                targets.add(OreConfiguration.target(test, MinecraftFeature.BLOCK.convert(targetBlock).defaultBlockState()));
            }
            if (targets.isEmpty()) {
                return new ConfiguredFeature<>(nexo.getBuiltinHandler().decorationFeature(), new NexoDecorationFeature.Config(NexoMinecraft.rl(decoration.location())));
            }
            return new ConfiguredFeature<>(Feature.ORE, new OreConfiguration(targets, veinSize, airExposureDiscard));
        }
        if (decoration.role() instanceof TreeRole(var trunkBlock, var foliageBlock, var shape, int minHeight, int maxHeight, var soil)) {
            BlockBase resolvedTrunk = trunkBlock.orElse(null);
            BlockBase resolvedFoliage = foliageBlock.orElse(null);
            if (resolvedTrunk == null || resolvedFoliage == null) {
                return new ConfiguredFeature<>(nexo.getBuiltinHandler().decorationFeature(), new NexoDecorationFeature.Config(NexoMinecraft.rl(decoration.location())));
            }
            int variance = maxHeight - minHeight;
            TrunkPlacer trunk = switch (shape) {
                case SPREADING -> new FancyTrunkPlacer(minHeight, variance, 0);
                case WEEPING -> new CherryTrunkPlacer(minHeight, variance, 0, UniformInt.of(2, 3), UniformInt.of(2, 3), UniformInt.of(-4, -2), UniformInt.of(-1, 1));
                case GIANT -> new GiantTrunkPlacer(minHeight, variance, 0);
                default -> new StraightTrunkPlacer(minHeight, variance, 0);
            };
            ConstantInt zero = ConstantInt.of(0);
            ConstantInt two = ConstantInt.of(2);
            FoliagePlacer foliage = switch (shape) {
                case ROUND -> new BlobFoliagePlacer(two, zero, 3);
                case CONICAL -> new SpruceFoliagePlacer(two, zero, two);
                case TALL -> new PineFoliagePlacer(ConstantInt.of(1), zero, ConstantInt.of(3));
                case SPREADING -> new FancyFoliagePlacer(two, zero, 4);
                case WEEPING -> new CherryFoliagePlacer(ConstantInt.of(3), zero, ConstantInt.of(5), 0.25F, 0.5F, 0.24F, 0.35F);
                case GIANT -> new BlobFoliagePlacer(ConstantInt.of(4), zero, 5);
            };
            TreeConfiguration.TreeConfigurationBuilder builder = new TreeConfiguration.TreeConfigurationBuilder(
                    BlockStateProvider.simple(MinecraftFeature.BLOCK.convert(resolvedTrunk)),
                    trunk,
                    BlockStateProvider.simple(MinecraftFeature.BLOCK.convert(resolvedFoliage)),
                    foliage,
                    new TwoLayersFeatureSize(1, 0, 1)
            );
            BlockBase resolvedSoil = soil != null ? soil.orElse(null) : null;
            if (resolvedSoil != null) {
                builder.dirt(BlockStateProvider.simple(MinecraftFeature.BLOCK.convert(resolvedSoil)));
            }
            return new ConfiguredFeature<>(Feature.TREE, builder.build());
        }
        if (decoration.role() instanceof PatchRole(var roleBlock, int tries, int spreadXZ, int spreadY, var groundTag)) {
            BlockBase resolvedBlock = roleBlock.orElse(null);
            if (resolvedBlock == null) {
                return new ConfiguredFeature<>(nexo.getBuiltinHandler().decorationFeature(), new NexoDecorationFeature.Config(NexoMinecraft.rl(decoration.location())));
            }
            Block block = MinecraftFeature.BLOCK.convert(resolvedBlock);
            SimpleBlockConfiguration blockConfig = new SimpleBlockConfiguration(BlockStateProvider.simple(block));
            Holder<PlacedFeature> placed;
            if (groundTag != null) {
                BlockPredicate filter = BlockPredicate.allOf(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        BlockPredicate.matchesTag(Direction.DOWN.getNormal(), TagKey.create(Registries.BLOCK, NexoMinecraft.rl(groundTag.location())))
                );
                placed = PlacementUtils.filtered(Feature.SIMPLE_BLOCK, blockConfig, filter);
            } else {
                placed = PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, blockConfig);
            }
            return new ConfiguredFeature<>(Feature.RANDOM_PATCH, new RandomPatchConfiguration(tries, spreadXZ, spreadY, placed));
        }
        if (decoration.role() instanceof SpringRole(var fluid, var validBlocksTag, boolean requiresBlockBelow)) {
            FluidBase resolvedFluid = fluid.orElse(null);
            if (resolvedFluid == null) {
                return new ConfiguredFeature<>(nexo.getBuiltinHandler().decorationFeature(), new NexoDecorationFeature.Config(NexoMinecraft.rl(decoration.location())));
            }
            TagKey<Block> validTag = TagKey.create(Registries.BLOCK, NexoMinecraft.rl(validBlocksTag.location()));
            HolderSet<Block> validBlocks = BuiltInRegistries.BLOCK.getOrCreateTag(validTag);
            SpringConfiguration config = new SpringConfiguration(MinecraftFeature.FLUID.convert(resolvedFluid).defaultFluidState(), requiresBlockBelow, 4, 1, validBlocks);
            return new ConfiguredFeature<>(Feature.SPRING, config);
        }
        return new ConfiguredFeature<>(nexo.getBuiltinHandler().decorationFeature(), new NexoDecorationFeature.Config(NexoMinecraft.rl(decoration.location())));
    }

    private static List<PlacementModifier> modifiers(DecorationBase decoration) {
        DecorationBase.Placement placement = decoration.placement();
        List<PlacementModifier> modifiers = new ArrayList<>();
        if (!decoration.worlds().isEmpty()) {
            modifiers.add(new NexoWorldFilter(decoration.worlds().stream().map(NexoMinecraft::rl).toList()));
        }
        if (placement.rarity() > 1) {
            modifiers.add(RarityFilter.onAverageOnceEvery(placement.rarity()));
        }
        if (placement.count() > 1) {
            modifiers.add(CountPlacement.of(placement.count()));
        }
        modifiers.add(InSquarePlacement.spread());
        VerticalAnchor min = placement.minY() == null ? VerticalAnchor.bottom() : VerticalAnchor.absolute(placement.minY());
        VerticalAnchor max = placement.maxY() == null ? VerticalAnchor.top() : VerticalAnchor.absolute(placement.maxY() - 1);
        switch (placement.distribution()) {
            case SURFACE -> modifiers.add(HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG));
            case UNIFORM -> modifiers.add(HeightRangePlacement.uniform(min, max));
            case TRIANGLE -> modifiers.add(HeightRangePlacement.triangle(min, max));
            case CAVE -> {
                modifiers.add(HeightRangePlacement.uniform(min, max));
                modifiers.add(EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_PREDICATE, 12));
            }
        }
        if (decoration.role() instanceof TreeRole tree) {
            var below = Direction.DOWN.getNormal();
            BlockPredicate ground = BlockPredicate.matchesTag(below, BlockTags.DIRT);
            BlockBase resolvedSoil = tree.soil() != null ? tree.soil().orElse(null) : null;
            if (resolvedSoil != null) {
                ground = BlockPredicate.anyOf(ground, BlockPredicate.matchesBlocks(below, MinecraftFeature.BLOCK.convert(resolvedSoil)));
            }
            modifiers.add(BlockPredicateFilter.forPredicate(ground));
        }
        modifiers.add(BiomeFilter.biome());
        return List.copyOf(modifiers);
    }

    private static final class VanillaDecoration extends DecorationBase {

        private VanillaDecoration(@NotNull Identity<?> identity, @NotNull Stage stage) {
            super(identity, null, stage, Placement.surface(1), Set.of(), Set.of(), Set.of());
        }

        @Override
        public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
            return false;
        }

    }

}
