package dev.lucaargolo.nexo.feature.world.structure;

import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.Map;
import java.util.random.RandomGenerator;

public final class MinecraftStructure {

    private MinecraftStructure() {}

    public static @NotNull StructureBase register(@NotNull NexoMinecraft nexo, @NotNull StructureBase structure) {
        MinecraftRegistryHandler handler = nexo.getRegistryHandler();
        ResourceLocation id = NexoMinecraft.rl(structure.location());
        ResourceLocation selector = id.withPrefix("has_structure/");
        nexo.features().tag(Feature.Type.BIOME, Feature.Tag.of(NexoMinecraft.id(selector)), builder -> {
            if (structure.biomes().isEmpty() && structure.biomeTags().isEmpty()) {
                MinecraftFeature.BIOME.values().forEach(biome -> builder.addOptional(biome.location()));
            } else {
                structure.biomes().forEach(builder::add);
                structure.biomeTags().forEach(builder::addOptionalTag);
            }
        });
        int spacing = Math.ceilDiv(structure.spacing(), 16);
        int separation = Math.ceilDiv(structure.separation(), 16);
        if (separation < 0 || spacing <= separation || spacing > 4096) {
            throw new IllegalArgumentException("Invalid grid spacing for " + id);
        }
        handler.registerDynamicFeature(Registries.STRUCTURE, id, context -> {
            var biomes = context.lookup(Registries.BIOME).getOrThrow(TagKey.create(Registries.BIOME, selector));
            TerrainAdjustment adjustment = switch (structure.adaptation()) {
                case NONE -> TerrainAdjustment.NONE;
                case BURY -> TerrainAdjustment.BURY;
                case BASE -> TerrainAdjustment.BEARD_THIN;
                case FULL -> TerrainAdjustment.BEARD_BOX;
            };
            return new NexoStructure(nexo, new Structure.StructureSettings(biomes, Map.of(), GenerationStep.Decoration.SURFACE_STRUCTURES, adjustment), id);
        });
        handler.registerDynamicFeature(Registries.STRUCTURE_SET, id, context -> new StructureSet(
                context.get(ResourceKey.create(Registries.STRUCTURE, id)),
                new RandomSpreadStructurePlacement(spacing, separation, RandomSpreadType.LINEAR, id.hashCode() & Integer.MAX_VALUE)
        ));
        return structure;
    }

    public static @NotNull StructureBase wrapById(@NotNull NexoMinecraft nexo, @NotNull ResourceLocation resourceLocation) {
        Location id = NexoMinecraft.id(resourceLocation);
        StructureBase existing = MinecraftFeature.STRUCTURE.lookup(id);
        if (existing != null) {
            return existing;
        }
        return MinecraftFeature.STRUCTURE.index(new VanillaStructure(MinecraftFeature.STRUCTURE.createIdentity(nexo, id, true)));
    }

    static StructureBase resolve(ResourceLocation id) {
        StructureBase definition = MinecraftFeature.STRUCTURE.lookup(NexoMinecraft.id(id));
        if (definition == null) {
            throw new IllegalStateException("Missing Nexo structure " + id);
        }
        return definition;
    }

    private static final class VanillaStructure extends StructureBase {

        private VanillaStructure(@NotNull Feature.Identity<?> identity) {
            super(identity);
        }

        @Override
        public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull Orientation orientation, @NotNull RandomGenerator random) {
            return false;
        }

        @Override
        public @NotNull Vector3i size() {
            return new Vector3i();
        }

    }

}
